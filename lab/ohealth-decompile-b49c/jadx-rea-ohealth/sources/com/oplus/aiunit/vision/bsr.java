package com.oplus.aiunit.vision;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fitness.data.DataType;

/* loaded from: classes3.dex */
public final class bsr implements Parcelable.Creator<com.google.android.gms.fitness.request.zzf> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ com.google.android.gms.fitness.request.zzf createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        IBinder iBinderG = null;
        boolean zY = false;
        DataType dataType = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                iBinderG = SafeParcelReader.G(parcel, iF);
            } else if (iX == 2) {
                dataType = (DataType) SafeParcelReader.q(parcel, iF, DataType.CREATOR);
            } else if (iX != 4) {
                SafeParcelReader.O(parcel, iF);
            } else {
                zY = SafeParcelReader.y(parcel, iF);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new com.google.android.gms.fitness.request.zzf(iBinderG, dataType, zY);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ com.google.android.gms.fitness.request.zzf[] newArray(int i) {
        return new com.google.android.gms.fitness.request.zzf[i];
    }
}
