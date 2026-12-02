package com.nwd.can.service.data;

/* loaded from: classes.dex */
public class AMPState {
    public byte mAsl;
    public byte mAudioPLT;
    public byte mBalance;
    public byte mBaseCenterPoint;
    public byte mBass;
    public byte mBeep;
    public byte mCarSound;
    public byte mCarwingsVolume;
    public byte mConfigType;
    public byte mDolbyVolume;
    public byte mDriverSoundField;
    public byte mDspEqualizer;
    public byte mDspPosition;
    public byte mEqReset;
    public byte mFader;
    public byte mGuideVolume;
    public byte mHostSound;
    public byte mInComingVolume;
    public byte mKeyTone;
    public byte mLinkageVolume;
    public byte mMiddle;
    public byte mMute;
    public byte mNews;
    public byte mOtherFrequency;
    public byte mOutComingVolume;
    public byte mPremidia;
    public byte mPunch;
    public byte mRdsZone;
    public byte mReset;
    public byte mRingVolume;
    public byte mSettingType;
    public byte mSoundEffect;
    public byte mSurroundVolume;
    public byte mSwitch;
    public byte mTreble;
    public byte mVoiceGuide;
    public byte mVolume;
    public byte mWeightBass;
    public String mDspEqualizerTitle = "";
    public String mLinkageVolumeTitle = "";
    public String mPunchTitle = "";
    public String mPremidiaTitle = "";
    public byte mVolumeBtnEnable = 1;
    public byte mVolumeSeekbarEnable = 1;
    public byte mBassBtnEnable = 1;
    public byte mBassSeekbarEnable = 1;
    public byte mMiddleBtnEnable = 1;
    public byte mMiddleSeekbarEnable = 1;
    public byte mTrebleBtnEnable = 1;
    public byte mTrebleSeekbarEnable = 1;
    public byte mWeightBassBtnEnable = 1;
    public byte mWeightBassSeekbarEnable = 1;
    public byte mSurrondVolBtnEnable = 1;
    public byte mSurrondVolSeekbarEnable = 1;
    public byte mLinkVolBtnEnable = 1;
    public byte mLinkVolBassSeekbarEnable = 1;
    public byte mFaderBalSeekbarEnable = 1;
    public String mDspEqualizers = "";
    public String mDspPositions = "";
    public String mAsls = "";
    public String mSoundEffects = "";
    public String mPunchs = "";
    public String mPremidias = "";
    public byte mVolumeMax = 40;
    public byte mBassMax = -1;
    public byte mMiddleMax = -1;
    public byte mTrebleMax = -1;
    public byte mWeightBassMax = -1;
    public byte mBalanceMax = -1;
    public byte mFaderMax = -1;
    public byte mSurroundVolMax = -1;
    public byte mLinkageVolMax = -1;
    public String mConfigTypes = "";

