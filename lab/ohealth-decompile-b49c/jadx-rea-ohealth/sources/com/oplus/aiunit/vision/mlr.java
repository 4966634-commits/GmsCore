package com.oplus.aiunit.vision;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.maps.model.GroundOverlayOptions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;

/* loaded from: classes3.dex */
public final class mlr implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        boolean zY = false;
        boolean zY2 = false;
        float fD = 0.0f;
        float fD2 = 0.0f;
        float fD3 = 0.0f;
        float fD4 = 0.0f;
        float fD5 = 0.0f;
        float fD6 = 0.0f;
        float fD7 = 0.0f;
        IBinder iBinderG = null;
        LatLng latLng = null;
        LatLngBounds latLngBounds = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 2:
                    iBinderG = SafeParcelReader.G(parcel, iF);
                    break;
                case 3:
                    latLng = (LatLng) SafeParcelReader.q(parcel, iF, LatLng.CREATOR);
                    break;
                case 4:
                    fD = SafeParcelReader.D(parcel, iF);
                    break;
                case 5:
                    fD2 = SafeParcelReader.D(parcel, iF);
                    break;
                case 6:
                    latLngBounds = (LatLngBounds) SafeParcelReader.q(parcel, iF, LatLngBounds.CREATOR);
                    break;
                case 7:
                    fD3 = SafeParcelReader.D(parcel, iF);
                    break;
                case 8:
                    fD4 = SafeParcelReader.D(parcel, iF);
                    break;
                case 9:
                    zY = SafeParcelReader.y(parcel, iF);
                    break;
                case 10:
                    fD5 = SafeParcelReader.D(parcel, iF);
                    break;
                case 11:
                    fD6 = SafeParcelReader.D(parcel, iF);
                    break;
                case 12:
                    fD7 = SafeParcelReader.D(parcel, iF);
                    break;
                case 13:
                    zY2 = SafeParcelReader.y(parcel, iF);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new GroundOverlayOptions(iBinderG, latLng, fD, fD2, latLngBounds, fD3, fD4, zY, fD5, fD6, fD7, zY2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new GroundOverlayOptions[i];
    }
}
