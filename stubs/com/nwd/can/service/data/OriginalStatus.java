package com.nwd.can.service.data;

/* loaded from: classes.dex */
public class OriginalStatus {
    public byte mState;

    public interface StatusType {
        public static final byte AUX = 4;
        public static final byte CD = 2;
        public static final byte MUSIC = 5;
        public static final byte OFF = 0;
        public static final byte RADIO = 1;
        public static final byte SETUP = 7;
        public static final byte TEL = 6;
        public static final byte USB = 3;
    }
}
