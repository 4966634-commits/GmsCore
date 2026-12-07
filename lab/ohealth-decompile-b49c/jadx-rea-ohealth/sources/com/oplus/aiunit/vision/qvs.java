package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.maps.model.Cap;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.PatternItem;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.android.gms.maps.model.StyleSpan;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class qvs implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        ArrayList arrayListV = null;
        Cap cap = null;
        Cap cap2 = null;
        ArrayList arrayListV2 = null;
        ArrayList arrayListV3 = null;
        int iH = 0;
        boolean zY = false;
        boolean zY2 = false;
        boolean zY3 = false;
        int iH2 = 0;
        float fD = 0.0f;
        float fD2 = 0.0f;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 2:
                    arrayListV = SafeParcelReader.v(parcel, iF, LatLng.CREATOR);
                    break;
                case 3:
                    fD = SafeParcelReader.D(parcel, iF);
                    break;
                case 4:
                    iH = SafeParcelReader.H(parcel, iF);
                    break;
                case 5:
                    fD2 = SafeParcelReader.D(parcel, iF);
                    break;
                case 6:
                    zY = SafeParcelReader.y(parcel, iF);
                    break;
                case 7:
                    zY2 = SafeParcelReader.y(parcel, iF);
                    break;
                case 8:
                    zY3 = SafeParcelReader.y(parcel, iF);
                    break;
                case 9:
                    cap = (Cap) SafeParcelReader.q(parcel, iF, Cap.CREATOR);
                    break;
                case 10:
                    cap2 = (Cap) SafeParcelReader.q(parcel, iF, Cap.CREATOR);
                    break;
                case 11:
                    iH2 = SafeParcelReader.H(parcel, iF);
                    break;
                case 12:
                    arrayListV2 = SafeParcelReader.v(parcel, iF, PatternItem.CREATOR);
                    break;
                case 13:
                    arrayListV3 = SafeParcelReader.v(parcel, iF, StyleSpan.CREATOR);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new PolylineOptions(arrayListV, fD, iH, fD2, zY, zY2, zY3, cap, cap2, iH2, arrayListV2, arrayListV3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new PolylineOptions[i];
    }
}
