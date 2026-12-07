package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLngBounds;

/* loaded from: classes3.dex */
public final class njq implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        CameraPosition cameraPosition = null;
        Float fE = null;
        Float fE2 = null;
        LatLngBounds latLngBounds = null;
        Integer numI = null;
        String strR = null;
        byte bA = -1;
        byte bA2 = -1;
        byte bA3 = -1;
        byte bA4 = -1;
        byte bA5 = -1;
        byte bA6 = -1;
        byte bA7 = -1;
        byte bA8 = -1;
        byte bA9 = -1;
        byte bA10 = -1;
        byte bA11 = -1;
        byte bA12 = -1;
        int iH = 0;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 2:
                    bA = SafeParcelReader.A(parcel, iF);
                    break;
                case 3:
                    bA2 = SafeParcelReader.A(parcel, iF);
                    break;
                case 4:
                    iH = SafeParcelReader.H(parcel, iF);
                    break;
                case 5:
                    cameraPosition = (CameraPosition) SafeParcelReader.q(parcel, iF, CameraPosition.CREATOR);
                    break;
                case 6:
                    bA3 = SafeParcelReader.A(parcel, iF);
                    break;
                case 7:
                    bA4 = SafeParcelReader.A(parcel, iF);
                    break;
                case 8:
                    bA5 = SafeParcelReader.A(parcel, iF);
                    break;
                case 9:
                    bA6 = SafeParcelReader.A(parcel, iF);
                    break;
                case 10:
                    bA7 = SafeParcelReader.A(parcel, iF);
                    break;
                case 11:
                    bA8 = SafeParcelReader.A(parcel, iF);
                    break;
                case 12:
                    bA9 = SafeParcelReader.A(parcel, iF);
                    break;
                case 13:
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
                case 14:
                    bA10 = SafeParcelReader.A(parcel, iF);
                    break;
                case 15:
                    bA11 = SafeParcelReader.A(parcel, iF);
                    break;
                case 16:
                    fE = SafeParcelReader.E(parcel, iF);
                    break;
                case 17:
                    fE2 = SafeParcelReader.E(parcel, iF);
                    break;
                case 18:
                    latLngBounds = (LatLngBounds) SafeParcelReader.q(parcel, iF, LatLngBounds.CREATOR);
                    break;
                case 19:
                    bA12 = SafeParcelReader.A(parcel, iF);
                    break;
                case 20:
                    numI = SafeParcelReader.I(parcel, iF);
                    break;
                case 21:
                    strR = SafeParcelReader.r(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new GoogleMapOptions(bA, bA2, iH, cameraPosition, bA3, bA4, bA5, bA6, bA7, bA8, bA9, bA10, bA11, fE, fE2, latLngBounds, bA12, numI, strR);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new GoogleMapOptions[i];
    }
}
