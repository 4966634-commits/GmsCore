package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.location.LastLocationRequest;

/* loaded from: classes3.dex */
public final class l2t implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        long jK = Long.MAX_VALUE;
        int iH = 0;
        boolean zY = false;
        String strR = null;
        com.google.android.gms.internal.location.zzd zzdVar = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                jK = SafeParcelReader.K(parcel, iF);
            } else if (iX == 2) {
                iH = SafeParcelReader.H(parcel, iF);
            } else if (iX == 3) {
                zY = SafeParcelReader.y(parcel, iF);
            } else if (iX == 4) {
                strR = SafeParcelReader.r(parcel, iF);
            } else if (iX != 5) {
                SafeParcelReader.O(parcel, iF);
            } else {
                zzdVar = (com.google.android.gms.internal.location.zzd) SafeParcelReader.q(parcel, iF, com.google.android.gms.internal.location.zzd.CREATOR);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new LastLocationRequest(jK, iH, zY, strR, zzdVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new LastLocationRequest[i];
    }
}
