package com.nwd.can.sdk.data.define;

/* loaded from: classes.dex */
public class CanConstant {
    public static final String ACTION_360_SHOW_STATE = "com.nwd.ACTION_360_SHOW_STATE";
    public static final String ACTION_360_STATE = "com.nwd.action.360.state";
    public static final String ACTION_CANFACTORY_CONFIG_CHANGE = "com.nwd.can.service.impl.carcase.ACTION_CANFACTORY_CONFIG_CHANGE";
    public static final String ACTION_CAN_RESTART = "com.nwd.can.service.impl.carcase.ACTION_CAN_RESTART";
    public static final String ACTION_CARPLAY_CALL_OFF = "com.nwd.ACTION_CARPLAY_CALL_OFF";
    public static final String ACTION_CARPLAY_CALL_ON = "com.nwd.ACTION_CARPLAY_CALL_ON";
    public static final String ACTION_CARPLAY_STATE = "com.zjinnova.zlink";
    public static final String ACTION_NOTE_APP_FACTORY_RESET = "com.android.action.ACTION_NOTE_APP_FACTORY_RESET";
    public static final String ACTION_SERVICE = "com.nwd.can.service.impl.carcase.ACTION_CAN_SERVICE";
    public static final String ACTIVITY_AUX = "com.nwd.auxin.home_horizontalActivity";
    public static final String ACTIVITY_HEAD_UNIT = "com.nwd.can.setting.ui.common.HeadUnitActivity";
    public static final String CAN_CD_CLASS = "com.nwd.can.setting.ui.common.fragment.CarCdActivity";
    public static final String CAN_RADIO_CLASS = "com.nwd.can.setting.ui.common.fragment.CarRadioActivity";
    public static final String CAN_SOS_CLASS = "com.nwd.can.setting.ui.common.CarSosActivity";
    public static final String CARPLAY_PHONE_MODE = "zj.phonelink.type";
    public static final String CONFIG_CAN_UART = "key_can_uart";
    public static final String CONFIG_CAN_UART_BITRATE = "key_can_uart_bitrate";
    public static final String CONFIG_FEATURE_XML_NAME = "/CanRuleConfig.xml";
    public static final String CONFIG_TMPS_UART = "key_tmps_uart";
    public static final String CONFIG_XML_NAME = "/canconfig.xml";
    public static final String EXTRA_360_SHOW_STATE = "extra_state";
    public static final String EXTRA_360_STATE = "extra_show_state";
    public static final String EXTRA_CARPLAY_STATUS = "status";
    public static final String INSTRUMENT_ACTIVITY = "com.nwd.can.setting.ui.carcase.renault.InstrumentActivity";
    public static final String PKG_AUX = "com.nwd.auxin";
    public static final String PKG_NETFLIX = "com.netflix.mediaclient";
    public static final String PKG_SPOTIFY = "com.spotify.music";
    public static final String PKG_YOUTUBE = "com.google.android.youtube";

    public interface AC_TYPE {
        public static final String AC_AUTO = "1";
        public static final String AC_MANUAL = "2";
    }

    public interface CUSTOMER_TYPE {
        public static final int BBA = 4;
        public static final int DEFAULT_CAN = 0;
        public static final int MOGU_ZHIXING = 1;
        public static final int YUNCHE = 2;
    }

    public interface CarAttribute {
        public static final String KEY_CAR_COLORS = "key_car_colors";
        public static final String KEY_CAR_NAME = "key_car_name";
    }

