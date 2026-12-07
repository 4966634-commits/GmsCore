package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes3.dex */
public final class zzii implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        zzmo[] zzmoVarArr = null;
        int iH = 0;
        boolean zY = false;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 2) {
                iH = SafeParcelReader.H(parcel, iF);
            } else if (iX == 3) {
                zY = SafeParcelReader.y(parcel, iF);
            } else if (iX != 4) {
                SafeParcelReader.O(parcel, iF);
            } else {
                zzmoVarArr = (zzmo[]) SafeParcelReader.u(parcel, iF, zzmo.CREATOR);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new zzih(iH, zY, zzmoVarArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzih[i];
    }
}
