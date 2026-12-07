package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes3.dex */
public final class zzmj implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        int iH = 0;
        String strR = null;
        String strR2 = null;
        boolean zY = false;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 2) {
                strR = SafeParcelReader.r(parcel, iF);
            } else if (iX == 3) {
                strR2 = SafeParcelReader.r(parcel, iF);
            } else if (iX == 4) {
                iH = SafeParcelReader.H(parcel, iF);
            } else if (iX != 5) {
                SafeParcelReader.O(parcel, iF);
            } else {
                zY = SafeParcelReader.y(parcel, iF);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new zzmi(strR, strR2, iH, zY);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzmi[i];
    }
}
