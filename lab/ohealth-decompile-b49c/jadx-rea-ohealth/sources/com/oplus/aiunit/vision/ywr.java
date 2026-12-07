package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;

/* loaded from: classes3.dex */
public final class ywr implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        LatLng latLng = null;
        LatLng latLng2 = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 2) {
                latLng = (LatLng) SafeParcelReader.q(parcel, iF, LatLng.CREATOR);
            } else if (iX != 3) {
                SafeParcelReader.O(parcel, iF);
            } else {
                latLng2 = (LatLng) SafeParcelReader.q(parcel, iF, LatLng.CREATOR);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new LatLngBounds(latLng, latLng2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new LatLngBounds[i];
    }
}
