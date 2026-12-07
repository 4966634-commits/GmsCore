package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.pay.zzbl;
import com.google.android.gms.pay.zzbr;

/* loaded from: classes3.dex */
public final class cgr implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        com.google.android.gms.pay.zzg zzgVar = null;
        zzbr zzbrVar = null;
        zzbl zzblVar = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                zzgVar = (com.google.android.gms.pay.zzg) SafeParcelReader.q(parcel, iF, com.google.android.gms.pay.zzg.CREATOR);
            } else if (iX == 2) {
                zzbrVar = (zzbr) SafeParcelReader.q(parcel, iF, zzbr.CREATOR);
            } else if (iX != 3) {
                SafeParcelReader.O(parcel, iF);
            } else {
                zzblVar = (zzbl) SafeParcelReader.q(parcel, iF, zzbl.CREATOR);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new com.google.android.gms.pay.zze(zzgVar, zzbrVar, zzblVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new com.google.android.gms.pay.zze[i];
    }
}
