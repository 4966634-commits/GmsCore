package com.oplus.aiunit.vision;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fitness.data.DataSource;
import com.google.android.gms.fitness.data.DataType;
import com.google.android.gms.fitness.request.DataUpdateListenerRegistrationRequest;

/* loaded from: classes3.dex */
public final class u3t implements Parcelable.Creator<DataUpdateListenerRegistrationRequest> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ DataUpdateListenerRegistrationRequest createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        DataSource dataSource = null;
        DataType dataType = null;
        PendingIntent pendingIntent = null;
        IBinder iBinderG = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                dataSource = (DataSource) SafeParcelReader.q(parcel, iF, DataSource.CREATOR);
            } else if (iX == 2) {
                dataType = (DataType) SafeParcelReader.q(parcel, iF, DataType.CREATOR);
            } else if (iX == 3) {
                pendingIntent = (PendingIntent) SafeParcelReader.q(parcel, iF, PendingIntent.CREATOR);
            } else if (iX != 4) {
                SafeParcelReader.O(parcel, iF);
            } else {
                iBinderG = SafeParcelReader.G(parcel, iF);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new DataUpdateListenerRegistrationRequest(dataSource, dataType, pendingIntent, iBinderG);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ DataUpdateListenerRegistrationRequest[] newArray(int i) {
        return new DataUpdateListenerRegistrationRequest[i];
    }
}
