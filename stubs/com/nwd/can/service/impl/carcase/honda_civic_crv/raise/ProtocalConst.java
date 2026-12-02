package com.nwd.can.service.impl.carcase.honda_civic_crv.raise;

import com.android.tools.r8.GeneratedOutlineSupport;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class ProtocalConst {
    public static Map<Byte, Byte> PanelKeyMap;
    public static Map<Byte, Byte> SWCKeyMap;

    public interface RequestType {
        public static final byte REQ_AC_SETTING = -32;
        public static final byte REQ_CENTRE_SETTING = -58;
        public static final byte REQ_COMPASS_SETTING = -55;
        public static final byte REQ_CONNECT_CHECK = -127;
        public static final byte REQ_DATA_TIME_SETTING = -56;
        public static final byte REQ_ID3_SETTING = -53;
        public static final byte REQ_MEDIA_SETTING = -61;
        public static final byte REQ_RADIO_SETTING = -62;
        public static final byte REQ_SOURCE_SETTING = -64;
        public static final byte REQ_USB_SETTING = -59;
        public static final byte REQ_VOL_SETTING = -60;
    }

    public interface ResponseType {
        public static final byte CAR_CANBOX_VERSION = 48;
        public static final byte IND_AC_INFO = 40;
        public static final byte IND_BACK_RADAR_INFO = 34;
        public static final byte IND_CARDOOR_INFO = 36;
        public static final byte IND_COMPASS_INFO = -46;
        public static final byte IND_FRONT_RADAR_INFO = 35;
        public static final byte IND_MEDIA_INFO = 33;
        public static final byte IND_PANEL_KEY = 42;
        public static final byte IND_SWC_INFO = 32;
        public static final byte[] responseDataTypes = {32, 36, 33, 34, 35, -46, 48, 42, 40};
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
        SWCKeyMap.put((byte) 11, (byte) 17);
        SWCKeyMap.put((byte) 12, (byte) 5);
        HashMap outline47 = GeneratedOutlineSupport.outline47((byte) 13, SWCKeyMap, (byte) 12);
        PanelKeyMap = outline47;
        outline47.put((byte) 0, (byte) 0);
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
    }

    public static byte[][] getMultiKeyDefine() {
        return new byte[][]{new byte[]{10, 15, 12}, new byte[]{13, 15, 12}};
    }

    public static byte getPanelKey(byte b) {
        Byte b2 = PanelKeyMap.get(Byte.valueOf(b));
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
