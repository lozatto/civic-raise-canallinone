package com.nwd.can.sdk.util;

import android.content.Context;
import android.util.TypedValue;

/* loaded from: classes.dex */
public class ScreenAutoUtil {
    public static int dp2px(Context context, int i) {
        return (int) TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    public static int sp2px(Context context, int i) {
        return (int) TypedValue.applyDimension(2, i, context.getResources().getDisplayMetrics());
    }
}
