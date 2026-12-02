package com.nwd.can.service.abs.manager;

/* loaded from: classes.dex */
public interface ILanguageManager extends IAbsManager {

    public interface ILanguageChangeListener {
        void onLanguageChange(byte b);
    }

    public interface LanguageType {
        public static final byte ar_AE = 34;
        public static final byte ar_EG = 15;
        public static final byte bg_BG = 30;
        public static final byte cs_CZ = 17;
        public static final byte da_DK = 11;
        public static final byte de_AT = 31;
        public static final byte de_DE = 2;
        public static final byte el_GR = 19;
        public static final byte en_GB = 33;
        public static final byte en_US = 1;
        public static final byte es_ES = 4;
        public static final byte es_MX = 25;
        public static final byte es_PY = 35;
        public static final byte et_EE = 36;
        public static final byte fi_FI = 13;
        public static final byte fr_FR = 3;
        public static final byte he_HE = 38;
        public static final byte hu_HU = 18;
        public static final byte in_IN = 39;
        public static final byte it_IT = 5;
        public static final byte ja_JP = 21;
        public static final byte ko_KR = 20;
        public static final byte lt_LT = 32;
        public static final byte ma_MA = 40;
        public static final byte nb_NO = 14;
        public static final byte nl_NL = 6;
        public static final byte pl_PL = 23;
        public static final byte pt_BR = 26;
        public static final byte pt_PT = 7;
        public static final byte ro_RO = 28;
        public static final byte ru_RU = 9;
        public static final byte sk_SK = 16;
        public static final byte sl_SI = 29;
        public static final byte sr_RS = 27;
        public static final byte sv_SE = 12;
        public static final byte th_TH = 24;
        public static final byte tr_TR = 8;
        public static final byte uk_UA = 10;
        public static final byte vi_VI = 37;
        public static final byte zh_CN = 0;
        public static final byte zh_TW = 22;
    }

    void setLanguageChangeListener(ILanguageChangeListener iLanguageChangeListener);
}
