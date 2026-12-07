package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes3.dex */
public final class gsq implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        long jK = -1;
        int iH = 0;
        String strR = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                strR = SafeParcelReader.r(parcel, iF);
            } else if (iX == 2) {
                iH = SafeParcelReader.H(parcel, iF);
            } else if (iX != 3) {
                SafeParcelReader.O(parcel, iF);
            } else {
                jK = SafeParcelReader.K(parcel, iF);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new Feature(strR, iH, jK);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new Feature[i];
    }
}
