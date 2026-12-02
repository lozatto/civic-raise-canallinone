package com.nwd.can.sdk.outer;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.android.tools.r8.GeneratedOutlineSupport;
import com.nwd.can.sdk.util.ALog;

/* loaded from: classes.dex */
public abstract class AbsServiceControllerHelper<T> {
    public OnServiceConnectSuccessListener mConnectListener;
    public Context mContext;
    public T mFeature;
    public ServiceConnection mServiceConnection = new ServiceConnection() { // from class: com.nwd.can.sdk.outer.AbsServiceControllerHelper.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            ALog.print("onServiceConnected");
            AbsServiceControllerHelper.this.doServiceConnected(componentName, iBinder);
            if (AbsServiceControllerHelper.this.mConnectListener != null) {
                AbsServiceControllerHelper.this.mConnectListener.onServiceConnectSuccess();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            AbsServiceControllerHelper.this.doServiceDisconnected(componentName);
            AbsServiceControllerHelper.this.mFeature = null;
        }
    };

    public interface OnServiceConnectSuccessListener {
        void onServiceConnectSuccess();
    }

    public AbsServiceControllerHelper(Context context) {
        this.mContext = context;
        StringBuilder outline43 = GeneratedOutlineSupport.outline43("create service controller,context = ");
        outline43.append(this.mContext);
        ALog.print(outline43.toString());
    }

    public void checkContextIsNull(Context context) {
        if (this.mContext == null) {
            this.mContext = context;
        }
    }

    public synchronized void connectService(OnServiceConnectSuccessListener onServiceConnectSuccessListener) {
        this.mConnectListener = onServiceConnectSuccessListener;
        if (this.mFeature == null) {
            ALog.print("connect Service context = " + this.mContext);
            if (this.mContext == null) {
                return;
            }
            this.mContext.startService(getServiceIntent());
            try {
                ALog.print("connect Service bindService ");
                this.mContext.bindService(getServiceIntent(), this.mServiceConnection, 1);
            } catch (Exception e) {
                e.printStackTrace();
                try {
                    this.mContext.unbindService(this.mServiceConnection);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                try {
                    this.mContext.stopService(getServiceIntent());
                    this.mContext.startService(getServiceIntent());
                    this.mContext.bindService(getServiceIntent(), this.mServiceConnection, 1);
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        } else if (onServiceConnectSuccessListener != null) {
            onServiceConnectSuccessListener.onServiceConnectSuccess();
        }
    }

    public void disconnectService() {
        try {
            ALog.print("disconnectService unbindService ");
            this.mContext.unbindService(this.mServiceConnection);
        } catch (Exception e) {
            e.printStackTrace();
        }
        doServiceDisconnected(null);
        this.mConnectListener = null;
        this.mFeature = null;
    }

    public abstract void doRelease();

    public abstract void doServiceConnected(ComponentName componentName, IBinder iBinder);

    public abstract void doServiceDisconnected(ComponentName componentName);

    public T getFeature() {
        return this.mFeature;
    }

    public abstract Intent getServiceIntent();

    public void release() {
        ALog.print("service controller release");
        doRelease();
    }

    public void stopService() {
        try {
            this.mContext.stopService(getServiceIntent());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
