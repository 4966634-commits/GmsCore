package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes3.dex */
public final class qfq implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        int iH = -1;
        int iH2 = 0;
        int iH3 = 0;
        int iH4 = 0;
        int iH5 = 0;
        String strR = null;
        String strR2 = null;
        long jK = 0;
        long jK2 = 0;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 1:
                    iH2 = SafeParcelReader.H(parcel, iF);
                    break;
                case 2:
                    iH3 = SafeParcelReader.H(parcel, iF);
                    break;
                case 3:
                    iH4 = SafeParcelReader.H(parcel, iF);
                    break;
                case 4:
                    jK = SafeParcelReader.K(parcel, iF);
                    break;
                case 5:
                    jK2 = SafeParcelReader.K(parcel, iF);
                    break;
                case 6:
                    strR = SafeParcelReader.r(parcel, iF);
                    break;
                case 7:
                    strR2 = SafeParcelReader.r(parcel, iF);
                    break;
                case 8:
                    iH5 = SafeParcelReader.H(parcel, iF);
                    break;
                case 9:
                    iH = SafeParcelReader.H(parcel, iF);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new MethodInvocation(iH2, iH3, iH4, jK, jK2, strR, strR2, iH5, iH);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new MethodInvocation[i];
    }
}
