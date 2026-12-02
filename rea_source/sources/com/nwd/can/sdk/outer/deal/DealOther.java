package com.nwd.can.sdk.outer.deal;

import com.nwd.can.sdk.data.CameraState;
import com.nwd.can.sdk.outer.abs.IAbsCanControlListener;
import com.nwd.can.sdk.outer.abs.IAbsCanDataChangeListener;
import com.nwd.can.sdk.outer.adil.impl.sys.ICanSysRemoteManager;
import com.nwd.can.sdk.outer.protocal.RemoteConstant;
import com.nwd.can.sdk.outer.protocal.RemoteProtocal;

/* loaded from: classes.dex */
public class DealOther extends AbsDeal {
    public ICanSysRemoteManager.ISysCanControlMethodListener mISysCanControlMethodListener;

    public DealOther(ICanSysRemoteManager.CanGetSystemInfoCallback canGetSystemInfoCallback, IAbsCanControlListener iAbsCanControlListener, IAbsCanDataChangeListener iAbsCanDataChangeListener) {
        super(canGetSystemInfoCallback, iAbsCanControlListener, iAbsCanDataChangeListener);
    }

    @Override // com.nwd.can.sdk.outer.deal.AbsDeal
    public void deal(byte b, byte[] bArr) {
        IAbsCanControlListener iAbsCanControlListener = this.mIAbsCanControlMethod;
        if (iAbsCanControlListener != null && (iAbsCanControlListener instanceof ICanSysRemoteManager.ISysCanControlMethodListener)) {
            this.mISysCanControlMethodListener = (ICanSysRemoteManager.ISysCanControlMethodListener) iAbsCanControlListener;
        }
        int protocalStartOffset = RemoteProtocal.getProtocalStartOffset();
        switch (b) {
            case 7:
                CameraState cameraState = new CameraState();
                cameraState.mState = (bArr[protocalStartOffset] & 1) == 1;
                int i = protocalStartOffset + 1;
                cameraState.m360Signal = (byte) (bArr[i] & 1);
                cameraState.mLeftSignal = (byte) ((bArr[i] >> 1) & 1);
                cameraState.mRightSignal = (byte) ((bArr[i] >> 2) & 1);
                cameraState.mWarningSignal = (byte) ((bArr[i] >> 3) & 1);
                cameraState.hasTouch = bArr[protocalStartOffset + 2] == 1;
                IAbsCanControlListener iAbsCanControlListener2 = this.mIAbsCanControlMethod;
                if (iAbsCanControlListener2 != null) {
                    iAbsCanControlListener2.doCameraOpen(cameraState);
                    break;
                }
                break;
            case 8:
                byte b2 = bArr[protocalStartOffset + 1];
                if (b2 == 0) {
                    ICanSysRemoteManager.ISysCanControlMethodListener iSysCanControlMethodListener = this.mISysCanControlMethodListener;
                    if (iSysCanControlMethodListener != null) {
                        iSysCanControlMethodListener.doChanageSrcPrevious();
                        break;
                    }
                } else if (b2 == 1) {
                    RemoteConstant.AudioChannelType audioChannelType = RemoteConstant.AudioChannelType.AUDIO_CD;
                    byte b3 = bArr[protocalStartOffset];
                    if (b3 != 1) {
                        if (b3 == 2) {
                            audioChannelType = RemoteConstant.AudioChannelType.AUDIO_RADIO;
                        } else if (b3 == 3) {
                            audioChannelType = RemoteConstant.AudioChannelType.AUDIO_ONSTAR;
                        } else if (b3 == 4) {
                            audioChannelType = RemoteConstant.AudioChannelType.AUDIO_SYNC;
                        }
                    }
                    ICanSysRemoteManager.ISysCanControlMethodListener iSysCanControlMethodListener2 = this.mISysCanControlMethodListener;
                    if (iSysCanControlMethodListener2 != null) {
                        iSysCanControlMethodListener2.doAudioChannelChange(audioChannelType);
                        break;
                    }
                }
                break;
            case 9:
                RemoteConstant.GainType gainType = RemoteConstant.GainType.NONE;
                byte b4 = bArr[protocalStartOffset];
                if (b4 != 0) {
                    if (b4 == 1) {
                        gainType = RemoteConstant.GainType.FIXED;
                    } else if (b4 == 2) {
                        gainType = RemoteConstant.GainType.CUTDOWN;
                    }
                }
                byte b5 = bArr[protocalStartOffset + 1];
                ICanSysRemoteManager.ISysCanControlMethodListener iSysCanControlMethodListener3 = this.mISysCanControlMethodListener;
                if (iSysCanControlMethodListener3 != null) {
                    iSysCanControlMethodListener3.doSetAmpGain(gainType, b5);
                    break;
                }
                break;
            case 10:
                byte b6 = bArr[protocalStartOffset];
                if (b6 == 1) {
                    int i2 = protocalStartOffset + 1;
                    boolean z = ((bArr[i2] >> 7) & 1) == 1;
                    int i3 = bArr[i2] & Byte.MAX_VALUE;
                    ICanSysRemoteManager.ISysCanControlMethodListener iSysCanControlMethodListener4 = this.mISysCanControlMethodListener;
                    if (iSysCanControlMethodListener4 != null) {
                        iSysCanControlMethodListener4.doInitVolSeebar(z, i3);
                        break;
                    }
                } else if (b6 == 2) {
                    int i4 = bArr[protocalStartOffset + 2] & 255;
                    IAbsCanControlListener iAbsCanControlListener3 = this.mIAbsCanControlMethod;
                    if (iAbsCanControlListener3 != null) {
                        iAbsCanControlListener3.doSetVol(i4);
                        break;
                    }
                }
                break;
        }
    }
}
