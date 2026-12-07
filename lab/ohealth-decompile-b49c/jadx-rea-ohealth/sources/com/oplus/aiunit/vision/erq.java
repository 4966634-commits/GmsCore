package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fitness.data.DataSet;
import com.google.android.gms.fitness.result.DailyTotalResult;

/* loaded from: classes3.dex */
public final class erq implements Parcelable.Creator<DailyTotalResult> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ DailyTotalResult createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        Status status = null;
        DataSet dataSet = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                status = (Status) SafeParcelReader.q(parcel, iF, Status.CREATOR);
            } else if (iX != 2) {
                SafeParcelReader.O(parcel, iF);
            } else {
                dataSet = (DataSet) SafeParcelReader.q(parcel, iF, DataSet.CREATOR);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new DailyTotalResult(status, dataSet);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ DailyTotalResult[] newArray(int i) {
        return new DailyTotalResult[i];
    }
}
