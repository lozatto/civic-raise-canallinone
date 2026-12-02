package com.nwd.can.service.util.task;

import android.os.Handler;
import android.os.Message;
import com.android.tools.r8.GeneratedOutlineSupport;
import com.nwd.can.sdk.util.ALog;

/* loaded from: classes2.dex */
public class TimeTask {
    public static final int MSG_TIME_COUNT = 1;
    public OnTimeChangeListener mOnTimeChangeListener;
    public int COUNT_DELAYMILLIS = 1000;
    public int mTaskSecondCount = 0;
    public Handler mHandler = new Handler() { // from class: com.nwd.can.service.util.task.TimeTask.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                TimeTask.this.mHandler.sendEmptyMessageDelayed(1, TimeTask.this.COUNT_DELAYMILLIS);
                TimeTask.this.updateDailingTimeToCan();
            }
        }
    };

    public interface OnTimeChangeListener {
        void onTimeChange(int i, int i2, int i3, String[] strArr, String str);
    }

    public TimeTask(OnTimeChangeListener onTimeChangeListener) {
        this.mOnTimeChangeListener = onTimeChangeListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateDailingTimeToCan() {
        Object sb;
        int i = this.mTaskSecondCount + 1;
        this.mTaskSecondCount = i;
        int i2 = i >= 60 ? i / 60 : 0;
        int i3 = i2 >= 60 ? i2 / 60 : 0;
        int i4 = this.mTaskSecondCount - (i2 * 60);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i3 > 9 ? Integer.valueOf(i3) : GeneratedOutlineSupport.outline32("0", i3));
        sb2.append(":");
        sb2.append(i2 > 9 ? Integer.valueOf(i2) : GeneratedOutlineSupport.outline32("0", i2));
        sb2.append(":");
        sb2.append(i4 > 9 ? Integer.valueOf(i4) : GeneratedOutlineSupport.outline32("0", i4));
        String sb3 = sb2.toString();
        String valueOf = String.valueOf(i3 > 9 ? Integer.valueOf(i3) : GeneratedOutlineSupport.outline32("0", i3));
        int i5 = i2 % 60;
        if (i5 > 9) {
            sb = Integer.valueOf(i2);
        } else {
            StringBuilder outline43 = GeneratedOutlineSupport.outline43("0");
            if (i5 <= 1) {
                i5 = i2;
            }
            outline43.append(i5);
            sb = outline43.toString();
        }
        String[] strArr = {valueOf, String.valueOf(sb), String.valueOf(i4 > 9 ? Integer.valueOf(i4) : GeneratedOutlineSupport.outline32("0", i4))};
        ALog.print(sb3);
        OnTimeChangeListener onTimeChangeListener = this.mOnTimeChangeListener;
        if (onTimeChangeListener != null) {
            onTimeChangeListener.onTimeChange(i3, i2, i4, strArr, sb3);
        }
    }

    public void release() {
        this.mTaskSecondCount = 0;
        this.mOnTimeChangeListener = null;
    }

    public void setDelayMillis4Count(int i) {
        this.mTaskSecondCount = i;
    }

    public void startTask() {
        if (this.mOnTimeChangeListener != null) {
            this.mHandler.sendEmptyMessage(1);
        }
    }

    public void stopTask() {
        this.mTaskSecondCount = 0;
        this.mHandler.removeMessages(1);
    }
}
