package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fitness.data.DataPoint;
import com.google.android.gms.fitness.data.DataSource;
import com.google.android.gms.fitness.data.Value;

/* loaded from: classes3.dex */
public final class cmr implements Parcelable.Creator<DataPoint> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ DataPoint createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        DataSource dataSource = null;
        Value[] valueArr = null;
        DataSource dataSource2 = null;
        long jK = 0;
        long jK2 = 0;
        long jK3 = 0;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                dataSource = (DataSource) SafeParcelReader.q(parcel, iF, DataSource.CREATOR);
            } else if (iX == 3) {
                jK = SafeParcelReader.K(parcel, iF);
            } else if (iX == 4) {
                jK2 = SafeParcelReader.K(parcel, iF);
            } else if (iX == 5) {
                valueArr = (Value[]) SafeParcelReader.u(parcel, iF, Value.CREATOR);
            } else if (iX == 6) {
                dataSource2 = (DataSource) SafeParcelReader.q(parcel, iF, DataSource.CREATOR);
            } else if (iX != 7) {
                SafeParcelReader.O(parcel, iF);
            } else {
                jK3 = SafeParcelReader.K(parcel, iF);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new DataPoint(dataSource, jK, jK2, valueArr, dataSource2, jK3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ DataPoint[] newArray(int i) {
        return new DataPoint[i];
    }
}
