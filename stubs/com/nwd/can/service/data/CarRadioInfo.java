package com.nwd.can.service.data;

import java.util.List;

/* loaded from: classes.dex */
public class CarRadioInfo {
    public boolean mAMSTState;
    public boolean mAutoPState;
    public byte mBandType;
    public String mCurrentFrequencyStr;
    public byte mCurrentPrefebIndex;
    public byte mPlayPrefebNum;
    public byte mPlayValidRadioBand;
    public String mPlayValidRadioFreq;
    public byte mPlayValidRadioIndex;
    public byte mRadioState;
    public boolean mRdText;
    public boolean mRdsState;
    public boolean mReg;
    public boolean mSTState;
    public boolean mSearchNext;
    public boolean mSearchPre;
    public byte mSettingType;
    public byte mStartPre;
    public byte mStepValue;
    public boolean mTA;
    public boolean mUpdateValidRadio;
    public List<ValidRadio> mValidRadioList;
    public String[] mPrefebArray = new String[6];
    public String mCanRadioTitle = "";
    public String mCanRadioTitle1 = "";

    public interface RadioBandType {
        public static final byte RADIO_AM = 16;
        public static final byte RADIO_AM1 = 17;
        public static final byte RADIO_AM2 = 18;
        public static final byte RADIO_FM = 0;
        public static final byte RADIO_FM1 = 1;
        public static final byte RADIO_FM2 = 2;
        public static final byte RADIO_FM3 = 3;
        public static final byte RADIO_FM_ATS = 4;
        public static final byte RADIO_SW = 32;
        public static final byte RADIO_SW1 = 33;
        public static final byte RADIO_SW2 = 34;
    }

    public interface RadioState {
        public static final byte AUTO_SEEK = 3;
        public static final byte INVALID = -1;
        public static final byte NONE = 0;
        public static final byte PLAY = 7;
        public static final byte SCAN = 6;
        public static final byte SEARCH_NEXT = 9;
        public static final byte SEARCH_PRE = 10;
        public static final byte SEEK_ADD = 1;
        public static final byte SEEK_DEL = 2;
        public static final byte STOP = 8;
        public static final byte TUNE_ADD = 4;
        public static final byte TUNE_DEL = 5;
    }

    public interface SettingType {
        public static final byte BAND = 1;
        public static final byte LONG_PREV = 11;
        public static final byte NEXT = 2;
        public static final byte PREVIOUS = 3;
        public static final byte SAVE = -1;
        public static final byte SCAN_START = 8;
        public static final byte SCAN_STOP = 9;
        public static final byte SEARCH_NEXT = 6;
        public static final byte SEARCH_PRE = 7;
        public static final byte SEEK_DEC = 5;
        public static final byte SEEK_INC = 4;
        public static final byte SET_PREV = 10;
        public static final byte SET_VALID_RADIO = 15;
        public static final byte START_FRE = 12;
        public static final byte STEP_VALUE = 13;
        public static final byte TITLE = -3;
        public static final byte TITLE1 = -2;
        public static final byte UPDATE_VALID_RADIO = 14;
    }

    public static class ValidRadio {
        public byte bandType;
        public String frequency;
        public byte index;
    }

    public byte getmStartPre() {
        return this.mStartPre;
    }

    public byte getmStepValue() {
        return this.mStepValue;
    }
}
