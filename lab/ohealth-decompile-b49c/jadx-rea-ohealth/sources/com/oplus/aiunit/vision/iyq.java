package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes3.dex */
public final class iyq implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        long jK = 0;
        long jK2 = 0;
        boolean zY = false;
        boolean zY2 = false;
        WorkSource workSource = null;
        String strR = null;
        int[] iArrK = null;
        String strR2 = null;
        String strR3 = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 1:
                    jK = SafeParcelReader.K(parcel, iF);
                    break;
                case 2:
                    zY = SafeParcelReader.y(parcel, iF);
                    break;
                case 3:
                    workSource = (WorkSource) SafeParcelReader.q(parcel, iF, WorkSource.CREATOR);
                    break;
                case 4:
                    strR = SafeParcelReader.r(parcel, iF);
                    break;
                case 5:
                    iArrK = SafeParcelReader.k(parcel, iF);
                    break;
                case 6:
                    zY2 = SafeParcelReader.y(parcel, iF);
                    break;
                case 7:
                    strR2 = SafeParcelReader.r(parcel, iF);
                    break;
                case 8:
                    jK2 = SafeParcelReader.K(parcel, iF);
                    break;
                case 9:
                    strR3 = SafeParcelReader.r(parcel, iF);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new com.google.android.gms.location.zzb(jK, zY, workSource, strR, iArrK, zY2, strR2, jK2, strR3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new com.google.android.gms.location.zzb[i];
    }
}
