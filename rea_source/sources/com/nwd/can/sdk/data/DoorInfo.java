package com.nwd.can.sdk.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.tools.r8.GeneratedOutlineSupport;

/* loaded from: classes.dex */
public class DoorInfo implements Parcelable {
    public static final Parcelable.Creator<DoorInfo> CREATOR = new Parcelable.Creator<DoorInfo>() { // from class: com.nwd.can.sdk.data.DoorInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DoorInfo createFromParcel(Parcel parcel) {
            return new DoorInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DoorInfo[] newArray(int i) {
            return new DoorInfo[i];
        }
    };
    public byte mBackLeftDoor;
    public byte mBackLeftDoorLock;
    public byte mBackRightDoor;
    public byte mBackRightDoorLock;
    public byte mFrontCover;
    public byte mFrontLeftDoor;
    public byte mFrontLeftDoorLock;
    public byte mFrontRightDoor;
    public byte mFrontRightDoorLock;
    public int mSkyWindow;
    public byte mTrunk;

    public DoorInfo() {
        this.mSkyWindow = 2;
    }

    public DoorInfo(Parcel parcel) {
        this.mSkyWindow = 2;
        this.mFrontLeftDoor = parcel.readByte();
        this.mFrontRightDoor = parcel.readByte();
        this.mBackLeftDoor = parcel.readByte();
        this.mBackRightDoor = parcel.readByte();
        this.mTrunk = parcel.readByte();
        this.mFrontCover = parcel.readByte();
        this.mSkyWindow = parcel.readByte();
        this.mFrontLeftDoorLock = parcel.readByte();
        this.mFrontRightDoorLock = parcel.readByte();
        this.mBackLeftDoorLock = parcel.readByte();
        this.mBackRightDoorLock = parcel.readByte();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean isDoorStatusNotEquals(DoorInfo doorInfo) {
        if (doorInfo == null) {
            return false;
        }
        return (this.mFrontLeftDoor == doorInfo.mFrontLeftDoor && this.mFrontRightDoor == doorInfo.mFrontRightDoor && this.mBackLeftDoor == doorInfo.mBackLeftDoor && this.mBackRightDoor == doorInfo.mBackRightDoor && this.mTrunk == doorInfo.mTrunk && this.mFrontCover == doorInfo.mFrontCover && this.mSkyWindow == doorInfo.mSkyWindow) ? false : true;
    }

    public String toString() {
        StringBuilder outline43 = GeneratedOutlineSupport.outline43("Door: FL=");
        outline43.append((int) this.mFrontLeftDoor);
        outline43.append(" FR=");
        outline43.append((int) this.mFrontRightDoor);
        outline43.append(" BL=");
        outline43.append((int) this.mBackLeftDoor);
        outline43.append(" BR=");
        outline43.append((int) this.mBackRightDoor);
        outline43.append(" Trunk=");
        outline43.append((int) this.mTrunk);
        return outline43.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.mFrontLeftDoor);
        parcel.writeByte(this.mFrontRightDoor);
        parcel.writeByte(this.mBackLeftDoor);
        parcel.writeByte(this.mBackRightDoor);
        parcel.writeByte(this.mTrunk);
        parcel.writeByte(this.mFrontCover);
        parcel.writeInt(this.mSkyWindow);
        parcel.writeByte(this.mFrontLeftDoorLock);
        parcel.writeByte(this.mFrontRightDoorLock);
        parcel.writeByte(this.mBackLeftDoorLock);
        parcel.writeByte(this.mBackRightDoorLock);
    }
}
