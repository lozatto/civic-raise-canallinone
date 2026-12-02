package com.nwd.can.service.impl.carcase.honda.raise;

import android.content.Context;
import com.android.tools.r8.GeneratedOutlineSupport;
import com.nwd.can.service.impl.carcase.honda.ICommonParams;
import com.nwd.can.service.util.CanUtil;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class ProtocalConst {
    public static Map<Byte, Byte> InstrumentKeyMap;
    public static Map<Byte, Byte> PanelKeyMap;
    public static Map<Byte, Byte> SWCKeyMap;
    public static Map<Byte, Byte> SourceKeyMap;

    public interface RequestType {
        public static final byte REQ_AC_CONTROL = -32;
        public static final byte REQ_AMBIENT_SETTING = -56;
        public static final byte REQ_AMP_SETTING = -124;
        public static final byte REQ_CAN_RADIO_SETTING = -125;
        public static final byte REQ_CARTYPE_SETTING = -30;
        public static final byte REQ_CENTRE_SETTING = -58;
        public static final byte REQ_CONNECT_CHECK = -127;
        public static final byte REQ_HOST_SETTING = -112;
        public static final byte REQ_ID3_SETTING = -53;
        public static final byte REQ_MEDIA_SETTING = -61;
        public static final byte REQ_NAVI_SETTING = -100;
        public static final byte REQ_NAVI_SOUND_SETTING = -99;
        public static final byte REQ_RADIO_SETTING = -62;
        public static final byte REQ_SOURCE_SETTING1 = -126;
        public static final byte REQ_SOURCE_SETTING2 = -64;
        public static final byte REQ_SPEECH_SETTING = -121;
        public static final byte REQ_TOUCH_SETTING = -104;
        public static final byte REQ_VOLUME_INFO = -60;
    }

    public interface ResponseType {
        public static final byte IND_AC_INFO = 33;
        public static final byte IND_AMBIENT_INFO = 53;
        public static final byte IND_AMP_INFO = 49;
        public static final byte IND_BACKLIGHT_INFO = 20;
        public static final byte IND_BACK_RADAR_INFO = 34;
        public static final byte IND_CAMERA_INFO = -47;
        public static final byte IND_CAN_VERSION = 48;
        public static final byte IND_CARDOOR_INFO = 36;
        public static final byte IND_CENTRAL_INFO = 50;
        public static final byte IND_COCKPIT_INFO = 54;
        public static final byte IND_COMPASS_INFO = -46;
        public static final byte IND_FRONT_RADAR_INFO = 35;
        public static final byte IND_FULL_VIEW_INFO = 80;
        public static final byte IND_INSTRUMENT_KEY = 38;
        public static final byte IND_MENU_INFO = 119;
        public static final byte IND_PANEL_KEY = 42;
        public static final byte IND_PARKING_ASSIST_INFO = 37;
        public static final byte IND_POWER_FLOW = 82;
        public static final byte IND_RADIO_INFO = 3;
        public static final byte IND_RADIO_PRESET_INFO = 4;
        public static final byte IND_SOURCE_INFO = -45;
        public static final byte IND_SOURCE_STATUS = 123;
        public static final byte IND_SWC_ANGLE = 41;
        public static final byte IND_SWC_INFO = 32;
        public static final byte IND_TRIP_INFO = 51;
        public static final byte IND_VOLUME_INFO = 120;
        public static final byte[] responseDataTypes = {3, 4, 20, 32, 33, 34, 35, 36, 41, 49, 50, 51, -47, -46, -45, 80, 119, 120, 123, 48, 38, 42, 53, 54, 37};
    }

    static {
        HashMap hashMap = new HashMap();
        SWCKeyMap = hashMap;
        hashMap.put((byte) 0, (byte) 0);
        SWCKeyMap.put((byte) 1, (byte) 1);
        SWCKeyMap.put((byte) 2, (byte) 2);
        SWCKeyMap.put((byte) 3, (byte) 3);
        SWCKeyMap.put((byte) 4, (byte) 4);
        SWCKeyMap.put((byte) 7, (byte) 7);
        SWCKeyMap.put((byte) 8, (byte) 17);
        SWCKeyMap.put((byte) 9, (byte) 5);
        SWCKeyMap.put((byte) 10, (byte) 12);
        SWCKeyMap.put((byte) 19, (byte) 3);
        SWCKeyMap.put((byte) 20, (byte) 4);
        SWCKeyMap.put((byte) 22, (byte) 23);
        SWCKeyMap.put((byte) 23, (byte) 50);
        SWCKeyMap.put((byte) 24, (byte) 9);
        SWCKeyMap.put((byte) 32, (byte) 1);
        SWCKeyMap.put((byte) 33, (byte) 2);
        SWCKeyMap.put((byte) 34, (byte) 21);
        SWCKeyMap.put((byte) 35, (byte) 22);
        SWCKeyMap.put((byte) 36, (byte) 33);
        SWCKeyMap.put((byte) 37, (byte) 32);
        SWCKeyMap.put((byte) 38, (byte) 28);
        SWCKeyMap.put((byte) 39, (byte) 29);
        SWCKeyMap.put((byte) 40, (byte) 14);
        SWCKeyMap.put((byte) 41, (byte) 77);
        SWCKeyMap.put((byte) 48, (byte) 6);
        SWCKeyMap.put((byte) 49, (byte) 14);
        SWCKeyMap.put((byte) 50, (byte) 12);
        SWCKeyMap.put((byte) 51, (byte) 58);
        SWCKeyMap.put((byte) 52, (byte) 59);
        SWCKeyMap.put((byte) 53, (byte) 27);
        SWCKeyMap.put((byte) 54, (byte) 36);
        SWCKeyMap.put((byte) 55, (byte) 5);
        SWCKeyMap.put((byte) 56, (byte) 40);
        SWCKeyMap.put((byte) 57, (byte) 41);
        SWCKeyMap.put((byte) 58, (byte) 42);
        SWCKeyMap.put((byte) 59, (byte) 43);
        SWCKeyMap.put((byte) 60, (byte) 44);
        SWCKeyMap.put((byte) 61, (byte) 45);
        SWCKeyMap.put((byte) 62, (byte) 23);
        SWCKeyMap.put((byte) 63, (byte) 9);
        SWCKeyMap.put((byte) 64, (byte) 35);
        SWCKeyMap.put((byte) 65, (byte) 75);
        SWCKeyMap.put((byte) 66, (byte) 62);
        SWCKeyMap.put((byte) -127, (byte) 1);
        SWCKeyMap.put((byte) -126, (byte) 2);
        HashMap outline47 = GeneratedOutlineSupport.outline47((byte) -122, SWCKeyMap, (byte) 6);
        SourceKeyMap = outline47;
        outline47.put((byte) 0, (byte) 23);
        SourceKeyMap.put((byte) 32, (byte) 31);
        SourceKeyMap.put((byte) 33, (byte) 31);
        SourceKeyMap.put((byte) 34, (byte) 27);
        SourceKeyMap.put((byte) 35, (byte) 26);
        SourceKeyMap.put((byte) 36, (byte) 36);
        HashMap outline48 = GeneratedOutlineSupport.outline48((byte) 25, SourceKeyMap, (byte) 37);
        PanelKeyMap = outline48;
        outline48.put((byte) 0, (byte) 0);
        PanelKeyMap.put((byte) 1, (byte) 1);
        PanelKeyMap.put((byte) 2, (byte) 2);
        PanelKeyMap.put((byte) 3, (byte) 3);
        PanelKeyMap.put((byte) 4, (byte) 4);
        PanelKeyMap.put((byte) 7, (byte) 7);
        PanelKeyMap.put((byte) 8, (byte) 17);
        PanelKeyMap.put((byte) 9, (byte) 16);
        PanelKeyMap.put((byte) 10, (byte) 15);
        PanelKeyMap.put((byte) 11, (byte) 35);
        PanelKeyMap.put((byte) 12, (byte) 19);
        PanelKeyMap.put((byte) 13, (byte) 6);
        PanelKeyMap.put((byte) 49, (byte) 14);
        PanelKeyMap.put((byte) 50, (byte) 12);
        PanelKeyMap.put((byte) 51, (byte) 58);
        PanelKeyMap.put((byte) 52, (byte) 59);
        PanelKeyMap.put((byte) 53, (byte) 70);
        PanelKeyMap.put((byte) 54, (byte) 36);
        PanelKeyMap.put((byte) 55, (byte) 5);
        PanelKeyMap.put((byte) 56, (byte) 40);
        PanelKeyMap.put((byte) 57, (byte) 41);
        PanelKeyMap.put((byte) 58, (byte) 42);
        PanelKeyMap.put((byte) 59, (byte) 43);
        PanelKeyMap.put((byte) 60, (byte) 44);
        PanelKeyMap.put((byte) 61, (byte) 45);
        PanelKeyMap.put((byte) 62, (byte) 52);
        PanelKeyMap.put((byte) 63, (byte) 55);
        PanelKeyMap.put((byte) 64, (byte) 35);
        PanelKeyMap.put((byte) 65, (byte) 23);
        InstrumentKeyMap = GeneratedOutlineSupport.outline47((byte) 66, PanelKeyMap, (byte) 6);
        SourceKeyMap.put((byte) 0, (byte) 0);
        SourceKeyMap.put((byte) 81, (byte) 17);
    }

    public static byte getCarType(String str, Context context) {
        if (str.equals(ICommonParams.CarVersions.HONDA_CIVIC_16_L)) {
            return (byte) 1;
        }
        if (str.equals(ICommonParams.CarVersions.HONDA_CIVIC_16_H)) {
            return (byte) 2;
        }
        if (str.equals(ICommonParams.CarVersions.HONDA_CRV_17_L) || str.equals(ICommonParams.CarVersions.HONDA_CRV_17_L_PORTRAIT)) {
            return (byte) 3;
        }
        if (str.equals(ICommonParams.CarVersions.HONDA_CRV_17_H) || str.equals(ICommonParams.CarVersions.HONDA_CRV_17_H_PORTRAIT)) {
            return (byte) 4;
        }
        if (!str.equals(ICommonParams.CarVersions.HONDA_FIT_21_PORTRAIT_L)) {
            if (!str.equals(ICommonParams.CarVersions.HONDA_FIT_21_PORTRAIT_H)) {
                if (str.equals(ICommonParams.CarVersions.HONDA_CIVIL_06_L_PORTRAIT)) {
                    return (byte) 7;
                }
                if (str.equals(ICommonParams.CarVersions.HONDA_CIVIL_06_H_PORTRAIT)) {
                    return (byte) 8;
                }
                if (str.equals(ICommonParams.CarVersions.HONDA_FIT_20_L)) {
                    if (!CanUtil.isScreenPortraitStatus(context)) {
                        return (byte) -123;
                    }
                } else {
                    if (!str.equals(ICommonParams.CarVersions.HONDA_FIT_20_H)) {
                        if (str.equals(ICommonParams.CarVersions.HONDA_CIVIC_TYPE_R_08_L_PORTRAIT)) {
                            if (CanUtil.isScreenPortraitStatus(context)) {
                                return (byte) 9;
                            }
                        } else if (str.equals(ICommonParams.CarVersions.HONDA_AVANCIER_17)) {
                            if (CanUtil.isScreenPortraitStatus(context)) {
                                return (byte) 16;
                            }
                        } else if (str.equals(ICommonParams.CarVersions.HONDA_URV_17)) {
                            if (CanUtil.isScreenPortraitStatus(context)) {
                                return (byte) 17;
                            }
                        } else {
                            if (str.equals(ICommonParams.CarVersions.HONDA_CIVIC_TYPE_R_08_H_PORTRAIT)) {
                                return (byte) 10;
                            }
                            if (str.equals(ICommonParams.CarVersions.HONDA_ACCORD7_L_PORTRAIT)) {
                                return (byte) 11;
                            }
                            if (str.equals(ICommonParams.CarVersions.HONDA_ACCORD7_H_PORTRAIT)) {
                                return (byte) 12;
                            }
                            if (str.equals(ICommonParams.CarVersions.HONDA_CRV_21_HYBRID)) {
                                return Byte.MIN_VALUE;
                            }
                            if (str.equals(ICommonParams.CarVersions.HONDA_BREEZE_20)) {
                                return (byte) -127;
                            }
                            if (str.equals(ICommonParams.CarVersions.HONDA_CRV_21_HYBRID_ELE)) {
                                return (byte) -126;
                            }
                            if (str.equals(ICommonParams.CarVersions.HONDA_BREEZE_PHEV)) {
                                return (byte) -125;
                            }
                            if (str.equals(ICommonParams.CarVersions.HONDA_CIVIC_21) || str.equals(ICommonParams.CarVersions.HONDA_CIVIC_22)) {
                                return (byte) -124;
                            }
                            if (str.equals(ICommonParams.CarVersions.HONDA_ODYSSEY_22)) {
                                return (byte) -122;
                            }
                            if (str.equals(ICommonParams.CarVersions.HONDA_ZRV_20_D) || str.equals(ICommonParams.CarVersions.HONDA_ZRV_20_ALL)) {
                                return (byte) -121;
                            }
                            if (str.equals(ICommonParams.CarVersions.HONDA_ELYSION_22)) {
                                return (byte) -120;
                            }
                            if (str.equals(ICommonParams.CarVersions.HONDA_CRV_22)) {
                                return (byte) -119;
                            }
                            if (str.equals(ICommonParams.CarVersions.HONDA_ODYSSEY_24)) {
                                return (byte) -118;
                            }
                            if (str.equals(ICommonParams.CarVersions.HONDA_ODYSSEY_15) || str.equals(ICommonParams.CarVersions.HONDA_ODYSSEY_15_H)) {
                                return (byte) -112;
                            }
                            if (str.equals(ICommonParams.CarVersions.HONDA_PILOT_16_18)) {
                                return (byte) -111;
                            }
                            if (str.equals(ICommonParams.CarVersions.HONDA_STEPWGN_23)) {
                                return (byte) -80;
                            }
                        }
                        return (byte) -1;
                    }
                    if (!CanUtil.isScreenPortraitStatus(context)) {
                        return (byte) -123;
                    }
                }
            }
            return (byte) 6;
        }
        return (byte) 5;
    }

    public static byte getInstrumentKey(byte b) {
        Byte b2 = SourceKeyMap.get(Byte.valueOf(b));
        if (b2 != null) {
            return b2.byteValue();
        }
        return (byte) 0;
    }

    public static byte[][] getMultiKeyDefine() {
        return new byte[][]{new byte[]{10, 15, 12}};
    }

    public static byte getPanelKey(byte b) {
        Byte b2 = PanelKeyMap.get(Byte.valueOf(b));
        if (b2 != null) {
            return b2.byteValue();
        }
        return (byte) 0;
    }

    public static byte getSourceKey(byte b) {
        Byte b2 = SourceKeyMap.get(Byte.valueOf(b));
        if (b2 != null) {
            return b2.byteValue();
        }
        return (byte) 0;
    }

    public static byte getSwcKey(byte b) {
        Byte b2 = SWCKeyMap.get(Byte.valueOf(b));
        if (b2 != null) {
            return b2.byteValue();
        }
        return (byte) 0;
    }
}
