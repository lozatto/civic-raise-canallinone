package com.nwd.can.service.data;

/* loaded from: classes.dex */
public class TripInfo {
    public float mAccessoryPowerConsumptionAfterCharging;
    public float mAccessoryPowerConsumptionAfterStartup;
    public byte mAirConditionPercent;
    public byte mAirConditionPercentAfterCharging;
    public float mAverageConsumption;
    public byte mAverageOilUnit;
    public float mAveragePowerConsumptionAfterCharging;
    public byte mAveragePowerUnit;
    public float mChargingAndDischargingPower;
    public float mDrivePowerConsumptionAfterCharging;
    public float mDrivePowerConsumptionAfterStartup;
    public float mEnergyRecovery;
    public float[] mHistoryDiagnosticInformation;
    public float mInstantConsumption;
    public byte mInstantOilUnit;
    public byte mMileageUnit;
    public byte mOilConsMileUnit;
    public byte mOthersPercent;
    public byte mOthersPercentAfterCharging;
    public byte mPage;
    public float[] mReal_timeDiagnosticInformation;
    public byte mResetEleOil;
    public byte mResetOil;
    public byte mResetPage1;
    public byte mResetPage2;
    public byte mResetPage3;
    public byte mResetSpeed;
    public byte mSettingType;
    public byte mSpeedUnit;
    public float mTotalEleConsumptionAfterCharging;
    public float mTotalMileageAfterCharging;
    public float mTotalPowerConsumptionAfterCharging;
    public float mTotalPowerConsumptionAfterStartup;
    public byte mTrafficPercent;
    public byte mTrafficPercentAfterCharging;
    public float[] mTripA_HistoryTripConsumptions;
    public float[] mTripA_HistoryTripMileages;
    public float[] mTripB_HistoryRefuelConsumptions;
    public float[] mTripB_HistoryRefuelMileages;
    public float[] mTrip_HistoryOilConsumptions;
    public float[] mTrip_HistoryPowerConsumptions;
    public float mInstantOilConsumption = -1.0f;
    public String mInstantOilConsumption_title = "-1";
    public float mAverageOilConsumption = -1.0f;
    public String mAverageOilConsumption_title = "-1";
    public float mSingleAverageOilConsumption = -1.0f;
    public String mSingleAverageOilConsumption_title = "-1";
    public float mAveragePowerConsumption = -1.0f;
    public String mAveragePowerConsumption_title = "-1";
    public float mCurrentAverageOilConsumption = -1.0f;
    public String mCurrentAverageOilConsumption_title = "-1";
    public float mHistoryAverageOilConsumption = -1.0f;
    public String mHistoryAverageOilConsumption_title = "-1";
    public float mEleConsumptionPer100Km = -1.0f;
    public String mEleConsumptionPer100Km_title = "-1";
    public float mOilConsumptionPer100Km = -1.0f;
    public String mOilConsumptionPer100Km_title = "-1";
    public float mTotalOilConsumption = -1.0f;
    public String mTotalOilConsumption_title = "-1";
    public float mOilConsumptionMileage = -1.0f;
    public String mOilConsumptionMileage_title = "-1";
    public float mInstantSpeed = -1.0f;
    public String mInstantSpeed_title = "-1";
    public float mRotatingSpeed = -1.0f;
    public String mRotatingSpeed_title = "-1";
    public float mAverageSpeed = -1.0f;
    public String mAverageSpeed_title = "-1";
    public float mTotalCanDriverMileage = -1.0f;
    public String mTotalCanDriverMileage_title = "-1";
    public float mCanDriverMileage = -1.0f;
    public String mCanDriverMileage_title = "-1";
    public float mDistanceMileage = -1.0f;
    public String mDistanceMileage_title = "-1";
    public float mNoConsumeMileage = -1.0f;
    public String mNoConsumeMileage_title = "-1";
    public float mTotalMileage = -1.0f;
    public String mTotalMileage_title = "-1";
    public float mSubtotalMileage = -1.0f;
    public String mSubtotalMileage_title = "-1";
    public String mDriverTime = "-1";
    public String mDriverTime_title = "-1";
    public float mMaintainMileage = -1.0f;
    public String mMaintainMileage_title = "-1";
    public String mFuelRemaining = "-1";
    public String mFuelRemaining_title = "-1";
    public float mG_Monitor = -1.0f;
    public String mG_Monitor_title = "-1";
    public float mMotorMonitor = -1.0f;
    public String mMotorMonitor_title = "-1";
    public float mOutputVoltage = -1.0f;
    public String mOutputVoltage_title = "-1";
    public float mOutputFlow = -1.0f;
    public String mOutputFlow_title = "-1";
    public float mChargerOutputVoltage = -1.0f;
    public String mChargerOutputVoltage_title = "-1";
    public float mChargerOutputFlow = -1.0f;
    public String mChargerOutputFlow_title = "-1";
    public byte mStartStatus = -1;
    public String mStartStatus_title = "-1";
    public float mChargerTemp = -1.0f;
    public String mChargerTemp_title = "-1";
    public String mStartStopTime = "-1";
    public String mStartStopTime_title = "-1";
    public byte mOilLowWarning = -1;
    public String mOilLowWarning_title = "-1";
    public byte mBatteryVoltageWarning = -1;
    public String mBatteryVoltageWarning_title = "-1";
    public byte mCurrentMachineOil = -1;
    public String mCurrentMachineOil_title = "-1";
    public byte mEngineOilQuantity = -1;
    public String mEngineOilQuantity_title = "-1";
    public float mMachineOilPressure = -1.0f;
    public String mMachineOilPressure_title = "-1";
    public float mTurbochargingPressure = -1.0f;
    public String mTurbochargingPressure_title = "-1";
    public float mCoolantTemp = -1.0f;
    public String mCoolantTemp_title = "-1";
    public float mTransmissionTemp = -1.0f;
    public String mTransmissionTemp_title = "-1";
    public float mOilTemp = -1.0f;
    public String mOilTemp_title = "-1";
    public float mIntakeAirTemp = -1.0f;
    public String mIntakeAirTemp_title = "-1";
    public float mWaterTemp = -1.0f;
    public String mWaterTemp_title = "-1";
    public float mAirPress = -1.0f;
    public String mAirPress_title = "-1";
    public float mVacuumPressure = -1.0f;
    public String mVacuumPressure_title = "-1";
    public String mSlope = "-1";
    public String mSlope_title = "-1";
    public String mTorqueRatio = "-1";
    public String mTorqueRatio_title = "-1";
    public String mPitch = "-1";
    public String mPitch_title = "-1";
    public String mTilt = "-1";
    public String mTilt_title = "-1";
    public float mAltitude = -1.0f;
    public String mAltitude_title = "-1";
    public int mTrailer = -1;
    public String mTrailer_title = "-1";
    public float mPMInteriorAirIndex = -1.0f;
    public String mPMInteriorAirIndex_title = "-1";
    public byte mPMInteriorAirLevel = -1;
    public String mPMInteriorAirLevel_title = "-1";
    public float mPMOutsideAirIndex = -1.0f;
    public String mPMOutsideAirIndex_title = "-1";
    public byte mPMOutsideAirLevel = -1;
    public byte mCurrentHistoryAverageOilUnit = -1;
    public byte mTotalMileageUnit = -1;
    public byte mTripAMileageUnit = -1;
    public String mEnergyFlow = "-1";
    public String mEnergyRecoveryLevel = "-1";
    public String mTrafficPercent_title = "-1";
    public String mAirConditionPercent_title = "-1";
    public String mOthersPercent_title = "-1";
    public String mLeftRightTiltAngle = "-1";
    public String mLeftRightTiltAngle_title = "-1";
    public String mFrontRearTiltAngle = "-1";
    public String mFrontRearTiltAngle_title = "-1";
    public String mAverageConsumption_title = "-1";
    public String mInstantConsumption_title = "-1";
    public float mEnginePower = -1.0f;
    public String mEnginePower_title = "-1";
    public float mEngineTorque = -1.0f;
    public String mEngineTorque_title = "-1";
    public float mBatteryPower = -1.0f;
    public String mBatteryPower_title = "-1";
    public float mAirConditioningPower = -1.0f;
    public String mAirConditioningPower_title = "-1";
    public String mHybridCar = "-1";
    public String mHybridCar_title = "-1";
    public String mHybridMode = "-1";
    public String mHybridMode_title = "-1";
    public String mDriverMode = "-1";
    public String mDriverMode_title = "-1";
    public String mDriverTerrain = "-1";
    public String mDriverTerrain_title = "-1";
    public String mCarGear = "-1";
    public String mCarGear_title = "-1";
    public float mThrottleOpen = -1.0f;
    public String mThrottleOpen_title = "-1";
    public float mBrakeOpen = -1.0f;
    public String mBrakeOpen_title = "-1";
    public String mDifferentialLock = "-1";
    public String mDifferentialLock_title = "-1";
    public byte mSmallLamps = -1;
    public String mSmallLamps_title = "-1";
    public String mTripTitle1 = "-1";
    public float mCurrentMileage = -1.0f;
    public String mCurrentMileage_title = "-1";
    public String mFourWheelDrive = "-1";
    public String mFourWheelDrive_title = "-1";
    public String mAccelerate = "-1";
    public String mAccelerate_title = "-1";
    public float mFuelEfficiency = -1.0f;
    public String mFuelEfficiency_title = "-1";
    public float mFuelInjectionQuantity = -1.0f;
    public String mFuelInjectionQuantity_title = "-1";
    public String mRemainingPower = "-1";
    public String mRemainingPower_title = "-1";
    public byte mChargingGunStatus = -1;
    public String mChargingGunStatus_title = "-1";
    public String mRemainingChargingTime = "-1";
    public String mRemainingChargingTime_title = "-1";
    public String mOutsideTemp = "";
    public float mTripA_AverageOilConsumption = -1.0f;
    public float mTripA_AverageOilConsumption1 = -1.0f;
    public float mTripA_AverageOilConsumption2 = -1.0f;
    public float mTripA_AverageOilConsumption3 = -1.0f;
    public float mTripA_DriverMileage = -1.0f;
    public float mTripA_DriverMileage1 = -1.0f;
    public float mTripA_DriverMileage2 = -1.0f;
    public float mTripA_DriverMileage3 = -1.0f;
    public float mTripA_AverageSpeed = -1.0f;
    public float mTripA_TotalOilConsumption = -1.0f;
    public String mTripA_DriverTime = "-1";
    public float mTripA_AveragePowerConsumption = -1.0f;
    public float mTripA_TotalPowerConsumption = -1.0f;
    public float mTripA_TotalMileage = -1.0f;
    public float mTripB_AverageOilConsumption = -1.0f;
    public float mTripB_DriverMileage = -1.0f;
    public float mTripB_AverageSpeed = -1.0f;
    public float mTripB_TotalOilConsumption = -1.0f;
    public String mTripB_DriverTime = "-1";
    public String mTripTitle4 = "-1";
    public String mMotorWorkStatus = "-1";
    public String mMotorControlMode = "-1";
    public String mMotorStatus = "-1";
    public float mMotorPower = -1.0f;
    public String mChargingInfo = "-1";
    public float mInstantEleConsumption = -1.0f;
    public float mAverageEleConsumption = -1.0f;
    public float mCanDriverMileageEle = -1.0f;
    public float mMotorSpeed = -1.0f;
    public String mMotorTemp = "-1";
    public String mMotorControlTemp = "-1";
    public float mMotorCurrent = -1.0f;
    public float mMotorVoltage = -1.0f;
    public String mTripTitle5 = "-1";
    public float mTotalInsulationResistance = -1.0f;
    public String mBatteryVersion = "-1";
    public float mMaximumAllowableChargingVoltage = -1.0f;
    public float mMaximumAllowableChargingCurrent = -1.0f;
    public String mBatteryStatus = "-1";
    public String mBatteryControlMode = "-1";
    public String mBatteryS2Switch = "-1";
    public String mBatteryElectronicLock = "-1";
    public String mBatteryCPSignalDetection = "-1";
    public String mHighVoltageBatteryStatus = "-1";
    public String mBatteryLevel = "-1";
    public String mDischargeCapacity = "-1";
    public float mBatteryVoltage = -1.0f;
    public float mBatteryFlow = -65535.0f;
    public float mBatteryTemp = -1.0f;
    public String mBatterySoc = "-1";
    public String mBatterySoh = "-1";
    public float mBatteryHighVoltage = -1.0f;
    public float mBatteryLowVoltage = -1.0f;
    public float mBatteryHighTemp = -1.0f;
    public float mBatteryLowTemp = -1.0f;
    public String mBatteryWorkStatus = "-1";
    public String mFullyChargeTime = "-1";
    public String mEnergy = "-1";
    public float mBatteryOutputPower = -1.0f;
    public String mDisallowingDischargeReason = "-1";
    public String mDischargeStatus = "-1";
    public String mCCStatus = "-1";
    public String mReason1 = "-1";
    public String mReason2 = "-1";
    public String mTripTitle6 = "-1";
    public String mEPS = "-1";
    public String mABS = "-1";
    public String mDynamicSystem = "-1";
    public String mEngineCooling = "-1";

