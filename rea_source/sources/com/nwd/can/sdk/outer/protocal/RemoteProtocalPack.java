package com.nwd.can.sdk.outer.protocal;

import android.content.Context;
import com.nwd.can.sdk.data.AirConditionState;
import com.nwd.can.sdk.data.CameraState;
import com.nwd.can.sdk.data.CanSetting;
import com.nwd.can.sdk.data.CarInfo;
import com.nwd.can.sdk.data.DoorInfo;
import com.nwd.can.sdk.data.RadarState;
import com.nwd.can.sdk.outer.protocal.RemoteConstant;
import com.nwd.can.sdk.util.CanConfigUtil;

/* loaded from: classes.dex */
public class RemoteProtocalPack extends RemoteProtocal {

    /* renamed from: com.nwd.can.sdk.outer.protocal.RemoteProtocalPack$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$nwd$can$sdk$outer$protocal$RemoteConstant$AudioChannelType;
        public static final /* synthetic */ int[] $SwitchMap$com$nwd$can$sdk$outer$protocal$RemoteConstant$CanSource;
        public static final /* synthetic */ int[] $SwitchMap$com$nwd$can$sdk$outer$protocal$RemoteConstant$GainType;
        public static final /* synthetic */ int[] $SwitchMap$com$nwd$can$sdk$outer$protocal$RemoteConstant$SoundChannel;
        public static final /* synthetic */ int[] $SwitchMap$com$nwd$can$sdk$outer$protocal$RemoteConstant$VoiceCommand;
        public static final /* synthetic */ int[] $SwitchMap$com$nwd$can$sdk$outer$protocal$RemoteConstant$VolType;

