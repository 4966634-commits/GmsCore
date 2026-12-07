package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fitness.data.DataType;
import com.google.android.gms.fitness.result.DataTypeResult;

/* loaded from: classes3.dex */
public final class rar implements Parcelable.Creator<DataTypeResult> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ DataTypeResult createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        Status status = null;
        DataType dataType = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                status = (Status) SafeParcelReader.q(parcel, iF, Status.CREATOR);
            } else if (iX != 3) {
                SafeParcelReader.O(parcel, iF);
            } else {
                dataType = (DataType) SafeParcelReader.q(parcel, iF, DataType.CREATOR);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new DataTypeResult(status, dataType);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ DataTypeResult[] newArray(int i) {
        return new DataTypeResult[i];
    }
}