    public interface PowerUnit {
        public static final byte KM_KWH = 0;
        public static final byte KWH_100KM = 1;
    }

    public interface SettingType {
        public static final byte Page = 7;
        public static final byte ResetEleOil = 6;
        public static final byte ResetOil = 5;
        public static final byte ResetPage1 = 1;
        public static final byte ResetPage2 = 2;
        public static final byte ResetPage3 = 3;
        public static final byte ResetSpeed = 4;
    }

    public interface mileageUnit {
        public static final byte KM = 0;
        public static final byte MILE = 1;
    }

    public interface oilConsMileUnit {
        public static final byte L = 0;
        public static final byte gal = 1;
    }

    public interface oilUnit {
        public static final byte GAL_H = 7;
        public static final byte GAL_MILES = 8;
        public static final byte KM_L = 1;
        public static final byte LTR_H = 4;
        public static final byte L_100KM = 0;
        public static final byte L_H = 6;
        public static final byte MILES_GAL = 5;
        public static final byte MPG_UK = 2;
        public static final byte MPG_US = 3;
    }

    public interface speedUnit {
        public static final byte KM_H = 0;
        public static final byte MILE_H = 1;
    }

    public byte gemTotalMileageUnit() {
        return this.mTotalMileageUnit;
    }

    public float getChargerOutputFlow() {
        return this.mChargerOutputFlow;
    }

