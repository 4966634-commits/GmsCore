package com.google.android.gms.smartdevice.quickstart;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes3.dex */
public final class zzg implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        String strR = null;
        String strR2 = null;
        long jK = -1;
        boolean zY = false;
        boolean zY2 = false;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                zY = SafeParcelReader.y(parcel, iF);
            } else if (iX == 2) {
                zY2 = SafeParcelReader.y(parcel, iF);
            } else if (iX == 3) {
                strR = SafeParcelReader.r(parcel, iF);
            } else if (iX == 4) {
                jK = SafeParcelReader.K(parcel, iF);
            } else if (iX != 5) {
                SafeParcelReader.O(parcel, iF);
            } else {
                strR2 = SafeParcelReader.r(parcel, iF);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new TargetQuickStartOptions(zY, zY2, strR, jK, strR2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new TargetQuickStartOptions[i];
    }
}
