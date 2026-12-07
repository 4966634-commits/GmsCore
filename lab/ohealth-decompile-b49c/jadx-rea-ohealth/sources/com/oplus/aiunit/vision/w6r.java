package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.location.zzdh;

/* loaded from: classes3.dex */
public final class w6r implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        String strR = null;
        int iH = 0;
        short sM = 0;
        int iH2 = 0;
        double dB = 0.0d;
        double dB2 = 0.0d;
        float fD = 0.0f;
        long jK = 0;
        int iH3 = -1;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 1:
                    strR = SafeParcelReader.r(parcel, iF);
                    break;
                case 2:
                    jK = SafeParcelReader.K(parcel, iF);
                    break;
                case 3:
                    sM = SafeParcelReader.M(parcel, iF);
                    break;
                case 4:
                    dB = SafeParcelReader.B(parcel, iF);
                    break;
                case 5:
                    dB2 = SafeParcelReader.B(parcel, iF);
                    break;
                case 6:
                    fD = SafeParcelReader.D(parcel, iF);
                    break;
                case 7:
                    iH = SafeParcelReader.H(parcel, iF);
                    break;
                case 8:
                    iH2 = SafeParcelReader.H(parcel, iF);
                    break;
                case 9:
                    iH3 = SafeParcelReader.H(parcel, iF);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new zzdh(strR, iH, sM, dB, dB2, fD, jK, iH2, iH3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzdh[i];
    }
}