    public interface SettingType {
        public static final byte AMP_CONFIG = 44;
        public static final byte ASL = 31;
        public static final byte AudioPLT = 37;
        public static final byte BAL = 5;
        public static final byte BAL_DOWN = 7;
        public static final byte BAL_FAD_RESET = 78;
        public static final byte BAL_UP = 6;
        public static final byte BASS = 17;
        public static final byte BASS_DOWN = 19;
        public static final byte BASS_UP = 18;
        public static final byte Beep = 39;
        public static final byte CARWINGS_VOL_DOWN = 81;
        public static final byte CARWINGS_VOL_UP = 80;
        public static final byte CAR_SOUND = 92;
        public static final byte CENTER_POINT = 42;
        public static final byte DolbyVolume = 41;
        public static final byte DriverSoundField = 43;
        public static final byte DspEqualizer = 33;
        public static final byte DspPosition = 32;
        public static final byte EQ_RESET = 79;
        public static final byte FAD = 2;
        public static final byte FAD_DOWN = 4;
        public static final byte FAD_UP = 3;
        public static final byte GUIDE_VOL_DOWN = 89;
        public static final byte GUIDE_VOL_UP = 88;
        public static final byte HOST_SOUND = 93;
        public static final byte INCOMING_VOL_DOWN = 83;
        public static final byte INCOMING_VOL_UP = 82;
        public static final byte KEY_TONE = 91;
        public static final byte LINKAGE_VOL = 23;
        public static final byte LINKAGE_VOL_DOWN = 25;
        public static final byte LINKAGE_VOL_UP = 24;
        public static final byte MID = 14;
        public static final byte MID_DOWN = 16;
        public static final byte MID_UP = 15;
        public static final byte MUTE = 29;
        public static final byte News = 34;
        public static final byte OUTCOMING_VOL_DOWN = 85;
        public static final byte OUTCOMING_VOL_UP = 84;
        public static final byte OtherFrequency = 35;
        public static final byte Premidia = 40;
        public static final byte Punch = 38;
        public static final byte RESET = 77;
        public static final byte RING_VOL_DOWN = 87;
        public static final byte RING_VOL_UP = 86;
        public static final byte RdsZone = 36;
        public static final byte SURROUND_VOL_DOWN = 28;
        public static final byte SURROUND_VOL_UP = 27;
        public static final byte SWITCH = 1;
        public static final byte SoundEffect = 30;
        public static final byte SurroundVolume = 26;
        public static final byte TRE = 11;
        public static final byte TREBLE_DOWN = 13;
        public static final byte TREBLE_UP = 12;
        public static final byte VOICE_GUIDE = 90;
        public static final byte VOL = 8;
        public static final byte VOL_DOWN = 10;
        public static final byte VOL_UP = 9;
        public static final byte WEIGHT_BASS = 20;
        public static final byte WEIGHT_BASS_DOWN = 22;
        public static final byte WEIGHT_BASS_UP = 21;
    }

    public byte getmAsl() {
        return this.mAsl;
    }

    public String getmAsls() {
        return this.mAsls;
    }

    public byte getmAudioPLT() {
        return this.mAudioPLT;
    }

    public byte getmBalance() {
        return this.mBalance;
    }

    public byte getmBalanceMax() {
        return this.mBalanceMax;
    }

    public byte getmBaseCenterPoint() {
        return this.mBaseCenterPoint;
    }

    public byte getmBass() {
        return this.mBass;
    }

    public byte getmBassBtnEnable() {
        return this.mBassBtnEnable;
    }

    public byte getmBassMax() {
        return this.mBassMax;
    }

    public byte getmBassSeekbarEnable() {
        return this.mBassSeekbarEnable;
    }

    public byte getmBeep() {
        return this.mBeep;
    }

    public byte getmCarSound() {
        return this.mCarSound;
    }

    public byte getmCarwingsVolume() {
        return this.mCarwingsVolume;
    }

    public byte getmConfigType() {
        return this.mConfigType;
    }

    public String getmConfigTypes() {
        return this.mConfigTypes;
    }

    public byte getmDolbyVolume() {
        return this.mDolbyVolume;
    }

    public byte getmDriverSoundField() {
        return this.mDriverSoundField;
    }

    public byte getmDspEqualizer() {
        return this.mDspEqualizer;
    }

    public String getmDspEqualizerTitle() {
        return this.mDspEqualizerTitle;
    }

    public String getmDspEqualizers() {
        return this.mDspEqualizers;
    }

    public byte getmDspPosition() {
        return this.mDspPosition;
    }

    public String getmDspPositions() {
        return this.mDspPositions;
    }

    public byte getmEqReset() {
        return this.mEqReset;
    }

    public byte getmFader() {
        return this.mFader;
    }

    public byte getmFaderBalSeekbarEnable() {
        return this.mFaderBalSeekbarEnable;
    }

    public byte getmFaderMax() {
        return this.mFaderMax;
    }

