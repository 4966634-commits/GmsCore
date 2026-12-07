package com.oplus.aiunit.vision;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fitness.data.DataSet;
import com.google.android.gms.fitness.request.DataUpdateRequest;

/* loaded from: classes3.dex */
public final class giq implements Parcelable.Creator<DataUpdateRequest> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ DataUpdateRequest createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        long jK = 0;
        long jK2 = 0;
        DataSet dataSet = null;
        IBinder iBinderG = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                jK = SafeParcelReader.K(parcel, iF);
            } else if (iX == 2) {
                jK2 = SafeParcelReader.K(parcel, iF);
            } else if (iX == 3) {
                dataSet = (DataSet) SafeParcelReader.q(parcel, iF, DataSet.CREATOR);
            } else if (iX != 4) {
                SafeParcelReader.O(parcel, iF);
            } else {
                iBinderG = SafeParcelReader.G(parcel, iF);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new DataUpdateRequest(jK, jK2, dataSet, iBinderG);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ DataUpdateRequest[] newArray(int i) {
        return new DataUpdateRequest[i];
    }
}
