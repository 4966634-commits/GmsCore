package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fitness.data.DataSource;
import com.google.android.gms.fitness.result.DataReadResult;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class sxq implements Parcelable.Creator<DataReadResult> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ DataReadResult createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayListV = null;
        int iH = 0;
        Status status = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                SafeParcelReader.J(parcel, iF, arrayList, sxq.class.getClassLoader());
            } else if (iX == 2) {
                status = (Status) SafeParcelReader.q(parcel, iF, Status.CREATOR);
            } else if (iX == 3) {
                SafeParcelReader.J(parcel, iF, arrayList2, sxq.class.getClassLoader());
            } else if (iX == 5) {
                iH = SafeParcelReader.H(parcel, iF);
            } else if (iX != 6) {
                SafeParcelReader.O(parcel, iF);
            } else {
                arrayListV = SafeParcelReader.v(parcel, iF, DataSource.CREATOR);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new DataReadResult(arrayList, status, arrayList2, iH, arrayListV);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ DataReadResult[] newArray(int i) {
        return new DataReadResult[i];
    }
}
