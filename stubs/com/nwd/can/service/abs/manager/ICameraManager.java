package com.nwd.can.service.abs.manager;

/* loaded from: classes.dex */
public interface ICameraManager extends IAbsManager {

    public interface ViewState {
        public static final int FRONT = 0;
        public static final int LEFT = 2;
        public static final int NONE = -1;
        public static final int REAR = 1;
        public static final int RIGHT = 3;
    }

    boolean isCarmaOpenning();

    void openCamera4App(boolean z);

    void openCamera4TurnLight(boolean z, boolean z2, boolean z3);

    void openCameraFor360(int i, boolean z);

    void setCameraStandardType(int i);
}
