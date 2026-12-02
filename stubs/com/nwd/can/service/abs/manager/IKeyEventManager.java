package com.nwd.can.service.abs.manager;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public interface IKeyEventManager extends IAbsManager {

    public interface IOsKeyListener {
        void onOsKeyClick(String str);

        void onSwcKeyClick(byte b);
    }

    void executeMcuKeyCode(byte b);

    void handleKeyEvent(byte b, byte b2, byte b3);

    void handleKeyEvent4Hiworld(byte b, byte b2, byte b3);

    void on360KeyPress(Context context, boolean z);

    void removeKeyClick(byte b, int i);

    void replaceLongClickKey(byte[] bArr, byte[] bArr2);

    void setKeyDefine(Map<Byte, Byte> map, HashMap<String, byte[][]> hashMap, byte[][] bArr);

    void setOsKeyListener(IOsKeyListener iOsKeyListener);

    void setPanelKeyDefine(Map<Byte, Byte> map);
}
