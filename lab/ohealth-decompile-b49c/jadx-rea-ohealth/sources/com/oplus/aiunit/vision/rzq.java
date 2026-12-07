package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.pay.zzcb;

/* loaded from: classes3.dex */
public final class rzq implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        long jK = 0;
        byte[] bArrG = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                bArrG = SafeParcelReader.g(parcel, iF);
            } else if (iX != 2) {
                SafeParcelReader.O(parcel, iF);
            } else {
                jK = SafeParcelReader.K(parcel, iF);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new zzcb(bArrG, jK);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzcb[i];
    }
}
