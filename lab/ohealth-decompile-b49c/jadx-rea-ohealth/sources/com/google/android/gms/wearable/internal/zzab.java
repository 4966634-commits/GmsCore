package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes3.dex */
public final class zzab implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        String strR = null;
        String strR2 = null;
        zzqm zzqmVar = null;
        String strR3 = null;
        String strR4 = null;
        Float fE = null;
        zzae zzaeVar = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 1:
                    strR = SafeParcelReader.r(parcel, iF);
                    break;
                case 2:
                    strR2 = SafeParcelReader.r(parcel, iF);
                    break;
                case 3:
                    zzqmVar = (zzqm) SafeParcelReader.q(parcel, iF, zzqm.CREATOR);
                    break;
                case 4:
                    strR3 = SafeParcelReader.r(parcel, iF);
                    break;
                case 5:
                    strR4 = SafeParcelReader.r(parcel, iF);
                    break;
                case 6:
                    fE = SafeParcelReader.E(parcel, iF);
                    break;
                case 7:
                    zzaeVar = (zzae) SafeParcelReader.q(parcel, iF, zzae.CREATOR);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new zzaa(strR, strR2, zzqmVar, strR3, strR4, fE, zzaeVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzaa[i];
    }
}
