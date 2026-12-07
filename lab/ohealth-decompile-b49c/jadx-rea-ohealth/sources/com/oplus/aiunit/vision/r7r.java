package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.measurement.zzdl;

/* loaded from: classes3.dex */
public final class r7r implements Parcelable.Creator<zzdl> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzdl createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        long jK = 0;
        long jK2 = 0;
        boolean zY = false;
        String strR = null;
        String strR2 = null;
        String strR3 = null;
        Bundle bundleF = null;
        String strR4 = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 1:
                    jK = SafeParcelReader.K(parcel, iF);
                    break;
                case 2:
                    jK2 = SafeParcelReader.K(parcel, iF);
                    break;
                case 3:
                    zY = SafeParcelReader.y(parcel, iF);
                    break;
                case 4:
                    strR = SafeParcelReader.r(parcel, iF);
                    break;
                case 5:
                    strR2 = SafeParcelReader.r(parcel, iF);
                    break;
                case 6:
                    strR3 = SafeParcelReader.r(parcel, iF);
                    break;
                case 7:
                    bundleF = SafeParcelReader.f(parcel, iF);
                    break;
                case 8:
                    strR4 = SafeParcelReader.r(parcel, iF);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new zzdl(jK, jK2, zY, strR, strR2, strR3, bundleF, strR4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzdl[] newArray(int i) {
        return new zzdl[i];
    }
}
