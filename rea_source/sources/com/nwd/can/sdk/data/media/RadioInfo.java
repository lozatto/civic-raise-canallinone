package com.nwd.can.sdk.data.media;

/* loaded from: classes.dex */
public class RadioInfo extends AbsMediaInfo {
    public byte mBandType;
    public int mFrequency;
    public byte mIsAF;
    public byte mIsAutoP;
    public byte mIsRds;
    public byte mIsST;
    public byte mIsScan;
    public byte mIsTP;
    public byte mIsTa;
    public byte mPTYType;
    public byte mPrefebNumber;

    public interface IBandState {
        public static final byte AM1 = 3;
        public static final byte AM2 = 4;
        public static final byte AM3 = 5;
        public static final byte FM1 = 0;
        public static final byte FM2 = 1;
        public static final byte FM3 = 2;
    }

    public byte getBandType() {
        return this.mBandType;
    }

    public int getFrequency() {
        return this.mFrequency;
    }

    public byte getPrefebNumber() {
        byte b = this.mPrefebNumber;
        if (b > 6 || b < 0) {
            this.mPrefebNumber = (byte) 0;
        }
        return this.mPrefebNumber;
    }

    public void setBandType(byte b) {
        this.mBandType = b;
    }

    public void setFrequency(int i) {
        this.mFrequency = i;
    }

    public void setPrefebNumber(byte b) {
        this.mPrefebNumber = b;
    }
}
