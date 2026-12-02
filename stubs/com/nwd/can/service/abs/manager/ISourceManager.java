package com.nwd.can.service.abs.manager;

import android.content.Context;
import com.nwd.can.sdk.data.media.AbsMediaInfo;
import com.nwd.kernel.source.data.SourceItem;
import java.util.ArrayList;

/* loaded from: classes.dex */
public interface ISourceManager extends IAbsManager {

    public interface IAppPackageListener {
        void onAppPackageChange(String str);
    }

    public interface ICanCarPlayerControlListener {
        void onCanCarPlayerKeyClick(byte b, byte b2);

        void onCanCarPlayerModelChange(byte b);
    }

    public interface ICanSourceChangeListener {
        void onCanSourceChange(int i);

        void onCanSourceChange(int i, AbsMediaInfo absMediaInfo);
    }

    public interface IKernelInitCompletedListener {
        void onKernelInitCompleted();
    }

    int getCurrentSourceId();

    void sendExtraSourceItems(Context context, ArrayList<SourceItem> arrayList);

    void setAppPackageListener(IAppPackageListener iAppPackageListener);

    void setCarPlayerControlListener(ICanCarPlayerControlListener iCanCarPlayerControlListener);

    void setKernelInitCompletedListener(IKernelInitCompletedListener iKernelInitCompletedListener);

    void setSourceChangeListener(ICanSourceChangeListener iCanSourceChangeListener);

    void setSourceChangeListener(ICanSourceChangeListener iCanSourceChangeListener, boolean z);
}