    public String getmABS() {
        return this.mABS;
    }

    public String getmAccelerate() {
        return this.mAccelerate;
    }

    public String getmAccelerate_title() {
        return this.mAccelerate_title;
    }

    public float getmAccessoryPowerConsumptionAfterCharging() {
        return this.mAccessoryPowerConsumptionAfterCharging;
    }

    public float getmAccessoryPowerConsumptionAfterStartup() {
        return this.mAccessoryPowerConsumptionAfterStartup;
    }

    public byte getmAirConditionPercent() {
        return this.mAirConditionPercent;
    }

    public String getmAirConditionPercent_title() {
        return this.mAirConditionPercent_title;
    }

    public float getmAirConditioningPower() {
        return this.mAirConditioningPower;
    }

    public String getmAirConditioningPower_title() {
        return this.mAirConditioningPower_title;
    }

    public float getmAirPress() {
        return this.mAirPress;
    }

    public String getmAirPress_title() {
        return this.mAirPress_title;
    }

    public float getmAltitude() {
        return this.mAltitude;
    }

    public String getmAltitude_title() {
        return this.mAltitude_title;
    }

    public float getmAverageConsumption() {
        return this.mAverageConsumption;
    }

    public String getmAverageConsumption_title() {
        return this.mAverageConsumption_title;
    }

