package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.maps.StreetViewPanoramaOptions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.StreetViewPanoramaCamera;
import com.google.android.gms.maps.model.StreetViewSource;

/* loaded from: classes3.dex */
public final class koq implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        StreetViewPanoramaCamera streetViewPanoramaCamera = null;
        String strR = null;
        LatLng latLng = null;
        Integer numI = null;
        StreetViewSource streetViewSource = null;
        byte bA = 0;
        byte bA2 = 0;
        byte bA3 = 0;
        byte bA4 = 0;
        byte bA5 = 0;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 2:
                    streetViewPanoramaCamera = (StreetViewPanoramaCamera) SafeParcelReader.q(parcel, iF, StreetViewPanoramaCamera.CREATOR);
                    break;
                case 3:
                    strR = SafeParcelReader.r(parcel, iF);
                    break;
                case 4:
                    latLng = (LatLng) SafeParcelReader.q(parcel, iF, LatLng.CREATOR);
                    break;
                case 5:
                    numI = SafeParcelReader.I(parcel, iF);
                    break;
                case 6:
                    bA = SafeParcelReader.A(parcel, iF);
                    break;
                case 7:
                    bA2 = SafeParcelReader.A(parcel, iF);
                    break;
                case 8:
                    bA3 = SafeParcelReader.A(parcel, iF);
                    break;
                case 9:
                    bA4 = SafeParcelReader.A(parcel, iF);
                    break;
                case 10:
                    bA5 = SafeParcelReader.A(parcel, iF);
                    break;
                case 11:
                    streetViewSource = (StreetViewSource) SafeParcelReader.q(parcel, iF, StreetViewSource.CREATOR);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new StreetViewPanoramaOptions(streetViewPanoramaCamera, strR, latLng, numI, bA, bA2, bA3, bA4, bA5, streetViewSource);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new StreetViewPanoramaOptions[i];
    }
}