        static {
            int[] iArr = new int[RemoteConstant.VoiceCommand.values().length];
            $SwitchMap$com$nwd$can$sdk$outer$protocal$RemoteConstant$VoiceCommand = iArr;
            try {
                RemoteConstant.VoiceCommand voiceCommand = RemoteConstant.VoiceCommand.AC;
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                int[] iArr2 = $SwitchMap$com$nwd$can$sdk$outer$protocal$RemoteConstant$VoiceCommand;
                RemoteConstant.VoiceCommand voiceCommand2 = RemoteConstant.VoiceCommand.CD;
                iArr2[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                int[] iArr3 = $SwitchMap$com$nwd$can$sdk$outer$protocal$RemoteConstant$VoiceCommand;
                RemoteConstant.VoiceCommand voiceCommand3 = RemoteConstant.VoiceCommand.RADIO;
                iArr3[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                int[] iArr4 = $SwitchMap$com$nwd$can$sdk$outer$protocal$RemoteConstant$VoiceCommand;
                RemoteConstant.VoiceCommand voiceCommand4 = RemoteConstant.VoiceCommand.CAMERA;
                iArr4[3] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                int[] iArr5 = $SwitchMap$com$nwd$can$sdk$outer$protocal$RemoteConstant$VoiceCommand;
                RemoteConstant.VoiceCommand voiceCommand5 = RemoteConstant.VoiceCommand.FOCUS;
                iArr5[4] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                int[] iArr6 = $SwitchMap$com$nwd$can$sdk$outer$protocal$RemoteConstant$VoiceCommand;
                RemoteConstant.VoiceCommand voiceCommand6 = RemoteConstant.VoiceCommand.WINDOWN;
                iArr6[5] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr7 = new int[RemoteConstant.VolType.values().length];
            $SwitchMap$com$nwd$can$sdk$outer$protocal$RemoteConstant$VolType = iArr7;
            try {
                RemoteConstant.VolType volType = RemoteConstant.VolType.NONE;
                iArr7[0] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                int[] iArr8 = $SwitchMap$com$nwd$can$sdk$outer$protocal$RemoteConstant$VolType;
                RemoteConstant.VolType volType2 = RemoteConstant.VolType.ADD;
                iArr8[1] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                int[] iArr9 = $SwitchMap$com$nwd$can$sdk$outer$protocal$RemoteConstant$VolType;
                RemoteConstant.VolType volType3 = RemoteConstant.VolType.DEL;
                iArr9[2] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                int[] iArr10 = $SwitchMap$com$nwd$can$sdk$outer$protocal$RemoteConstant$VolType;
                RemoteConstant.VolType volType4 = RemoteConstant.VolType.VOL;
                iArr10[3] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            int[] iArr11 = new int[RemoteConstant.CanSource.values().length];
            $SwitchMap$com$nwd$can$sdk$outer$protocal$RemoteConstant$CanSource = iArr11;
            try {
                RemoteConstant.CanSource canSource = RemoteConstant.CanSource.RADIO;
                iArr11[4] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                int[] iArr12 = $SwitchMap$com$nwd$can$sdk$outer$protocal$RemoteConstant$CanSource;
                RemoteConstant.CanSource canSource2 = RemoteConstant.CanSource.MUSIC;
                iArr12[5] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                int[] iArr13 = $SwitchMap$com$nwd$can$sdk$outer$protocal$RemoteConstant$CanSource;
                RemoteConstant.CanSource canSource3 = RemoteConstant.CanSource.VIDEO;
                iArr13[6] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                int[] iArr14 = $SwitchMap$com$nwd$can$sdk$outer$protocal$RemoteConstant$CanSource;
                RemoteConstant.CanSource canSource4 = RemoteConstant.CanSource.BT;
                iArr14[7] = 4;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                int[] iArr15 = $SwitchMap$com$nwd$can$sdk$outer$protocal$RemoteConstant$CanSource;
                RemoteConstant.CanSource canSource5 = RemoteConstant.CanSource.AUX;
                iArr15[9] = 5;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                int[] iArr16 = $SwitchMap$com$nwd$can$sdk$outer$protocal$RemoteConstant$CanSource;
                RemoteConstant.CanSource canSource6 = RemoteConstant.CanSource.BT_MUSIC;
                iArr16[8] = 6;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                int[] iArr17 = $SwitchMap$com$nwd$can$sdk$outer$protocal$RemoteConstant$CanSource;
                RemoteConstant.CanSource canSource7 = RemoteConstant.CanSource.NAVI_GPS;
                iArr17[14] = 7;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                int[] iArr18 = $SwitchMap$com$nwd$can$sdk$outer$protocal$RemoteConstant$CanSource;
                RemoteConstant.CanSource canSource8 = RemoteConstant.CanSource.TV;
                iArr18[11] = 8;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr19 = new int[RemoteConstant.SoundChannel.values().length];
            $SwitchMap$com$nwd$can$sdk$outer$protocal$RemoteConstant$SoundChannel = iArr19;
            try {
                RemoteConstant.SoundChannel soundChannel = RemoteConstant.SoundChannel.NAV;
                iArr19[0] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                int[] iArr20 = $SwitchMap$com$nwd$can$sdk$outer$protocal$RemoteConstant$SoundChannel;
                RemoteConstant.SoundChannel soundChannel2 = RemoteConstant.SoundChannel.TXZ;
                iArr20[1] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                int[] iArr21 = $SwitchMap$com$nwd$can$sdk$outer$protocal$RemoteConstant$SoundChannel;
                RemoteConstant.SoundChannel soundChannel3 = RemoteConstant.SoundChannel.BT;
                iArr21[2] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                int[] iArr22 = $SwitchMap$com$nwd$can$sdk$outer$protocal$RemoteConstant$SoundChannel;
                RemoteConstant.SoundChannel soundChannel4 = RemoteConstant.SoundChannel.THREE;
                iArr22[3] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            int[] iArr23 = new int[RemoteConstant.GainType.values().length];
            $SwitchMap$com$nwd$can$sdk$outer$protocal$RemoteConstant$GainType = iArr23;
            try {
                RemoteConstant.GainType gainType = RemoteConstant.GainType.NONE;
                iArr23[0] = 1;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                int[] iArr24 = $SwitchMap$com$nwd$can$sdk$outer$protocal$RemoteConstant$GainType;
                RemoteConstant.GainType gainType2 = RemoteConstant.GainType.FIXED;
                iArr24[1] = 2;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                int[] iArr25 = $SwitchMap$com$nwd$can$sdk$outer$protocal$RemoteConstant$GainType;
                RemoteConstant.GainType gainType3 = RemoteConstant.GainType.CUTDOWN;
                iArr25[2] = 3;
            } catch (NoSuchFieldError unused25) {
            }
            int[] iArr26 = new int[RemoteConstant.AudioChannelType.values().length];
            $SwitchMap$com$nwd$can$sdk$outer$protocal$RemoteConstant$AudioChannelType = iArr26;
            try {
                RemoteConstant.AudioChannelType audioChannelType = RemoteConstant.AudioChannelType.AUDIO_CD;
                iArr26[0] = 1;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                int[] iArr27 = $SwitchMap$com$nwd$can$sdk$outer$protocal$RemoteConstant$AudioChannelType;
                RemoteConstant.AudioChannelType audioChannelType2 = RemoteConstant.AudioChannelType.AUDIO_RADIO;
                iArr27[1] = 2;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                int[] iArr28 = $SwitchMap$com$nwd$can$sdk$outer$protocal$RemoteConstant$AudioChannelType;
                RemoteConstant.AudioChannelType audioChannelType3 = RemoteConstant.AudioChannelType.AUDIO_ONSTAR;
                iArr28[2] = 3;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                int[] iArr29 = $SwitchMap$com$nwd$can$sdk$outer$protocal$RemoteConstant$AudioChannelType;
                RemoteConstant.AudioChannelType audioChannelType4 = RemoteConstant.AudioChannelType.AUDIO_SYNC;
                iArr29[3] = 4;
            } catch (NoSuchFieldError unused29) {
            }
        }
    }

    public static byte getTemp(String str) {
        if ("Low".equals(str)) {
            return (byte) 0;
        }
        if ("High".equals(str)) {
            return (byte) -1;
        }
        if (str.contains("℃") || str.contains("℉")) {
            return (byte) (Float.valueOf(str.substring(0, str.length() - 1)).floatValue() * 2.0f);
        }
        return (byte) -2;
    }

    public static byte getTempUnit(String str) {
        return (!str.contains("℃") && str.contains("℉")) ? (byte) 1 : (byte) 0;
    }

    public static byte[] packAirCondition(Context context, AirConditionState airConditionState) {
        byte[] generateNullProtocal = RemoteProtocal.generateNullProtocal(15, (byte) 1);
        int protocalStartOffset = RemoteProtocal.getProtocalStartOffset();
        generateNullProtocal[protocalStartOffset] = (byte) (((airConditionState.mACSwitch ? 1 : 0) << 7) + ((airConditionState.mACMode ? 1 : 0) << 6) + ((airConditionState.mACAuto ? 1 : 0) << 5) + ((airConditionState.mInsideOrOutSideRoot ? 1 : 0) << 4) + ((airConditionState.mAQSInsideOrOutSideRoot ? 1 : 0) << 3) + ((airConditionState.mAuto ? 1 : 0) << 2) + ((airConditionState.mSync ? 1 : 0) << 1) + (airConditionState.mDual ? 1 : 0));
        generateNullProtocal[protocalStartOffset + 1] = (byte) (((airConditionState.mFrontWindowDefog ? 1 : 0) << 7) + ((airConditionState.mBackWindowDefog ? 1 : 0) << 6) + ((airConditionState.mMaxAc ? 1 : 0) << 5) + ((airConditionState.mECONMode ? 1 : 0) << 4) + ((airConditionState.mRearLock ? 1 : 0) << 3) + ((airConditionState.mAirSpeedAuto ? 1 : 0) << 2) + airConditionState.mWindStrongLv);
        generateNullProtocal[protocalStartOffset + 2] = (byte) (((airConditionState.mAirMode_Up ? 1 : 0) << 7) + ((airConditionState.mAirMode_Parallel ? 1 : 0) << 6) + ((airConditionState.mAirMode_Down ? 1 : 0) << 5) + ((airConditionState.mAirMode_Ceiling ? 1 : 0) << 4) + airConditionState.mAirSpeedLevel);
        generateNullProtocal[protocalStartOffset + 3] = (byte) (((airConditionState.mClean ? 1 : 0) << 7) + ((airConditionState.mSwing ? 1 : 0) << 6) + ((airConditionState.mFxpHeat ? 1 : 0) << 5) + (airConditionState.mColdHotBox << 3) + (getTempUnit(airConditionState.mStrLeftSideTemperature) << 2));
        generateNullProtocal[protocalStartOffset + 4] = (byte) (((airConditionState.mPTCMode ? 1 : 0) << 7) + ((airConditionState.mSunroof ? 1 : 0) << 6) + ((airConditionState.mFrontWindowHeat ? 1 : 0) << 5) + ((airConditionState.mHeat ? 1 : 0) << 4) + ((airConditionState.mBlowing ? 1 : 0) << 3));
        generateNullProtocal[protocalStartOffset + 5] = (byte) ((airConditionState.mLeftSeatCold << 4) + airConditionState.mRightSeatCold);
        generateNullProtocal[protocalStartOffset + 6] = (byte) ((airConditionState.mLeftSeatHeat << 4) + airConditionState.mRightSeatHeat);
        if (CanConfigUtil.getAirTempReverse(context)) {
            generateNullProtocal[protocalStartOffset + 7] = getTemp(airConditionState.mStrRightSideTemperature);
            generateNullProtocal[protocalStartOffset + 8] = getTemp(airConditionState.mStrLeftSideTemperature);
        } else {
            generateNullProtocal[protocalStartOffset + 7] = getTemp(airConditionState.mStrLeftSideTemperature);
            generateNullProtocal[protocalStartOffset + 8] = getTemp(airConditionState.mStrRightSideTemperature);
        }
        generateNullProtocal[protocalStartOffset + 9] = (byte) (((airConditionState.mBackAirState ? 1 : 0) << 7) + ((airConditionState.mBackAirMode_Auto ? 1 : 0) << 6) + ((airConditionState.mBackAir_Sync ? 1 : 0) << 5) + ((airConditionState.mBackDual ? 1 : 0) << 4) + ((airConditionState.mBackAirLock ? 1 : 0) << 3) + ((airConditionState.mBackAuto ? 1 : 0) << 2));
        generateNullProtocal[protocalStartOffset + 10] = (byte) ((airConditionState.mBackLeftSeatHot << 4) + airConditionState.mBackRightSeatHot);
        generateNullProtocal[protocalStartOffset + 11] = (byte) (((airConditionState.mBackAirMode_Up ? 1 : 0) << 7) + ((airConditionState.mBackAirMode_Parallel ? 1 : 0) << 6) + ((airConditionState.mBackAirMode_Down ? 1 : 0) << 5) + airConditionState.mBackAirSpeedLevel);
        generateNullProtocal[protocalStartOffset + 12] = getTemp(airConditionState.mStrBackSideTemperature);
        generateNullProtocal[protocalStartOffset + 13] = getTemp(airConditionState.mStrBackRightSideTemperature);
        generateNullProtocal[protocalStartOffset + 14] = (byte) ((airConditionState.mBackLeftSeatCold << 4) + airConditionState.mBackRightSeatCold);
        generateNullProtocal[protocalStartOffset + 15] = (byte) (airConditionState.mAirSpeedLevelMax << 4);
        return generateNullProtocal;
    }

    public static byte[] packAirSetting(AirConditionState airConditionState) {
        byte[] generateNullProtocal = RemoteProtocal.generateNullProtocal(2, (byte) 39);
        int protocalStartOffset = RemoteProtocal.getProtocalStartOffset();
        byte b = airConditionState.mSettingType;
        generateNullProtocal[protocalStartOffset] = b;
        if (b == 23) {
            generateNullProtocal[protocalStartOffset + 1] = airConditionState.mAirSpeedLevel;
        } else if (b == 26) {
            generateNullProtocal[protocalStartOffset + 1] = (byte) airConditionState.mLeftSideTemperature;
        } else if (b == 29) {
            generateNullProtocal[protocalStartOffset + 1] = (byte) airConditionState.mRightSideTemperature;
        }
        return generateNullProtocal;
    }

    public static byte[] packAmpGain(RemoteConstant.GainType gainType, byte b) {
        byte[] generateNullProtocal = RemoteProtocal.generateNullProtocal(2, (byte) 9);
        int protocalStartOffset = RemoteProtocal.getProtocalStartOffset();
        int ordinal = gainType.ordinal();
        if (ordinal == 0) {
            generateNullProtocal[protocalStartOffset] = 0;
        } else if (ordinal == 1) {
            generateNullProtocal[protocalStartOffset] = 1;
        } else if (ordinal == 2) {
            generateNullProtocal[protocalStartOffset] = 2;
        }
        generateNullProtocal[protocalStartOffset + 1] = b;
        return generateNullProtocal;
    }

    public static byte[] packAmpGainResult(RemoteConstant.GainType gainType, boolean z) {
        byte[] generateNullProtocal = RemoteProtocal.generateNullProtocal(2, (byte) 35);
        int protocalStartOffset = RemoteProtocal.getProtocalStartOffset();
        int ordinal = gainType.ordinal();
        if (ordinal == 0) {
            generateNullProtocal[protocalStartOffset] = 0;
        } else if (ordinal == 1) {
            generateNullProtocal[protocalStartOffset] = 1;
        } else if (ordinal == 2) {
            generateNullProtocal[protocalStartOffset] = 2;
        }
        generateNullProtocal[protocalStartOffset + 1] = z ? (byte) 1 : (byte) 0;
        return generateNullProtocal;
    }

    public static byte[] packAmpVol(byte b, boolean z, byte b2) {
        byte[] generateNullProtocal = RemoteProtocal.generateNullProtocal(3, (byte) 10);
        int protocalStartOffset = RemoteProtocal.getProtocalStartOffset();
        generateNullProtocal[protocalStartOffset] = b;
        if (b == 1) {
            generateNullProtocal[protocalStartOffset + 1] = (byte) (((z ? 1 : 0) << 7) + b2);
        } else if (b == 2) {
            generateNullProtocal[protocalStartOffset + 2] = b2;
        }
        return generateNullProtocal;
    }

    public static byte[] packAudioChanelData(RemoteConstant.AudioChannelType audioChannelType, boolean z) {
        byte[] generateNullProtocal = RemoteProtocal.generateNullProtocal(2, (byte) 8);
        int protocalStartOffset = RemoteProtocal.getProtocalStartOffset();
        int ordinal = audioChannelType.ordinal();
        if (ordinal == 0) {
            generateNullProtocal[protocalStartOffset] = 1;
        } else if (ordinal == 1) {
            generateNullProtocal[protocalStartOffset] = 2;
        } else if (ordinal == 2) {
            generateNullProtocal[protocalStartOffset] = 3;
        } else if (ordinal == 3) {
            generateNullProtocal[protocalStartOffset] = 4;
        }
        generateNullProtocal[protocalStartOffset + 1] = z ? (byte) 1 : (byte) 0;
        return generateNullProtocal;
    }

    public static byte[] packCameraState(CameraState cameraState) {
        byte[] generateNullProtocal = RemoteProtocal.generateNullProtocal(3, (byte) 7);
        int protocalStartOffset = RemoteProtocal.getProtocalStartOffset();
        generateNullProtocal[protocalStartOffset] = cameraState.mState ? (byte) 1 : (byte) 0;
        generateNullProtocal[protocalStartOffset + 1] = (byte) ((cameraState.mWarningSignal << 3) + (cameraState.mRightSignal << 2) + (cameraState.mLeftSignal << 1) + cameraState.m360Signal);
        generateNullProtocal[protocalStartOffset + 2] = cameraState.hasTouch ? (byte) 1 : (byte) 0;
        return generateNullProtocal;
    }

    public static byte[] packCameraTouch(int i, int i2) {
        byte[] generateNullProtocal = RemoteProtocal.generateNullProtocal(4, (byte) 38);
        int protocalStartOffset = RemoteProtocal.getProtocalStartOffset();
        generateNullProtocal[protocalStartOffset] = (byte) ((i >> 8) & 255);
        generateNullProtocal[protocalStartOffset + 1] = (byte) (i & 255);
        generateNullProtocal[protocalStartOffset + 2] = (byte) ((i2 >> 8) & 255);
        generateNullProtocal[protocalStartOffset + 3] = (byte) (i2 & 255);
        return generateNullProtocal;
    }

    public static byte[] packCanSetting(CanSetting canSetting) {
        byte[] bArr = canSetting.mData;
        byte[] generateNullProtocal = RemoteProtocal.generateNullProtocal(bArr != null ? bArr.length + 1 : 2, (byte) 40);
        int protocalStartOffset = RemoteProtocal.getProtocalStartOffset();
        generateNullProtocal[protocalStartOffset] = canSetting.mSettingType;
        if (bArr != null) {
            System.arraycopy(bArr, 0, generateNullProtocal, protocalStartOffset + 1, bArr.length);
        } else {
            generateNullProtocal[protocalStartOffset + 1] = canSetting.mValue;
        }
        return generateNullProtocal;
    }

    public static byte[] packCanSettingInfo(CanSetting canSetting) {
        byte[] bArr = canSetting.mData;
        byte[] generateNullProtocal = RemoteProtocal.generateNullProtocal(bArr != null ? bArr.length + 1 : 2, (byte) 11);
        int protocalStartOffset = RemoteProtocal.getProtocalStartOffset();
        generateNullProtocal[protocalStartOffset] = canSetting.mSettingType;
        if (bArr != null) {
            System.arraycopy(bArr, 0, generateNullProtocal, protocalStartOffset + 1, bArr.length);
        } else {
            generateNullProtocal[protocalStartOffset + 1] = canSetting.mValue;
        }
        return generateNullProtocal;
    }

    public static byte[] packCarInfo(CarInfo carInfo) {
        int i = carInfo.mInstantanSpeed;
        if (i > 200 || i < 0) {
            carInfo.mInstantanSpeed = 0;
        }
        byte[] generateNullProtocal = RemoteProtocal.generateNullProtocal(113, (byte) 2);
        int protocalStartOffset = RemoteProtocal.getProtocalStartOffset();
        int i2 = carInfo.mInstantanSpeed;
        generateNullProtocal[protocalStartOffset] = (byte) ((i2 >> 8) & 255);
        generateNullProtocal[protocalStartOffset + 1] = (byte) (i2 & 255);
        int i3 = carInfo.mEngineSpeed;
        generateNullProtocal[protocalStartOffset + 2] = (byte) ((i3 >> 8) & 255);
        generateNullProtocal[protocalStartOffset + 3] = (byte) (i3 & 255);
        int i4 = carInfo.mDrivingMile;
        generateNullProtocal[protocalStartOffset + 4] = (byte) ((i4 >> 16) & 255);
        generateNullProtocal[protocalStartOffset + 5] = (byte) ((i4 >> 8) & 255);
        generateNullProtocal[protocalStartOffset + 6] = (byte) (i4 & 255);
        int i5 = carInfo.mCanDriverMileage;
        generateNullProtocal[protocalStartOffset + 7] = (byte) ((i5 >> 8) & 255);
        generateNullProtocal[protocalStartOffset + 8] = (byte) (i5 & 255);
        generateNullProtocal[protocalStartOffset + 9] = carInfo.mFrontRightSafetyBelt;
        generateNullProtocal[protocalStartOffset + 10] = carInfo.mSafetyBelt;
        generateNullProtocal[protocalStartOffset + 11] = (byte) carInfo.mBatteryCapacity;
        generateNullProtocal[protocalStartOffset + 12] = carInfo.mHandbrakeFailure;
        generateNullProtocal[protocalStartOffset + 13] = carInfo.mHandbrake;
        generateNullProtocal[protocalStartOffset + 14] = (byte) (((int) carInfo.mOilSurplus) & 255);
        generateNullProtocal[protocalStartOffset + 15] = (byte) (((int) carInfo.mBatteryVoltage) & 255);
        generateNullProtocal[protocalStartOffset + 16] = (byte) (carInfo.mFrontLeftDoorLock & 255);
        generateNullProtocal[protocalStartOffset + 17] = (byte) (carInfo.mFrontRightDoorLock & 255);
        generateNullProtocal[protocalStartOffset + 18] = (byte) (carInfo.mBackLeftDoorLock & 255);
        generateNullProtocal[protocalStartOffset + 19] = (byte) (carInfo.mBackRightDoorLock & 255);
        generateNullProtocal[protocalStartOffset + 20] = (byte) (carInfo.mBackDoorLock & 255);
        generateNullProtocal[protocalStartOffset + 21] = carInfo.mHighbeam;
        generateNullProtocal[protocalStartOffset + 22] = carInfo.mDippedheadlight;
        generateNullProtocal[protocalStartOffset + 23] = carInfo.mBeforeFogLamps;
        generateNullProtocal[protocalStartOffset + 24] = carInfo.mAfterFogLamps;
        generateNullProtocal[protocalStartOffset + 25] = carInfo.mLampWidthLight;
        generateNullProtocal[protocalStartOffset + 26] = carInfo.mHazardWarningSignal;
        generateNullProtocal[protocalStartOffset + 27] = carInfo.mRightTurnSignal;
        generateNullProtocal[protocalStartOffset + 28] = carInfo.mLeftTurnSignal;
        int i6 = carInfo.mEquallySpeed;
        generateNullProtocal[protocalStartOffset + 29] = (byte) ((i6 >> 8) & 255);
        generateNullProtocal[protocalStartOffset + 30] = (byte) (i6 & 255);
        int i7 = carInfo.mEquallySpeed2;
        generateNullProtocal[protocalStartOffset + 31] = (byte) ((i7 >> 8) & 255);
        generateNullProtocal[protocalStartOffset + 32] = (byte) (i7 & 255);
        int i8 = carInfo.mEquallySpeed3;
        generateNullProtocal[protocalStartOffset + 33] = (byte) ((i8 >> 8) & 255);
        generateNullProtocal[protocalStartOffset + 34] = (byte) (i8 & 255);
        int i9 = carInfo.mDrivingMile2;
        generateNullProtocal[protocalStartOffset + 35] = (byte) ((i9 >> 16) & 255);
        generateNullProtocal[protocalStartOffset + 36] = (byte) ((i9 >> 8) & 255);
        generateNullProtocal[protocalStartOffset + 37] = (byte) (i9 & 255);
        int i10 = carInfo.mDrivingMile3;
        generateNullProtocal[protocalStartOffset + 38] = (byte) ((i10 >> 16) & 255);
        generateNullProtocal[protocalStartOffset + 39] = (byte) ((i10 >> 8) & 255);
        generateNullProtocal[protocalStartOffset + 40] = (byte) (i10 & 255);
        generateNullProtocal[protocalStartOffset + 41] = (byte) carInfo.mInstantanOil;
        generateNullProtocal[protocalStartOffset + 42] = (byte) carInfo.mAverageOil;
        generateNullProtocal[protocalStartOffset + 43] = (byte) carInfo.mAverageOil2;
        generateNullProtocal[protocalStartOffset + 44] = (byte) carInfo.mAverageOil3;
        float f = carInfo.mElecPow1;
        generateNullProtocal[protocalStartOffset + 45] = (byte) ((((byte) f) >> 8) & 255);
        generateNullProtocal[protocalStartOffset + 46] = (byte) (((byte) f) & 255);
        float f2 = carInfo.mElecPow2;
        generateNullProtocal[protocalStartOffset + 47] = (byte) ((((byte) f2) >> 8) & 255);
        generateNullProtocal[protocalStartOffset + 48] = (byte) (((byte) f2) & 255);
        float f3 = carInfo.mElecPow3;
        generateNullProtocal[protocalStartOffset + 49] = (byte) ((((byte) f3) >> 8) & 255);
        generateNullProtocal[protocalStartOffset + 50] = (byte) (((byte) f3) & 255);
        int i11 = carInfo.mDriverTime1;
        generateNullProtocal[protocalStartOffset + 51] = (byte) ((i11 >> 16) & 255);
        generateNullProtocal[protocalStartOffset + 52] = (byte) ((i11 >> 8) & 255);
        generateNullProtocal[protocalStartOffset + 53] = (byte) (i11 & 255);
        int i12 = carInfo.mDriverTime2;
        generateNullProtocal[protocalStartOffset + 54] = (byte) ((i12 >> 16) & 255);
        generateNullProtocal[protocalStartOffset + 55] = (byte) ((i12 >> 8) & 255);
        generateNullProtocal[protocalStartOffset + 56] = (byte) (i12 & 255);
        int i13 = carInfo.mDriverTime3;
        generateNullProtocal[protocalStartOffset + 57] = (byte) ((i13 >> 16) & 255);
        generateNullProtocal[protocalStartOffset + 58] = (byte) ((i13 >> 8) & 255);
        generateNullProtocal[protocalStartOffset + 59] = (byte) (i13 & 255);
        int i14 = carInfo.mCanDriverMileage2;
        generateNullProtocal[protocalStartOffset + 60] = (byte) ((i14 >> 8) & 255);
        generateNullProtocal[protocalStartOffset + 61] = (byte) (i14 & 255);
        int i15 = carInfo.mCanDriverMileage3;
        generateNullProtocal[protocalStartOffset + 62] = (byte) ((i15 >> 8) & 255);
        generateNullProtocal[protocalStartOffset + 63] = (byte) (i15 & 255);
        int i16 = carInfo.mElecCanDriver1;
        generateNullProtocal[protocalStartOffset + 64] = (byte) ((i16 >> 8) & 255);
        generateNullProtocal[protocalStartOffset + 65] = (byte) (i16 & 255);
        int i17 = carInfo.mElecCanDriver2;
        generateNullProtocal[protocalStartOffset + 66] = (byte) ((i17 >> 8) & 255);
        generateNullProtocal[protocalStartOffset + 67] = (byte) (i17 & 255);
        int i18 = carInfo.mElecCanDriver3;
        generateNullProtocal[protocalStartOffset + 68] = (byte) ((i18 >> 8) & 255);
        generateNullProtocal[protocalStartOffset + 69] = (byte) (i18 & 255);
        generateNullProtocal[protocalStartOffset + 70] = carInfo.mParkingIndicator;
        generateNullProtocal[protocalStartOffset + 71] = carInfo.mGear;
        generateNullProtocal[protocalStartOffset + 72] = carInfo.mPowerLimitIndicator;
        generateNullProtocal[protocalStartOffset + 73] = carInfo.mReadyIndicator;
        generateNullProtocal[protocalStartOffset + 74] = carInfo.mChargingCableIndicator;
        generateNullProtocal[protocalStartOffset + 75] = carInfo.mChargingIndicator;
        generateNullProtocal[protocalStartOffset + 76] = carInfo.mABSIndicator;
        generateNullProtocal[protocalStartOffset + 77] = carInfo.mDriveMode;
        generateNullProtocal[protocalStartOffset + 78] = carInfo.mDrivingMode;
        generateNullProtocal[protocalStartOffset + 79] = carInfo.mInstrumentTheme;
        int i19 = (int) (carInfo.mChargingVoltage * 10.0f);
        generateNullProtocal[protocalStartOffset + 80] = (byte) ((i19 >> 8) & 255);
        generateNullProtocal[protocalStartOffset + 81] = (byte) (i19 & 255);
        int i20 = (int) (carInfo.mChargingCurrent * 10.0f);
        generateNullProtocal[protocalStartOffset + 82] = (byte) ((i20 >> 8) & 255);
        generateNullProtocal[protocalStartOffset + 83] = (byte) (i20 & 255);
        generateNullProtocal[protocalStartOffset + 84] = (byte) carInfo.mChargingPower;
        generateNullProtocal[protocalStartOffset + 85] = (byte) carInfo.mSingleMileage;
        generateNullProtocal[protocalStartOffset + 86] = (byte) carInfo.mEnergyRecoveryPower;
        generateNullProtocal[protocalStartOffset + 87] = (byte) carInfo.mRemainingChargingTimeH;
        generateNullProtocal[protocalStartOffset + 88] = (byte) carInfo.mRemainingChargingTimeM;
        generateNullProtocal[protocalStartOffset + 89] = carInfo.mBatteryFailure;
        generateNullProtocal[protocalStartOffset + 90] = carInfo.mBatteryCoolantTemp;
        generateNullProtocal[protocalStartOffset + 91] = carInfo.mEpsStatus;
        generateNullProtocal[protocalStartOffset + 92] = carInfo.mEspStatus;
        generateNullProtocal[protocalStartOffset + 93] = carInfo.mABSFailure;
        generateNullProtocal[protocalStartOffset + 94] = carInfo.mBUV;
        generateNullProtocal[protocalStartOffset + 95] = carInfo.mGeneralFault;
        generateNullProtocal[protocalStartOffset + 96] = carInfo.mVCUFailure;
        generateNullProtocal[protocalStartOffset + 97] = carInfo.mDriveSystemCoolantTemp;
        generateNullProtocal[protocalStartOffset + 98] = carInfo.mOPCAlarm;
        generateNullProtocal[protocalStartOffset + 99] = carInfo.mSystemFailure;
        generateNullProtocal[protocalStartOffset + 100] = carInfo.mPowerChargingIndicator;
        int i21 = (int) (carInfo.mTRIPAMile * 10.0f);
        generateNullProtocal[protocalStartOffset + 101] = (byte) ((i21 >> 8) & 255);
        generateNullProtocal[protocalStartOffset + 102] = (byte) (i21 & 255);
        generateNullProtocal[protocalStartOffset + 103] = carInfo.mCoolantTempStatus;
        generateNullProtocal[protocalStartOffset + 104] = carInfo.mCurrentMachineOil;
        generateNullProtocal[protocalStartOffset + 105] = carInfo.mBatteryVoltageStatus;
        generateNullProtocal[protocalStartOffset + 106] = carInfo.mLED_BLight;
        generateNullProtocal[protocalStartOffset + 107] = carInfo.mCruiseControl1;
        generateNullProtocal[protocalStartOffset + 108] = carInfo.mCruiseControl2;
        generateNullProtocal[protocalStartOffset + 109] = carInfo.mMaintenanceLight;
        generateNullProtocal[protocalStartOffset + 110] = carInfo.mAirBag;
        generateNullProtocal[protocalStartOffset + 111] = carInfo.mAirBag2;
        generateNullProtocal[protocalStartOffset + 112] = carInfo.mCheckEngine;
        generateNullProtocal[protocalStartOffset + 113] = carInfo.mWaveLight;
        return generateNullProtocal;
    }

    public static byte[] packDoorInfo(DoorInfo doorInfo) {
        byte[] generateNullProtocal = RemoteProtocal.generateNullProtocal(1, (byte) 3);
        generateNullProtocal[RemoteProtocal.getProtocalStartOffset()] = (byte) ((doorInfo.mFrontLeftDoor << 7) + (doorInfo.mFrontRightDoor << 6) + (doorInfo.mBackLeftDoor << 5) + (doorInfo.mBackRightDoor << 4) + (doorInfo.mTrunk << 3) + (doorInfo.mFrontCover << 2));
        return generateNullProtocal;
    }

    public static byte[] packPanelKey(RemoteConstant.ExeCmd exeCmd) {
        byte[] generateNullProtocal = RemoteProtocal.generateNullProtocal(1, (byte) 34);
        generateNullProtocal[RemoteProtocal.getProtocalStartOffset()] = exeCmd.getKey();
        return generateNullProtocal;
    }

    public static byte[] packRadarInfo(RadarState radarState) {
        byte[] generateNullProtocal = RemoteProtocal.generateNullProtocal(20, (byte) 4);
        int protocalStartOffset = RemoteProtocal.getProtocalStartOffset();
        generateNullProtocal[protocalStartOffset] = radarState.mBackLeftDangerousLevel;
        generateNullProtocal[protocalStartOffset + 1] = radarState.mBackLeftCenterDangerousLevel;
        generateNullProtocal[protocalStartOffset + 2] = radarState.mBackRightCenterDangerousLevel;
        generateNullProtocal[protocalStartOffset + 3] = radarState.mBackRightDangerousLevel;
        generateNullProtocal[protocalStartOffset + 4] = radarState.mFrontLeftDangerousLevel;
        generateNullProtocal[protocalStartOffset + 5] = radarState.mFrontLeftCenterDangerousLevel;
        generateNullProtocal[protocalStartOffset + 6] = radarState.mFrontRightCenterDangerousLevel;
        generateNullProtocal[protocalStartOffset + 7] = radarState.mFrontRightDangerousLevel;
        generateNullProtocal[protocalStartOffset + 8] = (byte) radarState.mBackLeftDistance;
        generateNullProtocal[protocalStartOffset + 9] = (byte) radarState.mBackLeftCenterDistance;
        generateNullProtocal[protocalStartOffset + 10] = (byte) radarState.mBackRightCenterDistance;
        generateNullProtocal[protocalStartOffset + 11] = (byte) radarState.mBackRightDistance;
        generateNullProtocal[protocalStartOffset + 12] = (byte) radarState.mFrontLeftDistance;
        generateNullProtocal[protocalStartOffset + 13] = (byte) radarState.mFrontLeftCenterDistance;
        generateNullProtocal[protocalStartOffset + 14] = (byte) radarState.mFrontRightCenterDistance;
        generateNullProtocal[protocalStartOffset + 15] = (byte) radarState.mFrontRightDistance;
        generateNullProtocal[protocalStartOffset + 16] = radarState.mBackLeftLastDangerousLevel;
        generateNullProtocal[protocalStartOffset + 17] = radarState.mBackRightLastDangerousLevel;
        generateNullProtocal[protocalStartOffset + 18] = radarState.mFrontLeftLastDangerousLevel;
        generateNullProtocal[protocalStartOffset + 19] = radarState.mFrontRightLastDangerousLevel;
        return generateNullProtocal;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] packSource(com.nwd.can.sdk.outer.protocal.RemoteConstant.CanSource r14, com.nwd.can.sdk.data.media.AbsMediaInfo r15) {
        /*
            Method dump skipped, instructions count: 444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.nwd.can.sdk.outer.protocal.RemoteProtocalPack.packSource(com.nwd.can.sdk.outer.protocal.RemoteConstant$CanSource, com.nwd.can.sdk.data.media.AbsMediaInfo):byte[]");
    }

    public static byte[] packStatus(byte b, RemoteConstant.SoundChannel soundChannel, boolean z) {
        byte[] generateNullProtocal = RemoteProtocal.generateNullProtocal(3, (byte) 32);
        int protocalStartOffset = RemoteProtocal.getProtocalStartOffset();
        generateNullProtocal[protocalStartOffset] = b;
        if (soundChannel == null) {
            generateNullProtocal[protocalStartOffset + 1] = 0;
        } else {
            int ordinal = soundChannel.ordinal();
            if (ordinal == 0) {
                generateNullProtocal[protocalStartOffset + 1] = 1;
            } else if (ordinal == 1) {
                generateNullProtocal[protocalStartOffset + 1] = 2;
            } else if (ordinal == 2) {
                generateNullProtocal[protocalStartOffset + 1] = 3;
            } else if (ordinal == 3) {
                generateNullProtocal[protocalStartOffset + 1] = 4;
            }
        }
        generateNullProtocal[protocalStartOffset + 2] = z ? (byte) 1 : (byte) 0;
        return generateNullProtocal;
    }

    public static byte[] packSwcAngle(int i, float f, int i2) {
        byte[] generateNullProtocal = RemoteProtocal.generateNullProtocal(6, (byte) 6);
        int protocalStartOffset = RemoteProtocal.getProtocalStartOffset();
        if (i < 0) {
            int i3 = -i;
            generateNullProtocal[protocalStartOffset] = (byte) (i3 & 255);
            generateNullProtocal[protocalStartOffset + 1] = (byte) (((i3 >> 8) & 255) + 128);
        } else {
            generateNullProtocal[protocalStartOffset] = (byte) (i & 255);
            generateNullProtocal[protocalStartOffset + 1] = (byte) ((i >> 8) & 255);
        }
        int i4 = (int) f;
        generateNullProtocal[protocalStartOffset + 2] = (byte) (i4 & 255);
        generateNullProtocal[protocalStartOffset + 3] = (byte) ((i4 >> 8) & 255);
        generateNullProtocal[protocalStartOffset + 4] = (byte) (i2 & 255);
        generateNullProtocal[protocalStartOffset + 5] = (byte) ((i2 >> 8) & 255);
        return generateNullProtocal;
    }

    public static byte[] packSwcKey(byte b, byte b2) {
        byte[] generateNullProtocal = RemoteProtocal.generateNullProtocal(2, (byte) 5);
        int protocalStartOffset = RemoteProtocal.getProtocalStartOffset();
        generateNullProtocal[protocalStartOffset] = b;
        generateNullProtocal[protocalStartOffset + 1] = b2;
        return generateNullProtocal;
    }

    public static byte[] packVoiceCommand(RemoteConstant.VoiceCommand voiceCommand, int i, int i2, int i3) {
        byte[] generateNullProtocal = RemoteProtocal.generateNullProtocal(4, (byte) 37);
        int protocalStartOffset = RemoteProtocal.getProtocalStartOffset();
        int ordinal = voiceCommand.ordinal();
        if (ordinal == 0) {
            generateNullProtocal[protocalStartOffset] = 1;
        } else if (ordinal == 1) {
            generateNullProtocal[protocalStartOffset] = 2;
        } else if (ordinal == 2) {
            generateNullProtocal[protocalStartOffset] = 3;
        } else if (ordinal == 3) {
            generateNullProtocal[protocalStartOffset] = 4;
        } else if (ordinal == 4) {
            generateNullProtocal[protocalStartOffset] = 5;
        } else if (ordinal == 5) {
            generateNullProtocal[protocalStartOffset] = 6;
        }
        generateNullProtocal[protocalStartOffset + 1] = (byte) i;
        generateNullProtocal[protocalStartOffset + 2] = (byte) i2;
        generateNullProtocal[protocalStartOffset + 3] = (byte) i3;
        return generateNullProtocal;
    }

    public static byte[] packVolume(RemoteConstant.VolType volType, boolean z, int i) {
        byte[] generateNullProtocal = RemoteProtocal.generateNullProtocal(2, (byte) 36);
        int protocalStartOffset = RemoteProtocal.getProtocalStartOffset();
        int ordinal = volType.ordinal();
        if (ordinal == 0) {
            generateNullProtocal[protocalStartOffset] = 0;
        } else if (ordinal == 1) {
            generateNullProtocal[protocalStartOffset] = 1;
        } else if (ordinal == 2) {
            generateNullProtocal[protocalStartOffset] = 2;
        } else if (ordinal == 3) {
            generateNullProtocal[protocalStartOffset] = 3;
        }
        generateNullProtocal[protocalStartOffset + 1] = (byte) (((z ? 1 : 0) << 7) + i);
        return generateNullProtocal;
    }
}
