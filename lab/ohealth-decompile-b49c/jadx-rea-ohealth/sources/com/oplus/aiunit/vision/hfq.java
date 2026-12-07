package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.internal.zat;

/* loaded from: classes3.dex */
public final class hfq implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        zat zatVar = null;
        int iH = 0;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                iH = SafeParcelReader.H(parcel, iF);
            } else if (iX != 2) {
                SafeParcelReader.O(parcel, iF);
            } else {
                zatVar = (zat) SafeParcelReader.q(parcel, iF, zat.CREATOR);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new com.google.android.gms.signin.internal.zai(iH, zatVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new com.google.android.gms.signin.internal.zai[i];
    }
}
