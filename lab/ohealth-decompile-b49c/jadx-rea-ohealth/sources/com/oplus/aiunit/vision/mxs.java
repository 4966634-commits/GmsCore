package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.accounttransfer.zzt;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.HashSet;

/* loaded from: classes3.dex */
public final class mxs implements Parcelable.Creator<com.google.android.gms.auth.api.accounttransfer.zzr> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ com.google.android.gms.auth.api.accounttransfer.zzr createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        HashSet hashSet = new HashSet();
        zzt zztVar = null;
        String strR = null;
        String strR2 = null;
        String strR3 = null;
        int iH = 0;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                iH = SafeParcelReader.H(parcel, iF);
                hashSet.add(1);
            } else if (iX == 2) {
                zztVar = (zzt) SafeParcelReader.q(parcel, iF, zzt.CREATOR);
                hashSet.add(2);
            } else if (iX == 3) {
                strR = SafeParcelReader.r(parcel, iF);
                hashSet.add(3);
            } else if (iX == 4) {
                strR2 = SafeParcelReader.r(parcel, iF);
                hashSet.add(4);
            } else if (iX != 5) {
                SafeParcelReader.O(parcel, iF);
            } else {
                strR3 = SafeParcelReader.r(parcel, iF);
                hashSet.add(5);
            }
        }
        if (parcel.dataPosition() == iP) {
            return new com.google.android.gms.auth.api.accounttransfer.zzr(hashSet, iH, zztVar, strR, strR2, strR3);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(iP);
        throw new SafeParcelReader.ParseException(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ com.google.android.gms.auth.api.accounttransfer.zzr[] newArray(int i) {
        return new com.google.android.gms.auth.api.accounttransfer.zzr[i];
    }
}
