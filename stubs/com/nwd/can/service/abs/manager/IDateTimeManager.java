package com.nwd.can.service.abs.manager;

/* loaded from: classes.dex */
public interface IDateTimeManager extends IAbsManager {

    public interface ITimeChangeListener {
        void onTimeChange();
    }

    void setTimeChangeListener(int i, ITimeChangeListener iTimeChangeListener);

    void setTimeChangeListener(ITimeChangeListener iTimeChangeListener);

    void setTimeChangeListener(boolean z, ITimeChangeListener iTimeChangeListener);
}
