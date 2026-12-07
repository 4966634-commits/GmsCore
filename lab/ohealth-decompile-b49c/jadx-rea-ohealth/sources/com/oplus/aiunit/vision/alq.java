package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.measurement.internal.zzac;
import com.google.android.gms.measurement.internal.zzbf;
import com.google.android.gms.measurement.internal.zzno;

/* loaded from: classes3.dex */
public final class alq implements Parcelable.Creator<zzac> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzac createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        String strR = null;
        String strR2 = null;
        zzno zznoVar = null;
        String strR3 = null;
        zzbf zzbfVar = null;
        zzbf zzbfVar2 = null;
        zzbf zzbfVar3 = null;
        long jK = 0;
        long jK2 = 0;
        long jK3 = 0;
        boolean zY = false;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 2:
                    strR = SafeParcelReader.r(parcel, iF);
                    break;
                case 3:
                    strR2 = SafeParcelReader.r(parcel, iF);
                    break;
                case 4:
                    zznoVar = (zzno) SafeParcelReader.q(parcel, iF, zzno.CREATOR);
                    break;
                case 5:
                    jK = SafeParcelReader.K(parcel, iF);
                    break;
                case 6:
                    zY = SafeParcelReader.y(parcel, iF);
                    break;
                case 7:
                    strR3 = SafeParcelReader.r(parcel, iF);
                    break;
                case 8:
                    zzbfVar = (zzbf) SafeParcelReader.q(parcel, iF, zzbf.CREATOR);
                    break;
                case 9:
                    jK2 = SafeParcelReader.K(parcel, iF);
                    break;
                case 10:
                    zzbfVar2 = (zzbf) SafeParcelReader.q(parcel, iF, zzbf.CREATOR);
                    break;
                case 11:
                    jK3 = SafeParcelReader.K(parcel, iF);
                    break;
                case 12:
                    zzbfVar3 = (zzbf) SafeParcelReader.q(parcel, iF, zzbf.CREATOR);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new zzac(strR, strR2, zznoVar, jK, zY, strR3, zzbfVar, jK2, zzbfVar2, jK3, zzbfVar3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzac[] newArray(int i) {
        return new zzac[i];
    }
}
