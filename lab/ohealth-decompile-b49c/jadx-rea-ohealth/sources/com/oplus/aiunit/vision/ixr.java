package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fitness.data.DataSet;
import com.google.android.gms.fitness.data.DataSource;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class ixr implements Parcelable.Creator<DataSet> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ DataSet createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        ArrayList arrayList = new ArrayList();
        int iH = 0;
        DataSource dataSource = null;
        ArrayList arrayListV = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                dataSource = (DataSource) SafeParcelReader.q(parcel, iF, DataSource.CREATOR);
            } else if (iX == 1000) {
                iH = SafeParcelReader.H(parcel, iF);
            } else if (iX == 3) {
                SafeParcelReader.J(parcel, iF, arrayList, ixr.class.getClassLoader());
            } else if (iX != 4) {
                SafeParcelReader.O(parcel, iF);
            } else {
                arrayListV = SafeParcelReader.v(parcel, iF, DataSource.CREATOR);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new DataSet(iH, dataSource, arrayList, arrayListV);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ DataSet[] newArray(int i) {
        return new DataSet[i];
    }
}
