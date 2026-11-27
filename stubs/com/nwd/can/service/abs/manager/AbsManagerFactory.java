package com.nwd.can.service.abs.manager;
import android.content.Context;
import com.nwd.can.sdk.outer.protocal.RemoteConstant;
public class AbsManagerFactory {
  public static AbsManagerFactory getInstance(){return null;}
  public ICameraManager getCameraManager(Context c,RemoteConstant.CameraSignal s,boolean b){return null;}
  public IAirManager getAirManager(Context c){return null;}
  public IKeyEventManager getKeyEventManager(Context c){return null;}
  public ISourceManager getSourceManager(Context c){return null;}
  public IVolumeManager getVolumeManager(Context c){return null;}
  public IDateTimeManager getDateTimeManager(Context c){return null;}
  public ILanguageManager getLanguageManager(Context c){return null;}
  public IStatusManager getStatusManager(Context c){return null;}
  public IUiOperationManager getUiOperationManager(Context c){return null;}
  public IReqDataManager getReqDataManager(Context c){return null;}
  public IMapManager getMapManager(Context c){return null;}
  public IVoiceCommandManager getVoiceCommandManager(Context c){return null;}
  public IVoiceStatusManager getVoiceStatusManager(Context c){return null;}
}
