package com.nwd.can.service.abs.manager;
public interface IVoiceStatusManager extends IAbsManager {
    public interface IVoiceStatusListener {
        void onVoiceStatusChange(byte b, boolean z);
    }
    void setVoiceListener(IVoiceStatusListener l);
}
