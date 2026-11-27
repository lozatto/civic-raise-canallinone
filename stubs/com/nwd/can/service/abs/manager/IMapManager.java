package com.nwd.can.service.abs.manager;
public interface IMapManager extends IAbsManager {
    public interface OnMapInfoChangedListener {
        void onMapInfoChanged(int i, int i2, int i3, int i4, int i5);
    }
    void setOnMapInfoChangedListener(OnMapInfoChangedListener l);
    void stop();
    void goHome();
}
