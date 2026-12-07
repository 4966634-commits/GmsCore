package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.VisibleRegion;

/* loaded from: classes3.dex */
public final class jmq implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        LatLng latLng = null;
        LatLng latLng2 = null;
        LatLng latLng3 = null;
        LatLng latLng4 = null;
        LatLngBounds latLngBounds = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 2) {
                latLng = (LatLng) SafeParcelReader.q(parcel, iF, LatLng.CREATOR);
            } else if (iX == 3) {
                latLng2 = (LatLng) SafeParcelReader.q(parcel, iF, LatLng.CREATOR);
            } else if (iX == 4) {
                latLng3 = (LatLng) SafeParcelReader.q(parcel, iF, LatLng.CREATOR);
            } else if (iX == 5) {
                latLng4 = (LatLng) SafeParcelReader.q(parcel, iF, LatLng.CREATOR);
            } else if (iX != 6) {
                SafeParcelReader.O(parcel, iF);
            } else {
                latLngBounds = (LatLngBounds) SafeParcelReader.q(parcel, iF, LatLngBounds.CREATOR);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new VisibleRegion(latLng, latLng2, latLng3, latLng4, latLngBounds);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new VisibleRegion[i];
    }
}
