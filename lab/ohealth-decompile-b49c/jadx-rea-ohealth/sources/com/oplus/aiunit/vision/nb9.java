package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.lifesense.plugin.ble.data.other.HeightData;

/* loaded from: classes7.dex */
public final class nb9 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public HeightData createFromParcel(Parcel parcel) {
        return new HeightData(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public HeightData[] newArray(int i) {
        return new HeightData[i];
    }
}
