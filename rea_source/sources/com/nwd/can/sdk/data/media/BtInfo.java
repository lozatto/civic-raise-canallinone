package com.nwd.can.sdk.data.media;

/* loaded from: classes.dex */
public class BtInfo extends AbsMediaInfo {
    public byte mBtState;
    public String mNumber = "  ";
    public String mBtCallName = "  ";
    public String mBtDeviceName = "  ";

    public interface HFPStatus {
        public static final int CALL_ACTIVE = 5;
        public static final int CALL_INCOMING = 3;
        public static final int CALL_OUTGOING = 4;
        public static final int CONNECTED = 2;
        public static final int CONNECTING = 1;
        public static final int READY = 0;
    }

    public interface IBtState {
        public static final byte STATUS_CALL_ONLINE = 4;
        public static final byte STATUS_CONNECT = 1;
        public static final byte STATUS_ENDING_CALL = 5;
        public static final byte STATUS_INCOMING_CALL = 2;
        public static final byte STATUS_NOT_CONNECT = 0;
        public static final byte STATUS_OUTGOING_CALL = 3;
    }

    public String getmBtCallName() {
        String str = this.mBtCallName;
        return str == null ? " " : str;
    }

    public String getmBtDeviceName() {
        String str = this.mBtDeviceName;
        return str == null ? " " : str;
    }

    public byte getmBtState() {
        return this.mBtState;
    }

    public String getmNumber() {
        String str = this.mNumber;
        return str == null ? " " : str;
    }

    public void setmBtCallName(String str) {
        this.mBtCallName = str;
    }

    public void setmBtDeviceName(String str) {
        this.mBtDeviceName = str;
    }

    public void setmBtState(byte b) {
        this.mBtState = b;
    }

    public void setmNumber(String str) {
        this.mNumber = str;
    }
}