    public float getmAverageEleConsumption() {
        return this.mAverageEleConsumption;
    }

    public float getmAverageOilConsumption() {
        return this.mAverageOilConsumption;
    }

    public String getmAverageOilConsumption_title() {
        return this.mAverageOilConsumption_title;
    }

    public byte getmAverageOilUnit() {
        return this.mAverageOilUnit;
    }

    public float getmAveragePowerConsumption() {
        return this.mAveragePowerConsumption;
    }

    public String getmAveragePowerConsumption_title() {
        return this.mAveragePowerConsumption_title;
    }

    public byte getmAveragePowerUnit() {
        return this.mAveragePowerUnit;
    }

    public float getmAverageSpeed() {
        return this.mAverageSpeed;
    }

    public String getmAverageSpeed_title() {
        return this.mAverageSpeed_title;
    }

    public String getmBatteryControlMode() {
        return this.mBatteryControlMode;
    }

    public float getmBatteryFlow() {
        return this.mBatteryFlow;
    }

    public float getmBatteryHighTemp() {
        return this.mBatteryHighTemp;
    }

    public float getmBatteryHighVoltage() {
        return this.mBatteryHighVoltage;
    }

    public String getmBatteryLevel() {
        return this.mBatteryLevel;
    }

    public float getmBatteryLowTemp() {
        return this.mBatteryLowTemp;
    }

    public float getmBatteryLowVoltage() {
        return this.mBatteryLowVoltage;
    }

    public float getmBatteryOutputPower() {
        return this.mBatteryOutputPower;
    }

    public float getmBatteryPower() {
        return this.mBatteryPower;
    }

    public String getmBatteryPower_title() {
        return this.mBatteryPower_title;
    }

    public String getmBatterySoc() {
        return this.mBatterySoc;
    }

    public String getmBatteryStatus() {
        return this.mBatteryStatus;
    }

    public String getmBatteryVersion() {
        return this.mBatteryVersion;
    }

    public float getmBatteryVoltage() {
        return this.mBatteryVoltage;
    }

    public byte getmBatteryVoltageWarning() {
        return this.mBatteryVoltageWarning;
    }

    public String getmBatteryVoltageWarning_title() {
        return this.mBatteryVoltageWarning_title;
    }

    public String getmBatteryWorkStatus() {
        return this.mBatteryWorkStatus;
    }

    public float getmBrakeOpen() {
        return this.mBrakeOpen;
    }

    public String getmBrakeOpen_title() {
        return this.mBrakeOpen_title;
    }

    public String getmCCStatus() {
        return this.mCCStatus;
    }

    public float getmCanDriverMileage() {
        return this.mCanDriverMileage;
    }

