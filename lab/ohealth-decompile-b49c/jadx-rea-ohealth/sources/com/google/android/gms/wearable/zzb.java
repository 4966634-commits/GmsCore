package com.google.android.gms.wearable;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes3.dex */
public final class zzb implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        int iH = 0;
        int iH2 = 0;
        int iH3 = 0;
        int iH4 = 0;
        int iH5 = 0;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                iH = SafeParcelReader.H(parcel, iF);
            } else if (iX == 2) {
                iH2 = SafeParcelReader.H(parcel, iF);
            } else if (iX == 3) {
                iH3 = SafeParcelReader.H(parcel, iF);
            } else if (iX == 4) {
                iH4 = SafeParcelReader.H(parcel, iF);
            } else if (iX != 5) {
                SafeParcelReader.O(parcel, iF);
            } else {
                iH5 = SafeParcelReader.H(parcel, iF);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new AppTheme(iH, iH2, iH3, iH4, iH5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new AppTheme[i];
    }
}
