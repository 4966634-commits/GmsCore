package com.google.android.libraries.wear.companion.bondloss;

import android.bluetooth.BluetoothDevice;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zza implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int i;
        boolean z;
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        BluetoothDevice bluetoothDevice = (BluetoothDevice) parcel.readParcelable(BondLossEvent.class.getClassLoader());
        int i2 = parcel.readInt();
        int i3 = parcel.readInt();
        int i4 = parcel.readInt();
        if (i3 != 0) {
            i = i4;
            z = true;
        } else {
            i = i4;
            z = false;
        }
        return new BondLossEvent(bluetoothDevice, i2, z, i != 0, parcel.readLong());
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new BondLossEvent[i];
    }
}
