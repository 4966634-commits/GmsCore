package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.measurement.internal.zzba;

/* loaded from: classes3.dex */
public final class zsq implements Parcelable.Creator<zzba> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzba createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        Bundle bundleF = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            if (SafeParcelReader.x(iF) != 2) {
                SafeParcelReader.O(parcel, iF);
            } else {
                bundleF = SafeParcelReader.f(parcel, iF);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new zzba(bundleF);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzba[] newArray(int i) {
        return new zzba[i];
    }
}
