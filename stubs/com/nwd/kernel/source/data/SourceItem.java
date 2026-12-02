package com.nwd.kernel.source.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.tools.r8.GeneratedOutlineSupport;

/* loaded from: classes2.dex */
public class SourceItem implements Cloneable, Parcelable {
    public static final Parcelable.Creator<SourceItem> CREATOR = new Parcelable.Creator<SourceItem>() { // from class: com.nwd.kernel.source.data.SourceItem.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SourceItem createFromParcel(Parcel parcel) {
            return new SourceItem(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SourceItem[] newArray(int i) {
            return null;
        }
    };
    public static final byte EVENT_APP_IN = 1;
    public static final byte EVENT_APP_OUT = 2;
    public static final byte EVENT_BT_CALL = 100;
    public boolean isEntity;
    public boolean isPowerOffMarkApp;
    public boolean isPowerOnNeedChangeSource2Android;
    public boolean isSpeciallySource;
    public int mAppid;
    public String mClassName;
    public int mDeviceType;
    public byte mEvent;
    public byte mExitMode;
    public String mPackageName;
    public byte mProitity;
    public int mSourceProperty;
    public byte mSourceType;
    public byte mSourceid;

    public SourceItem() {
        this.mSourceid = (byte) -1;
        this.mAppid = -1;
        this.isEntity = true;
        this.isSpeciallySource = false;
        this.isPowerOffMarkApp = false;
        this.isPowerOnNeedChangeSource2Android = false;
    }

    public SourceItem(Parcel parcel) {
        this.mSourceid = (byte) -1;
        this.mAppid = -1;
        this.isEntity = true;
        this.isSpeciallySource = false;
        this.isPowerOffMarkApp = false;
        this.isPowerOnNeedChangeSource2Android = false;
        this.mAppid = parcel.readInt();
        this.mClassName = parcel.readString();
        this.mDeviceType = parcel.readInt();
        this.mEvent = parcel.readByte();
        this.mExitMode = parcel.readByte();
        this.mPackageName = parcel.readString();
        this.mProitity = parcel.readByte();
        this.mSourceid = parcel.readByte();
        this.mSourceProperty = parcel.readInt();
        this.mSourceType = parcel.readByte();
        this.isEntity = parcel.readInt() == 1;
        this.isPowerOffMarkApp = parcel.readInt() == 1;
        this.isPowerOnNeedChangeSource2Android = parcel.readInt() == 1;
        this.isSpeciallySource = parcel.readInt() == 1;
    }

    public Object clone() throws CloneNotSupportedException {
        SourceItem sourceItem = new SourceItem();
        sourceItem.mAppid = this.mAppid;
        sourceItem.mClassName = this.mClassName;
        sourceItem.mDeviceType = this.mDeviceType;
        sourceItem.mEvent = this.mEvent;
        sourceItem.mExitMode = this.mExitMode;
        sourceItem.mPackageName = this.mPackageName;
        sourceItem.mProitity = this.mProitity;
        sourceItem.mSourceid = this.mSourceid;
        sourceItem.mSourceProperty = this.mSourceProperty;
        sourceItem.mSourceType = this.mSourceType;
        sourceItem.isEntity = this.isEntity;
        sourceItem.isPowerOffMarkApp = this.isPowerOffMarkApp;
        sourceItem.isPowerOnNeedChangeSource2Android = this.isPowerOnNeedChangeSource2Android;
        sourceItem.isSpeciallySource = this.isSpeciallySource;
        return sourceItem;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        SourceItem sourceItem = (SourceItem) obj;
        return this.mAppid == sourceItem.getAppid() && this.isEntity == sourceItem.isEntity() && this.mClassName.equals(sourceItem.getClassName());
    }

    public int getAppid() {
        return this.mAppid;
    }

    public String getClassName() {
        return this.mClassName;
    }

    public int getDeviceType() {
        return this.mDeviceType;
    }

    public byte getEvent() {
        return this.mEvent;
    }

    public byte getExitMode() {
        return this.mExitMode;
    }

    public String getPackageName() {
        return this.mPackageName;
    }

    public byte getProitity() {
        return this.mProitity;
    }

    public int getSourceProperty() {
        return this.mSourceProperty;
    }

    public byte getSourceType() {
        return this.mSourceType;
    }

    public byte getSourceid() {
        return this.mSourceid;
    }

    public boolean isEntity() {
        return this.isEntity;
    }

    public boolean isPowerOffMarkApp() {
        return this.isPowerOffMarkApp;
    }

    public boolean isPowerOnNeedChangeSource2Android() {
        return this.isPowerOnNeedChangeSource2Android;
    }

    public boolean isSpeciallySource() {
        return this.isSpeciallySource;
    }

    public void setAppid(int i) {
        this.mAppid = i;
    }

    public void setClassName(String str) {
        this.mClassName = str;
    }

    public void setDeviceType(int i) {
        this.mDeviceType = i;
    }

    public void setEntity(boolean z) {
        this.isEntity = z;
    }

    public void setEvent(byte b) {
        this.mEvent = b;
    }

    public void setExitMode(byte b) {
        this.mExitMode = b;
    }

    public void setPackageName(String str) {
        this.mPackageName = str;
    }

    public void setPowerOffMarkApp(boolean z) {
        this.isPowerOffMarkApp = z;
    }

    public void setPowerOnNeedChangeSource2Android(boolean z) {
        this.isPowerOnNeedChangeSource2Android = z;
    }

    public void setProitity(byte b) {
        this.mProitity = b;
    }

    public void setSourceProperty(int i) {
        this.mSourceProperty = i;
    }

    public void setSourceType(byte b) {
        this.mSourceType = b;
    }

    public void setSourceid(byte b) {
        this.mSourceid = b;
    }

    public void setSpeciallySource(boolean z) {
        this.isSpeciallySource = z;
    }

    public String toString() {
        StringBuilder outline43 = GeneratedOutlineSupport.outline43("Appid = ");
        outline43.append(this.mAppid);
        outline43.append(",SourceId=");
        outline43.append((int) this.mSourceid);
        outline43.append(",proitity=");
        outline43.append((int) this.mProitity);
        outline43.append(",deviceType=");
        outline43.append(this.mDeviceType);
        outline43.append(",packagename=");
        outline43.append(this.mPackageName);
        outline43.append(",className = ");
        outline43.append(this.mClassName);
        outline43.append(",isEntity = ");
        outline43.append(this.isEntity);
        outline43.append(",mSourceProperty = ");
        outline43.append(this.mSourceProperty);
        outline43.append(",isSpeciallySource");
        outline43.append(this.isSpeciallySource);
        outline43.append(",isPowerOffMarkApp = ");
        outline43.append(this.isPowerOffMarkApp);
        outline43.append(",isPowerOnNeedChangeSource2Android = ");
        outline43.append(this.isPowerOnNeedChangeSource2Android);
        outline43.append(",event = ");
        outline43.append((int) this.mEvent);
        return outline43.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mAppid);
        parcel.writeString(this.mClassName);
        parcel.writeInt(this.mDeviceType);
        parcel.writeByte(this.mEvent);
        parcel.writeByte(this.mExitMode);
        parcel.writeString(this.mPackageName);
        parcel.writeByte(this.mProitity);
        parcel.writeByte(this.mSourceid);
        parcel.writeInt(this.mSourceProperty);
        parcel.writeByte(this.mSourceType);
        parcel.writeInt(this.isEntity ? 1 : 0);
        parcel.writeInt(this.isPowerOffMarkApp ? 1 : 0);
        parcel.writeInt(this.isPowerOnNeedChangeSource2Android ? 1 : 0);
        parcel.writeInt(this.isSpeciallySource ? 1 : 0);
    }
}
