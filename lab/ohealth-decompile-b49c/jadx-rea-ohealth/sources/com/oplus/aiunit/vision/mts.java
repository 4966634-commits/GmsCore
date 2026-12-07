package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.PatternItem;
import com.google.android.gms.maps.model.PolygonOptions;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class mts implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        ArrayList arrayList = new ArrayList();
        float fD = 0.0f;
        ArrayList arrayListV = null;
        int iH = 0;
        int iH2 = 0;
        boolean zY = false;
        boolean zY2 = false;
        boolean zY3 = false;
        int iH3 = 0;
        float fD2 = 0.0f;
        ArrayList arrayListV2 = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 2:
                    arrayListV2 = SafeParcelReader.v(parcel, iF, LatLng.CREATOR);
                    break;
                case 3:
                    SafeParcelReader.J(parcel, iF, arrayList, mts.class.getClassLoader());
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
                    zY3 = SafeParcelReader.y(parcel, iF);
                    break;
                case 11:
                    iH3 = SafeParcelReader.H(parcel, iF);
                    break;
                case 12:
                    arrayListV = SafeParcelReader.v(parcel, iF, PatternItem.CREATOR);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new PolygonOptions(arrayListV2, arrayList, fD, iH, iH2, fD2, zY, zY2, zY3, iH3, arrayListV);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new PolygonOptions[i];
    }
}
