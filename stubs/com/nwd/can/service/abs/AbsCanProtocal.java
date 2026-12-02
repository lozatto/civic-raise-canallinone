package com.nwd.can.service.abs;

import com.android.utils.uart.IUartProtocal;
import com.nwd.can.sdk.data.define.CanConfig;
import com.nwd.can.setting.ui.app.canupdate.CanBoxBean;

/* loaded from: classes.dex */
public abstract class AbsCanProtocal implements IUartProtocal {
    public static final byte ACK_BUSY = -4;
    public static final byte ACK_BUSY2 = -2;
    public static final byte ACK_NG = -16;
    public static final byte ACK_NS = -13;
    public static final byte ACK_SP = -1;
    public int mUartBitrate = 0;

    public abstract byte calCheckSum(byte[] bArr, int i, int i2);

    public abstract void calCheckSumAndWrite(byte[] bArr);

    public abstract byte[] generateAckProtocal(byte[] bArr);

    public abstract byte[] generateNullProtocal(int i, byte b);

    public CanBoxBean getCanIapBean(String str) {
        return null;
    }

    public AbsCommonProtocalUtil getCommonProtocalUtil() {
        return null;
    }

    public abstract byte getDataType(byte[] bArr);

    public abstract boolean getIsWriteACK();

    public abstract int getProtocalLength(byte[] bArr);

    public abstract int getProtocalStartOffset();

    public abstract int getProtocalUartBitrate();

    public abstract String getUpdateFileName();

    public abstract int getUpdateFrameSize();

    public boolean isAcPanelData(byte[] bArr) {
        return false;
    }

    public abstract boolean isCanUpdateData(byte[] bArr, int i);

    public boolean isCommonData(CanConfig canConfig, byte[] bArr) {
        return false;
    }

    public abstract void setProtocalUartBitrate(int i);
}
