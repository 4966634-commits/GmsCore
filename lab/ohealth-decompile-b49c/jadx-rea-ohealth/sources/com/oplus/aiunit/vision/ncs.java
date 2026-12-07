package com.oplus.aiunit.vision;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

/* loaded from: classes3.dex */
public final class ncs implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        float fD = 0.0f;
        float fD2 = 0.0f;
        float fD3 = 0.0f;
        float fD4 = 0.0f;
        float fD5 = 0.0f;
        float fD6 = 0.0f;
        LatLng latLng = null;
        String strR = null;
        String strR2 = null;
        IBinder iBinderG = null;
        IBinder iBinderG2 = null;
        String strR3 = null;
        boolean zY = false;
        boolean zY2 = false;
        boolean zY3 = false;
        int iH = 0;
        int iH2 = 0;
        float fD7 = 1.0f;
        float fD8 = 0.5f;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 2:
                    latLng = (LatLng) SafeParcelReader.q(parcel, iF, LatLng.CREATOR);
                    break;
                case 3:
                    strR = SafeParcelReader.r(parcel, iF);
                    break;
                case 4:
                    strR2 = SafeParcelReader.r(parcel, iF);
                    break;
                case 5:
                    iBinderG = SafeParcelReader.G(parcel, iF);
                    break;
                case 6:
                    fD = SafeParcelReader.D(parcel, iF);
                    break;
                case 7:
                    fD2 = SafeParcelReader.D(parcel, iF);
                    break;
                case 8:
                    zY = SafeParcelReader.y(parcel, iF);
                    break;
                case 9:
                    zY2 = SafeParcelReader.y(parcel, iF);
                    break;
                case 10:
                    zY3 = SafeParcelReader.y(parcel, iF);
                    break;
                case 11:
                    fD3 = SafeParcelReader.D(parcel, iF);
                    break;
                case 12:
                    fD8 = SafeParcelReader.D(parcel, iF);
                    break;
                case 13:
                    fD4 = SafeParcelReader.D(parcel, iF);
                    break;
                case 14:
                    fD7 = SafeParcelReader.D(parcel, iF);
                    break;
                case 15:
                    fD5 = SafeParcelReader.D(parcel, iF);
                    break;
                case 16:
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
                case 17:
                    iH = SafeParcelReader.H(parcel, iF);
                    break;
                case 18:
                    iBinderG2 = SafeParcelReader.G(parcel, iF);
                    break;
                case 19:
                    iH2 = SafeParcelReader.H(parcel, iF);
                    break;
                case 20:
                    strR3 = SafeParcelReader.r(parcel, iF);
                    break;
                case 21:
                    fD6 = SafeParcelReader.D(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new MarkerOptions(latLng, strR, strR2, iBinderG, fD, fD2, zY, zY2, zY3, fD3, fD8, fD4, fD7, fD5, iH, iBinderG2, iH2, strR3, fD6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new MarkerOptions[i];
    }
}
