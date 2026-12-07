package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fitness.data.DataSource;
import com.google.android.gms.fitness.data.DataType;
import com.google.android.gms.fitness.data.Device;

/* loaded from: classes3.dex */
public final class k7s implements Parcelable.Creator<DataSource> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ DataSource createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        DataType dataType = null;
        Device device = null;
        com.google.android.gms.fitness.data.zza zzaVar = null;
        String strR = null;
        int iH = 0;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                dataType = (DataType) SafeParcelReader.q(parcel, iF, DataType.CREATOR);
            } else if (iX == 3) {
                iH = SafeParcelReader.H(parcel, iF);
            } else if (iX == 4) {
                device = (Device) SafeParcelReader.q(parcel, iF, Device.CREATOR);
            } else if (iX == 5) {
                zzaVar = (com.google.android.gms.fitness.data.zza) SafeParcelReader.q(parcel, iF, com.google.android.gms.fitness.data.zza.CREATOR);
            } else if (iX != 6) {
                SafeParcelReader.O(parcel, iF);
            } else {
                strR = SafeParcelReader.r(parcel, iF);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new DataSource(dataType, iH, device, zzaVar, strR);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ DataSource[] newArray(int i) {
        return new DataSource[i];
    }
}
