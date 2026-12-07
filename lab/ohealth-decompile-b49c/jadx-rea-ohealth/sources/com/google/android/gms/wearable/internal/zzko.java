package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes3.dex */
public final class zzko implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        boolean zY = false;
        long jK = 0;
        long jK2 = 0;
        String strR = null;
        byte[] bArrG = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                strR = SafeParcelReader.r(parcel, iF);
            } else if (iX == 2) {
                jK = SafeParcelReader.K(parcel, iF);
            } else if (iX == 3) {
                bArrG = SafeParcelReader.g(parcel, iF);
            } else if (iX == 4) {
                jK2 = SafeParcelReader.K(parcel, iF);
            } else if (iX != 5) {
                SafeParcelReader.O(parcel, iF);
            } else {
                zY = SafeParcelReader.y(parcel, iF);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new zzkn(strR, jK, bArrG, jK2, zY);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzkn[i];
    }
}
