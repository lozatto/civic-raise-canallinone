package com.nwd.can.service.impl.carcase.toyota_lexus.hiworld;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class ProtocalConst {
    public static Map<Byte, Byte> SWCKeyMap;

    public interface RequestType {
        public static final byte REQ_AC_SETTING = -32;
        public static final byte REQ_AMP_SETTING = -16;
        public static final byte REQ_CD_SETTING = -14;
        public static final byte REQ_HOST_SETTING = -8;
        public static final byte REQ_SOURCE = -13;
        public static final byte REQ_TUNER_SETTING = -15;
        public static final byte REQ_USB_SETTING = -12;
    }

    public interface ResponseType {
        public static final byte IND_AC_INFO = -126;
        public static final byte IND_AMP_STATE = -121;
        public static final byte IND_CAN_VERSION = -120;
        public static final byte IND_CAR_BASE_INFO = 17;
        public static final byte IND_CD_INFO = -122;
        public static final byte IND_ORIGINAL_HEAD_UNIT_STATE = -125;
        public static final byte IND_TUNER_INFO = -124;
        public static final byte IND_TUNER_PRESENT_INFO = -123;
        public static final byte IND_USB_INFO = -119;
        public static final byte[] responseDataTypes = {17, -126, -125, -124, -123, -122, -121, -120, -119};
    }

    static {
        HashMap hashMap = new HashMap();
        SWCKeyMap = hashMap;
        hashMap.put((byte) 32, (byte) 65);
    }

    public static byte getSwcKey(byte b) {
        Byte b2 = SWCKeyMap.get(Byte.valueOf(b));
        if (b2 != null) {
            return b2.byteValue();
        }
        return (byte) 0;
    }

    public static byte getPanelKey(byte b) { return (byte) 0; }
    public static byte getSourceKey(byte b) { return (byte) 0; }
}
