package com.nwd.can.service.abs.manager;
public interface IStatusManager extends IAbsManager {
    public interface IStatusChangeListener {
        void onStatusChange(byte b, boolean z);
    }
    void setStatusChangeListener(IStatusChangeListener l);
}
