package com.nwd.can.service.impl.manager.nwd;

import android.content.Context;
import android.os.Environment;
import android.os.SystemClock;
import java.io.File;
import java.io.FileWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Lightweight thread-safe file logger for CAN RX/TX and media metadata diagnostics.
 * Writes to internal storage (Download/can_monitor.log) with automatic fallbacks
 * so no physical SD card is required.
 */
public class CanMonitorLogger {
    private static final long MAX_LOG_BYTES = 2L * 1024L * 1024L;
    private static final String LOG_NAME = "can_monitor.log";
    private static final String OLD_LOG_NAME = "can_monitor.old.log";
    private static final SimpleDateFormat TIME_FMT = new SimpleDateFormat("HH:mm:ss.SSS", Locale.US);

    private static Context sContext;
    private static File sLogFile;

    public static synchronized void init(Context context) {
        if (context != null && sContext == null) {
            sContext = context.getApplicationContext();
        }
        if (sLogFile == null) {
            sLogFile = resolveWritableFile();
            if (sLogFile != null) {
                log("INIT", "Logger path=" + sLogFile.getAbsolutePath());
            }
        }
    }

    private static File resolveWritableFile() {
        File[] candidates = new File[4];
        try {
            candidates[0] = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
        } catch (Throwable ignored) {
        }
        try {
            candidates[1] = Environment.getExternalStorageDirectory();
        } catch (Throwable ignored) {
        }
        if (sContext != null) {
            try {
                candidates[2] = sContext.getExternalFilesDir(null);
            } catch (Throwable ignored) {
            }
            try {
                candidates[3] = sContext.getFilesDir();
            } catch (Throwable ignored) {
            }
        }
        for (File dir : candidates) {
            if (dir == null) {
                continue;
            }
            try {
                if (!dir.exists()) {
                    dir.mkdirs();
                }
                if (dir.exists() && dir.isDirectory() && dir.canWrite()) {
                    return new File(dir, LOG_NAME);
                }
            } catch (Throwable ignored) {
            }
        }
        return null;
    }

    public static synchronized void log(String tag, String msg) {
        try {
            if (sLogFile == null) {
                sLogFile = resolveWritableFile();
                if (sLogFile == null) {
                    return;
                }
            }
            if (sLogFile.exists() && sLogFile.length() > MAX_LOG_BYTES) {
                File oldFile = new File(sLogFile.getParentFile(), OLD_LOG_NAME);
                if (oldFile.exists()) {
                    oldFile.delete();
                }
                sLogFile.renameTo(oldFile);
            }
            String ts;
            synchronized (TIME_FMT) {
                ts = TIME_FMT.format(new Date());
            }
            FileWriter fw = null;
            try {
                fw = new FileWriter(sLogFile, true);
                fw.write(ts);
                fw.write(" [");
                fw.write(tag != null ? tag : "LOG");
                fw.write("] ");
                fw.write(msg != null ? msg : "");
                fw.write('\n');
                fw.flush();
            } finally {
                if (fw != null) {
                    try {
                        fw.close();
                    } catch (Throwable ignored) {
                    }
                }
            }
        } catch (Throwable ignored) {
            // Never impact CAN bus or audio execution
        }
    }

    // ---------------------------------------------------------------------------------------------
    // Media diagnostics (MEDIA_RX / MEDIA_FILTER / MEDIA_STATE / MEDIA_QUEUE / MEDIA_TX / MEDIA_RESET).
    // Every event received from Android gets a sequential id (nextSeq) so that a received update can be
    // correlated with the frames that were queued and transmitted for it. Text is logged only as
    // length + 4-hex hash (see tag()) to avoid recording track names.
    // ---------------------------------------------------------------------------------------------
    private static int sMediaSeq = 0;
    /** Seq of the last update handed to CanManager by MediaSessionWatcher.dispatchMediaInfo. */
    public static volatile int sCurMediaSeq = 0;
    /** True from dispatch until CanManager consumes it; false => the call came from tick/NWD receiver. */
    public static volatile boolean sSeqFresh = false;
    /** Seq of the update whose CB 2/3/4/5 sequence is currently queued/being transmitted (set by CanManager). */
    public static volatile int sQueuedSeq = 0;

    public static synchronized int nextSeq() {
        sMediaSeq++;
        return sMediaSeq;
    }

    /** Privacy-friendly descriptor of a text: "n=<chars>#<4 hex of hashCode>" (or "null"). */
    public static String tag(String s) {
        if (s == null) {
            return "null";
        }
        return "n=" + s.length() + "#" + String.format(Locale.US, "%04x", Integer.valueOf(s.hashCode() & 0xFFFF));
    }

    private static final String FLAG_MEDIAFIX_OFF = "can_mediafix.off";
    private static final String FLAG_NOHIJACK_ON = "can_media_nohijack.on";
    private static long sFlagTs = -100000L;
    private static boolean sFixOn = true;
    private static boolean sNoHijackOn = false;

    private static boolean downloadFileExists(String name) {
        try {
            File dir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
            return dir != null && new File(dir, name).exists();
        } catch (Throwable ignored) {
            return false;
        }
    }

    private static synchronized void refreshFlags() {
        long now = SystemClock.uptimeMillis();
        if (now - sFlagTs < 2000L && now >= sFlagTs) {
            return;
        }
        sFlagTs = now;
        sFixOn = !downloadFileExists(FLAG_MEDIAFIX_OFF);
        sNoHijackOn = downloadFileExists(FLAG_NOHIJACK_ON);
    }

    /**
     * Metadata fixes P1 (keep fields on partial/empty update), P2 (snapshot + ignore stale NWD overwrite) and
     * P4 (normalized dedup key). ON by default. Kill switch: create Download/can_mediafix.off (re-read every 2 s).
     */
    public static boolean mediaFixEnabled() {
        refreshFlags();
        return sFixOn;
    }

    /**
     * P3 (opt-in, OFF by default): do not let a background media update take over the i-MID source while the
     * current source is radio/AUX/CD. Enable by creating Download/can_media_nohijack.on (re-read every 2 s).
     * Default OFF because Spotify/YouTube have no app id in CanSourceManager: today the takeover is the only way
     * they become the i-MID source after radio/AUX.
     */
    public static boolean noHijackEnabled() {
        refreshFlags();
        return sNoHijackOn;
    }

    public static String hex(byte[] data) {
        if (data == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder(data.length * 3);
        for (int i = 0; i < data.length; i++) {
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(String.format(Locale.US, "%02X", Integer.valueOf(data[i] & 255)));
        }
        return sb.toString();
    }
}