    public byte getmGuideVolume() {
        return this.mGuideVolume;
    }

    public byte getmHostSound() {
        return this.mHostSound;
    }

    public byte getmInComingVolume() {
        return this.mInComingVolume;
    }

    public byte getmKeyTone() {
        return this.mKeyTone;
    }

    public byte getmLinkVolBassSeekbarEnable() {
        return this.mLinkVolBassSeekbarEnable;
    }

    public byte getmLinkVolBtnEnable() {
        return this.mLinkVolBtnEnable;
    }

    public byte getmLinkageVolMax() {
        return this.mLinkageVolMax;
    }

    public byte getmLinkageVolume() {
        return this.mLinkageVolume;
    }

    public String getmLinkageVolumeTitle() {
        return this.mLinkageVolumeTitle;
    }

    public byte getmMiddle() {
        return this.mMiddle;
    }

    public byte getmMiddleBtnEnable() {
        return this.mMiddleBtnEnable;
    }

    public byte getmMiddleMax() {
        return this.mMiddleMax;
    }

    public byte getmMiddleSeekbarEnable() {
        return this.mMiddleSeekbarEnable;
    }

    public byte getmMute() {
        return this.mMute;
    }

    public byte getmNews() {
        return this.mNews;
    }

    public byte getmOtherFrequency() {
        return this.mOtherFrequency;
    }

    public byte getmOutComingVolume() {
        return this.mOutComingVolume;
    }

    public byte getmPremidia() {
        return this.mPremidia;
    }

    public String getmPremidiaTitle() {
        return this.mPremidiaTitle;
    }

    public String getmPremidias() {
        return this.mPremidias;
    }

    public byte getmPunch() {
        return this.mPunch;
    }

    public String getmPunchTitle() {
        return this.mPunchTitle;
    }

    public String getmPunchs() {
        return this.mPunchs;
    }

    public byte getmRdsZone() {
        return this.mRdsZone;
    }

    public byte getmReset() {
        return this.mReset;
    }

    public byte getmRingVolume() {
        return this.mRingVolume;
    }

    public byte getmSettingType() {
        return this.mSettingType;
    }

    public byte getmSoundEffect() {
        return this.mSoundEffect;
    }

    public String getmSoundEffects() {
        return this.mSoundEffects;
    }

    public byte getmSurrondVolBtnEnable() {
        return this.mSurrondVolBtnEnable;
    }

    public byte getmSurrondVolSeekbarEnable() {
        return this.mSurrondVolSeekbarEnable;
    }

    public byte getmSurroundVolMax() {
        return this.mSurroundVolMax;
    }

    public byte getmSurroundVolume() {
        return this.mSurroundVolume;
    }

    public byte getmSwitch() {
        return this.mSwitch;
    }

    public byte getmTreble() {
        return this.mTreble;
    }

    public byte getmTrebleBtnEnable() {
        return this.mTrebleBtnEnable;
    }

    public byte getmTrebleMax() {
        return this.mTrebleMax;
    }

    public byte getmTrebleSeekbarEnable() {
        return this.mTrebleSeekbarEnable;
    }

    public byte getmVoiceGuide() {
        return this.mVoiceGuide;
    }

    public byte getmVolume() {
        return this.mVolume;
    }

    public byte getmVolumeBtnEnable() {
        return this.mVolumeBtnEnable;
    }

    public byte getmVolumeMax() {
        return this.mVolumeMax;
    }

    public byte getmVolumeSeekbarEnable() {
        return this.mVolumeSeekbarEnable;
    }

    public byte getmWeightBass() {
        return this.mWeightBass;
    }

    public byte getmWeightBassBtnEnable() {
        return this.mWeightBassBtnEnable;
    }

    public byte getmWeightBassMax() {
        return this.mWeightBassMax;
    }

    public byte getmWeightBassSeekbarEnable() {
        return this.mWeightBassSeekbarEnable;
    }
}
