package com.nwd.can.sdk.outer.protocal;

import com.android.tools.r8.GeneratedOutlineSupport;
import com.nwd.can.sdk.data.AirConditionState;
import com.nwd.can.sdk.data.CanSetting;
import com.nwd.can.sdk.data.CarInfo;
import com.nwd.can.sdk.data.DoorInfo;
import com.nwd.can.sdk.data.RadarState;
import com.nwd.can.sdk.data.define.CanVoiceCommand;
import com.nwd.can.sdk.outer.callback.RemoteProtocalAppToSdkCallback;
import com.nwd.can.sdk.outer.callback.RemoteProtocalSdkToAppCallback;
import com.nwd.can.sdk.outer.protocal.RemoteConstant;
import com.nwd.can.sdk.util.ALog;
import com.nwd.can.sdk.util.JavaDecode;

/* loaded from: classes.dex */
public class RemoteProtocalParse extends RemoteProtocal {

    public interface StatusType {
        public static final byte ACC_STATUS = 1;
        public static final byte BACKCAR_STATUS = 2;
        public static final byte BACKLIGHT_STATUS = 3;
    }

    public static String getTemp(byte b, byte b2) {
        if (b == 0) {
            return "Low";
        }
        if (b == -1) {
            return "High";
        }
        if (b == -2) {
            return "-.--";
        }
        if (b2 == 0) {
            return GeneratedOutlineSupport.outline18(b & 255, 2.0f, new StringBuilder(), "℃");
        }
        return GeneratedOutlineSupport.outline18(b & 255, 2.0f, new StringBuilder(), "℉");
    }

    public static final void parseAppToSdk(byte[] bArr, RemoteProtocalAppToSdkCallback remoteProtocalAppToSdkCallback) {
        ALog.print(bArr);
        byte dataType = RemoteProtocal.getDataType(bArr);
        if (dataType == 1) {
            responseAppToSdkACState(bArr, remoteProtocalAppToSdkCallback);
            return;
        }
        if (dataType == 2) {
            responseAppToSdkCarInfo(bArr, remoteProtocalAppToSdkCallback);
            return;
        }
        if (dataType == 3) {
            responseAppToSdkDoorInfo(bArr, remoteProtocalAppToSdkCallback);
            return;
        }
        if (dataType == 4) {
            responseAppToSdkRadarInfo(bArr, remoteProtocalAppToSdkCallback);
        } else if (dataType == 6) {
            responseAppToSdkSWCAngle(bArr, remoteProtocalAppToSdkCallback);
        } else {
            if (dataType != 11) {
                return;
            }
            responseAppToSdkCanSetting(bArr, remoteProtocalAppToSdkCallback);
        }
    }

    public static final void parseSdkToApp(byte[] bArr, RemoteProtocalSdkToAppCallback remoteProtocalSdkToAppCallback) {
        ALog.print(bArr);
        switch (RemoteProtocal.getDataType(bArr)) {
            case 32:
                responseSdkToAppStatusInfo(bArr, remoteProtocalSdkToAppCallback);
                break;
            case 33:
                responseSdkToAppSource(bArr, remoteProtocalSdkToAppCallback);
                break;
            case 34:
                responseSdkToAppPanelKey(bArr, remoteProtocalSdkToAppCallback);
                break;
            case 35:
                responseSdkToAppAmpGainResult(bArr, remoteProtocalSdkToAppCallback);
                break;
            case 36:
                responseSdkToAppVolume(bArr, remoteProtocalSdkToAppCallback);
                break;
            case 37:
                responseSdkToAppVoiceCmd(bArr, remoteProtocalSdkToAppCallback);
                break;
            case 38:
                responseSdkToAppCameraTouch(bArr, remoteProtocalSdkToAppCallback);
                break;
            case 39:
                responseSdkToAppAirSetting(bArr, remoteProtocalSdkToAppCallback);
                break;
            case 40:
                responseSdkToAppCanSetting(bArr, remoteProtocalSdkToAppCallback);
                break;
        }
    }

