package com.nwd.can.sdk.outer.broadcast;

import android.content.Context;
import android.content.Intent;
import com.nwd.can.sdk.data.define.CanDefine;

/* loaded from: classes.dex */
public class OuterBroadcastSender {
    public static final void requestAcSetting(Context context, byte b) {
        Intent intent = new Intent(CanDefine.ACTION_AIR_CONTROL_KEY);
        intent.putExtra(CanDefine.EXTRA_AIR_CONTROL_KEY, b);
        context.sendBroadcast(intent);
    }

    public static final void requestCanVolumeSetting(Context context, int i, int i2) {
        Intent intent = new Intent(CanDefine.ACTION_PLATFORM_SEND_CAN_VOLUME);
        intent.putExtra(CanDefine.EXTRA_SET_VOLUME, i);
        intent.putExtra(CanDefine.EXTRA_SET_VOLUME_VALUE, i2);
        context.sendBroadcast(intent);
    }

    public static final void sendMediaPlayInfo(Context context, int i, boolean z, int i2, int i3, String str, String str2, String str3, String str4, int i4, int i5) {
        Intent intent = new Intent(CanDefine.ACTION_SEND_MEDIA_PLAY_INFO);
        intent.putExtra(CanDefine.EXTRA_MEDIA_APP_ID, i);
        intent.putExtra(CanDefine.EXTRA_MEDIA_APP_SRC_INOUT, z ? 1 : 0);
        intent.putExtra(CanDefine.EXTRA_MEDIA_CURRENT_POSITION, i2);
        intent.putExtra(CanDefine.EXTRA_MEDIA_TOTAL_SIZE, i3);
        intent.putExtra(CanDefine.EXTRA_MEDIA_NAME, str);
        intent.putExtra(CanDefine.EXTRA_MEDIA_ARTIST, str2);
        intent.putExtra(CanDefine.EXTRA_MEDIA_ABLUM, str3);
        intent.putExtra(CanDefine.EXTRA_MEDIA_FOLDER_NAME, str4);
        intent.putExtra(CanDefine.EXTRA_MEDIA_FOLDER_INDEX, i4);
        intent.putExtra(CanDefine.EXTRA_MEDIA_SOURCE, i5);
        context.sendBroadcast(intent);
    }

    public static final void sendMediaPlayModel(Context context, int i) {
        Intent intent = new Intent(CanDefine.ACTION_SEND_MEDIA_PLAY_MODEL);
        intent.putExtra("extra_meida_duration", i);
        context.sendBroadcast(intent);
    }

    public static final void sendMediaPlayTime(Context context, long j, long j2) {
        Intent intent = new Intent(CanDefine.ACTION_SEND_MEDIA_PLAY_TIME);
        intent.putExtra("extra_meida_duration", j);
        intent.putExtra(CanDefine.EXTRA_MEDIA_TOTAL_TIME, j2);
        context.sendBroadcast(intent);
    }

    public static final void sendMediaSourceToCanForMcu(Context context, int i, boolean z) {
        Intent intent = new Intent(CanDefine.ACTION_SEND_APP_MEDIA_SOURCE_IN_OUT);
        intent.putExtra(CanDefine.EXTRA_MEDIA_APP_ID, i);
        intent.putExtra(CanDefine.EXTRA_MEDIA_APP_SRC_INOUT, z ? 1 : 0);
        context.sendBroadcast(intent);
    }

    public void appStart4OriginalSource(Context context, int i) {
        Intent intent = new Intent(CanDefine.ACTION_START_APP_TO_CAN_4ORIGINAL);
        intent.putExtra(CanDefine.EXTRA_ORIGINAL_APP_ID, i);
        context.sendBroadcast(intent);
    }

    public void appStart4Outer(Context context, int i, int i2) {
        Intent intent = new Intent(CanDefine.ACTION_SEND_SOURCE_TO_CANBUS_4OUTER);
        intent.putExtra(CanDefine.EXTRA_SOURCEID_4OUTER, i);
        intent.putExtra(CanDefine.EXTRA_APPID_4OUTER, i2);
        context.sendBroadcast(intent);
    }
}
