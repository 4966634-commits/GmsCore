package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;

/* loaded from: classes3.dex */
public final class ahq implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        float fD = 0.0f;
        float fD2 = 0.0f;
        LatLng latLng = null;
        float fD3 = 0.0f;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 2) {
                latLng = (LatLng) SafeParcelReader.q(parcel, iF, LatLng.CREATOR);
            } else if (iX == 3) {
                fD = SafeParcelReader.D(parcel, iF);
            } else if (iX == 4) {
                fD3 = SafeParcelReader.D(parcel, iF);
            } else if (iX != 5) {
                SafeParcelReader.O(parcel, iF);
            } else {
                fD2 = SafeParcelReader.D(parcel, iF);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new CameraPosition(latLng, fD, fD3, fD2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new CameraPosition[i];
    }
}
