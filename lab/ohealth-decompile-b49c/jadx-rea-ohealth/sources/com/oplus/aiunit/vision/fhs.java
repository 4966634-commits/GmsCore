package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: classes3.dex */
public final class fhs implements Parcelable.Creator<com.google.android.gms.auth.api.accounttransfer.zzl> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ com.google.android.gms.auth.api.accounttransfer.zzl createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        HashSet hashSet = new HashSet();
        int iH = 0;
        ArrayList arrayListV = null;
        com.google.android.gms.auth.api.accounttransfer.zzo zzoVar = null;
        int iH2 = 0;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                iH2 = SafeParcelReader.H(parcel, iF);
                hashSet.add(1);
            } else if (iX == 2) {
                arrayListV = SafeParcelReader.v(parcel, iF, com.google.android.gms.auth.api.accounttransfer.zzr.CREATOR);
                hashSet.add(2);
            } else if (iX == 3) {
                iH = SafeParcelReader.H(parcel, iF);
                hashSet.add(3);
            } else if (iX != 4) {
                SafeParcelReader.O(parcel, iF);
            } else {
                zzoVar = (com.google.android.gms.auth.api.accounttransfer.zzo) SafeParcelReader.q(parcel, iF, com.google.android.gms.auth.api.accounttransfer.zzo.CREATOR);
                hashSet.add(4);
            }
        }
        if (parcel.dataPosition() == iP) {
            return new com.google.android.gms.auth.api.accounttransfer.zzl(hashSet, iH2, arrayListV, iH, zzoVar);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(iP);
        throw new SafeParcelReader.ParseException(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ com.google.android.gms.auth.api.accounttransfer.zzl[] newArray(int i) {
        return new com.google.android.gms.auth.api.accounttransfer.zzl[i];
    }
}
