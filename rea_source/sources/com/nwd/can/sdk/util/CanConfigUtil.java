package com.nwd.can.sdk.util;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.JsonParser;
import com.nwd.can.sdk.data.define.CanConfig;
import com.nwd.can.sdk.data.define.CanDefine;
import com.nwd.can.sdk.data.define.CanSettingTableKey;
import com.nwd.factory.BackcarSettingUtil;
import com.nwd.factory.FeatureSettingUtil;

/* loaded from: classes.dex */
public class CanConfigUtil {
    public static boolean getAcPanelSwitch(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.AirConfig.CONFIG_AC_PANEL_SWITCH) == 1;
    }

    public static float getAcTempOffset(Context context) {
        return CanSettingTableKey.getFloatValue(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_AC_TEMP_OFFSET);
    }

    public static boolean getAirSwitch(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.AirConfig.CONFIG_AIR_SWITCH) == 1;
    }

    public static boolean getAirTempReverse(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.AirConfig.CONFIG_AIR_TEMP_REVERSE) == 1;
    }

    public static boolean getAirTempUnitFahrenheit(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.AirConfig.CONFIG_AIR_TEMP_UNIT_FAHRENHEIT) == 1;
    }

    public static boolean getAndroidKeyEnable(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.NWD_ENABLE_ANDROID_KEY, 0) == 1;
    }

    public static int getAppParamJoin(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_APP_PARAM_JOIN);
    }

    public static boolean getBackCarDisable(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.BackCar.BACK_CAR_DISABLE) == 1;
    }

    public static final boolean getBackCarRadarEnable(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.RadarConfig.CONFIG_BACK_RADAR_SWITCH) == 1;
    }

    public static final boolean getBackcarTrackSwitch(Context context) {
        return BackcarSettingUtil.getBackcarTrackSwitch(context) == 1;
    }

    public static boolean getBigAirViewSwitch(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.AirConfig.CONFIG_BIG_AIR_VIEW_SWITCH) == 1;
    }

    public static boolean getBigCarDoorShow(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.DoorConfig.CONFIG_DOOR_BIG_SHOW) == 1;
    }

    public static boolean getCameraRightSwitch(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.CameraConfig.CONFIG_RIGHT_CAMERA_SWITCH) == 1;
    }

    public static int getCanAmpGain(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_CAN_AMP_GAIN, -1);
    }

    public static int getCanAppCode(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_CAN_APP_CODE);
    }

    public static String getCanAppInfo(Context context) {
        String stringValue = CanSettingTableKey.getStringValue(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_CAN_APP_INFO);
        return stringValue == null ? "" : stringValue;
    }

    public static String getCanAppVersion(Context context) {
        String stringValue = CanSettingTableKey.getStringValue(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_CAN_APP_VERSION);
        return stringValue == null ? "" : stringValue;
    }

    public static String getCanBoxInfo(Context context) {
        String stringValue = CanSettingTableKey.getStringValue(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_CAN_BOX_INFO);
        return stringValue == null ? "" : stringValue;
    }

    public static String getCanBoxVersion(Context context) {
        String stringValue = CanSettingTableKey.getStringValue(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_CAN_BOX_VERSION);
        return stringValue == null ? "" : stringValue;
    }

    public static boolean getCanFloatMenuLauncherEntry(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_CAN_FLOAT_MENU_LAUNCHER_ENTRY) == 1;
    }

    public static int getCanMaxVolume(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_CAN_AMP_MAX_VOLUME);
    }

    public static final String getCanProviderKey(Context context) {
        String stringValue = CanSettingTableKey.getStringValue(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_CAN_PROVIDER_KEY);
        return stringValue == null ? "" : stringValue;
    }

    public static boolean getCanUpgradeView(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_CAN_UPGRADE_VIEW) == 1;
    }

    public static boolean getCanVolumeSeekbarEnable(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_USE_CAN_AMP_VOLUME_SEEKBAR_ENABLE) == 1;
    }

    public static boolean getCarBackDoorReverse(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.DoorConfig.CONFIG_BACK_DOOR_NEED_REVERSE) == 1;
    }

    public static boolean getCarDoorNotShow(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.DoorConfig.CONFIG_DOOR_NOT_SHOW) == 1;
    }

    public static boolean getCarDoorShowAlways(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.DoorConfig.CONFIG_DOOR_SHOW_ALWAYS) == 1;
    }

    public static boolean getCarFrontDoorReverse(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.DoorConfig.CONFIG_FRONT_DOOR_NEED_REVERSE) == 1;
    }

    public static boolean getCarTimeNotSync(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_CAR_TIME_NOYSYNC_SWITCH) == 1;
    }

    public static final String getCarVersionCode(Context context) {
        String stringValue = CanSettingTableKey.getStringValue(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_CAR_VERSION_CODE);
        return stringValue == null ? "" : stringValue;
    }

    public static final String getCarVersionKey(Context context) {
        String stringValue = CanSettingTableKey.getStringValue(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_CAN_CARVERSION_KEY);
        return stringValue == null ? "" : stringValue;
    }

    public static int getCartypeTime(Context context) {
        int intValue = CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_SET_CARTYPE_TIME);
        if (intValue > 5) {
            return 5;
        }
        return intValue;
    }

    public static CanConfig getConfigFromDb(Context context) {
        if (context == null) {
            return new CanConfig();
        }
        String stringValue = CanSettingTableKey.getStringValue(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_CARTYPE);
        CanConfig canConfig = new CanConfig();
        if (TextUtils.isEmpty(stringValue)) {
            return canConfig;
        }
        try {
            return (CanConfig) new Gson().fromJson(new JsonParser().parse(stringValue), CanConfig.class);
        } catch (Exception e) {
            e.printStackTrace();
            return canConfig;
        }
    }

    public static String getCurrentCarMode(Context context) {
        String stringValue = CanSettingTableKey.getStringValue(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_CURRENT_CAR_MODE);
        return stringValue == null ? "" : stringValue;
    }

    public static boolean getDoubleLightSwitch(Context context) {
        return context != null && CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.CameraConfig.CONFIG_DOUBLE_LIGHT_SWITCH) == 1;
    }

    public static String getElementHeadNameKey(Context context) {
        return CanSettingTableKey.getStringValue(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_HEAD_MENUS_NAME_KEY);
    }

    public static int getErrorLogCount(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_WARNING_COUNT);
    }

    public static boolean getExistWeiwei(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_EXIST_WEIWEI_SERVICE) == 1;
    }

    public static int getFixGainVolume(Context context) {
        int intValue = CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_FIX_GAIN_VOLUME);
        if (intValue == 0) {
            return 10;
        }
        return intValue;
    }

    public static boolean getForwardTrackSwitch(Context context) {
        return getFrontSwcAngleRequestEnable(context) && CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.BackCar.FORWARD_TRACK_SWITCH) == 1;
    }

    public static int getFrontRadar360WarnningLevel(Context context) {
        int intValue = CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.RadarConfig.CONFIG_FRONT_RADAR_360_WARNNING_LEVEL);
        if (intValue == 0) {
            return 2;
        }
        return intValue;
    }

    public static boolean getFrontRadar360WarnningSwitchEnable(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), "front_radar_360_warnning_switch") == 1;
    }

    public static boolean getFrontSwcAngleRequestEnable(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_FRONT_ANGLE_REQUEST_ENABLE) == 1;
    }

    public static int getGPSSpeedRange(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_GPS_SPEED_RANGE);
    }

    public static boolean getHideCanBackRadar4Out(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.RadarConfig.CONFIG_HIDE_BACKCAR_RADAR_VIEW_OUT) == 1;
    }

    public static boolean getHideCanDoor4Out(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.DoorConfig.CONFIG_HIDE_DOOR_VIEW_OUT) == 1;
    }

    public static boolean getHideCanRadarWarning4Out(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.RadarConfig.CONFIG_HIDE_WARNNING_RADAR_VIEW_OUT) == 1;
    }

    public static String getHideHeadKey(Context context) {
        return CanSettingTableKey.getStringValue(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_HIDE_HEAD_KEY);
    }

    public static boolean getIsDispayCanFloatMenu(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_CAN_FLOAT_MENU_DISPLAY) == 1;
    }

    public static boolean getLeftTurnLightSwitch(Context context) {
        return context != null && CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.CameraConfig.CONFIG_LEFT_TURN_LIGHT_SWITCH) == 1;
    }

    public static boolean getLockSwitchEnable(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_LOCK_SWITCH) == 1;
    }

    public static int getLogTime(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_LOG_TIME);
    }

    public static boolean getOpenAllCarFunctions(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_OPEN_ALL_CAR_FUNCTIONS) == 1;
    }

    public static boolean getOriginalLeftOrRightCamera(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.CameraConfig.CONFIG_ORIGINAL_LEFT_OR_RIGHT_CAMERA) == 1;
    }

    public static boolean getOutTempNotDisplay(Context context) {
        return context != null && CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_CAR_OUTTEMP_NOTDISPLAY_SWITCH) == 1;
    }

    public static int getRadarCarModel(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.RadarConfig.CONFIG_RADAR_CAR_MODEL);
    }

    public static boolean getRadarOnRightEnable(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.RadarConfig.CONFIG_RADAR_ON_RIGHT) == 1;
    }

    public static int getReversingRadarArea(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.RadarConfig.CONFIG_REVERSING_RADAR_AREA);
    }

    public static boolean getRightCameraMirror(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.CameraConfig.CONFIG_RIGHT_CAMERA_MIRROR) == 1;
    }

    public static boolean getRightTurnLightSwitch(Context context) {
        return context != null && CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.CameraConfig.CONFIG_RIGHT_TURN_LIGHT_SWITCH) == 1;
    }

    public static final boolean getRunningRadarEnable(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.RadarConfig.CONFIG_RUN_RADAR_SWITCH) == 1;
    }

    public static int getScreenStartTime(Context context) {
        int intValue = CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_SCREEN_START_TIME);
        if (intValue == 0) {
            return 30000;
        }
        return intValue * 30 * 1000;
    }

    public static boolean getShieldedCarDoor(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_SHIELDED_CAR_DOOR) == 1;
    }

    public static boolean getShieldedEngineCover(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_SHIELDED_ENGINE_COVER) == 1;
    }

    public static boolean getSingleZoneAirSwitch(Context context) {
        return context != null && CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.AirConfig.CONFIG_SINGLE_AIR_SWITCH) == 1;
    }

    public static int getSpeedSource(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_SPEED_SOURCE);
    }

    public static boolean getSwapUpAndDownButtons(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_SWAP_UP_AND_DOWN_BUTTONS) == 1;
    }

    public static boolean getSwcAngleFromCommon(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_ANGLE_FROM_COMMON) == 1;
    }

    public static int getSwcAngleRangeOffset(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_ANGLE_RANGE_OFFSET, 0);
    }

    public static final boolean getTrackLineReverse(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.BackCar.TRACK_LINE_REVERSE) == 1;
    }

    public static boolean getTurnLightRevese(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.CameraConfig.CONFIG_TURN_LIGHT_REVESE) == 1;
    }

    public static String getUpgradeChannel(Context context) {
        String stringValue = CanSettingTableKey.getStringValue(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_UPGRADE_CHANNEL);
        return TextUtils.isEmpty(stringValue) ? "nwd-car" : stringValue;
    }

    public static boolean getUseCanVolume(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_USE_CAN_AMP_VOLUME) == 1;
    }

    public static boolean getVoiceSwitchEnable(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_VOICE_SWITCH) == 1;
    }

    public static boolean getWarnningTitleEnable(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.BackCar.FUN_ENABLE_WARNNING_TITLE) == 1;
    }

    public static String getWirelessMatchState(Context context) {
        return CanSettingTableKey.getStringValue(context.getContentResolver(), CanSettingTableKey.RadarConfig.CONFIG_WIRELESS_RADAR_MATCH_STATE);
    }

    public static int getWirelessRadar360WarnningDistance(Context context) {
        return (CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.RadarConfig.CONFIG_WIRELESS_RADAR_360_WARNNING_DISTANCE) + 1) * 50;
    }

    public static int getWirelessRadar360WarnningDistanceIndex(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.RadarConfig.CONFIG_WIRELESS_RADAR_360_WARNNING_DISTANCE);
    }

    public static boolean getWirelessRadarAuto360SwitchEnable(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.RadarConfig.CONFIG_WIRELESS_RADAR_AUTO_360_SWITCH) == 1;
    }

    public static boolean getWirelessRadarWarnningSoundSwitchEnable(Context context) {
        return CanSettingTableKey.getIntValue(context.getContentResolver(), CanSettingTableKey.RadarConfig.CONFIG_WIRELESS_RADAR_WARNNING_SOUND_SWITCH) == 1;
    }

    public static void resetCarConfig(Context context) {
        setBackcarRadar(context, false);
        setRunningRadarEnable(context, false);
        setTrackLineReverse(context, false);
        setBackcarTrackSwitch(context, true);
        setCarDoorShowAlways(context, false);
        setCarDoorNotShow(context, false);
        setBigCarDoorShow(context, false);
        setCarFrontDoorReverse(context, false);
        setCarBackDoorReverse(context, false);
        setWarnningTitleEnable(context, true);
        setRightCameraMirror(context, false);
        setTurnLightRevese(context, false);
        setOriginalLeftOrRightCamera(context, false);
        setLockSwitchEnable(context, false);
        setFrontRadar360WarnningSwitchEnable(context, false);
        setIsDispayCanFloatMenu(context, true);
        setCanFloatMenuLauncherEntry(context, false);
        setCameraRightSwitch(context, true);
        setAirTempReverse(context, false);
        setAirTempUnitFahrenheit(context, false);
        setAirSwitch(context, true);
        setBigAirViewSwitch(context, false);
        setSingleZoneAirSwitch(context, false);
        setOutTempNotDisplay(context, false);
        setAcPanelSwitch(context, false);
        setCarTimeNotSync(context, false);
        setRadarOnRightEnable(context, false);
        setCartypeTime(context, 5);
        setScreenStartTime(context, 1);
        setSwapUpAndDownButtons(context, false);
        setShieldedEngineCover(context, false);
        setShieldedCarDoor(context, false);
        setOpenAllCarFunctions(context, true);
        setSwcAngleRangeOffset(context, 0);
        setFrontSwcAngleRequestEnable(context, true);
        setRadarCarModel(context, -1);
        setReversingRadarArea(context, -1);
        setBackCarDisable(context, false);
        setAcTempOffset(context, 0.0f);
        setSpeedSource(context, 0);
        if (FeatureSettingUtil.isFeatureOn(context, 16)) {
            setLeftTurnLightSwitch(context, true);
            setRightTurnLightSwitch(context, true);
            setDoubleLightSwitch(context, true);
        } else {
            setLeftTurnLightSwitch(context, false);
            setRightTurnLightSwitch(context, false);
            setDoubleLightSwitch(context, false);
        }
    }

    public static final void setAcPanelSwitch(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.AirConfig.CONFIG_AC_PANEL_SWITCH, z ? 1 : 0);
    }

    public static void setAcTempOffset(Context context, float f) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_AC_TEMP_OFFSET, f);
    }

    public static final void setAirSwitch(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.AirConfig.CONFIG_AIR_SWITCH, z ? 1 : 0);
    }

    public static final void setAirTempReverse(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.AirConfig.CONFIG_AIR_TEMP_REVERSE, z ? 1 : 0);
    }

    public static final void setAirTempUnitFahrenheit(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.AirConfig.CONFIG_AIR_TEMP_UNIT_FAHRENHEIT, z ? 1 : 0);
    }

    public static void setAndroidKeyEnable(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.NWD_ENABLE_ANDROID_KEY, z ? 1 : 0);
    }

    public static void setAppParamJoin(Context context, int i) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_APP_PARAM_JOIN, i);
    }

    public static final void setBackCarDisable(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.BackCar.BACK_CAR_DISABLE, z ? 1 : 0);
    }

    public static final void setBackcarCanControl(Context context, boolean z) {
        BackcarSettingUtil.setBackcarCanControl(context, z ? 1 : 0);
    }

    public static final void setBackcarRadar(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.RadarConfig.CONFIG_BACK_RADAR_SWITCH, z ? 1 : 0);
    }

    public static final void setBackcarTrackSwitch(Context context, boolean z) {
        BackcarSettingUtil.setBackcarTrackSwitchNew(context, z ? 1 : 0);
    }

    public static final void setBigAirViewSwitch(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.AirConfig.CONFIG_BIG_AIR_VIEW_SWITCH, z ? 1 : 0);
    }

    public static final void setBigCarDoorShow(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.DoorConfig.CONFIG_DOOR_BIG_SHOW, z ? 1 : 0);
    }

    public static final void setCameraRightSwitch(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.CameraConfig.CONFIG_RIGHT_CAMERA_SWITCH, z ? 1 : 0);
    }

    public static void setCanAmpGain(Context context, int i) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_CAN_AMP_GAIN, i);
    }

    public static final void setCanFloatMenuLauncherEntry(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_CAN_FLOAT_MENU_LAUNCHER_ENTRY, z ? 1 : 0);
    }

    public static final void setCanUpgradeView(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_CAN_UPGRADE_VIEW, z ? 1 : 0);
    }

    public static final void setCarBackDoorReverse(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.DoorConfig.CONFIG_BACK_DOOR_NEED_REVERSE, z ? 1 : 0);
    }

    public static final void setCarDoorNotShow(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.DoorConfig.CONFIG_DOOR_NOT_SHOW, z ? 1 : 0);
    }

    public static final void setCarDoorShowAlways(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.DoorConfig.CONFIG_DOOR_SHOW_ALWAYS, z ? 1 : 0);
    }

    public static final void setCarFrontDoorReverse(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.DoorConfig.CONFIG_FRONT_DOOR_NEED_REVERSE, z ? 1 : 0);
    }

    public static final void setCarTimeNotSync(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_CAR_TIME_NOYSYNC_SWITCH, z ? 1 : 0);
    }

    public static void setCartypeTime(Context context, int i) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_SET_CARTYPE_TIME, i);
        context.sendBroadcast(new Intent(CanDefine.ACTION_CARTYPE_TIME_CHANGE));
    }

    public static void setConfigFromDb(Context context, String str) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_CARTYPE, str);
    }

    public static final void setDoubleLightSwitch(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.CameraConfig.CONFIG_DOUBLE_LIGHT_SWITCH, z ? 1 : 0);
    }

    public static final void setErrorLogCount(Context context, int i) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_WARNING_COUNT, i);
    }

    public static final void setExistWeiwei(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_EXIST_WEIWEI_SERVICE, z ? 1 : 0);
    }

    public static final void setFixGainVolume(Context context, int i) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_FIX_GAIN_VOLUME, i);
    }

    public static final void setForwardTrackSwitch(Context context, boolean z) {
        ALog.print("trackSwitch------->" + z);
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.BackCar.FORWARD_TRACK_SWITCH, z ? 1 : 0);
        context.sendBroadcast(new Intent(CanDefine.ACTION_FORWARD_TRACK_SWITCH_CHANGE));
    }

    public static final void setFrontRadar360WarnningSwitchEnable(Context context, boolean z) {
        if (z) {
            setRunningRadarEnable(context, false);
        }
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), "front_radar_360_warnning_switch", z ? 1 : 0);
    }

    public static final void setFrontRadar360WarnningSwitchLevel(Context context, int i) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.RadarConfig.CONFIG_FRONT_RADAR_360_WARNNING_LEVEL, i);
    }

    public static void setFrontSwcAngleRequestEnable(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_FRONT_ANGLE_REQUEST_ENABLE, z ? 1 : 0);
    }

    public static final void setGPSSpeedRange(Context context, int i) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_GPS_SPEED_RANGE, i);
    }

    public static final void setHideCanBackRadar4Out(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.RadarConfig.CONFIG_HIDE_BACKCAR_RADAR_VIEW_OUT, z ? 1 : 0);
    }

    public static final void setHideCanDoor4Out(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.DoorConfig.CONFIG_HIDE_DOOR_VIEW_OUT, z ? 1 : 0);
    }

    public static final void setHideCanRadarWarning4Out(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.RadarConfig.CONFIG_HIDE_WARNNING_RADAR_VIEW_OUT, z ? 1 : 0);
    }

    public static final void setHideHeadKey(Context context, String str) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_HIDE_HEAD_KEY, str);
    }

    public static final void setIsDispayCanFloatMenu(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_CAN_FLOAT_MENU_DISPLAY, z ? 1 : 0);
    }

    public static final void setLeftTurnLightSwitch(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.CameraConfig.CONFIG_LEFT_TURN_LIGHT_SWITCH, z ? 1 : 0);
    }

    public static final void setLockSwitchEnable(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_LOCK_SWITCH, z ? 1 : 0);
    }

    public static final void setLogTime(Context context, int i) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_LOG_TIME, i);
    }

    public static final void setOpenAllCarFunctions(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_OPEN_ALL_CAR_FUNCTIONS, z ? 1 : 0);
    }

    public static void setOriginalLeftOrRightCamera(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.CameraConfig.CONFIG_ORIGINAL_LEFT_OR_RIGHT_CAMERA, z ? 1 : 0);
    }

    public static final void setOutTempNotDisplay(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_CAR_OUTTEMP_NOTDISPLAY_SWITCH, z ? 1 : 0);
    }

    public static void setRadarCarModel(Context context, int i) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.RadarConfig.CONFIG_RADAR_CAR_MODEL, i);
    }

    public static final void setRadarOnRightEnable(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.RadarConfig.CONFIG_RADAR_ON_RIGHT, z ? 1 : 0);
    }

    public static void setReversingRadarArea(Context context, int i) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.RadarConfig.CONFIG_REVERSING_RADAR_AREA, i);
    }

    public static final void setRightCameraMirror(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.CameraConfig.CONFIG_RIGHT_CAMERA_MIRROR, z ? 1 : 0);
    }

    public static final void setRightTurnLightSwitch(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.CameraConfig.CONFIG_RIGHT_TURN_LIGHT_SWITCH, z ? 1 : 0);
    }

    public static final void setRunningRadarEnable(Context context, boolean z) {
        if (z) {
            setFrontRadar360WarnningSwitchEnable(context, false);
        }
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.RadarConfig.CONFIG_RUN_RADAR_SWITCH, z ? 1 : 0);
    }

    public static final void setScreenStartTime(Context context, int i) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_SCREEN_START_TIME, i);
    }

    public static void setShieldedCarDoor(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_SHIELDED_CAR_DOOR, z ? 1 : 0);
    }

    public static final void setShieldedEngineCover(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_SHIELDED_ENGINE_COVER, z ? 1 : 0);
    }

    public static final void setSingleZoneAirSwitch(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.AirConfig.CONFIG_SINGLE_AIR_SWITCH, z ? 1 : 0);
    }

    public static void setSpeedSource(Context context, int i) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_SPEED_SOURCE, i);
    }

    public static final void setSwapUpAndDownButtons(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_SWAP_UP_AND_DOWN_BUTTONS, z ? 1 : 0);
    }

    public static void setSwcAngleFromCommon(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_ANGLE_FROM_COMMON, z ? 1 : 0);
    }

    public static void setSwcAngleRangeOffset(Context context, int i) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_ANGLE_RANGE_OFFSET, i);
    }

    public static final void setTrackLineReverse(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.BackCar.TRACK_LINE_REVERSE, z ? 1 : 0);
    }

    public static final void setTurnLightRevese(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.CameraConfig.CONFIG_TURN_LIGHT_REVESE, z ? 1 : 0);
    }

    public static final void setVoiceSwitchEnable(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.CarConfig.CAR_CONFIG_VOICE_SWITCH, z ? 1 : 0);
    }

    public static final void setWarnningTitleEnable(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.BackCar.FUN_ENABLE_WARNNING_TITLE, z ? 1 : 0);
    }

    public static final void setWirelessRadar360WarnningDistanceIndex(Context context, int i) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.RadarConfig.CONFIG_WIRELESS_RADAR_360_WARNNING_DISTANCE, i);
    }

    public static final void setWirelessRadarAuto360SwitchEnable(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.RadarConfig.CONFIG_WIRELESS_RADAR_AUTO_360_SWITCH, z ? 1 : 0);
    }

    public static final void setWirelessRadarMatchState(Context context, String str) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.RadarConfig.CONFIG_WIRELESS_RADAR_MATCH_STATE, str);
    }

    public static final void setWirelessRadarWarnningSoundSwitchEnable(Context context, boolean z) {
        CanSettingTableKey.writeDataToTable(context.getContentResolver(), CanSettingTableKey.RadarConfig.CONFIG_WIRELESS_RADAR_WARNNING_SOUND_SWITCH, z ? 1 : 0);
    }
}
