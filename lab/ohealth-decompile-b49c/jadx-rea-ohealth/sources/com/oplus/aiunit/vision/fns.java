package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.measurement.internal.zzno;

/* loaded from: classes3.dex */
public final class fns implements Parcelable.Creator<zzno> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzno createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        int iH = 0;
        String strR = null;
        Long L = null;
        Float fE = null;
        String strR2 = null;
        String strR3 = null;
        Double dC = null;
        long jK = 0;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 1:
                    iH = SafeParcelReader.H(parcel, iF);
                    break;
                case 2:
                    strR = SafeParcelReader.r(parcel, iF);
                    break;
                case 3:
                    jK = SafeParcelReader.K(parcel, iF);
                    break;
                case 4:
                    L = SafeParcelReader.L(parcel, iF);
                    break;
                case 5:
                    fE = SafeParcelReader.E(parcel, iF);
                    break;
                case 6:
                    strR2 = SafeParcelReader.r(parcel, iF);
                    break;
                case 7:
                    strR3 = SafeParcelReader.r(parcel, iF);
                    break;
                case 8:
                    dC = SafeParcelReader.C(parcel, iF);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new zzno(iH, strR, jK, L, fE, strR2, strR3, dC);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzno[] newArray(int i) {
        return new zzno[i];
    }
}
