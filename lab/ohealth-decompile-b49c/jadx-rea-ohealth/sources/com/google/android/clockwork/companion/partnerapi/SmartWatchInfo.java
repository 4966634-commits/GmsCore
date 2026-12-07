package com.google.android.clockwork.companion.partnerapi;

import android.bluetooth.BluetoothDevice;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.DrawableRes;
import com.google.android.clockwork.companion.partnerapi.AutoValue_SmartWatchInfo;

/* loaded from: classes5.dex */
public abstract class SmartWatchInfo implements Parcelable {
    public static final Parcelable.Creator<SmartWatchInfo> CREATOR = new a();

    public class a implements Parcelable.Creator<SmartWatchInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SmartWatchInfo createFromParcel(Parcel parcel) {
            return SmartWatchInfo.builder().b((BluetoothDevice) parcel.readParcelable(BluetoothDevice.class.getClassLoader())).d(parcel.readInt()).c(parcel.readInt()).e(parcel.readLong()).a();
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SmartWatchInfo[] newArray(int i) {
            return new SmartWatchInfo[i];
        }
    }

    public static abstract class b {
        public abstract SmartWatchInfo a();

        public abstract b b(BluetoothDevice bluetoothDevice);

        public abstract b c(@DrawableRes int i);

        public abstract b d(int i);

        public abstract b e(long j);
    }

    public static b builder() {
        return new AutoValue_SmartWatchInfo.b();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public abstract BluetoothDevice getBluetoothDevice();

    @DrawableRes
    public abstract int getDeviceModelImageResId();

    public abstract int getRssiValue();

    public abstract long getTimeStampMs();

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(getBluetoothDevice(), i);
        parcel.writeInt(getRssiValue());
        parcel.writeInt(getDeviceModelImageResId());
        parcel.writeLong(getTimeStampMs());
    }
}