    public float getmCanDriverMileageEle() {
        return this.mCanDriverMileageEle;
    }

    public String getmCanDriverMileage_title() {
        return this.mCanDriverMileage_title;
    }

    public String getmCarGear() {
        return this.mCarGear;
    }

    public String getmCarGear_title() {
        return this.mCarGear_title;
    }

    public float getmChargerOutputFlow() {
        return this.mChargerOutputFlow;
    }

    public String getmChargerOutputFlow_title() {
        return this.mChargerOutputFlow_title;
    }

    public float getmChargerOutputVoltage() {
        return this.mChargerOutputVoltage;
    }

    public String getmChargerOutputVoltage_title() {
        return this.mChargerOutputVoltage_title;
    }

    public float getmChargerTemp() {
        return this.mChargerTemp;
    }

    public String getmChargerTemp_title() {
        return this.mChargerTemp_title;
    }

    public float getmChargingAndDischargingPower() {
        return this.mChargingAndDischargingPower;
    }

    public byte getmChargingGunStatus() {
        return this.mChargingGunStatus;
    }

    public String getmChargingGunStatus_title() {
        return this.mChargingGunStatus_title;
    }

    public String getmChargingInfo() {
        return this.mChargingInfo;
    }

    public float getmCoolantTemp() {
        return this.mCoolantTemp;
    }

    public String getmCoolantTemp_title() {
        return this.mCoolantTemp_title;
    }

    public float getmCurrentAverageOilConsumption() {
        return this.mCurrentAverageOilConsumption;
    }

    public String getmCurrentAverageOilConsumption_title() {
        return this.mCurrentAverageOilConsumption_title;
    }

    public byte getmCurrentHistoryAverageOilUnit() {
        return this.mCurrentHistoryAverageOilUnit;
    }

    public byte getmCurrentMachineOil() {
        return this.mCurrentMachineOil;
    }

    public String getmCurrentMachineOil_title() {
        return this.mCurrentMachineOil_title;
    }

    public float getmCurrentMileage() {
        return this.mCurrentMileage;
    }

    public String getmCurrentMileage_title() {
        return this.mCurrentMileage_title;
    }

    public String getmDifferentialLock() {
        return this.mDifferentialLock;
    }

    public String getmDifferentialLock_title() {
        return this.mDifferentialLock_title;
    }

    public String getmDisallowingDischargeReason() {
        return this.mDisallowingDischargeReason;
    }

    public String getmDischargeCapacity() {
        return this.mDischargeCapacity;
    }

    public String getmDischargeStatus() {
        return this.mDischargeStatus;
    }

    public float getmDistanceMileage() {
        return this.mDistanceMileage;
    }

    public String getmDistanceMileage_title() {
        return this.mDistanceMileage_title;
    }

    public float getmDrivePowerConsumptionAfterCharging() {
        return this.mDrivePowerConsumptionAfterCharging;
    }

    public float getmDrivePowerConsumptionAfterStartup() {
        return this.mDrivePowerConsumptionAfterStartup;
    }

    public String getmDriverMode() {
        return this.mDriverMode;
    }

    public String getmDriverMode_title() {
        return this.mDriverMode_title;
    }

    public String getmDriverTerrain() {
        return this.mDriverTerrain;
    }

    public String getmDriverTerrain_title() {
        return this.mDriverTerrain_title;
    }

    public String getmDriverTime() {
        return this.mDriverTime;
    }

    public String getmDriverTime_title() {
        return this.mDriverTime_title;
    }

    public String getmDynamicSystem() {
        return this.mDynamicSystem;
    }

    public String getmEPS() {
        return this.mEPS;
    }

    public float getmEleConsumptionPer100Km() {
        return this.mEleConsumptionPer100Km;
    }

    public String getmEleConsumptionPer100Km_title() {
        return this.mEleConsumptionPer100Km_title;
    }

    public String getmEnergy() {
        return this.mEnergy;
    }

    public String getmEnergyFlow() {
        return this.mEnergyFlow;
    }

    public float getmEnergyRecovery() {
        return this.mEnergyRecovery;
    }

    public String getmEnergyRecoveryLevel() {
        return this.mEnergyRecoveryLevel;
    }

    public String getmEngineCooling() {
        return this.mEngineCooling;
    }

    public byte getmEngineOilQuantity() {
        return this.mEngineOilQuantity;
    }

    public String getmEngineOilQuantity_title() {
        return this.mEngineOilQuantity_title;
    }

    public float getmEnginePower() {
        return this.mEnginePower;
    }

    public String getmEnginePower_title() {
        return this.mEnginePower_title;
    }

    public float getmEngineTorque() {
        return this.mEngineTorque;
    }

