package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes3.dex */
public final class zzs implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        String strR = null;
        String strR2 = null;
        String strR3 = null;
        String strR4 = null;
        String strR5 = null;
        String strR6 = null;
        String strR7 = null;
        int iH = 0;
        byte bA = 0;
        byte bA2 = 0;
        byte bA3 = 0;
        byte bA4 = 0;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 2:
                    iH = SafeParcelReader.H(parcel, iF);
                    break;
                case 3:
                    strR = SafeParcelReader.r(parcel, iF);
                    break;
                case 4:
                    strR2 = SafeParcelReader.r(parcel, iF);
                    break;
                case 5:
                    strR3 = SafeParcelReader.r(parcel, iF);
                    break;
                case 6:
                    strR4 = SafeParcelReader.r(parcel, iF);
                    break;
                case 7:
                    strR5 = SafeParcelReader.r(parcel, iF);
                    break;
                case 8:
                    strR6 = SafeParcelReader.r(parcel, iF);
                    break;
                case 9:
                    bA = SafeParcelReader.A(parcel, iF);
                    break;
                case 10:
                    bA2 = SafeParcelReader.A(parcel, iF);
                    break;
                case 11:
                    bA3 = SafeParcelReader.A(parcel, iF);
                    break;
                case 12:
                    bA4 = SafeParcelReader.A(parcel, iF);
                    break;
                case 13:
                    strR7 = SafeParcelReader.r(parcel, iF);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new zzr(iH, strR, strR2, strR3, strR4, strR5, strR6, bA, bA2, bA3, bA4, strR7);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzr[i];
    }
}