    public interface SWCKey {
        public static final byte KEYCODE_360 = 57;
        public static final byte KEYCODE_ACCEPT_CALL = 16;
        public static final byte KEYCODE_AC_WIND_DECREASE = 68;
        public static final byte KEYCODE_AC_WIND_INCREASE = 67;
        public static final byte KEYCODE_AIR = 65;
        public static final byte KEYCODE_AMS = 51;
        public static final byte KEYCODE_AUX = 36;
        public static final byte KEYCODE_BACK = 12;
        public static final byte KEYCODE_BAND_AM = 59;
        public static final byte KEYCODE_BAND_FM = 58;
        public static final byte KEYCODE_BT_MUSIC = 26;
        public static final byte KEYCODE_C = 92;
        public static final byte KEYCODE_CAMERA = 77;
        public static final byte KEYCODE_CAN = 56;
        public static final byte KEYCODE_CANCEL_CALL = 15;
        public static final byte KEYCODE_CAN_ADD = 99;
        public static final byte KEYCODE_CAN_DISPLAY = 98;
        public static final byte KEYCODE_CAN_MENU = 102;
        public static final byte KEYCODE_CAN_OPEN_AUX = 97;
        public static final byte KEYCODE_CAN_SUB = 100;
        public static final byte KEYCODE_CAN_SWITCH_AUX = 101;
        public static final byte KEYCODE_CAR_UI = 103;
        public static final byte KEYCODE_CD = 70;
        public static final byte KEYCODE_CLOCK = 37;
        public static final byte KEYCODE_CONFIG = 61;
        public static final byte KEYCODE_DISC_DECLINE = 88;
        public static final byte KEYCODE_DISC_INCREASE = 87;
        public static final byte KEYCODE_DISPLAY = 9;
        public static final byte KEYCODE_DOWN = 54;
        public static final byte KEYCODE_ECON = 83;
        public static final byte KEYCODE_EJECT = 34;
        public static final byte KEYCODE_ENTER = 13;
        public static final byte KEYCODE_EQ = 62;
        public static final byte KEYCODE_EQ_DECLINE = 95;
        public static final byte KEYCODE_EQ_INCREASE = 93;
        public static final byte KEYCODE_FF = 82;
        public static final byte KEYCODE_FR = 81;
        public static final byte KEYCODE_HD2 = -103;
        public static final byte KEYCODE_HOME = 50;
        public static final byte KEYCODE_HOUR = 10;
        public static final byte KEYCODE_INTRO = 52;
        public static final byte KEYCODE_LEFT = 71;
        public static final byte KEYCODE_LIGHT = 55;
        public static final byte KEYCODE_MENU = 35;
        public static final byte KEYCODE_MIC = 8;
        public static final byte KEYCODE_MINUTE = 11;
        public static final byte KEYCODE_MODE = 96;
        public static final byte KEYCODE_MUSIC = 27;
        public static final byte KEYCODE_MUTE = 6;
        public static final byte KEYCODE_NAVI = 19;
        public static final byte KEYCODE_NEXT = 3;
        public static final byte KEYCODE_NONE = 0;
        public static final byte KEYCODE_NUM0 = 39;
        public static final byte KEYCODE_NUM1 = 40;
        public static final byte KEYCODE_NUM2 = 41;
        public static final byte KEYCODE_NUM3 = 42;
        public static final byte KEYCODE_NUM4 = 43;
        public static final byte KEYCODE_NUM5 = 44;
        public static final byte KEYCODE_NUM6 = 45;
        public static final byte KEYCODE_NUM7 = 46;
        public static final byte KEYCODE_NUM8 = 47;
        public static final byte KEYCODE_NUM9 = 48;
        public static final byte KEYCODE_NUM_POUND = 49;
        public static final byte KEYCODE_NUM_STAR = 64;
        public static final byte KEYCODE_PAUSE = 76;
        public static final byte KEYCODE_PHONE = 5;
        public static final byte KEYCODE_PLAY = 75;
        public static final byte KEYCODE_PLAYPAUSE = 23;
        public static final byte KEYCODE_POWER = 14;
        public static final byte KEYCODE_PREFEB_DECREASE = 22;
        public static final byte KEYCODE_PREFEB_INCREASE = 21;
        public static final byte KEYCODE_PREVIOUS = 4;
        public static final byte KEYCODE_RADIO = 31;
        public static final byte KEYCODE_RANDOM = 89;
        public static final byte KEYCODE_RECENT = 66;
        public static final byte KEYCODE_REPEAT = 85;
        public static final byte KEYCODE_RESET = 60;
        public static final byte KEYCODE_RIGHT = 72;
        public static final byte KEYCODE_SCAN = 91;
        public static final byte KEYCODE_SEARCH_DECREASE = 32;
        public static final byte KEYCODE_SEARCH_INCREASE = 33;
        public static final byte KEYCODE_SEEK_DECREASE = 29;
        public static final byte KEYCODE_SEEK_INCREASE = 28;
        public static final byte KEYCODE_SETUP = 20;
        public static final byte KEYCODE_SPEECH = 17;
        public static final byte KEYCODE_SRC = 7;
        public static final byte KEYCODE_TA = 38;
        public static final byte KEYCODE_TOBE = 90;
        public static final byte KEYCODE_TONE = 30;
        public static final byte KEYCODE_TRIP = 86;
        public static final byte KEYCODE_TURN_LEFT = 73;
        public static final byte KEYCODE_TURN_RIGHT = 74;
        public static final byte KEYCODE_TV = 24;
        public static final byte KEYCODE_UP = 53;
        public static final byte KEYCODE_VIDEO = 25;
        public static final byte KEYCODE_VOL_DOWN = 2;
        public static final byte KEYCODE_VOL_UP = 1;
        public static final byte KEYCODE_ZOOM = 18;
    }

    public interface SWCKeyStatus {
        public static final byte KEYSTATUS_DOWN = 1;
        public static final byte KEYSTATUS_LONG_DOWN = 2;
        public static final byte KEYSTATUS_RELEASE = 0;
    }

    public interface VOICE_TYPE {
        public static final byte VOICE_BT = 3;
        public static final byte VOICE_NAVI = 1;
        public static final byte VOICE_THREE = 4;
        public static final byte VOICE_TXZ = 2;
    }
}
