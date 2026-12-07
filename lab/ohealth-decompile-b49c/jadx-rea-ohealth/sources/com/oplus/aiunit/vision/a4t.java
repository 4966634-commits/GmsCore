package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.zzac;

/* loaded from: classes3.dex */
public final class a4t implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        int iH = 1000;
        int iH2 = 1;
        int iH3 = 1;
        long jK = 0;
        zzac[] zzacVarArr = null;
        boolean zY = false;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 1:
                    iH2 = SafeParcelReader.H(parcel, iF);
                    break;
                case 2:
                    iH3 = SafeParcelReader.H(parcel, iF);
                    break;
                case 3:
                    jK = SafeParcelReader.K(parcel, iF);
                    break;
                case 4:
                    iH = SafeParcelReader.H(parcel, iF);
                    break;
                case 5:
                    zzacVarArr = (zzac[]) SafeParcelReader.u(parcel, iF, zzac.CREATOR);
                    break;
                case 6:
                    zY = SafeParcelReader.y(parcel, iF);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new LocationAvailability(iH, iH2, iH3, jK, zzacVarArr, zY);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new LocationAvailability[i];
    }
}
