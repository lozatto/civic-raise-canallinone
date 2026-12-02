package com.nwd.can.service.abs.manager;

/* loaded from: classes.dex */
public interface IAirManager extends IAbsManager {

    public interface IAcClickListener {
        void onAcClick(byte b);
    }

    public interface IAirClickListener {
        void onAcClick(byte b, byte b2);
    }

    boolean isFullScreenAcShowing();

    void setAcClickListener(IAcClickListener iAcClickListener);

    void setAirClickListener(IAirClickListener iAirClickListener);

    void setFullScreenAcShowing(boolean z);

    void showAirConditionView();
}
