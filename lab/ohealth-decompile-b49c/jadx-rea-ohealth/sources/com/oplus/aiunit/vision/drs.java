package com.oplus.aiunit.vision;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fitness.data.DataType;
import com.google.android.gms.fitness.request.DataSourcesRequest;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class drs implements Parcelable.Creator<DataSourcesRequest> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ DataSourcesRequest createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        ArrayList arrayListV = null;
        IBinder iBinderG = null;
        boolean zY = false;
        ArrayList<Integer> arrayListL = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                arrayListV = SafeParcelReader.v(parcel, iF, DataType.CREATOR);
            } else if (iX == 2) {
                arrayListL = SafeParcelReader.l(parcel, iF);
            } else if (iX == 3) {
                zY = SafeParcelReader.y(parcel, iF);
            } else if (iX != 4) {
                SafeParcelReader.O(parcel, iF);
            } else {
                iBinderG = SafeParcelReader.G(parcel, iF);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new DataSourcesRequest(arrayListV, arrayListL, zY, iBinderG);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ DataSourcesRequest[] newArray(int i) {
        return new DataSourcesRequest[i];
    }
}
