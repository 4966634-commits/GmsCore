package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.server.converter.zaa;
import com.google.android.gms.common.server.response.FastJsonResponse;

/* loaded from: classes3.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        String strR = null;
        String strR2 = null;
        zaa zaaVar = null;
        int iH = 0;
        int iH2 = 0;
        boolean zY = false;
        int iH3 = 0;
        boolean zY2 = false;
        int iH4 = 0;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 1:
                    iH = SafeParcelReader.H(parcel, iF);
                    break;
                case 2:
                    iH2 = SafeParcelReader.H(parcel, iF);
                    break;
                case 3:
                    zY = SafeParcelReader.y(parcel, iF);
                    break;
                case 4:
                    iH3 = SafeParcelReader.H(parcel, iF);
                    break;
                case 5:
                    zY2 = SafeParcelReader.y(parcel, iF);
                    break;
                case 6:
                    strR = SafeParcelReader.r(parcel, iF);
                    break;
                case 7:
                    iH4 = SafeParcelReader.H(parcel, iF);
                    break;
                case 8:
                    strR2 = SafeParcelReader.r(parcel, iF);
                    break;
                case 9:
                    zaaVar = (zaa) SafeParcelReader.q(parcel, iF, zaa.CREATOR);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new FastJsonResponse.Field(iH, iH2, zY, iH3, zY2, strR, iH4, strR2, zaaVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new FastJsonResponse.Field[i];
    }
}