    public static void responseAppToSdkACState(byte[] bArr, RemoteProtocalAppToSdkCallback remoteProtocalAppToSdkCallback) {
        AirConditionState airConditionState = new AirConditionState();
        int protocalStartOffset = RemoteProtocal.getProtocalStartOffset();
        airConditionState.mACSwitch = ((bArr[protocalStartOffset] >> 7) & 1) == 1;
        airConditionState.mACMode = ((bArr[protocalStartOffset] >> 6) & 1) == 1;
        airConditionState.mACAuto = ((bArr[protocalStartOffset] >> 5) & 1) == 1;
        airConditionState.mInsideOrOutSideRoot = ((bArr[protocalStartOffset] >> 4) & 1) == 1;
        airConditionState.mAQSInsideOrOutSideRoot = ((bArr[protocalStartOffset] >> 3) & 1) == 1;
        airConditionState.mAuto = ((bArr[protocalStartOffset] >> 2) & 1) == 1;
        airConditionState.mSync = ((bArr[protocalStartOffset] >> 1) & 1) == 1;
        airConditionState.mDual = (bArr[protocalStartOffset] & 1) == 1;
        int i = protocalStartOffset + 1;
        airConditionState.mFrontWindowDefog = ((bArr[i] >> 7) & 1) == 1;
        airConditionState.mBackWindowDefog = ((bArr[i] >> 6) & 1) == 1;
        airConditionState.mMaxAc = ((bArr[i] >> 5) & 1) == 1;
        airConditionState.mECONMode = ((bArr[i] >> 4) & 1) == 1;
        airConditionState.mRearLock = ((bArr[i] >> 3) & 1) == 1;
        airConditionState.mAirSpeedAuto = ((bArr[i] >> 2) & 1) == 1;
        airConditionState.mWindStrongLv = (byte) (bArr[i] & 3);
        int i2 = protocalStartOffset + 2;
        airConditionState.mAirMode_Up = ((bArr[i2] >> 7) & 1) == 1;
        airConditionState.mAirMode_Parallel = ((bArr[i2] >> 6) & 1) == 1;
        airConditionState.mAirMode_Down = ((bArr[i2] >> 5) & 1) == 1;
        airConditionState.mAirMode_Ceiling = ((bArr[i2] >> 4) & 1) == 1;
        airConditionState.mAirSpeedLevel = (byte) (bArr[i2] & 15);
        int i3 = protocalStartOffset + 3;
        airConditionState.mClean = ((bArr[i3] >> 7) & 1) == 1;
        airConditionState.mSwing = ((bArr[i3] >> 6) & 1) == 1;
        airConditionState.mFxpHeat = ((bArr[i3] >> 5) & 1) == 1;
        airConditionState.mColdHotBox = (byte) ((bArr[i3] >> 3) & 3);
        byte b = (byte) ((bArr[i3] >> 2) & 1);
        int i4 = protocalStartOffset + 4;
        airConditionState.mPTCMode = ((bArr[i4] >> 7) & 1) == 1;
        airConditionState.mSunroof = ((bArr[i4] >> 6) & 1) == 1;
        airConditionState.mFrontWindowHeat = ((bArr[i4] >> 5) & 1) == 1;
        airConditionState.mHeat = ((bArr[i4] >> 4) & 1) == 1;
        airConditionState.mBlowing = ((bArr[i4] >> 3) & 1) == 1;
        int i5 = protocalStartOffset + 5;
        airConditionState.mLeftSeatCold = (byte) ((bArr[i5] >> 4) & 15);
        airConditionState.mRightSeatCold = (byte) (bArr[i5] & 15);
        int i6 = protocalStartOffset + 6;
        airConditionState.mLeftSeatHeat = (byte) ((bArr[i6] >> 4) & 15);
        airConditionState.mRightSeatHeat = (byte) (bArr[i6] & 15);
        airConditionState.mStrLeftSideTemperature = getTemp(bArr[protocalStartOffset + 7], b);
        airConditionState.mStrRightSideTemperature = getTemp(bArr[protocalStartOffset + 8], b);
        int i7 = protocalStartOffset + 9;
        airConditionState.mBackAirState = ((bArr[i7] >> 7) & 1) == 1;
        airConditionState.mBackAirMode_Auto = ((bArr[i7] >> 6) & 1) == 1;
        airConditionState.mBackAir_Sync = ((bArr[i7] >> 5) & 1) == 1;
        airConditionState.mBackDual = ((bArr[i7] >> 4) & 1) == 1;
        airConditionState.mBackAirLock = ((bArr[i7] >> 3) & 1) == 1;
        airConditionState.mBackAuto = ((bArr[i7] >> 2) & 1) == 1;
        int i8 = protocalStartOffset + 10;
        airConditionState.mBackLeftSeatHot = (byte) ((bArr[i8] >> 6) & 3);
        airConditionState.mBackRightSeatHot = (byte) ((bArr[i8] >> 4) & 3);
        int i9 = protocalStartOffset + 11;
        airConditionState.mBackAirMode_Up = ((bArr[i9] >> 7) & 1) == 1;
        airConditionState.mBackAirMode_Parallel = ((bArr[i9] >> 6) & 1) == 1;
        airConditionState.mBackAirMode_Down = ((bArr[i9] >> 5) & 1) == 1;
        airConditionState.mBackAirSpeedLevel = (byte) (bArr[i9] & 15);
        airConditionState.mStrBackSideTemperature = getTemp(bArr[protocalStartOffset + 12], b);
        airConditionState.mStrBackRightSideTemperature = getTemp(bArr[protocalStartOffset + 13], b);
        int i10 = protocalStartOffset + 14;
        airConditionState.mBackLeftSeatCold = (byte) ((bArr[i10] >> 4) & 15);
        airConditionState.mBackRightSeatCold = (byte) (bArr[i10] & 15);
        airConditionState.mAirSpeedLevelMax = (byte) ((bArr[protocalStartOffset + 15] >> 4) & 15);
        remoteProtocalAppToSdkCallback.onGetACState(airConditionState);
    }

