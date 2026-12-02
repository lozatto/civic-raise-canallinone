package com.nwd.can.sdk.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.tools.r8.GeneratedOutlineSupport;
import java.util.Arrays;

/* loaded from: classes.dex */
public class CanSetting implements Parcelable {
    public static final Parcelable.Creator<CanSetting> CREATOR = new Parcelable.Creator<CanSetting>() { // from class: com.nwd.can.sdk.data.CanSetting.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CanSetting createFromParcel(Parcel parcel) {
            return new CanSetting(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CanSetting[] newArray(int i) {
            return new CanSetting[i];
        }
    };
    public byte[] mData;
    public byte mSettingType;
    public byte mValue;

    public interface SettingTypeWY {
        public static final byte AUX = -119;
        public static final byte CAN_MCU = -109;
        public static final byte DISPLAY_STATE = -110;
        public static final byte RESOLUTION = -121;
        public static final byte TOUCH = -80;
    }

    public CanSetting() {
    }

    public CanSetting(Parcel parcel) {
        this.mSettingType = parcel.readByte();
        this.mValue = parcel.readByte();
        this.mData = parcel.createByteArray();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder outline43 = GeneratedOutlineSupport.outline43("CanSetting{mSettingType=");
        outline43.append((int) this.mSettingType);
        outline43.append(", mValue=");
        outline43.append((int) this.mValue);
        outline43.append(", mData=");
        outline43.append(Arrays.toString(this.mData));
        outline43.append('}');
        return outline43.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.mSettingType);
    }
}
