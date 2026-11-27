package com.nwd.can.service.abs.manager;
import com.nwd.can.sdk.data.AirConditionState;
public interface IVoiceCommandManager extends IAbsManager {
    public interface IOnAcVoiceCommandReceiveListener {
        void onExecuteAcVoiceCommand(AirConditionState s);
    }
    public interface IOnCanVoiceCommandReceiveListener {
        void onExecuteVoiceCommand(String str, byte b, int i);
    }
    void setOnAcVoiceCommandReceiveListener(IOnAcVoiceCommandReceiveListener l);
    void setOnCanVoiceCommandReceiveListener(IOnCanVoiceCommandReceiveListener l);
}
