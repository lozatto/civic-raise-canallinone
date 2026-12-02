package com.nwd.can.sdk.data;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.android.tools.r8.GeneratedOutlineSupport;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public class AirConditionState implements Parcelable {
    public static final Parcelable.Creator<AirConditionState> CREATOR = new Parcelable.Creator<AirConditionState>() { // from class: com.nwd.can.sdk.data.AirConditionState.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AirConditionState createFromParcel(Parcel parcel) {
            return new AirConditionState(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AirConditionState[] newArray(int i) {
            return new AirConditionState[i];
        }
    };
    public boolean m3Zone;
    public byte mACAreaDegree;
    public boolean mACAuto;
    public byte mACComfort;
    public boolean mACMode;
    public boolean mACSwitch;
    public boolean mAQSInsideOrOutSideRoot;
    public boolean mAirMode_Auto;
    public boolean mAirMode_Ceiling;
    public boolean mAirMode_Down;
    public boolean mAirMode_FrontWindow;
    public boolean mAirMode_Parallel;
    public boolean mAirMode_ParallelDown;
    public boolean mAirMode_ParallelUp;
    public boolean mAirMode_ParallelUpDown;
    public byte mAirMode_Right;
    public boolean mAirMode_RightAuto;
    public boolean mAirMode_RightDown;
    public boolean mAirMode_RightParallel;
    public boolean mAirMode_RightParallelDown;
    public boolean mAirMode_RightParallelUp;
    public boolean mAirMode_RightParallelUpDown;
    public boolean mAirMode_RightUp;
    public boolean mAirMode_RightUpDown;
    public boolean mAirMode_Up;
    public boolean mAirMode_UpDown;
    public boolean mAirQuality;
    public boolean mAirSpeedAuto;
    public byte mAirSpeedLevel;
    public byte mAirSpeedLevelMax;
    public boolean mAirSpeedLevelPoint;
    public boolean mAirfiltration;
    public boolean mAuto;
    public boolean mAutoDefog;
    public byte mAutoLevel;
    public boolean mBackAirBlowing;
    public boolean mBackAirLock;
    public byte mBackAirManual;
    public boolean mBackAirMode_Auto;
    public boolean mBackAirMode_Down;
    public boolean mBackAirMode_Parallel;
    public boolean mBackAirMode_ParallelDown;
    public boolean mBackAirMode_ParallelUp;
    public boolean mBackAirMode_ParallelUpDown;
    public boolean mBackAirMode_RightAuto;
    public boolean mBackAirMode_RightDown;
    public boolean mBackAirMode_RightParallel;
    public boolean mBackAirMode_RightUp;
    public boolean mBackAirMode_Up;
    public boolean mBackAirMode_UpDown;
    public boolean mBackAirSpeedAuto;
    public byte mBackAirSpeedLevel;
    public byte mBackAirSpeedLevelMax;
    public boolean mBackAirState;
    public boolean mBackAir_Sync;
    public boolean mBackAuto;
    public boolean mBackDual;
    public byte mBackLeftSeatCold;
    public byte mBackLeftSeatHot;
    public byte mBackRightSeatCold;
    public byte mBackRightSeatHot;
    public byte mBackRightSideTemperature;
    public byte mBackShowAir;
    public byte mBackSideTemperature;
    public boolean mBackWindowDefog;
    public boolean mBlowing;
    public boolean mClean;
    public byte mCleanValue;
    public boolean mClimate;
    public byte mColdHotBox;
    public boolean mComfortable;
    public boolean mCurtain;
    public byte mDefaultMode;
    public String mDefaultModeValue;
    public byte mDegreeTemp;
    public boolean mDual;
    public boolean mECONMode;
    public boolean mFast;
    public boolean mForest;
    public boolean mFrontRowWind;
    public boolean mFrontWindowDefog;
    public boolean mFrontWindowHeat;
    public boolean mFrontWindowWashing;
    public boolean mFullAuto;
    public boolean mFullAutoRight;
    public boolean mFxpHeat;
    public byte mFxpSeatHeatStrongLv;
    public boolean mHandstate;
    public boolean mHeat;
    public boolean mHideACSetting;
    public boolean mInsideOrOutSideAutoControl;
    public boolean mInsideOrOutSideRoot;
    public byte mIon;
    public boolean mIsClimate;
    public byte mLeftSeatCold;
    public byte mLeftSeatHeat;
    public byte mLeftSeatLumbar;
    public byte mLeftSeatMassage;
    public float mLeftSideTemperature;
    public boolean mMaxAc;
    public boolean mMaxFront;
    public boolean mNegativeIon;
    public boolean mNormal;
    public byte mOutDegree;
    public boolean mPTCMode;
    public int mParam;
    public boolean mRapidCold;
    public boolean mRapidHot;
    public boolean mRear;
    public boolean mRearCtrl;
    public boolean mRearLock;
    public boolean mReset;
    public boolean mRest;
    public boolean mRightAirSpeedAuto;
    public byte mRightAirSpeedLevel;
    public byte mRightSeatCold;
    public byte mRightSeatHeat;
    public byte mRightSeatLumbar;
    public byte mRightSeatMassage;
    public float mRightSideTemperature;
    public boolean mSeatAdjust;
    public byte mSettingType;
    public byte mSmartAC;
    public boolean mSoft;
    public String mStrBackRightSideTemperature;
    public String mStrBackSideTemperature;
    public String mStrLeftSideTemperature;
    public String mStrRightSideTemperature;
    public boolean mSunroof;
    public boolean mSwing;
    public boolean mSync;
    public boolean mSyncSeatFxp;
    public byte mWindMode;
    public byte mWindModeNext;
    public byte mWindModePrevious;
    public byte mWindStrongLv;

    public interface SettingType {
        public static final byte AC_CLOSE = -2;
        public static final byte AC_COMFORT = 113;
        public static final byte AC_FULL_SCREEN = -1;
        public static final byte AC_MAX = 3;
        public static final byte AC_MODE = 2;
        public static final byte AIR_FILTRATION = 63;
        public static final byte AUTO = 4;
        public static final byte AUTO_WIND = 118;
        public static final byte AirMode_Ceiling = 77;
        public static final byte AutoDefog = 68;
        public static final byte BACK_AIR_SYNC = 73;
        public static final byte BACK_AUTO = 41;
        public static final byte BACK_CTRL_LOCK = 40;
        public static final byte BACK_DOWN_WIND = 45;
        public static final byte BACK_PARALLEL_DOWN_WIND = 46;
        public static final byte BACK_PARALLEL_UP_WIND = 72;
        public static final byte BACK_PARALLEL_WIND = 43;
        public static final byte BACK_POWER_SWITCH = 39;
        public static final byte BACK_UP_DOWN_PARALLEL_WIND = 70;
        public static final byte BACK_UP_DOWN_WIND = 71;
        public static final byte BACK_UP_WIND = 44;
        public static final byte BACK_WIND_LEVEL = 115;
        public static final byte BACK_WIND_MODE = 42;
        public static final byte BACK_WIND_STRONG_Decrease = 48;
        public static final byte BACK_WIND_STRONG_Increase = 47;
        public static final byte BACK_WindowDefog = 6;
        public static final byte BLOWING = 121;
        public static final byte BackAirBlowing = 88;
        public static final byte BackAirManual = 87;
        public static final byte Back_left_seat_cold = 53;
        public static final byte Back_left_seat_hot = 51;
        public static final byte Back_right_seat_cold = 54;
        public static final byte Back_right_seat_hot = 52;
        public static final byte Back_right_temp_decrease = 75;
        public static final byte Back_right_temp_increase = 74;
        public static final byte Back_temp_decrease = 50;
        public static final byte Back_temp_increase = 49;
        public static final byte Back_temp_value = 114;
        public static final byte CLEAN = 64;
        public static final byte CLOSE_SUNROOF = 107;
        public static final byte CLOSE_TRUNK = 105;
        public static final byte CURTAIN = 122;
        public static final byte CYCLE_AQS = 11;
        public static final byte ColdHotBox = 76;
        public static final byte Comfortable = 101;
        public static final byte DOWN_WIND = 16;
        public static final byte DUAL = 9;
        public static final byte DefaultMode = 98;
        public static final byte ECO_MODE = 58;
        public static final byte ENTER_FRONT_AIR = -3;
        public static final byte ENTER_REAR_AIR = -4;
        public static final byte EV_MODE = 57;
        public static final byte FAST = 62;
        public static final byte FOLD_LEFT_MIRROR = 109;
        public static final byte FOLD_RIGHT_MIRROR = 110;
        public static final byte FOLD_SIDE_MIRRORS = 112;
        public static final byte FRONT_WINDOW_WASHING = 124;
        public static final byte FXP_Heat = 36;
        public static final byte Forest = 84;
        public static final byte FrontRowWind = 96;
        public static final byte Front_WindowDefog = 5;
        public static final byte Front_WindowHeat = 35;
        public static final byte FxpSeatHeatStrongLv = 86;
        public static final byte HEAT = 120;
        public static final byte Handstate = 66;
        public static final byte INFO = 56;
        public static final byte IN_OUTLOOP = 7;
        public static final byte Ion = 67;
        public static final byte LeftSeatLumbar = 80;
        public static final byte LeftSeatMassage = 78;
        public static final byte Left_seat_cold = 33;
        public static final byte Left_seat_hot = 31;
        public static final byte Left_temp_decrease = 25;
        public static final byte Left_temp_increase = 24;
        public static final byte Left_temp_value = 26;
        public static final byte MAX_COOLING = 116;
        public static final byte MAX_FRONT = 97;
        public static final byte MAX_HEATING = 117;
        public static final byte MYTEMP_GET = 37;
        public static final byte MYTEMP_SAVE = 38;
        public static final byte NEGATIVE_ION = 55;
        public static final byte NORMAL = 61;
        public static final byte OPEN_FUEL_CAP = 108;
        public static final byte OPEN_SUNROOF = 106;
        public static final byte OPEN_TRUNK = 104;
        public static final byte PARALLEL_DOWN_WIND = 17;
        public static final byte PARALLEL_UP_DOWN_WIND = 20;
        public static final byte PARALLEL_UP_WIND = 18;
        public static final byte PARALLEL_WIND = 15;
        public static final byte POWER_SWITCH = 1;
        public static final byte PTC_SWITCH = 59;
        public static final byte REAR = 123;
        public static final byte REAR_LOCK = 10;
        public static final byte RESET = -16;
        public static final byte RIGHT_AUTO_WIND = 119;
        public static final byte RIGHT_WIND_MODE = 13;
        public static final byte RapidCold = 102;
        public static final byte RapidHot = 100;
        public static final byte RightSeatLumbar = 81;
        public static final byte RightSeatMassage = 79;
        public static final byte Right_DOWN_WIND = 91;
        public static final byte Right_PARALLEL_DOWN_WIND = 92;
        public static final byte Right_PARALLEL_UP_DOWN_WIND = 95;
        public static final byte Right_PARALLEL_UP_WIND = 93;
        public static final byte Right_PARALLEL_WIND = 90;
        public static final byte Right_UP_DOWN_WIND = 94;
        public static final byte Right_UP_WIND = 89;
        public static final byte Right_seat_cold = 34;
        public static final byte Right_seat_hot = 32;
        public static final byte Right_temp_decrease = 28;
        public static final byte Right_temp_increase = 27;
        public static final byte Right_temp_value = 29;
        public static final byte SEAT_ADJUST = 103;
        public static final byte SOFT = 60;
        public static final byte SUNROOF = 125;
        public static final byte SWING = 69;
        public static final byte SYNC = 8;
        public static final byte SmartAC = 99;
        public static final byte SyncSeatFxp = 65;
        public static final byte UNFOLD_SIDE_MIRRORS = 111;
        public static final byte UP_DOWN_WIND = 19;
        public static final byte UP_WIND = 14;
        public static final byte WIND_LV = 30;
        public static final byte WIND_MODE = 12;
        public static final byte WIND_STRONG_Decrease = 22;
        public static final byte WIND_STRONG_Increase = 21;
        public static final byte WIND_STRONG_Value = 23;
        public static final byte WindModeNext = 83;
        public static final byte WindModePrevious = 82;
        public static final byte ZONE = 85;
    }

    public interface TYPE {
        public static final String COMMON = "air_common";
        public static final String MQB = "air_volkswagen_mqb";
    }

    public AirConditionState() {
        this.mLeftSideTemperature = -1.0f;
        this.mRightSideTemperature = -1.0f;
        this.mStrLeftSideTemperature = "";
        this.mStrRightSideTemperature = "";
        this.mStrBackSideTemperature = "";
        this.mBackAirSpeedLevelMax = (byte) 7;
        this.mParam = -1;
        this.mAirSpeedLevelMax = (byte) 7;
        this.mAirMode_Right = (byte) -1;
        this.mRightAirSpeedLevel = (byte) -1;
        this.mStrBackRightSideTemperature = "";
    }

    public AirConditionState(Parcel parcel) {
        this.mLeftSideTemperature = -1.0f;
        this.mRightSideTemperature = -1.0f;
        this.mStrLeftSideTemperature = "";
        this.mStrRightSideTemperature = "";
        this.mStrBackSideTemperature = "";
        this.mBackAirSpeedLevelMax = (byte) 7;
        this.mParam = -1;
        this.mAirSpeedLevelMax = (byte) 7;
        this.mAirMode_Right = (byte) -1;
        this.mRightAirSpeedLevel = (byte) -1;
        this.mStrBackRightSideTemperature = "";
        this.mACSwitch = 1 == parcel.readByte();
        this.mACMode = 1 == parcel.readByte();
        this.mPTCMode = 1 == parcel.readByte();
        this.mECONMode = 1 == parcel.readByte();
        this.mAuto = 1 == parcel.readByte();
        this.mFrontWindowDefog = 1 == parcel.readByte();
        this.mBackWindowDefog = 1 == parcel.readByte();
        this.mDual = 1 == parcel.readByte();
        this.mInsideOrOutSideRoot = 1 == parcel.readByte();
        this.mMaxAc = 1 == parcel.readByte();
        this.mAirMode_FrontWindow = 1 == parcel.readByte();
        this.mAirMode_Parallel = 1 == parcel.readByte();
        this.mAirMode_Down = 1 == parcel.readByte();
        this.mAirSpeedLevel = parcel.readByte();
        this.mLeftSeatHeat = parcel.readByte();
        this.mRightSeatHeat = parcel.readByte();
        this.mLeftSideTemperature = parcel.readFloat();
        this.mRightSideTemperature = parcel.readFloat();
        this.mStrLeftSideTemperature = parcel.readString();
        this.mStrRightSideTemperature = parcel.readString();
        this.mACAuto = 1 == parcel.readByte();
        this.mInsideOrOutSideAutoControl = 1 == parcel.readByte();
        this.mSync = 1 == parcel.readByte();
        this.mMaxFront = 1 == parcel.readByte();
        this.mAirSpeedAuto = 1 == parcel.readByte();
        this.mAirMode_Up = 1 == parcel.readByte();
        this.mAirMode_Auto = 1 == parcel.readByte();
        this.mLeftSeatCold = parcel.readByte();
        this.mRightSeatCold = parcel.readByte();
        this.mAQSInsideOrOutSideRoot = 1 == parcel.readByte();
        this.mRearLock = 1 == parcel.readByte();
        this.mRearCtrl = 1 == parcel.readByte();
        this.mHandstate = 1 == parcel.readByte();
        this.mDegreeTemp = parcel.readByte();
        this.mOutDegree = parcel.readByte();
        this.mBackSideTemperature = parcel.readByte();
        this.mStrBackSideTemperature = parcel.readString();
        this.mBackAirMode_Auto = 1 == parcel.readByte();
        this.mBackAuto = 1 == parcel.readByte();
        this.mBackAirSpeedAuto = 1 == parcel.readByte();
        this.mBackAirMode_Up = 1 == parcel.readByte();
        this.mBackAirMode_Parallel = 1 == parcel.readByte();
        this.mBackAirMode_Down = 1 == parcel.readByte();
        this.mBackShowAir = parcel.readByte();
        this.mBackAirSpeedLevel = parcel.readByte();
        this.mBackAirState = 1 == parcel.readByte();
        this.mBackLeftSeatHot = parcel.readByte();
        this.mBackRightSeatHot = parcel.readByte();
        this.mBackLeftSeatCold = parcel.readByte();
        this.mBackRightSeatCold = parcel.readByte();
        this.mWindMode = parcel.readByte();
        this.mACAreaDegree = parcel.readByte();
        this.mWindStrongLv = parcel.readByte();
        this.mSettingType = parcel.readByte();
        this.mAirSpeedLevelMax = parcel.readByte();
        this.mNegativeIon = 1 == parcel.readByte();
        this.mBackAirLock = 1 == parcel.readByte();
        this.mFrontWindowHeat = 1 == parcel.readByte();
        this.mFxpHeat = 1 == parcel.readByte();
        this.mClimate = 1 == parcel.readByte();
        this.mIsClimate = 1 == parcel.readByte();
        this.mAirfiltration = 1 == parcel.readByte();
        this.m3Zone = 1 == parcel.readByte();
        this.mClean = 1 == parcel.readByte();
        this.mCleanValue = parcel.readByte();
        this.mSwing = 1 == parcel.readByte();
        this.mSyncSeatFxp = 1 == parcel.readByte();
        this.mFxpSeatHeatStrongLv = parcel.readByte();
        this.mAirMode_RightAuto = 1 == parcel.readByte();
        this.mAirMode_RightUp = 1 == parcel.readByte();
        this.mAirMode_RightParallel = 1 == parcel.readByte();
        this.mAirMode_RightDown = 1 == parcel.readByte();
        this.mAirQuality = 1 == parcel.readByte();
        this.mAutoDefog = 1 == parcel.readByte();
        this.mSoft = 1 == parcel.readByte();
        this.mNormal = 1 == parcel.readByte();
        this.mFast = 1 == parcel.readByte();
        this.mAirMode_UpDown = 1 == parcel.readByte();
        this.mAirMode_ParallelDown = 1 == parcel.readByte();
        this.mAirMode_ParallelUp = 1 == parcel.readByte();
        this.mAirMode_ParallelUpDown = 1 == parcel.readByte();
        this.mIon = parcel.readByte();
        this.mBackAirMode_UpDown = 1 == parcel.readByte();
        this.mBackAirMode_ParallelDown = 1 == parcel.readByte();
        this.mBackAirMode_ParallelUp = 1 == parcel.readByte();
        this.mBackAirMode_ParallelUpDown = 1 == parcel.readByte();
        this.mBackAir_Sync = 1 == parcel.readByte();
        this.mBackRightSideTemperature = parcel.readByte();
        this.mStrBackRightSideTemperature = parcel.readString();
        this.mColdHotBox = parcel.readByte();
        this.mForest = 1 == parcel.readByte();
        this.mAirMode_Ceiling = 1 == parcel.readByte();
        this.mLeftSeatMassage = parcel.readByte();
        this.mRightSeatMassage = parcel.readByte();
        this.mLeftSeatLumbar = parcel.readByte();
        this.mRightSeatLumbar = parcel.readByte();
        this.mWindModePrevious = parcel.readByte();
        this.mWindModeNext = parcel.readByte();
        this.mBackAirManual = parcel.readByte();
        this.mBackAirBlowing = 1 == parcel.readByte();
        this.mDefaultMode = parcel.readByte();
        this.mSmartAC = parcel.readByte();
        this.mRapidHot = 1 == parcel.readByte();
        this.mComfortable = 1 == parcel.readByte();
        this.mRapidCold = 1 == parcel.readByte();
        this.mSunroof = 1 == parcel.readByte();
        this.mACComfort = parcel.readByte();
        this.mHeat = 1 == parcel.readByte();
        this.mBackAirSpeedLevelMax = parcel.readByte();
        this.mBlowing = 1 == parcel.readByte();
        this.mCurtain = 1 == parcel.readByte();
        this.mRear = 1 == parcel.readByte();
        this.mFullAuto = 1 == parcel.readByte();
        this.mRightAirSpeedAuto = 1 == parcel.readByte();
        this.mBackAirMode_RightUp = 1 == parcel.readByte();
        this.mBackAirMode_RightParallel = 1 == parcel.readByte();
        this.mBackAirMode_RightDown = 1 == parcel.readByte();
        this.mBackAirMode_RightAuto = 1 == parcel.readByte();
        this.mAirSpeedLevelPoint = 1 == parcel.readByte();
        this.mRest = 1 == parcel.readByte();
        this.mFrontWindowWashing = 1 == parcel.readByte();
        this.mFullAutoRight = 1 == parcel.readByte();
        this.mReset = 1 == parcel.readByte();
    }

    public static void copyObject(AirConditionState airConditionState, AirConditionState airConditionState2) {
        for (Field field : airConditionState.getClass().getDeclaredFields()) {
            field.setAccessible(true);
            try {
                field.set(airConditionState2, field.get(airConditionState));
            } catch (IllegalAccessException e) {
                StringBuilder outline43 = GeneratedOutlineSupport.outline43("copyObject exception:");
                outline43.append(e.getMessage());
                Log.e("AirConditionState", outline43.toString());
            }
        }
    }

    public static void copyValue(AirConditionState airConditionState, AirConditionState airConditionState2) {
        airConditionState2.mClimate = airConditionState.mClimate;
        airConditionState2.mACSwitch = airConditionState.mACSwitch;
        airConditionState2.mACMode = airConditionState.mACMode;
        airConditionState2.mECONMode = airConditionState.mECONMode;
        airConditionState2.mAuto = airConditionState.mAuto;
        airConditionState2.mFrontWindowDefog = airConditionState.mFrontWindowDefog;
        airConditionState2.mBackWindowDefog = airConditionState.mBackWindowDefog;
        airConditionState2.mDual = airConditionState.mDual;
        airConditionState2.mSync = airConditionState.mSync;
        airConditionState2.mInsideOrOutSideRoot = airConditionState.mInsideOrOutSideRoot;
        airConditionState2.mMaxAc = airConditionState.mMaxAc;
        airConditionState2.mAirMode_Parallel = airConditionState.mAirMode_Parallel;
        airConditionState2.mAirMode_Down = airConditionState.mAirMode_Down;
        airConditionState2.mAirSpeedLevel = airConditionState.mAirSpeedLevel;
        airConditionState2.mLeftSeatHeat = airConditionState.mLeftSeatHeat;
        airConditionState2.mRightSeatHeat = airConditionState.mRightSeatHeat;
        airConditionState2.mLeftSeatCold = airConditionState.mLeftSeatCold;
        airConditionState2.mRightSeatCold = airConditionState.mRightSeatCold;
        airConditionState2.mACAuto = airConditionState.mACAuto;
        airConditionState2.mMaxFront = airConditionState.mMaxFront;
        airConditionState2.mAirSpeedAuto = airConditionState.mAirSpeedAuto;
        airConditionState2.mAirMode_Up = airConditionState.mAirMode_Up;
        airConditionState2.mAirMode_Auto = airConditionState.mAirMode_Auto;
        airConditionState2.mAQSInsideOrOutSideRoot = airConditionState.mAQSInsideOrOutSideRoot;
        airConditionState2.mRearLock = airConditionState.mRearLock;
        airConditionState2.mWindMode = airConditionState.mWindMode;
        airConditionState2.mFxpHeat = airConditionState.mFxpHeat;
        airConditionState2.mSyncSeatFxp = airConditionState.mSyncSeatFxp;
        airConditionState2.mFxpSeatHeatStrongLv = airConditionState.mFxpSeatHeatStrongLv;
        airConditionState2.mWindStrongLv = airConditionState.mWindStrongLv;
        airConditionState2.mBackAirLock = airConditionState.mBackAirLock;
        airConditionState2.mBackAirState = airConditionState.mBackAirState;
        airConditionState2.mBackAirSpeedLevel = airConditionState.mBackAirSpeedLevel;
        airConditionState2.mBackSideTemperature = airConditionState.mBackSideTemperature;
        airConditionState2.mBackRightSideTemperature = airConditionState.mBackRightSideTemperature;
        airConditionState2.mBackLeftSeatHot = airConditionState.mBackLeftSeatHot;
        airConditionState2.mBackRightSeatHot = airConditionState.mBackRightSeatHot;
        airConditionState2.mBackLeftSeatCold = airConditionState.mBackLeftSeatCold;
        airConditionState2.mBackRightSeatCold = airConditionState.mBackRightSeatCold;
        airConditionState2.mBackAirMode_Parallel = airConditionState.mBackAirMode_Parallel;
        airConditionState2.mBackAirMode_Up = airConditionState.mBackAirMode_Up;
        airConditionState2.mBackAirMode_Down = airConditionState.mBackAirMode_Down;
        airConditionState2.mLeftSideTemperature = airConditionState.mLeftSideTemperature;
        airConditionState2.mRightSideTemperature = airConditionState.mRightSideTemperature;
        airConditionState2.mStrLeftSideTemperature = airConditionState.mStrLeftSideTemperature;
        airConditionState2.mStrRightSideTemperature = airConditionState.mStrRightSideTemperature;
        airConditionState2.mStrBackSideTemperature = airConditionState.mStrBackSideTemperature;
        airConditionState2.mStrBackRightSideTemperature = airConditionState.mStrBackRightSideTemperature;
        airConditionState2.mBackAir_Sync = airConditionState.mBackAir_Sync;
        airConditionState2.mLeftSeatMassage = airConditionState.mLeftSeatMassage;
        airConditionState2.mRightSeatMassage = airConditionState.mRightSeatMassage;
        airConditionState2.mLeftSeatLumbar = airConditionState.mLeftSeatLumbar;
        airConditionState2.mRightSeatLumbar = airConditionState.mRightSeatLumbar;
        airConditionState2.mSunroof = airConditionState.mSunroof;
        airConditionState2.mACComfort = airConditionState.mACComfort;
        airConditionState2.mHeat = airConditionState.mHeat;
        airConditionState2.mRapidCold = airConditionState.mRapidCold;
        airConditionState2.mBlowing = airConditionState.mBlowing;
        airConditionState2.mRear = airConditionState.mRear;
        airConditionState2.mCurtain = airConditionState.mCurtain;
        airConditionState2.mFullAuto = airConditionState.mFullAuto;
        airConditionState2.mRightAirSpeedAuto = airConditionState.mRightAirSpeedAuto;
        airConditionState2.mBackAirMode_RightUp = airConditionState.mBackAirMode_RightUp;
        airConditionState2.mBackAirMode_RightParallel = airConditionState.mBackAirMode_RightParallel;
        airConditionState2.mBackAirMode_RightDown = airConditionState.mBackAirMode_RightDown;
        airConditionState2.mBackAirMode_RightAuto = airConditionState.mBackAirMode_RightAuto;
        airConditionState2.mAirSpeedLevelPoint = airConditionState.mAirSpeedLevelPoint;
        airConditionState2.mRest = airConditionState.mRest;
        airConditionState2.mFrontWindowWashing = airConditionState.mFrontWindowWashing;
        airConditionState2.mFullAutoRight = airConditionState.mFullAutoRight;
        airConditionState2.mReset = airConditionState.mReset;
        airConditionState2.mAutoLevel = airConditionState.mAutoLevel;
        airConditionState2.mBackAuto = airConditionState.mBackAuto;
        airConditionState2.mClean = airConditionState.mClean;
        airConditionState2.mSoft = airConditionState.mSoft;
        airConditionState2.mFast = airConditionState.mFast;
        airConditionState2.mNormal = airConditionState.mNormal;
    }

    public static boolean isVoiceCommondAvailable(AirConditionState airConditionState, AirConditionState airConditionState2) {
        byte b = airConditionState.mSettingType;
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    if (b != 4) {
                        if (b != 5) {
                            if (b != 6) {
                                if (b != 7) {
                                    if (b != 87) {
                                        if (b != 88) {
                                            if (b != 120) {
                                                if (b != 121) {
                                                    switch (b) {
                                                        case -16:
                                                            if (airConditionState.mReset != airConditionState2.mReset) {
                                                                return true;
                                                            }
                                                            break;
                                                        case 7:
                                                            break;
                                                        case 8:
                                                            if (airConditionState.mSync != airConditionState2.mSync) {
                                                                return true;
                                                            }
                                                            break;
                                                        case 9:
                                                            if (airConditionState.mDual != airConditionState2.mDual) {
                                                                return true;
                                                            }
                                                            break;
                                                        case 10:
                                                            if (airConditionState.mRearLock != airConditionState2.mRearLock) {
                                                                return true;
                                                            }
                                                            break;
                                                        case 11:
                                                            if (airConditionState.mInsideOrOutSideAutoControl != airConditionState2.mInsideOrOutSideAutoControl) {
                                                                return true;
                                                            }
                                                            break;
                                                        case 55:
                                                            if (airConditionState.mNegativeIon != airConditionState2.mNegativeIon) {
                                                                return true;
                                                            }
                                                            break;
                                                        case 77:
                                                            if (airConditionState.mAirMode_Ceiling != airConditionState2.mAirMode_Ceiling) {
                                                                return true;
                                                            }
                                                            break;
                                                        case 118:
                                                            if (airConditionState.mAirMode_Auto != airConditionState2.mAirMode_Auto) {
                                                                return true;
                                                            }
                                                            break;
                                                        default:
                                                            switch (b) {
                                                                case 14:
                                                                    if (airConditionState.mAirMode_Up != airConditionState2.mAirMode_Up) {
                                                                        return true;
                                                                    }
                                                                    break;
                                                                case 15:
                                                                    if (airConditionState.mAirMode_Parallel != airConditionState2.mAirMode_Parallel) {
                                                                        return true;
                                                                    }
                                                                    break;
                                                                case 16:
                                                                    if (airConditionState.mAirMode_Down != airConditionState2.mAirMode_Down) {
                                                                        return true;
                                                                    }
                                                                    break;
                                                                case 17:
                                                                    if (airConditionState.mAirMode_ParallelDown != airConditionState2.mAirMode_ParallelDown) {
                                                                        return true;
                                                                    }
                                                                    break;
                                                                case 18:
                                                                    if (airConditionState.mAirMode_ParallelUp != airConditionState2.mAirMode_ParallelUp) {
                                                                        return true;
                                                                    }
                                                                    break;
                                                                case 19:
                                                                    if (airConditionState.mAirMode_UpDown != airConditionState2.mAirMode_UpDown) {
                                                                        return true;
                                                                    }
                                                                    break;
                                                                case 20:
                                                                    if (airConditionState.mAirMode_ParallelUpDown != airConditionState2.mAirMode_ParallelUpDown) {
                                                                        return true;
                                                                    }
                                                                    break;
                                                                default:
                                                                    switch (b) {
                                                                        case 31:
                                                                            if (airConditionState.mLeftSeatHeat != airConditionState2.mLeftSeatHeat) {
                                                                                return true;
                                                                            }
                                                                            break;
                                                                        case 32:
                                                                            if (airConditionState.mRightSeatHeat != airConditionState2.mRightSeatHeat) {
                                                                                return true;
                                                                            }
                                                                            break;
                                                                        case 33:
                                                                            if (airConditionState.mLeftSeatCold != airConditionState2.mLeftSeatCold) {
                                                                                return true;
                                                                            }
                                                                            break;
                                                                        case 34:
                                                                            if (airConditionState.mRightSeatCold != airConditionState2.mRightSeatCold) {
                                                                                return true;
                                                                            }
                                                                            break;
                                                                        case 35:
                                                                            if (airConditionState.mFrontWindowHeat != airConditionState2.mFrontWindowHeat) {
                                                                                return true;
                                                                            }
                                                                            break;
                                                                        case 36:
                                                                            if (airConditionState.mFxpHeat != airConditionState2.mFxpHeat) {
                                                                                return true;
                                                                            }
                                                                            break;
                                                                        default:
                                                                            switch (b) {
                                                                                case 39:
                                                                                    if (airConditionState.mBackAirState != airConditionState2.mBackAirState) {
                                                                                        return true;
                                                                                    }
                                                                                    break;
                                                                                case 40:
                                                                                    if (airConditionState.mBackAirLock != airConditionState2.mBackAirLock) {
                                                                                        return true;
                                                                                    }
                                                                                    break;
                                                                                case 41:
                                                                                    if (airConditionState.mBackAuto != airConditionState2.mBackAuto) {
                                                                                        return true;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    switch (b) {
                                                                                        case 43:
                                                                                            if (airConditionState.mBackAirMode_Parallel != airConditionState2.mBackAirMode_Parallel) {
                                                                                                return true;
                                                                                            }
                                                                                            break;
                                                                                        case 44:
                                                                                            if (airConditionState.mBackAirMode_Up != airConditionState2.mBackAirMode_Up) {
                                                                                                return true;
                                                                                            }
                                                                                            break;
                                                                                        case 45:
                                                                                            if (airConditionState.mBackAirMode_Down != airConditionState2.mBackAirMode_Down) {
                                                                                                return true;
                                                                                            }
                                                                                            break;
                                                                                        case 46:
                                                                                            if (airConditionState.mBackAirMode_ParallelDown != airConditionState2.mBackAirMode_ParallelDown) {
                                                                                                return true;
                                                                                            }
                                                                                            break;
                                                                                        default:
                                                                                            switch (b) {
                                                                                                case 58:
                                                                                                    if (airConditionState.mECONMode != airConditionState2.mECONMode) {
                                                                                                        return true;
                                                                                                    }
                                                                                                    break;
                                                                                                case 59:
                                                                                                    if (airConditionState.mPTCMode != airConditionState2.mPTCMode) {
                                                                                                        return true;
                                                                                                    }
                                                                                                    break;
                                                                                                case 60:
                                                                                                    if (airConditionState.mSoft != airConditionState2.mSoft) {
                                                                                                        return true;
                                                                                                    }
                                                                                                    break;
                                                                                                case 61:
                                                                                                    if (airConditionState.mNormal != airConditionState2.mNormal) {
                                                                                                        return true;
                                                                                                    }
                                                                                                    break;
                                                                                                case 62:
                                                                                                    if (airConditionState.mFast != airConditionState2.mFast) {
                                                                                                        return true;
                                                                                                    }
                                                                                                    break;
                                                                                                case 63:
                                                                                                    if (airConditionState.mAirfiltration != airConditionState2.mAirfiltration) {
                                                                                                        return true;
                                                                                                    }
                                                                                                    break;
                                                                                                case 64:
                                                                                                    if (airConditionState.mClean != airConditionState2.mClean) {
                                                                                                        return true;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    switch (b) {
                                                                                                        case 69:
                                                                                                            if (airConditionState.mSwing != airConditionState2.mSwing) {
                                                                                                                return true;
                                                                                                            }
                                                                                                            break;
                                                                                                        case 70:
                                                                                                            if (airConditionState.mBackAirMode_ParallelUpDown != airConditionState2.mBackAirMode_ParallelUpDown) {
                                                                                                                return true;
                                                                                                            }
                                                                                                            break;
                                                                                                        case 71:
                                                                                                            if (airConditionState.mBackAirMode_UpDown != airConditionState2.mBackAirMode_UpDown) {
                                                                                                                return true;
                                                                                                            }
                                                                                                            break;
                                                                                                        case 72:
                                                                                                            if (airConditionState.mBackAirMode_ParallelUp != airConditionState2.mBackAirMode_ParallelUp) {
                                                                                                                return true;
                                                                                                            }
                                                                                                            break;
                                                                                                        case 73:
                                                                                                            if (airConditionState.mBackAir_Sync != airConditionState2.mBackAir_Sync) {
                                                                                                                return true;
                                                                                                            }
                                                                                                            break;
                                                                                                        default:
                                                                                                            switch (b) {
                                                                                                                case 97:
                                                                                                                    if (airConditionState.mMaxFront != airConditionState2.mMaxFront) {
                                                                                                                        return true;
                                                                                                                    }
                                                                                                                    break;
                                                                                                                case 98:
                                                                                                                    if (airConditionState.mDefaultMode != airConditionState2.mDefaultMode) {
                                                                                                                        return true;
                                                                                                                    }
                                                                                                                    break;
                                                                                                                case 99:
                                                                                                                    if (airConditionState.mSmartAC != airConditionState2.mSmartAC) {
                                                                                                                        return true;
                                                                                                                    }
                                                                                                                    break;
                                                                                                                default:
                                                                                                                    return true;
                                                                                                            }
                                                                                                    }
                                                                                            }
                                                                                    }
                                                                            }
                                                                    }
                                                            }
                                                    }
                                                } else if (airConditionState.mBlowing != airConditionState2.mBlowing) {
                                                    return true;
                                                }
                                            } else if (airConditionState.mHeat != airConditionState2.mHeat) {
                                                return true;
                                            }
                                        } else if (airConditionState.mBackAirBlowing != airConditionState2.mBackAirBlowing) {
                                            return true;
                                        }
                                    } else if (airConditionState.mBackAirManual != airConditionState2.mBackAirManual) {
                                        return true;
                                    }
                                }
                                if (airConditionState.mInsideOrOutSideRoot != airConditionState2.mInsideOrOutSideRoot) {
                                    return true;
                                }
                            } else if (airConditionState.mBackWindowDefog != airConditionState2.mBackWindowDefog) {
                                return true;
                            }
                        } else if (airConditionState.mFrontWindowDefog != airConditionState2.mFrontWindowDefog) {
                            return true;
                        }
                    } else if (airConditionState.mAuto != airConditionState2.mAuto) {
                        return true;
                    }
                } else if (airConditionState.mMaxAc != airConditionState2.mMaxAc) {
                    return true;
                }
            } else if (airConditionState.mACMode != airConditionState2.mACMode) {
                return true;
            }
        } else if (airConditionState.mACSwitch != airConditionState2.mACSwitch) {
            return true;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean getM3Zone() {
        return this.m3Zone;
    }

    public boolean getm3Zone() {
        return this.m3Zone;
    }

    public byte getmACAreaDegree() {
        return this.mACAreaDegree;
    }

    public boolean getmACAuto() {
        return this.mACAuto;
    }

    public byte getmACComfort() {
        return this.mACComfort;
    }

    public boolean getmACMode() {
        return this.mACMode;
    }

    public boolean getmACSwitch() {
        return this.mACSwitch;
    }

    public boolean getmAQSInsideOrOutSideRoot() {
        return this.mAQSInsideOrOutSideRoot;
    }

    public boolean getmAirMode_Auto() {
        return this.mAirMode_Auto;
    }

    public boolean getmAirMode_Ceiling() {
        return this.mAirMode_Ceiling;
    }

    public boolean getmAirMode_Down() {
        return this.mAirMode_Down;
    }

    public boolean getmAirMode_FrontWindow() {
        return this.mAirMode_FrontWindow;
    }

    public boolean getmAirMode_Parallel() {
        return this.mAirMode_Parallel;
    }

    public boolean getmAirMode_ParallelDown() {
        return this.mAirMode_ParallelDown;
    }

    public boolean getmAirMode_ParallelUp() {
        return this.mAirMode_ParallelUp;
    }

    public boolean getmAirMode_ParallelUpDown() {
        return this.mAirMode_ParallelUpDown;
    }

    public byte getmAirMode_Right() {
        return this.mAirMode_Right;
    }

    public boolean getmAirMode_RightAuto() {
        return this.mAirMode_RightAuto;
    }

    public boolean getmAirMode_RightDown() {
        return this.mAirMode_RightDown;
    }

    public boolean getmAirMode_RightParallel() {
        return this.mAirMode_RightParallel;
    }

    public boolean getmAirMode_RightParallelDown() {
        return this.mAirMode_RightParallelDown;
    }

    public boolean getmAirMode_RightParallelUp() {
        return this.mAirMode_RightParallelUp;
    }

    public boolean getmAirMode_RightParallelUpDown() {
        return this.mAirMode_RightParallelUpDown;
    }

    public boolean getmAirMode_RightUp() {
        return this.mAirMode_RightUp;
    }

    public boolean getmAirMode_RightUpDown() {
        return this.mAirMode_RightUpDown;
    }

    public boolean getmAirMode_Up() {
        return this.mAirMode_Up;
    }

    public boolean getmAirMode_UpDown() {
        return this.mAirMode_UpDown;
    }

    public boolean getmAirQuality() {
        return this.mAirQuality;
    }

    public boolean getmAirSpeedAuto() {
        return this.mAirSpeedAuto;
    }

    public byte getmAirSpeedLevel() {
        return this.mAirSpeedLevel;
    }

    public byte getmAirSpeedLevelMax() {
        return this.mAirSpeedLevelMax;
    }

    public boolean getmAirSpeedLevelPoint() {
        return this.mAirSpeedLevelPoint;
    }

    public boolean getmAirfiltration() {
        return this.mAirfiltration;
    }

    public boolean getmAuto() {
        return this.mAuto;
    }

    public boolean getmAutoDefog() {
        return this.mAutoDefog;
    }

    public byte getmAutoLevel() {
        return this.mAutoLevel;
    }

    public boolean getmBackAirBlowing() {
        return this.mBackAirBlowing;
    }

    public boolean getmBackAirLock() {
        return this.mBackAirLock;
    }

    public byte getmBackAirManual() {
        return this.mBackAirManual;
    }

    public boolean getmBackAirMode_Auto() {
        return this.mBackAirMode_Auto;
    }

    public boolean getmBackAirMode_Down() {
        return this.mBackAirMode_Down;
    }

    public boolean getmBackAirMode_Parallel() {
        return this.mBackAirMode_Parallel;
    }

    public boolean getmBackAirMode_ParallelDown() {
        return this.mBackAirMode_ParallelDown;
    }

    public boolean getmBackAirMode_ParallelUp() {
        return this.mBackAirMode_ParallelUp;
    }

    public boolean getmBackAirMode_ParallelUpDown() {
        return this.mBackAirMode_ParallelUpDown;
    }

    public boolean getmBackAirMode_RightAuto() {
        return this.mBackAirMode_RightAuto;
    }

    public boolean getmBackAirMode_RightDown() {
        return this.mBackAirMode_RightDown;
    }

    public boolean getmBackAirMode_RightParallel() {
        return this.mBackAirMode_RightParallel;
    }

    public boolean getmBackAirMode_RightUp() {
        return this.mBackAirMode_RightUp;
    }

    public boolean getmBackAirMode_Up() {
        return this.mBackAirMode_Up;
    }

    public boolean getmBackAirMode_UpDown() {
        return this.mBackAirMode_UpDown;
    }

    public boolean getmBackAirSpeedAuto() {
        return this.mBackAirSpeedAuto;
    }

    public byte getmBackAirSpeedLevel() {
        return this.mBackAirSpeedLevel;
    }

    public byte getmBackAirSpeedLevelMax() {
        return this.mBackAirSpeedLevelMax;
    }

    public boolean getmBackAirState() {
        return this.mBackAirState;
    }

    public boolean getmBackAir_Sync() {
        return this.mBackAir_Sync;
    }

    public boolean getmBackAuto() {
        return this.mBackAuto;
    }

    public boolean getmBackDual() {
        return this.mBackDual;
    }

    public byte getmBackLeftSeatCold() {
        return this.mBackLeftSeatCold;
    }

    public byte getmBackLeftSeatHot() {
        return this.mBackLeftSeatHot;
    }

    public byte getmBackRightSeatCold() {
        return this.mBackRightSeatCold;
    }

    public byte getmBackRightSeatHot() {
        return this.mBackRightSeatHot;
    }

    public byte getmBackRightSideTemperature() {
        return this.mBackRightSideTemperature;
    }

    public byte getmBackShowAir() {
        return this.mBackShowAir;
    }

    public byte getmBackSideTemperature() {
        return this.mBackSideTemperature;
    }

    public boolean getmBackWindowDefog() {
        return this.mBackWindowDefog;
    }

    public boolean getmBlowing() {
        return this.mBlowing;
    }

    public boolean getmClean() {
        return this.mClean;
    }

    public byte getmCleanValue() {
        return this.mCleanValue;
    }

    public boolean getmClimate() {
        return this.mClimate;
    }

    public byte getmColdHotBox() {
        return this.mColdHotBox;
    }

    public boolean getmComfortable() {
        return this.mComfortable;
    }

    public boolean getmCurtain() {
        return this.mCurtain;
    }

    public byte getmDefaultMode() {
        return this.mDefaultMode;
    }

    public String getmDefaultModeValue() {
        return this.mDefaultModeValue;
    }

    public byte getmDegreeTemp() {
        return this.mDegreeTemp;
    }

    public boolean getmDual() {
        return this.mDual;
    }

    public boolean getmECONMode() {
        return this.mECONMode;
    }

    public boolean getmFast() {
        return this.mFast;
    }

    public boolean getmForest() {
        return this.mForest;
    }

    public boolean getmFrontRowWind() {
        return this.mFrontRowWind;
    }

    public boolean getmFrontWindowDefog() {
        return this.mFrontWindowDefog;
    }

    public boolean getmFrontWindowHeat() {
        return this.mFrontWindowHeat;
    }

    public boolean getmFrontWindowWashing() {
        return this.mFrontWindowWashing;
    }

    public boolean getmFullAuto() {
        return this.mFullAuto;
    }

    public boolean getmFullAutoRight() {
        return this.mFullAutoRight;
    }

    public boolean getmFxpHeat() {
        return this.mFxpHeat;
    }

    public byte getmFxpSeatHeatStrongLv() {
        return this.mFxpSeatHeatStrongLv;
    }

    public boolean getmHandstate() {
        return this.mHandstate;
    }

    public boolean getmHeat() {
        return this.mHeat;
    }

    public boolean getmHideACSetting() {
        return this.mHideACSetting;
    }

    public boolean getmInsideOrOutSideAutoControl() {
        return this.mInsideOrOutSideAutoControl;
    }

    public boolean getmInsideOrOutSideRoot() {
        return this.mInsideOrOutSideRoot;
    }

    public byte getmIon() {
        return this.mIon;
    }

    public boolean getmIsClimate() {
        return this.mIsClimate;
    }

    public byte getmLeftSeatCold() {
        return this.mLeftSeatCold;
    }

    public byte getmLeftSeatHeat() {
        return this.mLeftSeatHeat;
    }

    public byte getmLeftSeatLumbar() {
        return this.mLeftSeatLumbar;
    }

    public byte getmLeftSeatMassage() {
        return this.mLeftSeatMassage;
    }

    public float getmLeftSideTemperature() {
        return this.mLeftSideTemperature;
    }

    public boolean getmMaxAc() {
        return this.mMaxAc;
    }

    public boolean getmMaxFront() {
        return this.mMaxFront;
    }

    public boolean getmNegativeIon() {
        return this.mNegativeIon;
    }

    public boolean getmNormal() {
        return this.mNormal;
    }

    public byte getmOutDegree() {
        return this.mOutDegree;
    }

    public boolean getmPTCMode() {
        return this.mPTCMode;
    }

    public boolean getmRapidCold() {
        return this.mRapidCold;
    }

    public boolean getmRapidHot() {
        return this.mRapidHot;
    }

    public boolean getmRear() {
        return this.mRear;
    }

    public boolean getmRearCtrl() {
        return this.mRearCtrl;
    }

    public boolean getmRearLock() {
        return this.mRearLock;
    }

    public boolean getmReset() {
        return this.mReset;
    }

    public boolean getmRest() {
        return this.mRest;
    }

    public boolean getmRightAirSpeedAuto() {
        return this.mRightAirSpeedAuto;
    }

    public byte getmRightAirSpeedLevel() {
        return this.mRightAirSpeedLevel;
    }

    public byte getmRightSeatCold() {
        return this.mRightSeatCold;
    }

    public byte getmRightSeatHeat() {
        return this.mRightSeatHeat;
    }

    public byte getmRightSeatLumbar() {
        return this.mRightSeatLumbar;
    }

    public byte getmRightSeatMassage() {
        return this.mRightSeatMassage;
    }

    public float getmRightSideTemperature() {
        return this.mRightSideTemperature;
    }

    public boolean getmSeatAdjust() {
        return this.mSeatAdjust;
    }

    public byte getmSettingType() {
        return this.mSettingType;
    }

    public byte getmSmartAC() {
        return this.mSmartAC;
    }

    public boolean getmSoft() {
        return this.mSoft;
    }

    public String getmStrBackRightSideTemperature() {
        return this.mStrBackRightSideTemperature;
    }

    public String getmStrBackSideTemperature() {
        return this.mStrBackSideTemperature;
    }

    public String getmStrLeftSideTemperature() {
        return this.mStrLeftSideTemperature;
    }

    public String getmStrRightSideTemperature() {
        return this.mStrRightSideTemperature;
    }

    public boolean getmSunroof() {
        return this.mSunroof;
    }

    public boolean getmSwing() {
        return this.mSwing;
    }

    public boolean getmSync() {
        return this.mSync;
    }

    public boolean getmSyncSeatFxp() {
        return this.mSyncSeatFxp;
    }

    public byte getmWindMode() {
        return this.mWindMode;
    }

    public byte getmWindModeNext() {
        return this.mWindModeNext;
    }

    public byte getmWindModePrevious() {
        return this.mWindModePrevious;
    }

    public byte getmWindStrongLv() {
        return this.mWindStrongLv;
    }

    public void setmRightAirSpeedLevel(byte b) {
        this.mRightAirSpeedLevel = b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.mACSwitch ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mACMode ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mPTCMode ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mECONMode ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mAuto ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mFrontWindowDefog ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mBackWindowDefog ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mDual ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mInsideOrOutSideRoot ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mMaxAc ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mAirMode_FrontWindow ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mAirMode_Parallel ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mAirMode_Down ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mAirSpeedLevel);
        parcel.writeByte(this.mLeftSeatHeat);
        parcel.writeByte(this.mRightSeatHeat);
        parcel.writeFloat(this.mLeftSideTemperature);
        parcel.writeFloat(this.mRightSideTemperature);
        parcel.writeString(this.mStrLeftSideTemperature);
        parcel.writeString(this.mStrRightSideTemperature);
        parcel.writeByte(this.mACAuto ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mInsideOrOutSideAutoControl ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mSync ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mMaxFront ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mAirSpeedAuto ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mAirMode_Up ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mAirMode_Auto ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mLeftSeatCold);
        parcel.writeByte(this.mRightSeatCold);
        parcel.writeByte(this.mAQSInsideOrOutSideRoot ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mRearLock ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mFrontRowWind ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mRearCtrl ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mHandstate ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mDegreeTemp);
        parcel.writeByte(this.mOutDegree);
        parcel.writeByte(this.mBackSideTemperature);
        parcel.writeString(this.mStrBackSideTemperature);
        parcel.writeByte(this.mBackAirMode_Auto ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mBackAuto ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mBackAirSpeedAuto ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mBackAirMode_Up ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mBackAirMode_Parallel ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mBackAirMode_Down ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mBackShowAir);
        parcel.writeByte(this.mBackAirSpeedLevel);
        parcel.writeByte(this.mBackAirState ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mBackLeftSeatHot);
        parcel.writeByte(this.mBackRightSeatHot);
        parcel.writeByte(this.mBackLeftSeatCold);
        parcel.writeByte(this.mBackRightSeatCold);
        parcel.writeByte(this.mWindMode);
        parcel.writeByte(this.mACAreaDegree);
        parcel.writeByte(this.mWindStrongLv);
        parcel.writeByte(this.mSettingType);
        parcel.writeByte(this.mAirSpeedLevelMax);
        parcel.writeByte(this.mNegativeIon ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mBackAirLock ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mFrontWindowHeat ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mFxpHeat ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mClimate ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mIsClimate ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mAirfiltration ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.m3Zone ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mClean ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mCleanValue);
        parcel.writeByte(this.mSwing ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mSyncSeatFxp ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mFxpSeatHeatStrongLv);
        parcel.writeByte(this.mAirMode_RightAuto ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mAirMode_RightUp ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mAirMode_RightParallel ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mAirMode_RightDown ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mAirQuality ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mAutoDefog ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mSoft ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mNormal ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mFast ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mAirMode_UpDown ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mAirMode_ParallelDown ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mAirMode_ParallelUp ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mAirMode_ParallelUpDown ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mIon);
        parcel.writeByte(this.mBackAirMode_UpDown ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mBackAirMode_ParallelDown ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mBackAirMode_ParallelUp ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mBackAirMode_ParallelUpDown ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mBackAir_Sync ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mBackRightSideTemperature);
        parcel.writeString(this.mStrBackRightSideTemperature);
        parcel.writeByte(this.mColdHotBox);
        parcel.writeByte(this.mForest ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mAirMode_Ceiling ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mLeftSeatMassage);
        parcel.writeByte(this.mRightSeatMassage);
        parcel.writeByte(this.mLeftSeatLumbar);
        parcel.writeByte(this.mRightSeatLumbar);
        parcel.writeByte(this.mWindModePrevious);
        parcel.writeByte(this.mWindModeNext);
        parcel.writeByte(this.mBackAirManual);
        parcel.writeByte(this.mBackAirBlowing ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mDefaultMode);
        parcel.writeByte(this.mSmartAC);
        parcel.writeByte(this.mRapidHot ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mComfortable ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mRapidCold ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mSunroof ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mACComfort);
        parcel.writeByte(this.mHeat ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mBackAirSpeedLevelMax);
        parcel.writeByte(this.mBlowing ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mCurtain ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mRear ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mFullAuto ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mRightAirSpeedAuto ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mBackAirMode_RightUp ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mBackAirMode_RightParallel ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mBackAirMode_RightDown ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mBackAirMode_RightAuto ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mAirSpeedLevelPoint ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mRest ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mFrontWindowWashing ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mFullAutoRight ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mReset ? (byte) 1 : (byte) 0);
    }
}
