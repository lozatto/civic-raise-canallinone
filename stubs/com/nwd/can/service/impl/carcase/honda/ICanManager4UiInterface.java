package com.nwd.can.service.impl.carcase.honda;

import com.nwd.can.sdk.data.AirConditionState;
import com.nwd.can.service.abs.IAbsCanManager;
import com.nwd.can.service.data.AMPState;
import com.nwd.can.service.data.BackLight;
import com.nwd.can.service.data.CarRadioInfo;
import com.nwd.can.service.data.CentralState;
import com.nwd.can.service.data.CompassState;
import com.nwd.can.service.data.MediaBoxInfo;
import com.nwd.can.service.data.TripInfo;

/* loaded from: classes.dex */
public interface ICanManager4UiInterface extends IAbsCanManager {
    void requestAMPSetting(AMPState aMPState);

    void requestAcSetting(AirConditionState airConditionState);

    void requestBackLighSetting(BackLight backLight);

    void requestCentralSetting(CentralState centralState);

    void requestCompassSetting(CompassState compassState);

    void requestMediaBoxSetting(MediaBoxInfo mediaBoxInfo);

    void requestPanelKey(String str, byte b);

    void requestRadioSetting(CarRadioInfo carRadioInfo);

    void requestTripSetting(TripInfo tripInfo);
}
