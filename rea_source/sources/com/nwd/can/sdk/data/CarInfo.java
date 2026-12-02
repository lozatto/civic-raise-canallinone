package com.nwd.can.sdk.data;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public class CarInfo implements Parcelable {
    public static final Parcelable.Creator<CarInfo> CREATOR = new Parcelable.Creator<CarInfo>() { // from class: com.nwd.can.sdk.data.CarInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CarInfo createFromParcel(Parcel parcel) {
            return new CarInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CarInfo[] newArray(int i) {
            return new CarInfo[i];
        }
    };
    public byte mABSFailure;
    public byte mABSIndicator;
    public byte mAccStatus;
    public byte mAfterFogLamps;
    public byte mAirBag;
    public byte mAirBag2;
    public float mAverageOil;
    public float mAverageOil2;
    public float mAverageOil3;
    public byte mBUV;
    public int mBackDoorLock;
    public int mBackLeftDoorLock;
    public byte mBackLight;
    public int mBackRightDoorLock;
    public int mBatteryCapacity;
    public byte mBatteryCoolantTemp;
    public byte mBatteryFailure;
    public float mBatteryVoltage;
    public byte mBatteryVoltageStatus;
    public byte mBeforeFogLamps;
    public byte mBigLamps;
    public byte mBrakeLight;
    public int mCanDriverMileage;
    public int mCanDriverMileage2;
    public int mCanDriverMileage3;
    public int mCarCheckDay;
    public byte mCarCheckDaySign;
    public int mCarCheckMile;
    public byte mCarCheckMileSign;
    public byte mCarCheckMonth;
    public byte mCarCheckSign;
    public int mCarInPm;
    public byte mCarKeyStatus;
    public int mCarOutPm;
    public byte mCautionLight;
    public byte mChargingCableIndicator;
    public float mChargingCurrent;
    public byte mChargingIndicator;
    public int mChargingPower;
    public float mChargingVoltage;
    public byte mCheckEngine;
    public byte mCleaningLiquid;
    public byte mComfurtableMax;
    public byte mComfurtableUnit;
    public int mComfurtableValue;
    public float mCoolantTemp;
    public byte mCoolantTempStatus;
    public byte mCruiseControl1;
    public byte mCruiseControl2;
    public byte mCurrentMachineOil;
    public byte mDippedheadlight;
    public byte mDoorOpen;
    public byte mDriveMode;
    public byte mDriveSystemCoolantTemp;
    public int mDriverTime1;
    public int mDriverTime2;
    public int mDriverTime3;
    public int mDrivingMile;
    public int mDrivingMile1;
    public int mDrivingMile2;
    public int mDrivingMile3;
    public byte mDrivingMode;
    public int mElecCanDriver1;
    public int mElecCanDriver2;
    public int mElecCanDriver3;
    public float mElecPow1;
    public float mElecPow2;
    public float mElecPow3;
    public float mElectric;
    public int mEnergyRecoveryPower;
    public int mEngineSpeed;
    public byte mEpsStatus;
    public int mEquallySpeed;
    public int mEquallySpeed2;
    public int mEquallySpeed3;
    public byte mEspStatus;
    public int mFrontLeftDoorLock;
    public int mFrontRightDoorLock;
    public byte mFrontRightSafetyBelt;
    public byte mGear;
    public byte mGeneralFault;
    public byte mHandbrake;
    public byte mHandbrakeFailure;
    public byte mHazardWarningSignal;
    public byte mHighbeam;
    public float mInstantanOil;
    public int mInstantanSpeed;
    public byte mInstrumentTheme;
    public byte mLED_BLight;
    public byte mLampWidthLight;
    public byte mLeftTurnSignal;
    public int mMachineOilCheckDay;
    public byte mMachineOilCheckDaySign;
    public int mMachineOilCheckMile;
    public byte mMachineOilCheckMileSign;
    public byte mMachineOilCheckSign;
    public byte mMaintenanceLight;
    public byte mMileageUnit;
    public byte mOPCAlarm;
    public byte mOilConsumptionUnit;
    public byte mOilLowWarning;
    public float mOilSurplus;
    public byte mParkingIndicator;
    public byte mPowerChargingIndicator;
    public byte mPowerLimitIndicator;
    public byte mRainWipwerLevel;
    public byte mReadyIndicator;
    public int mRemainingChargingTimeH;
    public int mRemainingChargingTimeM;
    public byte mRightTurnSignal;
    public byte mRoadStatus;
    public byte mSafetyBelt;
    public int mSingleMileage;
    public byte mSmallLamps;
    public byte mSpeedUnit;
    public byte mSystemFailure;
    public float mTRIPAMile;
    public float mTRIPBMile;
    public byte mTempUnit;
    public int mTireCheckDay;
    public byte mTireCheckDaySign;
    public int mTireCheckMile;
    public byte mTireCheckMileSign;
    public byte mTireCheckSign;
    public byte mTireStatus;
    public byte mTransmission;
    public float mTyrePulseData;
    public float mTyrePulseData_LeftBack;
    public float mTyrePulseData_LeftFront;
    public float mTyrePulseData_RightBack;
    public float mTyrePulseData_RightFront;
    public byte mVCUFailure;
    public float mWaterTemp;
    public byte mWaveLight;
    public byte mWiperMaintenancePosition;
    public String mstrOuttemp;
    public String mstrWaterTemp;

    public CarInfo() {
        this.mDrivingMile = -1;
        this.mDrivingMile1 = -1;
        this.mDrivingMile2 = -1;
        this.mDrivingMile3 = -1;
        this.mCanDriverMileage = -1;
        this.mCanDriverMileage2 = -1;
        this.mCanDriverMileage3 = -1;
        this.mElecPow1 = -1.0f;
        this.mElecPow2 = -1.0f;
        this.mElecPow3 = -1.0f;
        this.mElecCanDriver1 = -1;
        this.mElecCanDriver2 = -1;
        this.mElecCanDriver3 = -1;
        this.mTRIPAMile = -1.0f;
        this.mTRIPBMile = -1.0f;
        this.mInstantanSpeed = -1;
        this.mEquallySpeed = -1;
        this.mEquallySpeed2 = -1;
        this.mEquallySpeed3 = -1;
        this.mDriverTime1 = -1;
        this.mDriverTime2 = -1;
        this.mDriverTime3 = -1;
        this.mEngineSpeed = -1;
        this.mInstantanOil = -1.0f;
        this.mAverageOil = -1.0f;
        this.mAverageOil2 = -1.0f;
        this.mAverageOil3 = -1.0f;
        this.mOilSurplus = -1.0f;
        this.mBatteryVoltage = -1.0f;
        this.mElectric = -1.0f;
        this.mBatteryVoltageStatus = (byte) -1;
        this.mBatteryCapacity = -1;
        this.mSafetyBelt = (byte) -1;
        this.mFrontRightSafetyBelt = (byte) -1;
        this.mHandbrake = (byte) -1;
        this.mCleaningLiquid = (byte) -1;
        this.mFrontLeftDoorLock = -1;
        this.mFrontRightDoorLock = -1;
        this.mBackLeftDoorLock = -1;
        this.mBackRightDoorLock = -1;
        this.mHighbeam = (byte) -1;
        this.mDippedheadlight = (byte) -1;
        this.mBeforeFogLamps = (byte) -1;
        this.mAfterFogLamps = (byte) -1;
        this.mRightTurnSignal = (byte) -1;
        this.mLeftTurnSignal = (byte) -1;
        this.mHazardWarningSignal = (byte) -1;
        this.mBigLamps = (byte) -1;
        this.mSmallLamps = (byte) -1;
        this.mLampWidthLight = (byte) -1;
        this.mBackLight = (byte) -1;
        this.mBrakeLight = (byte) -1;
        this.mCautionLight = (byte) -1;
        this.mstrOuttemp = null;
        this.mstrWaterTemp = null;
    }

    public CarInfo(Parcel parcel) {
        this.mDrivingMile = -1;
        this.mDrivingMile1 = -1;
        this.mDrivingMile2 = -1;
        this.mDrivingMile3 = -1;
        this.mCanDriverMileage = -1;
        this.mCanDriverMileage2 = -1;
        this.mCanDriverMileage3 = -1;
        this.mElecPow1 = -1.0f;
        this.mElecPow2 = -1.0f;
        this.mElecPow3 = -1.0f;
        this.mElecCanDriver1 = -1;
        this.mElecCanDriver2 = -1;
        this.mElecCanDriver3 = -1;
        this.mTRIPAMile = -1.0f;
        this.mTRIPBMile = -1.0f;
        this.mInstantanSpeed = -1;
        this.mEquallySpeed = -1;
        this.mEquallySpeed2 = -1;
        this.mEquallySpeed3 = -1;
        this.mDriverTime1 = -1;
        this.mDriverTime2 = -1;
        this.mDriverTime3 = -1;
        this.mEngineSpeed = -1;
        this.mInstantanOil = -1.0f;
        this.mAverageOil = -1.0f;
        this.mAverageOil2 = -1.0f;
        this.mAverageOil3 = -1.0f;
        this.mOilSurplus = -1.0f;
        this.mBatteryVoltage = -1.0f;
        this.mElectric = -1.0f;
        this.mBatteryVoltageStatus = (byte) -1;
        this.mBatteryCapacity = -1;
        this.mSafetyBelt = (byte) -1;
        this.mFrontRightSafetyBelt = (byte) -1;
        this.mHandbrake = (byte) -1;
        this.mCleaningLiquid = (byte) -1;
        this.mFrontLeftDoorLock = -1;
        this.mFrontRightDoorLock = -1;
        this.mBackLeftDoorLock = -1;
        this.mBackRightDoorLock = -1;
        this.mHighbeam = (byte) -1;
        this.mDippedheadlight = (byte) -1;
        this.mBeforeFogLamps = (byte) -1;
        this.mAfterFogLamps = (byte) -1;
        this.mRightTurnSignal = (byte) -1;
        this.mLeftTurnSignal = (byte) -1;
        this.mHazardWarningSignal = (byte) -1;
        this.mBigLamps = (byte) -1;
        this.mSmallLamps = (byte) -1;
        this.mLampWidthLight = (byte) -1;
        this.mBackLight = (byte) -1;
        this.mBrakeLight = (byte) -1;
        this.mCautionLight = (byte) -1;
        this.mstrOuttemp = null;
        this.mstrWaterTemp = null;
        this.mDrivingMile = parcel.readInt();
        this.mDrivingMile1 = parcel.readInt();
        this.mDrivingMile2 = parcel.readInt();
        this.mDrivingMile3 = parcel.readInt();
        this.mCanDriverMileage = parcel.readInt();
        this.mCanDriverMileage2 = parcel.readInt();
        this.mCanDriverMileage3 = parcel.readInt();
        this.mElecPow1 = parcel.readFloat();
        this.mElecPow2 = parcel.readFloat();
        this.mElecPow3 = parcel.readFloat();
        this.mElecCanDriver1 = parcel.readInt();
        this.mElecCanDriver2 = parcel.readInt();
        this.mElecCanDriver3 = parcel.readInt();
        this.mTRIPAMile = parcel.readFloat();
        this.mTRIPBMile = parcel.readFloat();
        this.mInstantanSpeed = parcel.readInt();
        this.mEquallySpeed = parcel.readInt();
        this.mEquallySpeed2 = parcel.readInt();
        this.mEquallySpeed3 = parcel.readInt();
        this.mSpeedUnit = parcel.readByte();
        this.mDriverTime1 = parcel.readInt();
        this.mDriverTime2 = parcel.readInt();
        this.mDriverTime3 = parcel.readInt();
        this.mEngineSpeed = parcel.readInt();
        this.mCoolantTemp = parcel.readFloat();
        this.mInstantanOil = parcel.readFloat();
        this.mAverageOil = parcel.readFloat();
        this.mAverageOil2 = parcel.readFloat();
        this.mAverageOil3 = parcel.readFloat();
        this.mOilConsumptionUnit = parcel.readByte();
        this.mOilSurplus = parcel.readFloat();
        this.mOilLowWarning = parcel.readByte();
        this.mBatteryVoltage = parcel.readFloat();
        this.mElectric = parcel.readFloat();
        this.mBatteryVoltageStatus = parcel.readByte();
        this.mBatteryCapacity = parcel.readInt();
        this.mSafetyBelt = parcel.readByte();
        this.mFrontRightSafetyBelt = parcel.readByte();
        this.mHandbrake = parcel.readByte();
        this.mCleaningLiquid = parcel.readByte();
        this.mFrontLeftDoorLock = parcel.readInt();
        this.mFrontRightDoorLock = parcel.readInt();
        this.mBackLeftDoorLock = parcel.readInt();
        this.mBackRightDoorLock = parcel.readInt();
        this.mBackDoorLock = parcel.readInt();
        this.mHighbeam = parcel.readByte();
        this.mDippedheadlight = parcel.readByte();
        this.mBeforeFogLamps = parcel.readByte();
        this.mAfterFogLamps = parcel.readByte();
        this.mRightTurnSignal = parcel.readByte();
        this.mLeftTurnSignal = parcel.readByte();
        this.mHazardWarningSignal = parcel.readByte();
        this.mBigLamps = parcel.readByte();
        this.mSmallLamps = parcel.readByte();
        this.mLampWidthLight = parcel.readByte();
        this.mBackLight = parcel.readByte();
        this.mBrakeLight = parcel.readByte();
        this.mCautionLight = parcel.readByte();
        this.mComfurtableUnit = parcel.readByte();
        this.mComfurtableValue = parcel.readInt();
        this.mComfurtableMax = parcel.readByte();
        this.mCurrentMachineOil = parcel.readByte();
        this.mMileageUnit = parcel.readByte();
        this.mMachineOilCheckSign = parcel.readByte();
        this.mMachineOilCheckDay = parcel.readInt();
        this.mMachineOilCheckDaySign = parcel.readByte();
        this.mMachineOilCheckMile = parcel.readInt();
        this.mMachineOilCheckMileSign = parcel.readByte();
        this.mTireCheckSign = parcel.readByte();
        this.mTireCheckDay = parcel.readInt();
        this.mTireCheckDaySign = parcel.readByte();
        this.mTireCheckMile = parcel.readInt();
        this.mTireCheckMileSign = parcel.readByte();
        this.mCarCheckSign = parcel.readByte();
        this.mCarCheckMonth = parcel.readByte();
        this.mCarCheckDay = parcel.readInt();
        this.mCarCheckDaySign = parcel.readByte();
        this.mCarCheckMile = parcel.readInt();
        this.mCarCheckMileSign = parcel.readByte();
        this.mTempUnit = parcel.readByte();
        this.mstrOuttemp = parcel.readString();
        this.mstrWaterTemp = parcel.readString();
        this.mCarInPm = parcel.readInt();
        this.mCarOutPm = parcel.readInt();
        this.mRainWipwerLevel = parcel.readByte();
        this.mAccStatus = parcel.readByte();
        this.mWaterTemp = parcel.readFloat();
        this.mTyrePulseData = parcel.readFloat();
        this.mTyrePulseData_LeftFront = parcel.readFloat();
        this.mTyrePulseData_RightFront = parcel.readFloat();
        this.mTyrePulseData_LeftBack = parcel.readFloat();
        this.mTyrePulseData_RightBack = parcel.readFloat();
        this.mCarKeyStatus = parcel.readByte();
        this.mRoadStatus = parcel.readByte();
        this.mTireStatus = parcel.readByte();
        this.mDoorOpen = parcel.readByte();
        this.mCheckEngine = parcel.readByte();
        this.mTransmission = parcel.readByte();
        this.mAirBag = parcel.readByte();
        this.mAirBag2 = parcel.readByte();
        this.mCoolantTempStatus = parcel.readByte();
        this.mEpsStatus = parcel.readByte();
        this.mEspStatus = parcel.readByte();
        this.mParkingIndicator = parcel.readByte();
        this.mGear = parcel.readByte();
        this.mPowerLimitIndicator = parcel.readByte();
        this.mReadyIndicator = parcel.readByte();
        this.mChargingCableIndicator = parcel.readByte();
        this.mChargingIndicator = parcel.readByte();
        this.mABSIndicator = parcel.readByte();
        this.mDriveMode = parcel.readByte();
        this.mDrivingMode = parcel.readByte();
        this.mInstrumentTheme = parcel.readByte();
        this.mChargingVoltage = parcel.readFloat();
        this.mChargingCurrent = parcel.readFloat();
        this.mChargingPower = parcel.readInt();
        this.mSingleMileage = parcel.readInt();
        this.mEnergyRecoveryPower = parcel.readInt();
        this.mRemainingChargingTimeH = parcel.readInt();
        this.mRemainingChargingTimeM = parcel.readInt();
        this.mBatteryFailure = parcel.readByte();
        this.mBatteryCoolantTemp = parcel.readByte();
        this.mABSFailure = parcel.readByte();
        this.mBUV = parcel.readByte();
        this.mGeneralFault = parcel.readByte();
        this.mVCUFailure = parcel.readByte();
        this.mDriveSystemCoolantTemp = parcel.readByte();
        this.mOPCAlarm = parcel.readByte();
        this.mPowerChargingIndicator = parcel.readByte();
        this.mHandbrakeFailure = parcel.readByte();
        this.mSystemFailure = parcel.readByte();
        this.mCruiseControl1 = parcel.readByte();
        this.mCruiseControl2 = parcel.readByte();
        this.mMaintenanceLight = parcel.readByte();
        this.mLED_BLight = parcel.readByte();
        this.mWaveLight = parcel.readByte();
    }

    public static void copyValue(CarInfo carInfo, CarInfo carInfo2) {
        try {
            for (Field field : CarInfo.class.getDeclaredFields()) {
                field.setAccessible(true);
                field.set(carInfo2, field.get(carInfo));
            }
        } catch (IllegalAccessException e) {
            Log.w("CarInfo", "Exception", e);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public byte getmAirBag() {
        return this.mAirBag;
    }

    public byte getmAirBag2() {
        return this.mAirBag2;
    }

    public byte getmBatteryVoltageStatus() {
        return this.mBatteryVoltageStatus;
    }

    public byte getmCarKeyStatus() {
        return this.mCarKeyStatus;
    }

    public byte getmCheckEngine() {
        return this.mCheckEngine;
    }

    public byte getmCleaningLiquid() {
        return this.mCleaningLiquid;
    }

    public byte getmCoolantTempStatus() {
        return this.mCoolantTempStatus;
    }

    public int getmDrivingMile() {
        return this.mDrivingMile;
    }

    public byte getmEpsStatus() {
        return this.mEpsStatus;
    }

    public byte getmEspStatus() {
        return this.mEspStatus;
    }

    public byte getmFrontRightSafetyBelt() {
        return this.mFrontRightSafetyBelt;
    }

    public byte getmHandbrake() {
        return this.mHandbrake;
    }

    public float getmOilSurplus() {
        return this.mOilSurplus;
    }

    public byte getmRoadStatus() {
        return this.mRoadStatus;
    }

    public byte getmSafetyBelt() {
        return this.mSafetyBelt;
    }

    public byte getmTireStatus() {
        return this.mTireStatus;
    }

    public byte getmTransmission() {
        return this.mTransmission;
    }

    public boolean isCarInfoStatusNotEquals(CarInfo carInfo) {
        if (carInfo == null) {
            return false;
        }
        return (this.mSafetyBelt == carInfo.mSafetyBelt && this.mHandbrake == carInfo.mHandbrake) ? false : true;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mDrivingMile);
        parcel.writeInt(this.mDrivingMile1);
        parcel.writeInt(this.mDrivingMile2);
        parcel.writeInt(this.mDrivingMile3);
        parcel.writeInt(this.mCanDriverMileage);
        parcel.writeInt(this.mCanDriverMileage2);
        parcel.writeInt(this.mCanDriverMileage3);
        parcel.writeFloat(this.mElecPow1);
        parcel.writeFloat(this.mElecPow2);
        parcel.writeFloat(this.mElecPow3);
        parcel.writeInt(this.mElecCanDriver1);
        parcel.writeInt(this.mElecCanDriver2);
        parcel.writeInt(this.mElecCanDriver3);
        parcel.writeFloat(this.mTRIPAMile);
        parcel.writeFloat(this.mTRIPBMile);
        parcel.writeInt(this.mInstantanSpeed);
        parcel.writeInt(this.mEquallySpeed);
        parcel.writeInt(this.mEquallySpeed2);
        parcel.writeInt(this.mEquallySpeed3);
        parcel.writeByte(this.mSpeedUnit);
        parcel.writeInt(this.mDriverTime1);
        parcel.writeInt(this.mDriverTime2);
        parcel.writeInt(this.mDriverTime3);
        parcel.writeInt(this.mEngineSpeed);
        parcel.writeFloat(this.mCoolantTemp);
        parcel.writeFloat(this.mInstantanOil);
        parcel.writeFloat(this.mAverageOil);
        parcel.writeFloat(this.mAverageOil2);
        parcel.writeFloat(this.mAverageOil3);
        parcel.writeByte(this.mOilConsumptionUnit);
        parcel.writeFloat(this.mOilSurplus);
        parcel.writeByte(this.mOilLowWarning);
        parcel.writeFloat(this.mBatteryVoltage);
        parcel.writeFloat(this.mElectric);
        parcel.writeByte(this.mBatteryVoltageStatus);
        parcel.writeInt(this.mBatteryCapacity);
        parcel.writeByte(this.mSafetyBelt);
        parcel.writeByte(this.mFrontRightSafetyBelt);
        parcel.writeByte(this.mHandbrake);
        parcel.writeByte(this.mCleaningLiquid);
        parcel.writeInt(this.mFrontLeftDoorLock);
        parcel.writeInt(this.mFrontRightDoorLock);
        parcel.writeInt(this.mBackLeftDoorLock);
        parcel.writeInt(this.mBackRightDoorLock);
        parcel.writeInt(this.mBackDoorLock);
        parcel.writeByte(this.mHighbeam);
        parcel.writeByte(this.mDippedheadlight);
        parcel.writeByte(this.mBeforeFogLamps);
        parcel.writeByte(this.mAfterFogLamps);
        parcel.writeByte(this.mRightTurnSignal);
        parcel.writeByte(this.mLeftTurnSignal);
        parcel.writeByte(this.mHazardWarningSignal);
        parcel.writeByte(this.mBigLamps);
        parcel.writeByte(this.mSmallLamps);
        parcel.writeByte(this.mLampWidthLight);
        parcel.writeByte(this.mBackLight);
        parcel.writeByte(this.mBrakeLight);
        parcel.writeByte(this.mCautionLight);
        parcel.writeByte(this.mComfurtableUnit);
        parcel.writeInt(this.mComfurtableValue);
        parcel.writeByte(this.mComfurtableMax);
        parcel.writeByte(this.mCurrentMachineOil);
        parcel.writeByte(this.mMileageUnit);
        parcel.writeByte(this.mMachineOilCheckSign);
        parcel.writeInt(this.mMachineOilCheckDay);
        parcel.writeByte(this.mMachineOilCheckDaySign);
        parcel.writeInt(this.mMachineOilCheckMile);
        parcel.writeByte(this.mMachineOilCheckMileSign);
        parcel.writeByte(this.mTireCheckSign);
        parcel.writeInt(this.mTireCheckDay);
        parcel.writeByte(this.mTireCheckDaySign);
        parcel.writeInt(this.mTireCheckMile);
        parcel.writeByte(this.mTireCheckMileSign);
        parcel.writeByte(this.mCarCheckSign);
        parcel.writeByte(this.mCarCheckMonth);
        parcel.writeInt(this.mCarCheckDay);
        parcel.writeByte(this.mCarCheckDaySign);
        parcel.writeInt(this.mCarCheckMile);
        parcel.writeByte(this.mCarCheckMileSign);
        parcel.writeByte(this.mTempUnit);
        parcel.writeString(this.mstrOuttemp);
        parcel.writeString(this.mstrWaterTemp);
        parcel.writeInt(this.mCarInPm);
        parcel.writeInt(this.mCarOutPm);
        parcel.writeByte(this.mRainWipwerLevel);
        parcel.writeByte(this.mAccStatus);
        parcel.writeFloat(this.mWaterTemp);
        parcel.writeFloat(this.mTyrePulseData);
        parcel.writeFloat(this.mTyrePulseData_LeftFront);
        parcel.writeFloat(this.mTyrePulseData_RightFront);
        parcel.writeFloat(this.mTyrePulseData_LeftBack);
        parcel.writeFloat(this.mTyrePulseData_RightBack);
        parcel.writeByte(this.mCarKeyStatus);
        parcel.writeByte(this.mRoadStatus);
        parcel.writeByte(this.mTireStatus);
        parcel.writeByte(this.mDoorOpen);
        parcel.writeByte(this.mCheckEngine);
        parcel.writeByte(this.mTransmission);
        parcel.writeByte(this.mAirBag);
        parcel.writeByte(this.mAirBag2);
        parcel.writeByte(this.mCoolantTempStatus);
        parcel.writeByte(this.mEpsStatus);
        parcel.writeByte(this.mEspStatus);
        parcel.writeByte(this.mParkingIndicator);
        parcel.writeByte(this.mGear);
        parcel.writeByte(this.mPowerLimitIndicator);
        parcel.writeByte(this.mReadyIndicator);
        parcel.writeByte(this.mChargingCableIndicator);
        parcel.writeByte(this.mChargingIndicator);
        parcel.writeByte(this.mABSIndicator);
        parcel.writeByte(this.mDriveMode);
        parcel.writeByte(this.mDrivingMode);
        parcel.writeByte(this.mInstrumentTheme);
        parcel.writeFloat(this.mChargingVoltage);
        parcel.writeFloat(this.mChargingCurrent);
        parcel.writeInt(this.mChargingPower);
        parcel.writeInt(this.mSingleMileage);
        parcel.writeInt(this.mEnergyRecoveryPower);
        parcel.writeInt(this.mRemainingChargingTimeH);
        parcel.writeInt(this.mRemainingChargingTimeM);
        parcel.writeByte(this.mBatteryFailure);
        parcel.writeByte(this.mBatteryCoolantTemp);
        parcel.writeByte(this.mABSFailure);
        parcel.writeByte(this.mBUV);
        parcel.writeByte(this.mGeneralFault);
        parcel.writeByte(this.mVCUFailure);
        parcel.writeByte(this.mDriveSystemCoolantTemp);
        parcel.writeByte(this.mOPCAlarm);
        parcel.writeByte(this.mPowerChargingIndicator);
        parcel.writeByte(this.mHandbrakeFailure);
        parcel.writeByte(this.mSystemFailure);
        parcel.writeByte(this.mCruiseControl1);
        parcel.writeByte(this.mCruiseControl2);
        parcel.writeByte(this.mMaintenanceLight);
        parcel.writeByte(this.mLED_BLight);
        parcel.writeByte(this.mWaveLight);
    }
}
