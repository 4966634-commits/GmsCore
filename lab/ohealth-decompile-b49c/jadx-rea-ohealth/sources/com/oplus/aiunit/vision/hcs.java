package com.oplus.aiunit.vision;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fitness.data.DataSet;

/* loaded from: classes3.dex */
public final class hcs implements Parcelable.Creator<com.google.android.gms.fitness.request.zzj> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ com.google.android.gms.fitness.request.zzj createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        DataSet dataSet = null;
        boolean zY = false;
        IBinder iBinderG = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                dataSet = (DataSet) SafeParcelReader.q(parcel, iF, DataSet.CREATOR);
            } else if (iX == 2) {
                iBinderG = SafeParcelReader.G(parcel, iF);
            } else if (iX != 4) {
                SafeParcelReader.O(parcel, iF);
            } else {
                zY = SafeParcelReader.y(parcel, iF);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new com.google.android.gms.fitness.request.zzj(dataSet, iBinderG, zY);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ com.google.android.gms.fitness.request.zzj[] newArray(int i) {
        return new com.google.android.gms.fitness.request.zzj[i];
    }
}