    public String getmEngineTorque_title() {
        return this.mEngineTorque_title;
    }

    public String getmFourWheelDrive() {
        return this.mFourWheelDrive;
    }

    public String getmFourWheelDrive_title() {
        return this.mFourWheelDrive_title;
    }

    public String getmFrontRearTiltAngle() {
        return this.mFrontRearTiltAngle;
    }

    public String getmFrontRearTiltAngle_title() {
        return this.mFrontRearTiltAngle_title;
    }

    public float getmFuelEfficiency() {
        return this.mFuelEfficiency;
    }

    public String getmFuelEfficiency_title() {
        return this.mFuelEfficiency_title;
    }

    public float getmFuelInjectionQuantity() {
        return this.mFuelInjectionQuantity;
    }

    public String getmFuelInjectionQuantity_title() {
        return this.mFuelInjectionQuantity_title;
    }

    public String getmFuelRemaining() {
        return this.mFuelRemaining;
    }

    public String getmFuelRemaining_title() {
        return this.mFuelRemaining_title;
    }

    public String getmFullyChargeTime() {
        return this.mFullyChargeTime;
    }

    public float getmG_Monitor() {
        return this.mG_Monitor;
    }

    public String getmG_Monitor_title() {
        return this.mG_Monitor_title;
    }

    public float getmG_Monvitor() {
        return this.mG_Monitor;
    }

    public float getmHistoryAverageOilConsumption() {
        return this.mHistoryAverageOilConsumption;
    }

    public String getmHistoryAverageOilConsumption_title() {
        return this.mHistoryAverageOilConsumption_title;
    }

    public String getmHybridCar() {
        return this.mHybridCar;
    }

    public String getmHybridCar_title() {
        return this.mHybridCar_title;
    }

    public String getmHybridMode() {
        return this.mHybridMode;
    }

    public String getmHybridMode_title() {
        return this.mHybridMode_title;
    }

    public float getmInstantConsumption() {
        return this.mInstantConsumption;
    }

    public String getmInstantConsumption_title() {
        return this.mInstantConsumption_title;
    }

    public float getmInstantEleConsumption() {
        return this.mInstantEleConsumption;
    }

    public float getmInstantOilConsumption() {
        return this.mInstantOilConsumption;
    }

    public String getmInstantOilConsumption_title() {
        return this.mInstantOilConsumption_title;
    }

    public byte getmInstantOilUnit() {
        return this.mInstantOilUnit;
    }

    public float getmInstantSpeed() {
        return this.mInstantSpeed;
    }

    public String getmInstantSpeed_title() {
        return this.mInstantSpeed_title;
    }

    public float getmIntakeAirTemp() {
        return this.mIntakeAirTemp;
    }

    public String getmIntakeAirTemp_title() {
        return this.mIntakeAirTemp_title;
    }

    public String getmLeftRightTiltAngle() {
        return this.mLeftRightTiltAngle;
    }

    public String getmLeftRightTiltAngle_title() {
        return this.mLeftRightTiltAngle_title;
    }

    public float getmMachineOilPressure() {
        return this.mMachineOilPressure;
    }

    public String getmMachineOilPressure_title() {
        return this.mMachineOilPressure_title;
    }

    public float getmMaintainMileage() {
        return this.mMaintainMileage;
    }

    public String getmMaintainMileage_title() {
        return this.mMaintainMileage_title;
    }

    public float getmMaximumAllowableChargingCurrent() {
        return this.mMaximumAllowableChargingCurrent;
    }

    public float getmMaximumAllowableChargingVoltage() {
        return this.mMaximumAllowableChargingVoltage;
    }

    public byte getmMileageUnit() {
        return this.mMileageUnit;
    }

    public String getmMotorControlMode() {
        return this.mMotorControlMode;
    }

    public String getmMotorControlTemp() {
        return this.mMotorControlTemp;
    }

    public float getmMotorCurrent() {
        return this.mMotorCurrent;
    }

    public float getmMotorMonitor() {
        return this.mMotorMonitor;
    }

    public String getmMotorMonitor_title() {
        return this.mMotorMonitor_title;
    }

    public float getmMotorPower() {
        return this.mMotorPower;
    }

    public float getmMotorSpeed() {
        return this.mMotorSpeed;
    }

    public String getmMotorStatus() {
        return this.mMotorStatus;
    }

    public String getmMotorTemp() {
        return this.mMotorTemp;
    }

    public float getmMotorVoltage() {
        return this.mMotorVoltage;
    }

    public String getmMotorWorkStatus() {
        return this.mMotorWorkStatus;
    }

    public float getmNoConsumeMileage() {
        return this.mNoConsumeMileage;
    }

