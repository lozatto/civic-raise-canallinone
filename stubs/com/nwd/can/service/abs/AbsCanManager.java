package com.nwd.can.service.abs;
import android.content.Context;
import com.android.utils.uart.UartCommunication;
import com.nwd.can.sdk.data.AirConditionState;
import com.nwd.can.sdk.data.define.CanConfig;
import com.nwd.can.sdk.data.define.CanProducer;
import com.nwd.can.service.abs.manager.*;
import com.nwd.can.service.impl.manager.nwd.CanGpsManager;
import com.nwd.can.service.impl.manager.nwd.CommonProtocalManager;
public abstract class AbsCanManager<T> implements IAbsCanManager {
  public Context mContext;
  public String mCarVersionKey = "";
  public AirConditionState mAirConditionState = new AirConditionState();
  public UartCommunication mUart4CanBox;
  public AbsCanProtocal mCanProtocalInstance;
  public CanConfig mCanConfig;
  public CommonProtocalManager mCommonProtocalManager;
  public IAirManager mIAirManager;
  public ICameraManager mICameraManager;
  public IKeyEventManager mIKeyEventManager;
  public ISourceManager mISourceManager;
  public IVolumeManager mIVolumeManager;
  public IDateTimeManager mIDateTimeManager;
  public IMapManager mIMapManager;
  public IStatusManager mIStatusManager;
  public IUiOperationManager mIUiOperationManager;
  public IReqDataManager mIReqDataManager;
  public CanGpsManager mIGpsManager;
  public IVoiceCommandManager mIVoiceCommandManager;
  public IVoiceStatusManager mIVoiceStatusManager;
  public abstract CanProducer getCanProducer();
  public UartCommunication getUart4CanBox() { return mUart4CanBox; }
  public AbsCanProtocal getCanProtocal() { return mCanProtocalInstance; }
  public void setCanProtocal() {}
  public void setCanProtocal(AbsCanProtocal p) { mCanProtocalInstance = p; }
  public void registUiCallback(T t) {}
  public void unRegistUiCallback(T t) {}
  public T getCallBack4Ui() { return null; }
  public String getString(int r) { return ""; }
  public String getDataCategory(byte[] b) { return ""; }
  public abstract Integer getMenusXmlResourceId();
  public abstract java.util.List<String> getNotVisableHeaderIdsByCarVersion();
  public abstract byte[] getResponseDataType4Filter();
  public void initCanbusLink() {}
  public void initCarConfig() {}
  public abstract void initManager(Context ctx);
  public void receive(byte[] b) {}
}
