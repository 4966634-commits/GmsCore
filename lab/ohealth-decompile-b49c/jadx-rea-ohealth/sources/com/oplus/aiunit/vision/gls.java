package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.location.zzdh;
import com.google.android.gms.location.GeofencingRequest;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class gls implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        String strR = "";
        ArrayList arrayListV = null;
        int iH = 0;
        String strR2 = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                arrayListV = SafeParcelReader.v(parcel, iF, zzdh.CREATOR);
            } else if (iX == 2) {
                iH = SafeParcelReader.H(parcel, iF);
            } else if (iX == 3) {
                strR = SafeParcelReader.r(parcel, iF);
            } else if (iX != 4) {
                SafeParcelReader.O(parcel, iF);
            } else {
                strR2 = SafeParcelReader.r(parcel, iF);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new GeofencingRequest(arrayListV, iH, strR, strR2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new GeofencingRequest[i];
    }
}