    public String getmNoConsumeMileage_title() {
        return this.mNoConsumeMileage_title;
    }

    public byte getmOilConsMileUnit() {
        return this.mOilConsMileUnit;
    }

    public float getmOilConsumptionMileage() {
        return this.mOilConsumptionMileage;
    }

    public String getmOilConsumptionMileage_title() {
        return this.mOilConsumptionMileage_title;
    }

    public float getmOilConsumptionPer100Km() {
        return this.mOilConsumptionPer100Km;
    }

    public String getmOilConsumptionPer100Km_title() {
        return this.mOilConsumptionPer100Km_title;
    }

    public byte getmOilLowWarning() {
        return this.mOilLowWarning;
    }

    public String getmOilLowWarning_title() {
        return this.mOilLowWarning_title;
    }

    public float getmOilTemp() {
        return this.mOilTemp;
    }

    public String getmOilTemp_title() {
        return this.mOilTemp_title;
    }

    public byte getmOthersPercent() {
        return this.mOthersPercent;
    }

    public String getmOthersPercent_title() {
        return this.mOthersPercent_title;
    }

    public float getmOutputFlow() {
        return this.mOutputFlow;
    }

    public String getmOutputFlow_title() {
        return this.mOutputFlow_title;
    }

    public float getmOutputVoltage() {
        return this.mOutputVoltage;
    }

    public String getmOutputVoltage_title() {
        return this.mOutputVoltage_title;
    }

    public String getmOutsideTemp() {
        return this.mOutsideTemp;
    }

    public float getmPMInteriorAirIndex() {
        return this.mPMInteriorAirIndex;
    }

    public String getmPMInteriorAirIndex_title() {
        return this.mPMInteriorAirIndex_title;
    }

    public byte getmPMInteriorAirLevel() {
        return this.mPMInteriorAirLevel;
    }

    public String getmPMInteriorAirLevel_title() {
        return this.mPMInteriorAirLevel_title;
    }

    public float getmPMOutsideAirIndex() {
        return this.mPMOutsideAirIndex;
    }

    public String getmPMOutsideAirIndex_title() {
        return this.mPMOutsideAirIndex_title;
    }

    public byte getmPMOutsideAirLevel() {
        return this.mPMOutsideAirLevel;
    }

    public byte getmPage() {
        return this.mPage;
    }

    public String getmPitch() {
        return this.mPitch;
    }

    public String getmPitch_title() {
        return this.mPitch_title;
    }

    public String getmReason1() {
        return this.mReason1;
    }

    public String getmReason2() {
        return this.mReason2;
    }

    public String getmRemainingChargingTime() {
        return this.mRemainingChargingTime;
    }

    public String getmRemainingChargingTime_title() {
        return this.mRemainingChargingTime_title;
    }

    public String getmRemainingPower() {
        return this.mRemainingPower;
    }

    public String getmRemainingPower_title() {
        return this.mRemainingPower_title;
    }

    public byte getmResetEleOil() {
        return this.mResetEleOil;
    }

    public byte getmResetOil() {
        return this.mResetOil;
    }

    public byte getmResetPage1() {
        return this.mResetPage1;
    }

    public byte getmResetPage2() {
        return this.mResetPage2;
    }

    public byte getmResetPage3() {
        return this.mResetPage3;
    }

    public byte getmResetSpeed() {
        return this.mResetSpeed;
    }

    public float getmRotatingSpeed() {
        return this.mRotatingSpeed;
    }

    public String getmRotatingSpeed_title() {
        return this.mRotatingSpeed_title;
    }

    public byte getmSettingType() {
        return this.mSettingType;
    }

    public float getmSingleAverageOilConsumption() {
        return this.mSingleAverageOilConsumption;
    }

    public String getmSingleAverageOilConsumption_title() {
        return this.mSingleAverageOilConsumption_title;
    }

    public String getmSlope() {
        return this.mSlope;
    }

    public String getmSlope_title() {
        return this.mSlope_title;
    }

    public byte getmSmallLamps() {
        return this.mSmallLamps;
    }

    public String getmSmallLamps_title() {
        return this.mSmallLamps_title;
    }

    public byte getmSpeedUnit() {
        return this.mSpeedUnit;
    }

    public byte getmStartStatus() {
        return this.mStartStatus;
    }

    public String getmStartStatus_title() {
        return this.mStartStatus_title;
    }

    public String getmStartStopTime() {
        return this.mStartStopTime;
    }

    public String getmStartStopTime_title() {
        return this.mStartStopTime_title;
    }

    public float getmSubtotalMileage() {
        return this.mSubtotalMileage;
    }

    public String getmSubtotalMileage_title() {
        return this.mSubtotalMileage_title;
    }

