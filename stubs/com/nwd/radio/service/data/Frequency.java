package com.nwd.radio.service.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.tools.r8.GeneratedOutlineSupport;

/* loaded from: classes2.dex */
public class Frequency implements Parcelable {
    public static final Parcelable.Creator<Frequency> CREATOR = new Parcelable.Creator<Frequency>() { // from class: com.nwd.radio.service.data.Frequency.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Frequency createFromParcel(Parcel parcel) {
            return new Frequency(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Frequency[] newArray(int i) {
            return new Frequency[i];
        }
    };
    public byte mBandType;
    public int mFrequency;
    public String mPSName;

    public Frequency(byte b, int i, String str) {
        this.mBandType = b;
        this.mFrequency = i;
        this.mPSName = str;
    }

    public Frequency(Parcel parcel) {
        this.mBandType = parcel.readByte();
        this.mPSName = parcel.readString();
        this.mFrequency = parcel.readInt();
    }

    public void copy(Frequency frequency) {
        this.mFrequency = frequency.getFrequency();
        this.mBandType = frequency.getBandType();
        this.mPSName = frequency.getPSName();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Frequency)) {
            return super.equals(obj);
        }
        Frequency frequency = (Frequency) obj;
        return this.mFrequency == frequency.getFrequency() && this.mBandType == frequency.getBandType();
    }

    public byte getBandType() {
        return this.mBandType;
    }

    public int getFrequency() {
        return this.mFrequency;
    }

    public String getPSName() {
        return this.mPSName;
    }

    public void setBandType(byte b) {
        this.mBandType = b;
    }

    public void setFrequency(int i) {
        this.mFrequency = i;
    }

    public void setPSName(String str) {
        this.mPSName = str;
    }

    public String toString() {
        StringBuilder outline43 = GeneratedOutlineSupport.outline43("frequency = ");
        outline43.append(this.mFrequency);
        outline43.append(",band = ");
        outline43.append((int) this.mBandType);
        outline43.append(",psname=");
        outline43.append(this.mPSName);
        return outline43.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.mBandType);
        parcel.writeString(this.mPSName);
        parcel.writeInt(this.mFrequency);
    }
}
