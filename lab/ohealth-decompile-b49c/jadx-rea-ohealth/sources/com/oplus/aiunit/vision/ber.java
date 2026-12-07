package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fitness.data.DataSource;
import com.google.android.gms.internal.fitness.zzet;

/* loaded from: classes3.dex */
public final class ber implements Parcelable.Creator<zzet> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzet createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        DataSource dataSource = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            if (SafeParcelReader.x(iF) != 1) {
                SafeParcelReader.O(parcel, iF);
            } else {
                dataSource = (DataSource) SafeParcelReader.q(parcel, iF, DataSource.CREATOR);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new zzet(dataSource);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzet[] newArray(int i) {
        return new zzet[i];
    }
}
