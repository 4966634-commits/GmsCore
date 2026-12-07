package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fitness.data.DataSource;
import com.google.android.gms.fitness.data.DataType;
import com.google.android.gms.fitness.data.Subscription;

/* loaded from: classes3.dex */
public final class kmq implements Parcelable.Creator<Subscription> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Subscription createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        DataSource dataSource = null;
        DataType dataType = null;
        long jK = 0;
        int iH = 0;
        int iH2 = 0;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                dataSource = (DataSource) SafeParcelReader.q(parcel, iF, DataSource.CREATOR);
            } else if (iX == 2) {
                dataType = (DataType) SafeParcelReader.q(parcel, iF, DataType.CREATOR);
            } else if (iX == 3) {
                jK = SafeParcelReader.K(parcel, iF);
            } else if (iX == 4) {
                iH = SafeParcelReader.H(parcel, iF);
            } else if (iX != 5) {
                SafeParcelReader.O(parcel, iF);
            } else {
                iH2 = SafeParcelReader.H(parcel, iF);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new Subscription(dataSource, dataType, jK, iH, iH2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Subscription[] newArray(int i) {
        return new Subscription[i];
    }
}
