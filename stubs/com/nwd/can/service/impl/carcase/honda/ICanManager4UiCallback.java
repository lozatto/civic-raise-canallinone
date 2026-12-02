package com.nwd.can.service.impl.carcase.honda;

import com.nwd.can.sdk.data.AirConditionState;
import com.nwd.can.service.abs.IAbsCanManager4UiCallback;
import com.nwd.can.service.data.AMPState;
import com.nwd.can.service.data.CarRadioInfo;
import com.nwd.can.service.data.CentralState;
import com.nwd.can.service.data.CompassState;
import com.nwd.can.service.data.ECUInfo;
import com.nwd.can.service.data.MediaBoxInfo;
import com.nwd.can.service.data.TripInfo;

/* loaded from: classes.dex */
public interface ICanManager4UiCallback extends IAbsCanManager4UiCallback {
    void responseAMPState(AMPState aMPState);

    void responseAcState(AirConditionState airConditionState);

    void responseCarMessage(Object obj);

    void responseCentralState(CentralState centralState);

    void responseCompassInfo(CompassState compassState);

    void responseEcuInfo(ECUInfo eCUInfo);

    void responseMediaBoxInfo(MediaBoxInfo mediaBoxInfo);

    void responseRadioInfo(CarRadioInfo carRadioInfo);

    void responseTripInfo(TripInfo tripInfo);
}
