package com.nwd.can.sdk.data.define;

import android.os.Build;

/* loaded from: classes.dex */
public class CanConfig {
    public static final String ACTION_CARTYPE_CHANGED = "com.nwd.can.ACTION_CARTYPE_CHANGED";
    public static final String CANFACTORY_CARBAND_CARTYPE_COMMON = "carband_cartype_common";
    public static final String CANFACTORY_CARTYPE_COMMON = "cartype_no_canbus";
    public static int CAR_UI_TYPE_COMMON = 0;
    public static int CAR_UI_TYPE_FOCUS = 1;
    public static int CAR_UI_TYPE_NON_FOCUS = 2;
    public static final int DEFAULT_CAR_TYPE_CMD = -1;
    public static final String DEVICE_MODULE_AC_PANEL = "module_ac_panel";
    public static final String DEVICE_MODULE_NO = "module_no";
    public static final String DEVICE_MODULE_ODB_360 = "module_obd_360";
    public static final String DEVICE_TYPE_NO_CAN = "devicetype_no_can";
    public static final String DEVICE_TYPE_TPMS = "devicetype_tpms";
    public static final String DEVICE_TYPE_WITH_CAN = "devicetype_with_can";
    public static final String VALUE_DEFAULT_CAN_MANAGER_CLASSNAME = "com.nwd.can.service.impl.carcase.wellcome.impl.WellcomeManager";
    public String carBandKey = CANFACTORY_CARBAND_CARTYPE_COMMON;
    public String carBandId = "";
    public String carBandName = "";
    public String carTypeKey = CANFACTORY_CARBAND_CARTYPE_COMMON;
    public String carTypeId = "";
    public String carTypeName = "";
    public String carYearId = "";
    public String carYearKey = "";
    public String carYearName = "";
    public String carVersionId = "";
    public String carVersionKey = "";
    public String carversionName = "";
    public String canProviderId = "";
    public String canProviderKey = "";
    public String canProviderName = "";
    public String carVersionCode = "";
    public int carTypeCmd = -1;
    public String canUartBitrate = "38400";
    public String canManagerClassName = VALUE_DEFAULT_CAN_MANAGER_CLASSNAME;
    public Boolean isCommonCarType = true;
    public Boolean hasAir = false;
    public Boolean hasCarRadio = false;
    public Boolean hasVerticalSystem = false;
    public Boolean hasReverseControlSystem = false;
    public Boolean isCustomerizedView = false;
    public Boolean isAcPanelRemove = false;
    public String currentAcType = "0";
    public String localeLanguage = "zh_CN";
    public String deviceTypeKey = "";
    public String deviceTypeName = "";
    public String moduleKey = "";
    public String moduleName = "";
    public String providerKey = "";
    public String providerName = "";
    public String deviceManagerClassName = "";
    public String ttys5DeviceTypeKey = "";
    public String ttys5DeviceTypeName = "";
    public String ttys5ModuleKey = "";
    public String ttys5ModuleName = "";
    public String ttys5ProviderKey = "";
    public String ttys5ProviderName = "";
    public String ttys5DeviceManagerClassName = "";
    public int ttys5ModelCmd = -1;
    public String ttys5ModelKey = "";
    public String ttys5ModelName = "";
    public boolean isChangeDeviceType = false;
    public boolean isDeviceAcControl = false;

    public static class BAND_ID {
        public static final String BAND_ID_VOLKSWAGEN = "canfactory_carband_volkswagen";
    }

    public String getCanProviderKey() {
        String str = this.canProviderKey;
        return str == null ? "" : str;
    }

    public String getCanProviderName() {
        String str = this.canProviderName;
        return str == null ? "" : str;
    }

    public int getCarTypeCmd() {
        return this.carTypeCmd;
    }

    public String getCarVersionCode() {
        String str = this.carVersionCode;
        return str == null ? "" : str;
    }

    public String getCarVersionKey() {
        String str = this.carVersionKey;
        return str == null ? "" : str;
    }

    public int getTtys5ModelCmd() {
        return this.ttys5ModelCmd;
    }

    public boolean isMcuUart() {
        String str = Build.DISPLAY;
        return str != null && str.contains("K5001");
    }
}
