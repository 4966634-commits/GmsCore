package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.lifesense.plugin.ble.data.LSDeviceInfo;

/* loaded from: classes7.dex */
public final class xpa implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LSDeviceInfo createFromParcel(Parcel parcel) {
        return new LSDeviceInfo(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LSDeviceInfo[] newArray(int i) {
        return new LSDeviceInfo[i];
    }
}
