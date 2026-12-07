package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.maps.model.CircleOptions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.PatternItem;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class kyq implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        LatLng latLng = null;
        ArrayList arrayListV = null;
        int iH = 0;
        int iH2 = 0;
        boolean zY = false;
        boolean zY2 = false;
        float fD = 0.0f;
        float fD2 = 0.0f;
        double dB = 0.0d;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 2:
                    latLng = (LatLng) SafeParcelReader.q(parcel, iF, LatLng.CREATOR);
                    break;
                case 3:
                    dB = SafeParcelReader.B(parcel, iF);
                    break;
                case 4:
                    fD = SafeParcelReader.D(parcel, iF);
                    break;
                case 5:
                    iH = SafeParcelReader.H(parcel, iF);
                    break;
                case 6:
                    iH2 = SafeParcelReader.H(parcel, iF);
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
                    arrayListV = SafeParcelReader.v(parcel, iF, PatternItem.CREATOR);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new CircleOptions(latLng, dB, fD, iH, iH2, fD2, zY, zY2, arrayListV);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new CircleOptions[i];
    }
}