    public float getmThrottleOpen() {
        return this.mThrottleOpen;
    }

    public String getmThrottleOpen_title() {
        return this.mThrottleOpen_title;
    }

    public String getmTilt() {
        return this.mTilt;
    }

    public String getmTilt_title() {
        return this.mTilt_title;
    }

    public String getmTorqueRatio() {
        return this.mTorqueRatio;
    }

    public String getmTorqueRatio_title() {
        return this.mTorqueRatio_title;
    }

    public float getmTotalCanDriverMileage() {
        return this.mTotalCanDriverMileage;
    }

    public String getmTotalCanDriverMileage_title() {
        return this.mTotalCanDriverMileage_title;
    }

    public float getmTotalInsulationResistance() {
        return this.mTotalInsulationResistance;
    }

    public float getmTotalMileage() {
        return this.mTotalMileage;
    }

    public byte getmTotalMileageUnit() {
        return this.mTotalMileageUnit;
    }

    public String getmTotalMileage_title() {
        return this.mTotalMileage_title;
    }

    public float getmTotalOilConsumption() {
        return this.mTotalOilConsumption;
    }

    public String getmTotalOilConsumption_title() {
        return this.mTotalOilConsumption_title;
    }

    public float getmTotalPowerConsumptionAfterCharging() {
        return this.mTotalPowerConsumptionAfterCharging;
    }

    public float getmTotalPowerConsumptionAfterStartup() {
        return this.mTotalPowerConsumptionAfterStartup;
    }

    public byte getmTrafficPercent() {
        return this.mTrafficPercent;
    }

    public String getmTrafficPercent_title() {
        return this.mTrafficPercent_title;
    }

    public int getmTrailer() {
        return this.mTrailer;
    }

    public String getmTrailer_title() {
        return this.mTrailer_title;
    }

    public float getmTransmissionTemp() {
        return this.mTransmissionTemp;
    }

    public String getmTransmissionTemp_title() {
        return this.mTransmissionTemp_title;
    }

    public byte getmTripAMileageUnit() {
        return this.mTripAMileageUnit;
    }

    public float getmTripA_AverageOilConsumption() {
        return this.mTripA_AverageOilConsumption;
    }

    public float getmTripA_AverageOilConsumption1() {
        return this.mTripA_AverageOilConsumption1;
    }

    public float getmTripA_AverageOilConsumption2() {
        return this.mTripA_AverageOilConsumption2;
    }

    public float getmTripA_AverageOilConsumption3() {
        return this.mTripA_AverageOilConsumption3;
    }

    public float getmTripA_AveragePowerConsumption() {
        return this.mTripA_AveragePowerConsumption;
    }

    public float getmTripA_AverageSpeed() {
        return this.mTripA_AverageSpeed;
    }

    public float getmTripA_DriverMileage() {
        return this.mTripA_DriverMileage;
    }

    public float getmTripA_DriverMileage1() {
        return this.mTripA_DriverMileage1;
    }

    public float getmTripA_DriverMileage2() {
        return this.mTripA_DriverMileage2;
    }

    public float getmTripA_DriverMileage3() {
        return this.mTripA_DriverMileage3;
    }

    public String getmTripA_DriverTime() {
        return this.mTripA_DriverTime;
    }

    public float getmTripA_TotalMileage() {
        return this.mTripA_TotalMileage;
    }

    public float getmTripA_TotalOilConsumption() {
        return this.mTripA_TotalOilConsumption;
    }

    public float getmTripA_TotalPowerConsumption() {
        return this.mTripA_TotalPowerConsumption;
    }

    public float getmTripB_AverageOilConsumption() {
        return this.mTripB_AverageOilConsumption;
    }

    public float getmTripB_AverageSpeed() {
        return this.mTripB_AverageSpeed;
    }

    public float getmTripB_DriverMileage() {
        return this.mTripB_DriverMileage;
    }

    public String getmTripB_DriverTime() {
        return this.mTripB_DriverTime;
    }

    public float getmTripB_TotalOilConsumption() {
        return this.mTripB_TotalOilConsumption;
    }

    public String getmTripTitle1() {
        return this.mTripTitle1;
    }

    public float getmTurbochargingPressure() {
        return this.mTurbochargingPressure;
    }

    public String getmTurbochargingPressure_title() {
        return this.mTurbochargingPressure_title;
    }

    public float getmVacuumPressure() {
        return this.mVacuumPressure;
    }

    public String getmVacuumPressure_title() {
        return this.mVacuumPressure_title;
    }

    public float getmWaterTemp() {
        return this.mWaterTemp;
    }

    public String getmWaterTemp_title() {
        return this.mWaterTemp_title;
    }
}
