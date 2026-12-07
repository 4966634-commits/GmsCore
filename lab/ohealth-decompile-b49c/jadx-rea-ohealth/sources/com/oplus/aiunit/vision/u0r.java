package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.pay.zzap;
import com.google.android.gms.pay.zzbz;
import com.google.android.gms.pay.zzch;

/* loaded from: classes3.dex */
public final class u0r implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        String strR = null;
        String strR2 = null;
        zzbz zzbzVar = null;
        zzap zzapVar = null;
        int iH = 0;
        boolean zY = false;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 1:
                    iH = SafeParcelReader.H(parcel, iF);
                    break;
                case 2:
                    zY = SafeParcelReader.y(parcel, iF);
                    break;
                case 3:
                    strR = SafeParcelReader.r(parcel, iF);
                    break;
                case 4:
                    strR2 = SafeParcelReader.r(parcel, iF);
                    break;
                case 5:
                    zzbzVar = (zzbz) SafeParcelReader.q(parcel, iF, zzbz.CREATOR);
                    break;
                case 6:
                    zzapVar = (zzap) SafeParcelReader.q(parcel, iF, zzap.CREATOR);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new zzch(iH, zY, strR, strR2, zzbzVar, zzapVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzch[i];
    }
}
