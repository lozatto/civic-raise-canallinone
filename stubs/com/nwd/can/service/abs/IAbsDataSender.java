package com.nwd.can.service.abs;

import android.content.Context;
import com.nwd.can.sdk.data.AirConditionState;
import com.nwd.can.sdk.data.CarInfo;
import com.nwd.can.sdk.data.DoorInfo;
import com.nwd.can.sdk.data.RadarState;

/* Stub */
public interface IAbsDataSender {
    void showAirCondition(Context context, AirConditionState state);
    void showCarDoor(Context context, DoorInfo doorInfo);
    void showRadar(Context context, RadarState radarState);
    void showCarInfo(Context context, CarInfo carInfo);
    void showVolumeStatus(Context context, boolean mute, int max, int vol);
    void sendSWCAngle(Context context, int i, float f);
}
