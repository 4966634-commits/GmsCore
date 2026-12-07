package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.pay.zzbn;
import com.google.android.gms.pay.zzbp;

/* loaded from: classes3.dex */
public final class ovq implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        zzbp zzbpVar = null;
        String strR = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                zzbpVar = (zzbp) SafeParcelReader.q(parcel, iF, zzbp.CREATOR);
            } else if (iX != 2) {
                SafeParcelReader.O(parcel, iF);
            } else {
                strR = SafeParcelReader.r(parcel, iF);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new zzbn(zzbpVar, strR);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzbn[i];
    }
}
