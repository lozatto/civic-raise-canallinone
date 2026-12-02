package com.nwd.can.sdk.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.SystemProperties;
import android.text.TextUtils;
import android.util.Log;
import com.android.tools.r8.GeneratedOutlineSupport;
import com.android.utils.utils.NwdConfigUtils;
import com.nwd.kernel.utils.KernelConstant;
import com.nwd.kernel.utils.KernelProtocal;
import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

@SuppressLint({"WorldReadableFiles"})
/* loaded from: classes.dex */
public class DeviceUtil {
    public static String getEmmcId() {
        String str;
        String str2 = "";
        try {
            str = SystemProperties.get("persist.themall.test.emmc", "");
        } catch (Throwable th) {
            th = th;
        }
        try {
        } catch (Throwable th2) {
            th = th2;
            str2 = str;
            th.printStackTrace();
            return str2;
        }
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        str2 = SystemProperties.get("ro.boot.emmc.cid.value", "");
        if (TextUtils.isEmpty(str2)) {
            return getEmmcId8();
        }
        return str2;
    }

    public static String getEmmcId8() {
        String emmcString = getEmmcString("/sys/class/mmc_host/mmc0/mmc0:0001/serial");
        return TextUtils.isEmpty(emmcString) ? getEmmcString("/sys/devices/platform/emmc/mmc_host/mmc0/mmc0:0001/serial") : emmcString;
    }

    public static String getEmmcString(String str) {
        String sb;
        String str2 = "";
        try {
            File file = new File(str);
            if (file.exists()) {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    byte[] bArr = new byte[1024];
                    StringBuilder sb2 = new StringBuilder("");
                    while (true) {
                        int read = fileInputStream.read(bArr);
                        if (read <= 0) {
                            break;
                        }
                        sb2.append(new String(bArr, 0, read));
                    }
                    sb = sb2.toString();
                } catch (Exception e) {
                    e = e;
                }
                try {
                    sb = sb.substring(0, sb.length() - 1);
                    Log.d("", "getEmmc..code: " + sb + "getEmmc len :" + sb.length());
                    str2 = sb;
                } catch (Exception e2) {
                    String str3 = sb;
                    e = e2;
                    str2 = str3;
                    e.printStackTrace();
                    fileInputStream.close();
                    return str2;
                }
                try {
                    fileInputStream.close();
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        return str2;
    }

    public static String getProNumDate() {
        String[] split = Build.DISPLAY.split("\\.");
        if (split.length <= 1) {
            return "";
        }
        return split[0] + "." + split[1];
    }

    public static int getSysSerialNum() {
        try {
            Properties properties = new Properties();
            properties.load(new FileInputStream(NwdConfigUtils.getConfigPath() + "/app/Serial.ini"));
            return Integer.valueOf(properties.getProperty("S")).intValue();
        } catch (Exception unused) {
            return 0;
        }
    }

    public static void reboot(Context context) {
        byte[] generateNullProtocal = KernelProtocal.generateNullProtocal(4, (byte) 123, (byte) -1);
        generateNullProtocal[KernelProtocal.getProtocalDataStartOffset(generateNullProtocal)] = 0;
        GeneratedOutlineSupport.outline107(generateNullProtocal, KernelConstant.ACTION_EMU_SEND_DATA_TO_MCU, KernelConstant.EXTRA_PROTOCAL, generateNullProtocal, context);
    }
}
