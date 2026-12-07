package com.oplus.aiunit.vision;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes3.dex */
public final class nar implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        String strR = null;
        ConnectionResult connectionResult = null;
        int iH = 0;
        PendingIntent pendingIntent = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                iH = SafeParcelReader.H(parcel, iF);
            } else if (iX == 2) {
                strR = SafeParcelReader.r(parcel, iF);
            } else if (iX == 3) {
                pendingIntent = (PendingIntent) SafeParcelReader.q(parcel, iF, PendingIntent.CREATOR);
            } else if (iX != 4) {
                SafeParcelReader.O(parcel, iF);
            } else {
                connectionResult = (ConnectionResult) SafeParcelReader.q(parcel, iF, ConnectionResult.CREATOR);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new Status(iH, strR, pendingIntent, connectionResult);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new Status[i];
    }
}
