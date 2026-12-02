package com.nwd.can.sdk.outer.deal;

import android.os.Handler;
import android.os.Message;
import com.nwd.can.sdk.outer.abs.IAbsCanControlListener;
import com.nwd.can.sdk.outer.abs.IAbsCanDataChangeListener;
import com.nwd.can.sdk.outer.adil.impl.sys.ICanSysRemoteManager;
import com.nwd.can.sdk.outer.protocal.RemoteConstant;
import com.nwd.can.sdk.outer.protocal.RemoteProtocal;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class DealSwcKey extends AbsDeal {
    public final int LONG_PRESS_DELAY;
    public final byte MSG_KEY_LONG_PRESS;
    public final byte MSG_VOL_LONG_PRESS;
    public boolean isLongPress;
    public byte mDownKeycode;
    public boolean mExit;
    public Handler mHandler;
    public ICanSysRemoteManager.ISysCanControlMethodListener mISysCanControlMethodListener;
    public Map<Byte, Byte> mLongClickKeyMap;
    public Runnable mRunnable;
    public Thread mThread;
    public byte mVolLongCode;

    public DealSwcKey(ICanSysRemoteManager.CanGetSystemInfoCallback canGetSystemInfoCallback, IAbsCanControlListener iAbsCanControlListener, IAbsCanDataChangeListener iAbsCanDataChangeListener) {
        super(canGetSystemInfoCallback, iAbsCanControlListener, iAbsCanDataChangeListener);
        this.mExit = true;
        this.mDownKeycode = (byte) -1;
        this.mLongClickKeyMap = new HashMap();
        this.MSG_KEY_LONG_PRESS = (byte) 0;
        this.MSG_VOL_LONG_PRESS = (byte) 1;
        this.LONG_PRESS_DELAY = 800;
        this.isLongPress = false;
        this.mHandler = new Handler() { // from class: com.nwd.can.sdk.outer.deal.DealSwcKey.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
                int i = message.what;
                if (i != 0) {
                    if (i == 1 && DealSwcKey.this.mThread == null) {
                        DealSwcKey.this.mThread = new Thread(DealSwcKey.this.mRunnable);
                        DealSwcKey.this.mThread.start();
                        return;
                    }
                    return;
                }
                if (DealSwcKey.this.mDownKeycode == -1 || !DealSwcKey.this.mLongClickKeyMap.containsKey(Byte.valueOf(DealSwcKey.this.mDownKeycode))) {
                    return;
                }
                DealSwcKey.this.isLongPress = true;
                DealSwcKey dealSwcKey = DealSwcKey.this;
                dealSwcKey.handleKeys(((Byte) dealSwcKey.mLongClickKeyMap.get(Byte.valueOf(DealSwcKey.this.mDownKeycode))).byteValue());
            }
        };
        this.mRunnable = new Runnable() { // from class: com.nwd.can.sdk.outer.deal.DealSwcKey.2
            @Override // java.lang.Runnable
            public void run() {
                while (!DealSwcKey.this.mExit) {
                    try {
                        byte b = DealSwcKey.this.mVolLongCode;
                        if (b == 1) {
                            DealSwcKey.this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.VOL_UP);
                        } else if (b == 2) {
                            DealSwcKey.this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.VOL_DOWN);
                        }
                        Thread.sleep(200L);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        };
        this.mLongClickKeyMap.put((byte) 21, (byte) 33);
        this.mLongClickKeyMap.put((byte) 22, (byte) 32);
        this.mLongClickKeyMap.put((byte) 7, (byte) 6);
        this.mLongClickKeyMap.put((byte) 16, (byte) 15);
        this.mLongClickKeyMap.put((byte) 15, (byte) 16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleKeys(byte b) {
        switch (b) {
            case 1:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.VOL_UP);
                break;
            case 2:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.VOL_DOWN);
                break;
            case 3:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.NEXT);
                break;
            case 4:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.PREVIOUS);
                break;
            case 5:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.PHONE);
                break;
            case 6:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.MUTE);
                break;
            case 7:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.SOURCE);
                break;
            case 9:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.DISPLAY);
                break;
            case 12:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.BACK);
                break;
            case 13:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.ENTER);
                break;
            case 14:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.POWER);
                break;
            case 15:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.CANCEL_CALL);
                break;
            case 16:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.ACCEPT_CALL);
                break;
            case 17:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.OPEN_SPEECH);
                break;
            case 19:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.OPEN_NAVI);
                break;
            case 20:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.OPEN_SETTING);
                break;
            case 21:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.RADIO_PREFEB_NEXT);
                break;
            case 22:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.RADIO_PREFEB_PREVIOUS);
                break;
            case 23:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.PLAYPAUSE);
                break;
            case 24:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.OPEN_TV);
                break;
            case 25:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.OPEN_VIDEO);
                break;
            case 26:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.OPEN_BT_MUSIC);
                break;
            case 27:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.OPEN_MUSIC);
                break;
            case 28:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.RADIO_SEEK_INCREASE);
                break;
            case 29:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.RADIO_SEEK_DECREASE);
                break;
            case 31:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.OPEN_RADIO);
                break;
            case 32:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.RADIO_SEARCH_UP);
                break;
            case 33:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.RADIO_SEARCH_DOWN);
                break;
            case 34:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.DVD_EJECT);
                break;
            case 36:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.OPEN_AUX);
                break;
            case 39:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.NUM0);
                break;
            case 40:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.NUM1);
                break;
            case 41:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.NUM2);
                break;
            case 42:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.NUM3);
                break;
            case 43:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.NUM4);
                break;
            case 44:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.NUM5);
                break;
            case 45:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.NUM6);
                break;
            case 46:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.NUM7);
                break;
            case 47:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.NUM8);
                break;
            case 48:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.NUM9);
                break;
            case 49:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.NUM_POUND);
                break;
            case 50:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.HOME);
                break;
            case 53:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.UP);
                break;
            case 54:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.DOWN);
                break;
            case 58:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.RADIO_BAND_FM);
                break;
            case 59:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.RADIO_BAND_AM);
                break;
            case 62:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.OPEN_EQ);
                break;
            case 64:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.NUM_STAR);
                break;
            case 66:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.OPEN_RECENT);
                break;
            case 71:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.LEFT);
                break;
            case 72:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.RIGHT);
                break;
            case 73:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.TURN_LEFT);
                break;
            case 74:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.TURN_RIGHT);
                break;
            case 77:
                this.mISysCanControlMethodListener.doExecFunCmd(RemoteConstant.ExeCmd.OPEN_CAMERA);
                break;
        }
    }

    @Override // com.nwd.can.sdk.outer.deal.AbsDeal
    public void deal(byte b, byte[] bArr) {
        IAbsCanControlListener iAbsCanControlListener = this.mIAbsCanControlMethod;
        if (iAbsCanControlListener == null || !(iAbsCanControlListener instanceof ICanSysRemoteManager.ISysCanControlMethodListener)) {
            return;
        }
        this.mISysCanControlMethodListener = (ICanSysRemoteManager.ISysCanControlMethodListener) iAbsCanControlListener;
        int protocalStartOffset = RemoteProtocal.getProtocalStartOffset();
        byte b2 = bArr[protocalStartOffset];
        byte b3 = bArr[protocalStartOffset + 1];
        if ((b2 == 1 || b2 == 2) && (b3 == 1 || b3 == 2)) {
            this.mExit = false;
            this.mVolLongCode = b2;
            this.mHandler.sendEmptyMessageDelayed(1, 800L);
        } else {
            this.mExit = true;
            this.mThread = null;
            this.mVolLongCode = (byte) 0;
            this.mHandler.removeMessages(1);
        }
        if (b3 == 1) {
            this.mDownKeycode = b2;
            this.mHandler.sendEmptyMessageDelayed(0, 800L);
        }
        if (b3 == 0 && this.mDownKeycode == b2) {
            this.mDownKeycode = (byte) 0;
            this.mHandler.removeMessages(0);
            if (!this.isLongPress) {
                handleKeys(b2);
            }
            this.isLongPress = false;
        }
    }
}
