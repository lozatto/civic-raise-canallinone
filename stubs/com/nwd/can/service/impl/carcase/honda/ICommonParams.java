package com.nwd.can.service.impl.carcase.honda;

import android.content.Context;
import com.nwd.can.sdk.data.AirConditionState;
import com.nwd.can.sdk.data.define.CanConstant;
import com.nwd.can.sdk.data.define.CanProducer;
import com.nwd.can.sdk.util.CanConfigUtil;
import com.nwd.can.service.abs.AbsParams;
import com.nwd.can.service.data.AMPState;
import com.nwd.can.service.data.MediaBoxInfo;
import com.nwd.can.service.util.CanUtil;
import com.nwd.can.service.util.ShareUtil;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class ICommonParams extends AbsParams {

    public interface CarVersions {
        public static final String HONDA_ACCORD = "carversion_honda_accord";
        public static final String HONDA_ACCORD10 = "carversion_honda_accord_2018_18_21_all";
        public static final String HONDA_ACCORD7_H = "carversion_honda_accord_2002_02_07_h";
        public static final String HONDA_ACCORD7_H_PORTRAIT = "carversion_honda_accord_2003_03_07_h_portrait";
        public static final String HONDA_ACCORD7_L = "carversion_honda_accord_2002_02_07_l";
        public static final String HONDA_ACCORD7_L_PORTRAIT = "carversion_honda_accord_2003_03_07_l_portrait";
        public static final String HONDA_ACCORD7_M = "carversion_honda_accord_2002_02_07_m";
        public static final String HONDA_ACCORD7_RIGHT = "carversion_honda_accord_2002_02_07_right";
        public static final String HONDA_ACCORD7_SPECIAL = "carversion_honda_accord_2002_02_07_special";
        public static final String HONDA_ACCORD8 = "carversion_honda_accord_2008_08_13_all";
        public static final String HONDA_ACCORD9_14_H = "carversion_honda_accord_2014_14_h";
        public static final String HONDA_ACCORD9_14_L = "carversion_honda_accord_2014_14_l";
        public static final String HONDA_ACCORD9_16_H = "carversion_honda_accord_2016_16_h";
        public static final String HONDA_ACCORD9_16_HIGH_BACK = "carversion_honda_accord_2016_16_h_back";
        public static final String HONDA_ACCORD9_16_L = "carversion_honda_accord_2016_16_l";
        public static final String HONDA_ACCORD9_16_LOW_BACK = "carversion_honda_accord_2016_16_l_back";
        public static final String HONDA_ACCORD_22 = "carversion_honda_accord_2022_22_now_all";
        public static final String HONDA_ACURA_16_CDX_ALL = "carversion_acura_cdx_2016_16_now_all";
        public static final String HONDA_ACURA_17_MDX_ALL = "carversion_acura_mdx_2017_17_now_all";
        public static final String HONDA_AVANCIER_17 = "carversion_honda_avancier_2017_17_now_all";
        public static final String HONDA_BREEZE_20 = "carversion_honda_breeze_2020_20_now_all";
        public static final String HONDA_BREEZE_23 = "carversion_honda_breeze_2023_23_24_all";
        public static final String HONDA_BREEZE_PHEV = "carversion_honda_breeze_phev_2021_21_22_all";
        public static final String HONDA_CITY = "carversion_honda_city_2015_15_now_all";
        public static final String HONDA_CIVIC_16_H = "carversion_honda_civic_2016_16_20_h";
        public static final String HONDA_CIVIC_16_L = "carversion_honda_civic_2016_16_20_l";
        public static final String HONDA_CIVIC_2016 = "carversion_honda_civic_2016";
        public static final String HONDA_CIVIC_21 = "carversion_honda_civic_2016_21_now_all";
        public static final String HONDA_CIVIC_22 = "carversion_honda_civic_2022_22_now_all";
        public static final String HONDA_CIVIC_23_EHEV = "carversion_honda_civic_2023_23_now_ehev";
        public static final String HONDA_CIVIC_23_SEA = "carversion_honda_civic_2023_23_now_sea";
        public static final String HONDA_CIVIC_TYPE_R_08_H_PORTRAIT = "carversion_honda_civic_type_r_2008_08_h_portrait";
        public static final String HONDA_CIVIC_TYPE_R_08_L_PORTRAIT = "carversion_honda_civic_type_r_2008_08_l_portrait";
        public static final String HONDA_CIVIL_06 = "carversion_honda_civic_2006_06_all";
        public static final String HONDA_CIVIL_06_H_PORTRAIT = "carversion_honda_civic_2006_06_11_h_portrait";
        public static final String HONDA_CIVIL_06_L_PORTRAIT = "carversion_honda_civic_2006_06_11_l_portrait";
        public static final String HONDA_CIVIL_12 = "carversion_honda_civic_2012_12_all";
        public static final String HONDA_CIVIL_12_15 = "carversion_honda_civic_2012_12_15";
        public static final String HONDA_CIVIL_14_H = "carversion_honda_civic_2012_14_h";
        public static final String HONDA_CIVIL_14_L = "carversion_honda_civic_2012_14_l";
        public static final String HONDA_CRIDER_13_18 = "carversion_honda_crider_2013_13_18_all";
        public static final String HONDA_CRIDER_19 = "carversion_honda_crider_2019_19_now_all";
        public static final String HONDA_CROSSTOUR_12 = "carversion_honda_crosstour_2011_12_all";
        public static final String HONDA_CROSSTOUR_14_H = "carversion_honda_crosstour_2011_14_h";
        public static final String HONDA_CROSSTOUR_14_L = "carversion_honda_crosstour_2011_14_l";
        public static final String HONDA_CRV_12 = "carversion_honda_crv_2012_12_14_all";
        public static final String HONDA_CRV_12_16 = "carversion_honda_crv_2012_12_16";
        public static final String HONDA_CRV_12_OVERSEA = "carversion_honda_crv_2012_12_16_oversea";
        public static final String HONDA_CRV_15_H = "carversion_honda_crv_2012_15_16_h";
        public static final String HONDA_CRV_15_L = "carversion_honda_crv_2012_15_16_l";
        public static final String HONDA_CRV_16_OVERSEAS_H = "carversion_honda_crv_2016_16_now_overseas_h";
        public static final String HONDA_CRV_17 = "carversion_honda_crv_2017";
        public static final String HONDA_CRV_17_H = "carversion_honda_crv_2017_17_20_h";
        public static final String HONDA_CRV_17_H_PORTRAIT = "carversion_honda_crv_2017_17_19_h_portrait";
        public static final String HONDA_CRV_17_L = "carversion_honda_crv_2017_17_20_l";
        public static final String HONDA_CRV_17_L_PORTRAIT = "carversion_honda_crv_2017_17_19_l_portrait";
        public static final String HONDA_CRV_21 = "carversion_honda_crv_2021_21_now_all";
        public static final String HONDA_CRV_21_HYBRID = "carversion_honda_crv_2021_21_22_hybrid";
        public static final String HONDA_CRV_21_HYBRID_ELE = "carversion_honda_crv_2021_21_22_hybrid_ele";
        public static final String HONDA_CRV_22 = "carversion_honda_crv_2022_22_now_all";
        public static final String HONDA_ELYSION_12 = "carversion_honda_elysion_2012_12_16_all";
        public static final String HONDA_ELYSION_17 = "carversion_honda_elysion_2017_17_now_all";
        public static final String HONDA_ELYSION_22 = "carversion_honda_elysion_2022_22_now_all";
        public static final String HONDA_ENVIX_19 = "carversion_honda_envix_2019_19_now_all";
        public static final String HONDA_FIT_14 = "carversion_honda_fit_2014_14_19_all";
        public static final String HONDA_FIT_20_H = "carversion_honda_fit_2020_20_now_h";
        public static final String HONDA_FIT_20_L = "carversion_honda_fit_2020_20_now_l";
        public static final String HONDA_FIT_21_PORTRAIT_H = "carversion_honda_fit_2021_21_now_h_portrait";
        public static final String HONDA_FIT_21_PORTRAIT_L = "carversion_honda_fit_2021_21_now_l_portrait";
        public static final String HONDA_GREIZ_16 = "carversion_honda_greiz_2016_16_now_all";
        public static final String HONDA_INSPIRE_19 = "carversion_honda_inspire_2019_19_now_all";
        public static final String HONDA_INTEGRA_22 = "carversion_honda_integra_2022_22_now_all";
        public static final String HONDA_JADE = "carversion_honda_jade_2013_13_17_all";
        public static final String HONDA_ODYSSEY_03_08 = "carversion_honda_odyssey_2003_03_08_all";
        public static final String HONDA_ODYSSEY_09_14 = "carversion_honda_odyssey_2009_09_14_all";
        public static final String HONDA_ODYSSEY_15 = "carversion_honda_odyssey_2009_15_21_all";
        public static final String HONDA_ODYSSEY_15_H = "carversion_honda_odyssey_2015_15_now_h";
        public static final String HONDA_ODYSSEY_15_ST = "carversion_honda_odyssey_2015_15_now_st";
        public static final String HONDA_ODYSSEY_15_T = "carversion_honda_odyssey_2015_15_now_t";
        public static final String HONDA_ODYSSEY_15_TW = "carversion_honda_odyssey_2009_15_18_tw";
        public static final String HONDA_ODYSSEY_18_TW = "carversion_honda_odyssey_2018_18_now_tw";
        public static final String HONDA_ODYSSEY_22 = "carversion_honda_odyssey_2009_22_now_all";
        public static final String HONDA_ODYSSEY_24 = "carversion_honda_odyssey_2024_24_now_all";
        public static final String HONDA_ODYSSEY_AOMEN = "carversion_honda_odyssey_2020_20_now_aomen";
        public static final String HONDA_PILOT_16_18 = "carversion_honda_pilot_2016_16_18_all";
        public static final String HONDA_SPIRIOR = "carversion_honda_spirior_2015_15_now";
        public static final String HONDA_SPIRIOR_15_17 = "carversion_honda_spirior_2015_15_17_all";
        public static final String HONDA_SPIRIOR_H = "carversion_honda_spirior_2015_15_now_h";
        public static final String HONDA_SPIRIOR_L = "carversion_honda_spirior_2015_15_now_l";
        public static final String HONDA_STEPWGN_20 = "carversion_honda_step_wgn_2015_20_21_japan";
        public static final String HONDA_STEPWGN_22 = "carversion_honda_step_wgn_2022_22_now_japan";
        public static final String HONDA_STEPWGN_23 = "carversion_honda_step_wgn_2022_23_now_japan";
        public static final String HONDA_STEPWGN_MACAO = "carversion_honda_step_wgn_2022_22_now_macao";
        public static final String HONDA_URV_17 = "carversion_honda_urv_2017_17_now_all";
        public static final String HONDA_VE1_20 = "carversion_honda_VE1_2020_20_now_all";
        public static final String HONDA_VEZEL_H = "carversion_honda_vezel_2015_15_now_h";
        public static final String HONDA_VEZEL_L = "carversion_honda_vezel_2015_15_now_l";
        public static final String HONDA_XRV = "carversion_honda_xrv_2015_15_now_all";
        public static final String HONDA_XRV_20_ALL = "carversion_honda_xrv_2022_22_now_all";
        public static final String HONDA_XRV_22 = "carversion_honda_xrv_2022_22_now_all";
        public static final String HONDA_ZRV_20_ALL = "carversion_honda_zrv_2022_22_now_all";
        public static final String HONDA_ZRV_20_D = "carversion_honda_zrv_2022_22_now_d";
    }

    public interface RequestTypeSetting {
        public static final byte REQ_BACKCAR_VIDEO_SETTING = 64;
        public static final byte REQ_CALIBRATION_COMPASS = -64;
        public static final byte REQ_DEL_HIS_TRALOILCON_INFO = 112;
        public static final byte REQ_LIVE_BACKCAR_SETTING = 96;
        public static final byte REQ_SETTING_AREA = -63;
        public static final byte REQ_TIME_SETTING = 80;
    }

    public static List<String> getNotVisbleMenus(Context context) {
        String carVersionKey = CanConfigUtil.getConfigFromDb(context).getCarVersionKey();
        CanConfigUtil.getConfigFromDb(context).getCanProviderKey();
        ArrayList arrayList = new ArrayList();
        if (!carVersionKey.contains(CarVersions.HONDA_CIVIC_2016) && !carVersionKey.equals(CarVersions.HONDA_AVANCIER_17) && !carVersionKey.equals(CarVersions.HONDA_CRV_17_L) && !carVersionKey.equals(CarVersions.HONDA_CRV_17_H) && !carVersionKey.equals(CarVersions.HONDA_CRV_12) && !carVersionKey.equals(CarVersions.HONDA_CRIDER_19) && !carVersionKey.equals(CarVersions.HONDA_INSPIRE_19) && !carVersionKey.equals(CarVersions.HONDA_ENVIX_19) && !carVersionKey.contains(CarVersions.HONDA_ACCORD) && !carVersionKey.contains(CarVersions.HONDA_ODYSSEY_15_TW) && !carVersionKey.contains(CarVersions.HONDA_BREEZE_20) && !carVersionKey.contains(CarVersions.HONDA_VE1_20) && !carVersionKey.contains(CarVersions.HONDA_ELYSION_17) && !carVersionKey.contains(CarVersions.HONDA_ODYSSEY_15) && !carVersionKey.contains(CarVersions.HONDA_CRV_21) && !carVersionKey.contains(CarVersions.HONDA_INTEGRA_22) && !carVersionKey.equals(CarVersions.HONDA_ZRV_20_D) && !carVersionKey.equals(CarVersions.HONDA_ZRV_20_ALL) && !carVersionKey.equals(CarVersions.HONDA_CIVIL_06)) {
            arrayList.add("feature_central_settings");
        }
        if (!carVersionKey.equals(CarVersions.HONDA_ODYSSEY_09_14) && !carVersionKey.equals(CarVersions.HONDA_CIVIL_12) && !carVersionKey.equals(CarVersions.HONDA_ACCORD8) && !carVersionKey.equals(CarVersions.HONDA_CROSSTOUR_12)) {
            arrayList.add("feature_cd_settings");
        }
        if (!carVersionKey.equals(CarVersions.HONDA_AVANCIER_17) && !carVersionKey.equals(CarVersions.HONDA_ZRV_20_D) && !carVersionKey.equals(CarVersions.HONDA_ZRV_20_ALL)) {
            arrayList.add("feature_amp_settings");
        }
        if (carVersionKey.equals(CarVersions.HONDA_CRV_17_L) || carVersionKey.equals(CarVersions.HONDA_CRV_17_H) || carVersionKey.equals(CarVersions.HONDA_CRIDER_19) || carVersionKey.equals(CarVersions.HONDA_ODYSSEY_03_08) || carVersionKey.equals(CarVersions.HONDA_ODYSSEY_09_14) || carVersionKey.equals(CarVersions.HONDA_INSPIRE_19) || carVersionKey.equals(CarVersions.HONDA_ENVIX_19) || carVersionKey.equals(CarVersions.HONDA_ELYSION_12) || carVersionKey.contains(CarVersions.HONDA_SPIRIOR) || carVersionKey.contains(CarVersions.HONDA_CIVIL_12) || carVersionKey.contains(CarVersions.HONDA_CIVIL_06)) {
            arrayList.add("feature_trip_settings");
        }
        if (!carVersionKey.contains(CarVersions.HONDA_CIVIC_2016) && !carVersionKey.contains(CarVersions.HONDA_CRV_17) && !carVersionKey.contains(CarVersions.HONDA_ACCORD_22) && !carVersionKey.contains(CarVersions.HONDA_BREEZE_20)) {
            arrayList.add("feature_air_control");
        }
        if (!carVersionKey.contains(CarVersions.HONDA_ODYSSEY_03_08) && !carVersionKey.contains(CarVersions.HONDA_ODYSSEY_09_14)) {
            arrayList.add("feature_small_screen");
        }
        if (carVersionKey.contains(CarVersions.HONDA_CIVIL_06)) {
            arrayList.add(AbsParams.FunstionMenus.MENU_COMPASS_INFO);
        }
        return arrayList;
    }

    public static final void saveMediaVisibility(Context context) {
        MediaBoxInfo mediaBoxInfo = new MediaBoxInfo();
        mediaBoxInfo.mTrackCount = CanConstant.AC_TYPE.AC_AUTO;
        mediaBoxInfo.mPlayTime = 1;
        mediaBoxInfo.mSinglePlay = (byte) 1;
        mediaBoxInfo.mRptPlay = (byte) 1;
        mediaBoxInfo.mRandomPlay = (byte) 1;
        mediaBoxInfo.mScan = (byte) 1;
        mediaBoxInfo.mDiskRptPlay = (byte) 1;
        mediaBoxInfo.mDiskRandomPlay = (byte) 1;
        mediaBoxInfo.mDiskScan = (byte) 1;
        mediaBoxInfo.mSixDisk = (byte) 1;
        mediaBoxInfo.mWma = (byte) 1;
        mediaBoxInfo.mMp3 = (byte) 1;
        mediaBoxInfo.mAirtstName = CanConstant.AC_TYPE.AC_AUTO;
        mediaBoxInfo.mAlbumName = CanConstant.AC_TYPE.AC_AUTO;
        mediaBoxInfo.mTrackName = CanConstant.AC_TYPE.AC_AUTO;
        mediaBoxInfo.mMenuStr = CanConstant.AC_TYPE.AC_AUTO;
        ShareUtil.saveMediaBoxEnable(mediaBoxInfo, context);
        MediaBoxInfo mediaBoxInfo2 = new MediaBoxInfo();
        mediaBoxInfo2.mMediaType = (byte) 1;
        mediaBoxInfo2.mTrackCount = CanConstant.AC_TYPE.AC_AUTO;
        mediaBoxInfo2.mPlayTime = 1;
        mediaBoxInfo2.mSinglePlay = (byte) 1;
        mediaBoxInfo2.mRptPlay = (byte) 1;
        mediaBoxInfo2.mRandomPlay = (byte) 1;
        mediaBoxInfo2.mScan = (byte) 1;
        mediaBoxInfo2.mAirtstName = CanConstant.AC_TYPE.AC_AUTO;
        mediaBoxInfo2.mAlbumName = CanConstant.AC_TYPE.AC_AUTO;
        mediaBoxInfo2.mTrackName = CanConstant.AC_TYPE.AC_AUTO;
        mediaBoxInfo2.mMenuStr = CanConstant.AC_TYPE.AC_AUTO;
        ShareUtil.saveMediaBoxEnable(mediaBoxInfo2, context);
    }

    public static final void savePanelVisibility(Context context) {
        ShareUtil.saveStrData(context, ShareUtil.KEY_PANEL, CanConfigUtil.getConfigFromDb(context).getCarVersionKey().equals(CarVersions.HONDA_CIVIL_06) ? "backlight,menu,audio,back,map,climate,info,Up,Down,Left,Right,ok,Left knob,Right knob" : "");
    }

    public static final void setAirViewVisibility(Context context) {
        String carVersionKey = CanConfigUtil.getConfigFromDb(context).getCarVersionKey();
        String canProviderKey = CanConfigUtil.getConfigFromDb(context).getCanProviderKey();
        AirConditionState airConditionState = new AirConditionState();
        airConditionState.mACMode = true;
        airConditionState.mAirMode_UpDown = true;
        airConditionState.mAirMode_ParallelDown = true;
        airConditionState.mAirMode_Parallel = true;
        airConditionState.mAirMode_Down = true;
        airConditionState.mRear = true;
        airConditionState.mMaxAc = true;
        if (CanProducer.ProtocalProducer.HIWORLD_5AA5.getCanProviderKey().equals(canProviderKey)) {
            airConditionState.mBackAuto = true;
            airConditionState.mBackAirLock = true;
            airConditionState.mBackAirMode_Parallel = true;
            airConditionState.mBackAirMode_Down = true;
            airConditionState.mBackAirMode_ParallelDown = true;
        }
        if (CanProducer.ProtocalProducer.RAISE_2E.getCanProviderKey().equals(canProviderKey)) {
            airConditionState.mLeftSeatHeat = (byte) 1;
            airConditionState.mLeftSeatCold = (byte) 1;
            airConditionState.mRightSeatHeat = (byte) 1;
            airConditionState.mRightSeatCold = (byte) 1;
            airConditionState.mDual = true;
            airConditionState.mSync = true;
            airConditionState.mBackAirLock = true;
            airConditionState.mBackAuto = true;
        }
        if (CanUtil.isScreenPortraitStatus(context)) {
            airConditionState.mACSwitch = true;
            airConditionState.mFrontWindowDefog = true;
            airConditionState.mBackWindowDefog = true;
            if (carVersionKey.equals(CarVersions.HONDA_CIVIC_16_L) || carVersionKey.equals(CarVersions.HONDA_CIVIC_16_H)) {
                airConditionState.mAuto = true;
                airConditionState.mSync = true;
            }
            if (carVersionKey.contains(CarVersions.HONDA_CRV_17)) {
                airConditionState.mAuto = true;
                airConditionState.mMaxAc = true;
                airConditionState.mSync = true;
            } else if (carVersionKey.equals(CarVersions.HONDA_CIVIL_14_H)) {
                airConditionState.mAuto = true;
            } else if (carVersionKey.equals(CarVersions.HONDA_AVANCIER_17)) {
                airConditionState.mSync = true;
                airConditionState.mAuto = true;
                airConditionState.mLeftSeatHeat = (byte) 1;
                airConditionState.mRightSeatHeat = (byte) 1;
                airConditionState.mLeftSeatCold = (byte) 1;
                airConditionState.mRightSeatCold = (byte) 1;
            }
        }
        if (carVersionKey.equals(CarVersions.HONDA_ACCORD_22)) {
            airConditionState.mACSwitch = true;
            airConditionState.mLeftSeatHeat = (byte) 1;
            airConditionState.mLeftSeatCold = (byte) 1;
            airConditionState.mRightSeatHeat = (byte) 1;
            airConditionState.mRightSeatCold = (byte) 1;
            airConditionState.mDual = true;
            airConditionState.mFrontWindowDefog = true;
            airConditionState.mBackWindowDefog = true;
            airConditionState.mAuto = true;
            airConditionState.mInsideOrOutSideRoot = true;
        }
        ShareUtil.saveAirStateEnable(airConditionState, context);
    }

    public static final void setAmpStateVisibility(Context context) {
        String canProviderKey = CanConfigUtil.getConfigFromDb(context).getCanProviderKey();
        AMPState aMPState = new AMPState();
        aMPState.mTreble = (byte) 1;
        aMPState.mMiddle = (byte) 1;
        aMPState.mBass = (byte) 1;
        aMPState.mWeightBass = (byte) 1;
        aMPState.mVolume = (byte) 1;
        aMPState.mSoundEffect = (byte) 1;
        aMPState.mAsl = (byte) 1;
        if (CanProducer.ProtocalProducer.HIWORLD_5AA5.getCanProviderKey().equals(canProviderKey)) {
            aMPState.mVolumeSeekbarEnable = (byte) 0;
            aMPState.mBassSeekbarEnable = (byte) 0;
            aMPState.mMiddleSeekbarEnable = (byte) 0;
            aMPState.mTrebleSeekbarEnable = (byte) 0;
            aMPState.mWeightBassSeekbarEnable = (byte) 0;
        }
        if (CanProducer.ProtocalProducer.BINARY_2E.getCanProviderKey().equals(canProviderKey) || CanProducer.ProtocalProducer.RAISE_2E.getCanProviderKey().equals(canProviderKey)) {
            aMPState.mReset = (byte) 1;
        }
        aMPState.mFaderMax = (byte) 18;
        aMPState.mBalanceMax = (byte) 18;
        aMPState.mTrebleMax = (byte) 12;
        aMPState.mMiddleMax = (byte) 12;
        aMPState.mBassMax = (byte) 12;
        aMPState.mWeightBassMax = (byte) 12;
        ShareUtil.saveAmpEnable(aMPState, context);
    }
}
