# Graph Report - Project2 Rea  (2026-12-01)

## Corpus Check
- 158 files · ~216,896 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 3 file(s) not represented in the graph (top: (none) 2, .script 1)

## Summary
- 2646 nodes · 4300 edges · 145 communities (70 shown, 75 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 170 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `ae8bc1e7`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- TripInfo
- AirConditionState
- AirConditionState
- AMPState
- CanAppRemoteManager
- ProtocalProducer
- ProtocalProducer
- CanConfigUtil
- ExeCmd
- ExeCmd
- MediaBoxInfo
- CanAppRemoteManager.java
- IAbsCanDataChangeListener
- MediaInfo
- ICanRemoteModelCallback
- MediaInfo
- SourceItem
- ICanRemote4OuterFeature
- android.os.IBinder
- CanSysRemoteManager
- AbsServiceControllerHelper
- .getProtocalStartOffset
- DateUtil
- CarInfo
- RemoteProtocalSdkToAppCallback
- CarInfo
- RadarState
- AbsCanProtocal
- android.content.ContentResolver
- CanSource
- CanSource
- ICanSysRemoteManager
- UartCommunication
- DeviceUtil.java
- KeyRuleConstant.java
- CameraState
- CanSetting
- CarRadioInfo
- DoorInfo
- RemoteProtocalParse
- R
- sources/com/nwd/can/sdk/util/CanConfigUtil.java
- AbsCanManager
- ICanManager4UiCallback.java
- AGENTS.md — Guia de Trabalho para IAs (Gemini, Claude, Codex, etc.)
- CanConfig
- Frequency
- TimeTask
- ISourceManager
- CentralState
- CanSdkCfg
- CommonUiOperationCallback
- IKeyEventManager
- ShareUtil
- DealSwcKey
- CanConfig
- BtInfo
- Stub
- BtInfo
- RadarState
- IAirManager
- hashmap
- CanProducer
- CanSettingTableKey
- MediaTpye
- MediaTpye
- AbsCanProtocalUtil.java
- ICommonParams.java
- ICameraManager
- RemoteProtocal
- AbsManagerFactory
- IAbsManager
- CanBtStatusManager
- CanApp
- RadioInfo
- OuterBroadcastSender
- RadioInfo
- ICommonParams
- IReqDataManager
- IVoiceCommandManager
- CockpitWindow
- CanDBUtil
- CanGpsManager
- MediaBoxState
- CanConstant
- ALog
- CanConstant
- IAbsCanManager
- IDateTimeManager
- IMapManager
- ProtocalConst
- AbsCanManager.java
- CanVoiceCommand
- SoundChannel
- VoiceCommand
- DeviceUtil
- ICommunicator
- SoundChannel
- VoiceCommand
- ILanguageManager
- IVolumeManager
- CanVoiceCommand
- JavaDecode
- CanProducer
- JavaDecode
- OriginalStatus
- ProtocalConst
- AudioChannelType
- VolType
- ScreenAutoUtil.java
- AudioChannelType
- VolType
- SafeAssistView
- BackLightChangeView
- CanSourceConstant
- CameraSignal
- GainType
- CameraSignal
- GainType
- ICanCarPlayerControlListener
- CanSourceConstant
- IKernelCallback
- Hardware
- BuildConfig.java
- sdk/R.java
- UartTransfer.java
- StringUtils.java
- ICanOuterReqManager.java
- IMcuGainManager.java
- IPanelKeyManager.java
- IUpdateManager.java
- AtmosphereLamp.java
- DriveScoreInfo.java
- DrivingModeInfo.java
- CommonProtocalCallback.java
- IKernelFeature.java
- SourceConstant.java

## God Nodes (most connected - your core abstractions)
1. `TripInfo` - 266 edges
2. `AirConditionState` - 178 edges
3. `AirConditionState` - 163 edges
4. `CanConfigUtil` - 152 edges
5. `AMPState` - 83 edges
6. `ProtocalProducer` - 72 edges
7. `ProtocalProducer` - 71 edges
8. `ExeCmd` - 59 edges
9. `ExeCmd` - 58 edges
10. `MediaBoxInfo` - 47 edges

## Surprising Connections (you probably didn't know these)
- `AbsCanManager` --references--> `AirConditionState`  [EXTRACTED]
  stubs/com/nwd/can/service/abs/AbsCanManager.java → rea_source/sources/com/nwd/can/sdk/data/AirConditionState.java
- `AbsCanManager` --references--> `CanConfig`  [EXTRACTED]
  stubs/com/nwd/can/service/abs/AbsCanManager.java → rea_source/sources/com/nwd/can/sdk/data/define/CanConfig.java
- `CanProducer` --references--> `ProtocalProducer`  [EXTRACTED]
  stubs/com/nwd/can/sdk/data/define/CanProducer.java → rea_source/sources/com/nwd/can/sdk/data/define/CanProducer.java
- `BtInfo` --inherits--> `AbsMediaInfo`  [EXTRACTED]
  stubs/com/nwd/can/sdk/data/media/BtInfo.java → rea_source/sources/com/nwd/can/sdk/data/media/AbsMediaInfo.java
- `MediaInfo` --inherits--> `AbsMediaInfo`  [EXTRACTED]
  stubs/com/nwd/can/sdk/data/media/MediaInfo.java → rea_source/sources/com/nwd/can/sdk/data/media/AbsMediaInfo.java

## Import Cycles
- None detected.

## Communities (145 total, 75 thin omitted)

### Community 0 - "TripInfo"
Cohesion: 0.01
Nodes (7): TripInfo, mileageUnit, oilConsMileUnit, oilUnit, PowerUnit, SettingType, speedUnit

### Community 1 - "AirConditionState"
Cohesion: 0.01
Nodes (3): AirConditionState, SettingType, TYPE

### Community 2 - "AirConditionState"
Cohesion: 0.01
Nodes (3): AirConditionState, SettingType, TYPE

### Community 4 - "CanAppRemoteManager"
Cohesion: 0.07
Nodes (13): CanAppRemoteManager, CanAppRemoteController, ICanAppRemoteManager, IAppCanDataChangeListener, ICanAirCallback, ICanCameraCallback, ICanCarInfoCallback, ICanDataCallback (+5 more)

### Community 6 - "ProtocalProducer"
Cohesion: 0.03
Nodes (65): ProtocalProducer, ANSHENG_2E, BAGOO_2E, BAGOO_360_2E, BASHIDA_2E, BINARY_2E, CHESHIJIE_2E, CHEZHIHUI_2E (+57 more)

### Community 7 - "ProtocalProducer"
Cohesion: 0.03
Nodes (65): ProtocalProducer, ANSHENG_2E, BAGOO_2E, BAGOO_360_2E, BASHIDA_2E, BINARY_2E, CHESHIJIE_2E, CHEZHIHUI_2E (+57 more)

### Community 9 - "ExeCmd"
Cohesion: 0.03
Nodes (56): ExeCmd, ACCEPT_CALL, BACK, CANCEL_CALL, DISPLAY, DOWN, DVD_EJECT, ENTER (+48 more)

### Community 10 - "ExeCmd"
Cohesion: 0.03
Nodes (56): ExeCmd, ACCEPT_CALL, BACK, CANCEL_CALL, DISPLAY, DOWN, DVD_EJECT, ENTER (+48 more)

### Community 11 - "MediaBoxInfo"
Cohesion: 0.05
Nodes (5): MediaBoxInfo, CDWorkState, DiskState, MediaType, SettingType

### Community 12 - "CanAppRemoteManager.java"
Cohesion: 0.13
Nodes (5): AbsMediaInfo, CanException, RemoteConstant, AbsMediaInfo, RemoteConstant

### Community 13 - "IAbsCanDataChangeListener"
Cohesion: 0.11
Nodes (7): IAbsCanControlListener, IAbsCanDataChangeListener, IAppCanControlMethodListener, CanGetSystemInfoCallback, AbsDeal, DealInfo, RemoteProtocalAppToSdkCallback

### Community 19 - "android.os.IBinder"
Cohesion: 0.14
Nodes (4): ICanRemote4OuterCallback, Stub, Proxy, Stub

### Community 21 - "AbsServiceControllerHelper"
Cohesion: 0.12
Nodes (4): AbsServiceControllerHelper, OnServiceConnectSuccessListener, CanOuterRemoteController, ICanRemote4OuterCallback.Stub

### Community 28 - "RadarState"
Cohesion: 0.10
Nodes (5): RadarState, RadarStatus, RadarType, AbsSenderFactory, IDataSender

### Community 29 - "AbsCanProtocal"
Cohesion: 0.10
Nodes (4): IUartProtocal, AbsCanProtocal, AbsCommonProtocalUtil, CanBoxBean

### Community 30 - "android.content.ContentResolver"
Cohesion: 0.16
Nodes (8): JLog, SettingTableKey, AudioSettingTable, CANBUSSettingTable, DspSettingTable, OsSettingTable, PublicSettingTable, SystemSettingTable

### Community 31 - "CanSource"
Cohesion: 0.10
Nodes (21): CanSource, ANDROID, AUX, AUX_REAR, BT, BT_MUSIC, CAN_CD, CAN_ONSTAR (+13 more)

### Community 32 - "CanSource"
Cohesion: 0.10
Nodes (21): CanSource, ANDROID, AUX, AUX_REAR, BT, BT_MUSIC, CAN_CD, CAN_ONSTAR (+13 more)

### Community 33 - "ICanSysRemoteManager"
Cohesion: 0.11
Nodes (3): ICanRemoteManager, ICanSysRemoteManager, ISysCanDataChangeListener

### Community 35 - "DeviceUtil.java"
Cohesion: 0.12
Nodes (3): NwdConfigUtils, KernelConstant, KernelProtocal

### Community 36 - "KeyRuleConstant.java"
Cohesion: 0.13
Nodes (3): KeyRuleConstant, KeyItem, DebugDoor

### Community 38 - "CanSetting"
Cohesion: 0.12
Nodes (3): CanSetting, SettingTypeWY, DoorInfo

### Community 39 - "CarRadioInfo"
Cohesion: 0.12
Nodes (8): BackLight, SettingType, CarRadioInfo, RadioBandType, RadioState, SettingType, ValidRadio, ICanManager4UiInterface

### Community 41 - "RemoteProtocalParse"
Cohesion: 0.26
Nodes (3): RemoteProtocalAppToSdkCallback, RemoteProtocalParse, StatusType

### Community 42 - "R"
Cohesion: 0.12
Nodes (16): R, anim, array, attr, bool, color, dimen, drawable (+8 more)

### Community 43 - "sources/com/nwd/can/sdk/util/CanConfigUtil.java"
Cohesion: 0.18
Nodes (3): CanDefine, BTDefine, CanDefine

### Community 45 - "ICanManager4UiCallback.java"
Cohesion: 0.14
Nodes (4): CompassState, SettingType, ECUInfo, ICanManager4UiCallback

### Community 46 - "AGENTS.md — Guia de Trabalho para IAs (Gemini, Claude, Codex, etc.)"
Cohesion: 0.14
Nodes (11): 1. Regra de Ouro: 100% Java (NUNCA editar `.smali` à mão), 2. Alvo Ativo e Mapeamento de DEX, 3. Protocolo Honda Civic `RAISE_2E` — Fatos Verificados, 4. Regras de Compilação (`javac` / `d8` / `apktool` / `apksigner`), 5. Depuração em Campo (`can_monitor.log`), AGENTS.md — Guia de Trabalho para IAs (Gemini, Claude, Codex, etc.), Como compilar e gerar o APK localmente, Estrutura do repositório (+3 more)

### Community 47 - "CanConfig"
Cohesion: 0.14
Nodes (3): CanConfig, BAND_ID, CanConfigUtil

### Community 49 - "TimeTask"
Cohesion: 0.18
Nodes (3): ALog, TimeTask, OnTimeChangeListener

### Community 51 - "ISourceManager"
Cohesion: 0.19
Nodes (4): ISourceManager, IAppPackageListener, ICanSourceChangeListener, IKernelInitCompletedListener

### Community 52 - "CentralState"
Cohesion: 0.15
Nodes (9): CentralState, SettingType, RadioConstant, BandType, PTY, RadioActionType, RadioModeType, RadioState (+1 more)

### Community 57 - "DealSwcKey"
Cohesion: 0.20
Nodes (3): DealSwcKey, Handler, Runnable

### Community 59 - "BtInfo"
Cohesion: 0.17
Nodes (3): BtInfo, HFPStatus, IBtState

### Community 61 - "BtInfo"
Cohesion: 0.17
Nodes (3): BtInfo, HFPStatus, IBtState

### Community 62 - "RadarState"
Cohesion: 0.18
Nodes (3): RadarState, RadarStatus, RadarType

### Community 63 - "IAirManager"
Cohesion: 0.20
Nodes (3): IAirManager, IAcClickListener, IAirClickListener

### Community 64 - "hashmap"
Cohesion: 0.22
Nodes (3): ProtocalConst, RequestType, ResponseType

### Community 66 - "CanSettingTableKey"
Cohesion: 0.18
Nodes (8): CanSettingTableKey, AirConfig, BackCar, CameraConfig, CarConfig, DoorConfig, RadarConfig, Volume

### Community 67 - "MediaTpye"
Cohesion: 0.18
Nodes (11): MediaTpye, AUX, DVD_VIDEO, ENHANCED_AUDIO_MEDIA, FILE_BASE_VIDEO, IPOD, OTHER, OTHER_VIDEO (+3 more)

### Community 68 - "MediaTpye"
Cohesion: 0.18
Nodes (11): MediaTpye, AUX, DVD_VIDEO, ENHANCED_AUDIO_MEDIA, FILE_BASE_VIDEO, IPOD, OTHER, OTHER_VIDEO (+3 more)

### Community 72 - "RemoteProtocal"
Cohesion: 0.20
Nodes (5): RemoteProtocal, APP_DataType, ParamJoin, ParamStatus, SDK_DataType

### Community 73 - "AbsManagerFactory"
Cohesion: 0.22
Nodes (3): AbsManagerFactory, IVoiceStatusManager, IVoiceStatusListener

### Community 74 - "IAbsManager"
Cohesion: 0.22
Nodes (3): IAbsManager, IStatusManager, IStatusChangeListener

### Community 80 - "ICommonParams"
Cohesion: 0.22
Nodes (5): AbsParams, FunstionMenus, ICommonParams, CarVersions, RequestTypeSetting

### Community 81 - "IReqDataManager"
Cohesion: 0.28
Nodes (3): IReqDataManager, IReqCarTypeListener, IReqTrackListener

### Community 82 - "IVoiceCommandManager"
Cohesion: 0.28
Nodes (3): IVoiceCommandManager, IOnAcVoiceCommandReceiveListener, IOnCanVoiceCommandReceiveListener

### Community 86 - "MediaBoxState"
Cohesion: 0.25
Nodes (5): MediaBoxState, CDPlayMode, CDWorkState, SettingType, swcKeyAction

### Community 87 - "CanConstant"
Cohesion: 0.25
Nodes (7): CanConstant, AC_TYPE, CarAttribute, CUSTOMER_TYPE, SWCKey, SWCKeyStatus, VOICE_TYPE

### Community 89 - "CanConstant"
Cohesion: 0.25
Nodes (7): CanConstant, AC_TYPE, CarAttribute, CUSTOMER_TYPE, SWCKey, SWCKeyStatus, VOICE_TYPE

### Community 93 - "ProtocalConst"
Cohesion: 0.25
Nodes (3): ProtocalConst, RequestType, ResponseType

### Community 95 - "CanVoiceCommand"
Cohesion: 0.29
Nodes (6): CanVoiceCommand, CAMERA_CMD, CD_CMD, RADIO_CMD, WINDOW_CMD, WINDOW_OPEN_LEVEL

### Community 96 - "SoundChannel"
Cohesion: 0.29
Nodes (5): SoundChannel, BT, NAV, THREE, TXZ

### Community 97 - "VoiceCommand"
Cohesion: 0.29
Nodes (7): VoiceCommand, AC, CAMERA, CD, FOCUS, RADIO, WINDOWN

### Community 100 - "SoundChannel"
Cohesion: 0.29
Nodes (5): SoundChannel, BT, NAV, THREE, TXZ

### Community 101 - "VoiceCommand"
Cohesion: 0.29
Nodes (7): VoiceCommand, AC, CAMERA, CD, FOCUS, RADIO, WINDOWN

### Community 102 - "ILanguageManager"
Cohesion: 0.33
Nodes (3): ILanguageManager, ILanguageChangeListener, LanguageType

### Community 104 - "CanVoiceCommand"
Cohesion: 0.29
Nodes (6): CanVoiceCommand, CAMERA_CMD, CD_CMD, RADIO_CMD, WINDOW_CMD, WINDOW_OPEN_LEVEL

### Community 108 - "OriginalStatus"
Cohesion: 0.40
Nodes (3): OriginalStatus, StatusType, AppStartHelper

### Community 109 - "ProtocalConst"
Cohesion: 0.33
Nodes (3): ProtocalConst, RequestType, ResponseType

### Community 110 - "AudioChannelType"
Cohesion: 0.40
Nodes (5): AudioChannelType, AUDIO_CD, AUDIO_ONSTAR, AUDIO_RADIO, AUDIO_SYNC

### Community 111 - "VolType"
Cohesion: 0.40
Nodes (5): VolType, ADD, DEL, NONE, VOL

### Community 113 - "AudioChannelType"
Cohesion: 0.40
Nodes (5): AudioChannelType, AUDIO_CD, AUDIO_ONSTAR, AUDIO_RADIO, AUDIO_SYNC

### Community 114 - "VolType"
Cohesion: 0.40
Nodes (5): VolType, ADD, DEL, NONE, VOL

### Community 118 - "CanSourceConstant"
Cohesion: 0.50
Nodes (3): CanSourceConstant, BandType, MediaSource

### Community 119 - "CameraSignal"
Cohesion: 0.50
Nodes (4): CameraSignal, AUX, CCD, DVR_DEFAULT

### Community 120 - "GainType"
Cohesion: 0.50
Nodes (4): GainType, CUTDOWN, FIXED, NONE

### Community 121 - "CameraSignal"
Cohesion: 0.50
Nodes (4): CameraSignal, AUX, CCD, DVR_DEFAULT

### Community 122 - "GainType"
Cohesion: 0.50
Nodes (4): GainType, CUTDOWN, FIXED, NONE

### Community 124 - "CanSourceConstant"
Cohesion: 0.50
Nodes (3): CanSourceConstant, BandType, MediaSource

## Knowledge Gaps
- **346 isolated node(s):** `RAISE_2E`, `RAISE_FD`, `RAISE_CORY`, `RAISE_HIPPO`, `RAISE_2CHECKSUM` (+341 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 1620 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **75 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `AirConditionState` connect `AirConditionState` to `CanAppRemoteManager`, `CanSetting`, `CarRadioInfo`, `DoorInfo`, `RemoteProtocalParse`, `ICommonParams.java`, `CanAppRemoteManager.java`, `IAbsCanDataChangeListener`, `AbsCanManager`, `ICanManager4UiCallback.java`, `IVoiceCommandManager`, `.getProtocalStartOffset`, `android.os.Parcel`, `ShareUtil`, `RadarState`, `AbsCanManager.java`, `.writeToParcel`?**
  _High betweenness centrality (0.206) - this node is a cross-community bridge._
- **What connects `RAISE_2E`, `RAISE_FD`, `RAISE_CORY` to the rest of the system?**
  _346 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `TripInfo` be split into smaller, more focused modules?**
  _Cohesion score 0.0076045627376425855 - nodes in this community are weakly interconnected._
- **Why does `TripInfo` connect `TripInfo` to `ICanManager4UiCallback.java`, `CarRadioInfo`?**
  _High betweenness centrality (0.156) - this node is a cross-community bridge._
- **Should `AirConditionState` be split into smaller, more focused modules?**
  _Cohesion score 0.013888888888888888 - nodes in this community are weakly interconnected._
- **Why does `AirConditionState` connect `AirConditionState` to `.writeToParcel`, `CanSetting`, `CarRadioInfo`, `DoorInfo`, `ICommonParams.java`, `CanAppRemoteManager.java`, `IAbsCanDataChangeListener`, `ICanManager4UiCallback.java`, `IVoiceCommandManager`, `android.os.Parcel`, `ShareUtil`, `RadarState`, `AbsCanManager.java`?**
  _High betweenness centrality (0.155) - this node is a cross-community bridge._
- **Should `AirConditionState` be split into smaller, more focused modules?**
  _Cohesion score 0.013888888888888888 - nodes in this community are weakly interconnected._