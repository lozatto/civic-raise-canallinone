package com.nwd.can.service.abs.manager;

/* loaded from: classes.dex */
public interface IVolumeManager extends IAbsManager {

    public interface ICanVolumeChangeListener {
        void onVolumeStatusChange(boolean z, int i);
    }

    void setCanVolumeChangeListener(ICanVolumeChangeListener iCanVolumeChangeListener);

    void setSystemVolume(byte b);
}