    public static void responseAppToSdkCanSetting(byte[] bArr, RemoteProtocalAppToSdkCallback remoteProtocalAppToSdkCallback) {
        int protocalStartOffset = RemoteProtocal.getProtocalStartOffset();
        CanSetting canSetting = new CanSetting();
        canSetting.mSettingType = bArr[protocalStartOffset];
        if (bArr.length <= 6) {
            canSetting.mValue = bArr[protocalStartOffset + 1];
        } else {
            int length = (bArr.length - protocalStartOffset) - 1;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, protocalStartOffset + 1, bArr2, 0, length);
            canSetting.mData = bArr2;
        }
        remoteProtocalAppToSdkCallback.onGetCanSetting(canSetting);
    }

    public static void responseAppToSdkCarInfo(byte[] bArr, RemoteProtocalAppToSdkCallback remoteProtocalAppToSdkCallback) {
        CarInfo carInfo = new CarInfo();
        int protocalStartOffset = RemoteProtocal.getProtocalStartOffset();
        int byteArrToInt = JavaDecode.byteArrToInt(bArr, protocalStartOffset, 2, false);
        carInfo.mInstantanSpeed = byteArrToInt;
        if (byteArrToInt == 65535) {
            carInfo.mInstantanSpeed = -1;
        }
        int byteArrToInt2 = JavaDecode.byteArrToInt(bArr, protocalStartOffset + 2, 2, false);
        carInfo.mEngineSpeed = byteArrToInt2;
        if (byteArrToInt2 == 65535) {
            carInfo.mEngineSpeed = -1;
        }
        int byteArrToInt3 = JavaDecode.byteArrToInt(bArr, protocalStartOffset + 4, 3, false);
        carInfo.mDrivingMile = byteArrToInt3;
        if (byteArrToInt3 == 16777215) {
            carInfo.mDrivingMile = -1;
        }
        int byteArrToInt4 = JavaDecode.byteArrToInt(bArr, protocalStartOffset + 7, 2, false);
        carInfo.mCanDriverMileage = byteArrToInt4;
        if (byteArrToInt4 == 65535) {
            carInfo.mCanDriverMileage = -1;
        }
        carInfo.mFrontRightSafetyBelt = bArr[protocalStartOffset + 9];
        carInfo.mSafetyBelt = bArr[protocalStartOffset + 10];
        carInfo.mBatteryCapacity = bArr[protocalStartOffset + 11] & 255;
        carInfo.mHandbrakeFailure = bArr[protocalStartOffset + 12];
        carInfo.mHandbrake = bArr[protocalStartOffset + 13];
        float f = bArr[protocalStartOffset + 14] & 255;
        carInfo.mOilSurplus = f;
        if (f == 255.0f) {
            carInfo.mOilSurplus = -1.0f;
        }
        float f2 = bArr[protocalStartOffset + 15] & 255;
        carInfo.mBatteryVoltage = f2;
        if (f2 == 255.0f) {
            carInfo.mBatteryVoltage = -1.0f;
        }
        carInfo.mFrontLeftDoorLock = bArr[protocalStartOffset + 16];
        carInfo.mFrontRightDoorLock = bArr[protocalStartOffset + 17];
        carInfo.mBackLeftDoorLock = bArr[protocalStartOffset + 18];
        carInfo.mBackRightDoorLock = bArr[protocalStartOffset + 19];
        carInfo.mBackDoorLock = bArr[protocalStartOffset + 20];
        carInfo.mHighbeam = bArr[protocalStartOffset + 21];
        carInfo.mDippedheadlight = bArr[protocalStartOffset + 22];
        carInfo.mBeforeFogLamps = bArr[protocalStartOffset + 23];
        carInfo.mAfterFogLamps = bArr[protocalStartOffset + 24];
        carInfo.mLampWidthLight = bArr[protocalStartOffset + 25];
        carInfo.mHazardWarningSignal = bArr[protocalStartOffset + 26];
        carInfo.mRightTurnSignal = bArr[protocalStartOffset + 27];
        carInfo.mLeftTurnSignal = bArr[protocalStartOffset + 28];
        int byteArrToInt5 = JavaDecode.byteArrToInt(bArr, protocalStartOffset + 29, 2, false);
        carInfo.mEquallySpeed = byteArrToInt5;
        if (byteArrToInt5 == 65535) {
            carInfo.mEquallySpeed = -1;
        }
        int byteArrToInt6 = JavaDecode.byteArrToInt(bArr, protocalStartOffset + 31, 2, false);
        carInfo.mEquallySpeed2 = byteArrToInt6;
        if (byteArrToInt6 == 65535) {
            carInfo.mEquallySpeed2 = -1;
        }
        int byteArrToInt7 = JavaDecode.byteArrToInt(bArr, protocalStartOffset + 33, 2, false);
        carInfo.mEquallySpeed3 = byteArrToInt7;
        if (byteArrToInt7 == 65535) {
            carInfo.mEquallySpeed3 = -1;
        }
        int byteArrToInt8 = JavaDecode.byteArrToInt(bArr, protocalStartOffset + 35, 3, false);
        carInfo.mDrivingMile2 = byteArrToInt8;
        if (byteArrToInt8 == 16777215) {
            carInfo.mDrivingMile2 = -1;
        }
        int byteArrToInt9 = JavaDecode.byteArrToInt(bArr, protocalStartOffset + 38, 3, false);
        carInfo.mDrivingMile3 = byteArrToInt9;
        if (byteArrToInt9 == 16777215) {
            carInfo.mDrivingMile3 = -1;
        }
        float f3 = bArr[protocalStartOffset + 41] & 255;
        carInfo.mInstantanOil = f3;
        if (f3 == 255.0f) {
            carInfo.mInstantanOil = -1.0f;
        }
        float f4 = bArr[protocalStartOffset + 42] & 255;
        carInfo.mAverageOil = f4;
        if (f4 == 255.0f) {
            carInfo.mAverageOil = -1.0f;
        }
        float f5 = bArr[protocalStartOffset + 43] & 255;
        carInfo.mAverageOil2 = f5;
        if (f5 == 255.0f) {
            carInfo.mAverageOil2 = -1.0f;
        }
        float f6 = bArr[protocalStartOffset + 44] & 255;
        carInfo.mAverageOil3 = f6;
        if (f6 == 255.0f) {
            carInfo.mAverageOil3 = -1.0f;
        }
        float byteArrToInt10 = JavaDecode.byteArrToInt(bArr, protocalStartOffset + 45, 2, false);
        carInfo.mElecPow1 = byteArrToInt10;
        if (byteArrToInt10 == 65535.0f) {
            carInfo.mElecPow1 = -1.0f;
        }
        float byteArrToInt11 = JavaDecode.byteArrToInt(bArr, protocalStartOffset + 47, 2, false);
        carInfo.mElecPow2 = byteArrToInt11;
        if (byteArrToInt11 == 65535.0f) {
            carInfo.mElecPow2 = -1.0f;
        }
        float byteArrToInt12 = JavaDecode.byteArrToInt(bArr, protocalStartOffset + 49, 2, false);
        carInfo.mElecPow3 = byteArrToInt12;
        if (byteArrToInt12 == 65535.0f) {
            carInfo.mElecPow3 = -1.0f;
        }
        int byteArrToInt13 = JavaDecode.byteArrToInt(bArr, protocalStartOffset + 51, 3, false);
        carInfo.mDriverTime1 = byteArrToInt13;
        if (byteArrToInt13 == 16777215) {
            carInfo.mDriverTime1 = -1;
        }
        int byteArrToInt14 = JavaDecode.byteArrToInt(bArr, protocalStartOffset + 54, 3, false);
        carInfo.mDriverTime2 = byteArrToInt14;
        if (byteArrToInt14 == 16777215) {
            carInfo.mDrivingMile2 = -1;
        }
        int byteArrToInt15 = JavaDecode.byteArrToInt(bArr, protocalStartOffset + 57, 3, false);
        carInfo.mDriverTime3 = byteArrToInt15;
        if (byteArrToInt15 == 16777215) {
            carInfo.mDriverTime3 = -1;
        }
        int byteArrToInt16 = JavaDecode.byteArrToInt(bArr, protocalStartOffset + 60, 2, false);
        carInfo.mCanDriverMileage2 = byteArrToInt16;
        if (byteArrToInt16 == 65535) {
            carInfo.mCanDriverMileage2 = -1;
        }
        int byteArrToInt17 = JavaDecode.byteArrToInt(bArr, protocalStartOffset + 62, 2, false);
        carInfo.mCanDriverMileage3 = byteArrToInt17;
        if (byteArrToInt17 == 65535) {
            carInfo.mCanDriverMileage3 = -1;
        }
        int byteArrToInt18 = JavaDecode.byteArrToInt(bArr, protocalStartOffset + 64, 2, false);
        carInfo.mElecCanDriver1 = byteArrToInt18;
        if (byteArrToInt18 == 65535) {
            carInfo.mElecCanDriver1 = -1;
        }
        int byteArrToInt19 = JavaDecode.byteArrToInt(bArr, protocalStartOffset + 66, 2, false);
        carInfo.mElecCanDriver2 = byteArrToInt19;
        if (byteArrToInt19 == 65535) {
            carInfo.mElecCanDriver2 = -1;
        }
        int byteArrToInt20 = JavaDecode.byteArrToInt(bArr, protocalStartOffset + 68, 2, false);
        carInfo.mElecCanDriver3 = byteArrToInt20;
        if (byteArrToInt20 == 65535) {
            carInfo.mElecCanDriver3 = -1;
        }
        carInfo.mParkingIndicator = bArr[protocalStartOffset + 70];
        carInfo.mGear = bArr[protocalStartOffset + 71];
        carInfo.mPowerLimitIndicator = bArr[protocalStartOffset + 72];
        carInfo.mReadyIndicator = bArr[protocalStartOffset + 73];
        carInfo.mChargingCableIndicator = bArr[protocalStartOffset + 74];
        carInfo.mChargingIndicator = bArr[protocalStartOffset + 75];
        carInfo.mABSIndicator = bArr[protocalStartOffset + 76];
        carInfo.mDriveMode = bArr[protocalStartOffset + 77];
        carInfo.mDrivingMode = bArr[protocalStartOffset + 78];
        carInfo.mInstrumentTheme = bArr[protocalStartOffset + 79];
        carInfo.mChargingVoltage = JavaDecode.byteArrToInt(bArr, protocalStartOffset + 80, 2, false) / 10.0f;
        carInfo.mChargingCurrent = JavaDecode.byteArrToInt(bArr, protocalStartOffset + 82, 2, false) / 10.0f;
        carInfo.mChargingPower = bArr[protocalStartOffset + 84] & 255;
        carInfo.mSingleMileage = bArr[protocalStartOffset + 85] & 255;
        carInfo.mEnergyRecoveryPower = bArr[protocalStartOffset + 86] & 255;
        carInfo.mRemainingChargingTimeH = bArr[protocalStartOffset + 87] & 255;
        carInfo.mRemainingChargingTimeM = bArr[protocalStartOffset + 88] & 255;
        carInfo.mBatteryFailure = bArr[protocalStartOffset + 89];
        carInfo.mBatteryCoolantTemp = bArr[protocalStartOffset + 90];
        carInfo.mEpsStatus = bArr[protocalStartOffset + 91];
        carInfo.mEspStatus = bArr[protocalStartOffset + 92];
        carInfo.mABSFailure = bArr[protocalStartOffset + 93];
        carInfo.mBUV = bArr[protocalStartOffset + 94];
        carInfo.mGeneralFault = bArr[protocalStartOffset + 95];
        carInfo.mVCUFailure = bArr[protocalStartOffset + 96];
        carInfo.mDriveSystemCoolantTemp = bArr[protocalStartOffset + 97];
        carInfo.mOPCAlarm = bArr[protocalStartOffset + 98];
        carInfo.mSystemFailure = bArr[protocalStartOffset + 99];
        carInfo.mPowerChargingIndicator = bArr[protocalStartOffset + 100];
        carInfo.mTRIPAMile = JavaDecode.byteArrToInt(bArr, protocalStartOffset + 101, 2, false) / 10.0f;
        carInfo.mCoolantTempStatus = bArr[protocalStartOffset + 103];
        carInfo.mCurrentMachineOil = bArr[protocalStartOffset + 104];
        carInfo.mBatteryVoltageStatus = bArr[protocalStartOffset + 105];
        carInfo.mLED_BLight = bArr[protocalStartOffset + 106];
        carInfo.mCruiseControl1 = bArr[protocalStartOffset + 107];
        carInfo.mCruiseControl2 = bArr[protocalStartOffset + 108];
        carInfo.mMaintenanceLight = bArr[protocalStartOffset + 109];
        carInfo.mAirBag = bArr[protocalStartOffset + 110];
        carInfo.mAirBag2 = bArr[protocalStartOffset + 111];
        carInfo.mCheckEngine = bArr[protocalStartOffset + 112];
        carInfo.mWaveLight = bArr[protocalStartOffset + 113];
        remoteProtocalAppToSdkCallback.onGetCarInfo(carInfo);
    }

    public static void responseAppToSdkDoorInfo(byte[] bArr, RemoteProtocalAppToSdkCallback remoteProtocalAppToSdkCallback) {
        DoorInfo doorInfo = new DoorInfo();
        int protocalStartOffset = RemoteProtocal.getProtocalStartOffset();
        doorInfo.mFrontLeftDoor = (byte) ((bArr[protocalStartOffset] >> 7) & 1);
        doorInfo.mFrontRightDoor = (byte) ((bArr[protocalStartOffset] >> 6) & 1);
        doorInfo.mBackLeftDoor = (byte) ((bArr[protocalStartOffset] >> 5) & 1);
        doorInfo.mBackRightDoor = (byte) ((bArr[protocalStartOffset] >> 4) & 1);
        doorInfo.mTrunk = (byte) ((bArr[protocalStartOffset] >> 3) & 1);
        doorInfo.mFrontCover = (byte) ((bArr[protocalStartOffset] >> 2) & 1);
        remoteProtocalAppToSdkCallback.onGetDoorState(doorInfo);
    }

    public static void responseAppToSdkRadarInfo(byte[] bArr, RemoteProtocalAppToSdkCallback remoteProtocalAppToSdkCallback) {
        RadarState radarState = new RadarState();
        int protocalStartOffset = RemoteProtocal.getProtocalStartOffset();
        radarState.mBackLeftDangerousLevel = bArr[protocalStartOffset];
        radarState.mBackLeftCenterDangerousLevel = bArr[protocalStartOffset + 1];
        radarState.mBackRightCenterDangerousLevel = bArr[protocalStartOffset + 2];
        radarState.mBackRightDangerousLevel = bArr[protocalStartOffset + 3];
        radarState.mFrontLeftDangerousLevel = bArr[protocalStartOffset + 4];
        radarState.mFrontLeftCenterDangerousLevel = bArr[protocalStartOffset + 5];
        radarState.mFrontRightCenterDangerousLevel = bArr[protocalStartOffset + 6];
        radarState.mFrontRightDangerousLevel = bArr[protocalStartOffset + 7];
        radarState.mBackLeftDistance = bArr[protocalStartOffset + 8] & 255;
        radarState.mBackLeftCenterDistance = bArr[protocalStartOffset + 9] & 255;
        radarState.mBackRightCenterDistance = bArr[protocalStartOffset + 10] & 255;
        radarState.mBackRightDistance = bArr[protocalStartOffset + 11] & 255;
        radarState.mFrontLeftDistance = bArr[protocalStartOffset + 12] & 255;
        radarState.mFrontLeftCenterDistance = bArr[protocalStartOffset + 13] & 255;
        radarState.mFrontRightCenterDistance = bArr[protocalStartOffset + 14] & 255;
        radarState.mFrontRightDistance = bArr[protocalStartOffset + 15] & 255;
        radarState.mBackLeftLastDangerousLevel = bArr[protocalStartOffset + 16];
        radarState.mBackRightLastDangerousLevel = bArr[protocalStartOffset + 17];
        radarState.mFrontLeftLastDangerousLevel = bArr[protocalStartOffset + 18];
        radarState.mFrontRightLastDangerousLevel = bArr[protocalStartOffset + 19];
        remoteProtocalAppToSdkCallback.onGetRadarState(radarState);
    }

    public static void responseAppToSdkSWCAngle(byte[] bArr, RemoteProtocalAppToSdkCallback remoteProtocalAppToSdkCallback) {
        int i;
        int protocalStartOffset = RemoteProtocal.getProtocalStartOffset();
        int i2 = protocalStartOffset + 1;
        if (((bArr[i2] >> 7) & 1) == 1) {
            i = -(((bArr[i2] & 127) * 256) + (bArr[protocalStartOffset] & 255));
        } else {
            i = ((bArr[i2] & 127) * 256) + (bArr[protocalStartOffset] & 255);
        }
        remoteProtocalAppToSdkCallback.onGetSWCAngle(i, JavaDecode.byteArrToInt(bArr, protocalStartOffset + 2, 2, true), JavaDecode.byteArrToInt(bArr, protocalStartOffset + 4, 2, true));
    }

    public static void responseSdkToAppAirSetting(byte[] bArr, RemoteProtocalSdkToAppCallback remoteProtocalSdkToAppCallback) {
        int protocalStartOffset = RemoteProtocal.getProtocalStartOffset();
        remoteProtocalSdkToAppCallback.onAirSetting(bArr[protocalStartOffset], bArr[protocalStartOffset + 1]);
    }

    public static void responseSdkToAppAmpGainResult(byte[] bArr, RemoteProtocalSdkToAppCallback remoteProtocalSdkToAppCallback) {
        int protocalStartOffset = RemoteProtocal.getProtocalStartOffset();
        RemoteConstant.GainType gainType = RemoteConstant.GainType.NONE;
        byte b = bArr[protocalStartOffset];
        if (b != 0) {
            if (b == 1) {
                gainType = RemoteConstant.GainType.FIXED;
            } else if (b == 2) {
                gainType = RemoteConstant.GainType.CUTDOWN;
            }
        }
        remoteProtocalSdkToAppCallback.onAmpGainResult(gainType, bArr[protocalStartOffset + 1] == 1);
    }

    public static void responseSdkToAppCameraTouch(byte[] bArr, RemoteProtocalSdkToAppCallback remoteProtocalSdkToAppCallback) {
        int protocalStartOffset = RemoteProtocal.getProtocalStartOffset();
        remoteProtocalSdkToAppCallback.onCameraTouch(JavaDecode.byteArrToInt(bArr, protocalStartOffset, 2, false), JavaDecode.byteArrToInt(bArr, protocalStartOffset + 2, 2, false));
    }

    public static void responseSdkToAppCanSetting(byte[] bArr, RemoteProtocalSdkToAppCallback remoteProtocalSdkToAppCallback) {
        int protocalStartOffset = RemoteProtocal.getProtocalStartOffset();
        byte b = bArr[protocalStartOffset];
        int length = (bArr.length - protocalStartOffset) - 2;
        byte[] bArr2 = new byte[length];
        for (int i = 0; i < length; i++) {
            bArr2[i] = bArr[protocalStartOffset + 1 + i];
        }
        remoteProtocalSdkToAppCallback.onCanSetting(b, bArr2);
    }

    public static void responseSdkToAppPanelKey(byte[] bArr, RemoteProtocalSdkToAppCallback remoteProtocalSdkToAppCallback) {
        int protocalStartOffset = RemoteProtocal.getProtocalStartOffset();
        RemoteConstant.ExeCmd exeCmd = RemoteConstant.ExeCmd.NONE;
        byte b = bArr[protocalStartOffset];
        if (b == 1) {
            exeCmd = RemoteConstant.ExeCmd.VOL_UP;
        } else if (b == 2) {
            exeCmd = RemoteConstant.ExeCmd.VOL_DOWN;
        } else if (b == 3) {
            exeCmd = RemoteConstant.ExeCmd.MUTE;
        } else if (b == 4) {
            exeCmd = RemoteConstant.ExeCmd.PREVIOUS;
        } else if (b == 5) {
            exeCmd = RemoteConstant.ExeCmd.NEXT;
        }
        remoteProtocalSdkToAppCallback.onGetPanelKey(exeCmd);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d A[PHI: r3
  0x002d: PHI (r3v4 com.nwd.can.sdk.data.media.AbsMediaInfo) = (r3v36 com.nwd.can.sdk.data.media.AbsMediaInfo), (r3v19 com.nwd.can.sdk.data.media.AbsMediaInfo) binds: [B:16:0x002a, B:4:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:5:0x0030 A[PHI: r3
  0x0030: PHI (r3v11 com.nwd.can.sdk.data.media.AbsMediaInfo) = (r3v20 com.nwd.can.sdk.data.media.AbsMediaInfo), (r3v12 com.nwd.can.sdk.data.media.AbsMediaInfo) binds: [B:16:0x002a, B:4:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0033 A[PHI: r3
  0x0033: PHI (r3v10 com.nwd.can.sdk.data.media.AbsMediaInfo) = (r3v21 com.nwd.can.sdk.data.media.AbsMediaInfo), (r3v13 com.nwd.can.sdk.data.media.AbsMediaInfo) binds: [B:16:0x002a, B:4:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0037 A[PHI: r3
  0x0037: PHI (r3v9 com.nwd.can.sdk.data.media.AbsMediaInfo) = (r3v22 com.nwd.can.sdk.data.media.AbsMediaInfo), (r3v14 com.nwd.can.sdk.data.media.AbsMediaInfo) binds: [B:16:0x002a, B:4:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void responseSdkToAppSource(byte[] r16, com.nwd.can.sdk.outer.callback.RemoteProtocalSdkToAppCallback r17) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.nwd.can.sdk.outer.protocal.RemoteProtocalParse.responseSdkToAppSource(byte[], com.nwd.can.sdk.outer.callback.RemoteProtocalSdkToAppCallback):void");
    }

    public static void responseSdkToAppStatusInfo(byte[] bArr, RemoteProtocalSdkToAppCallback remoteProtocalSdkToAppCallback) {
        int protocalStartOffset = RemoteProtocal.getProtocalStartOffset();
        boolean z = bArr[protocalStartOffset + 2] == 1;
        byte b = bArr[protocalStartOffset];
        if (b == 1) {
            remoteProtocalSdkToAppCallback.onGetStatusInfo((byte) 1, z);
            return;
        }
        if (b == 2) {
            remoteProtocalSdkToAppCallback.onGetStatusInfo((byte) 2, z);
        } else if (b == 3) {
            remoteProtocalSdkToAppCallback.onGetStatusInfo((byte) 3, z);
        } else {
            if (b != 4) {
                return;
            }
            remoteProtocalSdkToAppCallback.onVoiceStatusChange(bArr[protocalStartOffset + 1], z);
        }
    }

    public static void responseSdkToAppVoiceCmd(byte[] bArr, RemoteProtocalSdkToAppCallback remoteProtocalSdkToAppCallback) {
        int protocalStartOffset = RemoteProtocal.getProtocalStartOffset();
        String str = "com.nwd.ACTION_CAN_AC_CONTROL";
        switch (bArr[protocalStartOffset]) {
            case 2:
                str = "com.nwd.ACTION_CAN_CD_CONTROL";
                break;
            case 3:
                str = "com.nwd.ACTION_CAN_TUNER_CONTROL";
                break;
            case 4:
                str = "com.nwd.ACTION_CAN_CAMERA_CONTROL";
                break;
            case 5:
                str = CanVoiceCommand.ACTION_CHANGE_FOCUS;
                break;
            case 6:
                str = CanVoiceCommand.ACTION_WINDOW_SPEECH;
                break;
        }
        remoteProtocalSdkToAppCallback.onExeVoiceCommand(str, bArr[protocalStartOffset + 1], bArr[protocalStartOffset + 2] & 255, bArr[protocalStartOffset + 3] & 255);
    }

    public static void responseSdkToAppVolume(byte[] bArr, RemoteProtocalSdkToAppCallback remoteProtocalSdkToAppCallback) {
        int protocalStartOffset = RemoteProtocal.getProtocalStartOffset();
        RemoteConstant.VolType volType = RemoteConstant.VolType.NONE;
        byte b = bArr[protocalStartOffset];
        if (b != 0) {
            if (b == 1) {
                volType = RemoteConstant.VolType.ADD;
            } else if (b == 2) {
                volType = RemoteConstant.VolType.DEL;
            } else if (b == 3) {
                volType = RemoteConstant.VolType.VOL;
            }
        }
        int i = protocalStartOffset + 1;
        remoteProtocalSdkToAppCallback.onVolumeStatusChange(volType, ((bArr[i] >> 7) & 1) == 1, (byte) (bArr[i] & Byte.MAX_VALUE));
    }
}
