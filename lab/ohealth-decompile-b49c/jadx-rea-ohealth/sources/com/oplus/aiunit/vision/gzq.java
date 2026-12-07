package com.oplus.aiunit.vision;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.pay.zzbz;

/* loaded from: classes3.dex */
public final class gzq implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        com.google.android.gms.pay.zza zzaVar = null;
        String strR = null;
        String strR2 = null;
        com.google.android.gms.pay.zza zzaVar2 = null;
        PendingIntent pendingIntent = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                zzaVar = (com.google.android.gms.pay.zza) SafeParcelReader.q(parcel, iF, com.google.android.gms.pay.zza.CREATOR);
            } else if (iX == 2) {
                strR = SafeParcelReader.r(parcel, iF);
            } else if (iX == 3) {
                strR2 = SafeParcelReader.r(parcel, iF);
            } else if (iX == 4) {
                zzaVar2 = (com.google.android.gms.pay.zza) SafeParcelReader.q(parcel, iF, com.google.android.gms.pay.zza.CREATOR);
            } else if (iX != 5) {
                SafeParcelReader.O(parcel, iF);
            } else {
                pendingIntent = (PendingIntent) SafeParcelReader.q(parcel, iF, PendingIntent.CREATOR);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new zzbz(zzaVar, strR, strR2, zzaVar2, pendingIntent);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzbz[i];
    }
}
