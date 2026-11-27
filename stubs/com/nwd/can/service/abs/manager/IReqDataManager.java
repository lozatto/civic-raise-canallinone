package com.nwd.can.service.abs.manager;
public interface IReqDataManager extends IAbsManager {
    public interface IReqCarTypeListener {
        void onReqCarType(byte b);
    }
    public interface IReqTrackListener {
        void onReqTrack();
    }
    void setReqCarTypeListener(IReqCarTypeListener l, byte b);
    void setReqTrackListener(IReqTrackListener l);
}
