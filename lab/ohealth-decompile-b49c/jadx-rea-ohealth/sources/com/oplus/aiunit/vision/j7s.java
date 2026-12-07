package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes3.dex */
public final class j7s implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        Bundle bundleF = null;
        ConnectionTelemetryConfiguration connectionTelemetryConfiguration = null;
        int iH = 0;
        Feature[] featureArr = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                bundleF = SafeParcelReader.f(parcel, iF);
            } else if (iX == 2) {
                featureArr = (Feature[]) SafeParcelReader.u(parcel, iF, Feature.CREATOR);
            } else if (iX == 3) {
                iH = SafeParcelReader.H(parcel, iF);
            } else if (iX != 4) {
                SafeParcelReader.O(parcel, iF);
            } else {
                connectionTelemetryConfiguration = (ConnectionTelemetryConfiguration) SafeParcelReader.q(parcel, iF, ConnectionTelemetryConfiguration.CREATOR);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new com.google.android.gms.common.internal.zzj(bundleF, featureArr, iH, connectionTelemetryConfiguration);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new com.google.android.gms.common.internal.zzj[i];
    }
}
