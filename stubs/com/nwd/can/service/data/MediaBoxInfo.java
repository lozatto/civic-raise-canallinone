package com.nwd.can.service.data;

/* loaded from: classes.dex */
public class MediaBoxInfo {
    public String mAirtstName;
    public String mAlbumName;
    public byte mCurrentDisk;
    public byte mDiskRandomPlay;
    public byte mDiskRptPlay;
    public byte mDiskScan;
    public byte mDiskSinglePlay;
    public byte mDiskStatus;
    public byte mEject;
    public byte mFast;
    public byte mFolder;
    public String mMenuStr;
    public byte mMp3;
    public byte mNext;
    public byte mPause;
    public byte mPlay;
    public byte mPlayPause;
    public int mPlayTime;
    public byte mPrevious;
    public byte mRandomPlay;
    public byte mRefresh;
    public byte mRewind;
    public byte mRptPlay;
    public byte mScan;
    public byte mSettingType;
    public byte mSinglePlay;
    public byte mSixDisk;
    public byte mStop;
    public String mTrackName;
    public byte mWma;
    public byte mWorkStatus;
    public byte mMediaType = 0;
    public String mTrackCount = "0/100";
    public int mTotalTime = 600;

    public interface CDWorkState {
        public static final byte BUSY = 15;
        public static final byte CHNAGE_DISK = 17;
        public static final byte CHNAGE_SONG = 16;
        public static final byte CONNECT_DEVICE = 12;
        public static final byte DISK_OUT_STATE = 5;
        public static final byte ERROR_STATE = -1;
        public static final byte FAST_STATE = 8;
        public static final byte HAVE_DISK = 6;
        public static final byte INVALID = -2;
        public static final byte IN_DISK_STATE = 4;
        public static final byte LOADING_STATE = 2;
        public static final byte NO_CONNECT_DEVICE = 11;
        public static final byte NO_DISK = 7;
        public static final byte OTHER_STATUS = 13;
        public static final byte PAUSE_STATE = 1;
        public static final byte PLAYING_STATE = 0;
        public static final byte POWER_OFF = 19;
        public static final byte POWER_ON = 20;
        public static final byte READING_STATE = 3;
        public static final byte REWIND_STATE = 9;
        public static final byte SCAN_STATE = 14;
        public static final byte STOP_STATE = 10;
        public static final byte WAIT = 18;
    }

    public interface DiskState {
        public static final byte EJECT_STATE = 3;
        public static final byte HAVA_DISK = 2;
        public static final byte LOADING_STATE = 5;
        public static final byte NO_DISK = 1;
        public static final byte NO_DISPLAY = 0;
        public static final byte OUT_STATE = 4;
        public static final byte READ_FAIL = 7;
        public static final byte READ_NORMAL = 6;
    }

    public interface MediaType {
        public static final byte CD = 0;
        public static final byte USB = 1;
    }

    public interface SettingType {
        public static final byte EJECT = 9;
        public static final byte ENTER_CD = 32;
        public static final byte EXIT_CD = 33;
        public static final byte FAST = 5;
        public static final byte PAUSE = 20;
        public static final byte PLAY = 19;
        public static final byte REFRESH = 7;
        public static final byte REWIND = 6;
        public static final byte STOP = 21;
        public static final byte mDiskRandomPlay = 15;
        public static final byte mDiskRptPlay = 17;
        public static final byte mDiskScan = 10;
        public static final byte mDiskSinglePlay = 16;
        public static final byte mNext = 3;
        public static final byte mPlayPause = 1;
        public static final byte mPrevious = 2;
        public static final byte mRandomPlay = 12;
        public static final byte mRptPlay = 14;
        public static final byte mScan = 8;
        public static final byte mSinglePlay = 13;
        public static final byte mSixDisk = 18;
    }

    public String getmAirtstName() {
        return this.mAirtstName;
    }

    public String getmAlbumName() {
        return this.mAlbumName;
    }

    public byte getmCurrentDisk() {
        return this.mCurrentDisk;
    }

    public byte getmDiskRandomPlay() {
        return this.mDiskRandomPlay;
    }

    public byte getmDiskRptPlay() {
        return this.mDiskRptPlay;
    }

    public byte getmDiskScan() {
        return this.mDiskScan;
    }

    public byte getmDiskSinglePlay() {
        return this.mDiskSinglePlay;
    }

    public byte getmDiskStatus() {
        return this.mDiskStatus;
    }

    public byte getmEject() {
        return this.mEject;
    }

    public byte getmFast() {
        return this.mFast;
    }

    public byte getmFolder() {
        return this.mFolder;
    }

    public byte getmMediaType() {
        return this.mMediaType;
    }

    public String getmMenuStr() {
        return this.mMenuStr;
    }

    public byte getmMp3() {
        return this.mMp3;
    }

    public byte getmNext() {
        return this.mNext;
    }

    public byte getmPause() {
        return this.mPause;
    }

    public byte getmPlay() {
        return this.mPlay;
    }

    public byte getmPlayPause() {
        return this.mPlayPause;
    }

    public int getmPlayTime() {
        return this.mPlayTime;
    }

    public byte getmPrevious() {
        return this.mPrevious;
    }

    public byte getmRandomPlay() {
        return this.mRandomPlay;
    }

    public byte getmRefresh() {
        return this.mRefresh;
    }

    public byte getmRewind() {
        return this.mRewind;
    }

    public byte getmRptPlay() {
        return this.mRptPlay;
    }

    public byte getmScan() {
        return this.mScan;
    }

    public byte getmSettingType() {
        return this.mSettingType;
    }

    public byte getmSinglePlay() {
        return this.mSinglePlay;
    }

    public byte getmSixDisk() {
        return this.mSixDisk;
    }

    public byte getmStop() {
        return this.mStop;
    }

    public int getmTotalTime() {
        return this.mTotalTime;
    }

    public String getmTrackCount() {
        return this.mTrackCount;
    }

    public String getmTrackName() {
        return this.mTrackName;
    }

    public byte getmWma() {
        return this.mWma;
    }

    public byte getmWorkStatus() {
        return this.mWorkStatus;
    }
}
