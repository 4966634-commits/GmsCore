package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes3.dex */
public final class fcs implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        RootTelemetryConfiguration rootTelemetryConfiguration = null;
        int[] iArrK = null;
        int[] iArrK2 = null;
        boolean zY = false;
        boolean zY2 = false;
        int iH = 0;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 1:
                    rootTelemetryConfiguration = (RootTelemetryConfiguration) SafeParcelReader.q(parcel, iF, RootTelemetryConfiguration.CREATOR);
                    break;
                case 2:
                    zY = SafeParcelReader.y(parcel, iF);
                    break;
                case 3:
                    zY2 = SafeParcelReader.y(parcel, iF);
                    break;
                case 4:
                    iArrK = SafeParcelReader.k(parcel, iF);
                    break;
                case 5:
                    iH = SafeParcelReader.H(parcel, iF);
                    break;
                case 6:
                    iArrK2 = SafeParcelReader.k(parcel, iF);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new ConnectionTelemetryConfiguration(rootTelemetryConfiguration, zY, zY2, iArrK, iH, iArrK2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new ConnectionTelemetryConfiguration[i];
    }
}
