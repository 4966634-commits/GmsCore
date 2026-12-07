package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.pay.zzal;
import com.google.android.gms.pay.zzbl;
import com.google.android.gms.pay.zzbn;

/* loaded from: classes3.dex */
public final class dvq implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        zzal zzalVar = null;
        int iH = 0;
        zzbn zzbnVar = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                iH = SafeParcelReader.H(parcel, iF);
            } else if (iX == 2) {
                zzalVar = (zzal) SafeParcelReader.q(parcel, iF, zzal.CREATOR);
            } else if (iX != 3) {
                SafeParcelReader.O(parcel, iF);
            } else {
                zzbnVar = (zzbn) SafeParcelReader.q(parcel, iF, zzbn.CREATOR);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new zzbl(iH, zzalVar, zzbnVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzbl[i];
    }
}
