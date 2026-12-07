package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.location.LocationRequest;

/* loaded from: classes3.dex */
public final class q5t implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        WorkSource workSource = new WorkSource();
        int iH = 102;
        long jK = 3600000;
        long jK2 = 600000;
        long jK3 = 0;
        long jK4 = Long.MAX_VALUE;
        long jK5 = Long.MAX_VALUE;
        int iH2 = Integer.MAX_VALUE;
        float fD = 0.0f;
        boolean zY = false;
        int iH3 = 0;
        int iH4 = 0;
        boolean zY2 = false;
        long jK6 = -1;
        String strR = null;
        com.google.android.gms.internal.location.zzd zzdVar = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 1:
                    iH = SafeParcelReader.H(parcel, iF);
                    break;
                case 2:
                    jK = SafeParcelReader.K(parcel, iF);
                    break;
                case 3:
                    jK2 = SafeParcelReader.K(parcel, iF);
                    break;
                case 4:
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
                case 5:
                    jK4 = SafeParcelReader.K(parcel, iF);
                    break;
                case 6:
                    iH2 = SafeParcelReader.H(parcel, iF);
                    break;
                case 7:
                    fD = SafeParcelReader.D(parcel, iF);
                    break;
                case 8:
                    jK3 = SafeParcelReader.K(parcel, iF);
                    break;
                case 9:
                    zY = SafeParcelReader.y(parcel, iF);
                    break;
                case 10:
                    jK5 = SafeParcelReader.K(parcel, iF);
                    break;
                case 11:
                    jK6 = SafeParcelReader.K(parcel, iF);
                    break;
                case 12:
                    iH3 = SafeParcelReader.H(parcel, iF);
                    break;
                case 13:
                    iH4 = SafeParcelReader.H(parcel, iF);
                    break;
                case 14:
                    strR = SafeParcelReader.r(parcel, iF);
                    break;
                case 15:
                    zY2 = SafeParcelReader.y(parcel, iF);
                    break;
                case 16:
                    workSource = (WorkSource) SafeParcelReader.q(parcel, iF, WorkSource.CREATOR);
                    break;
                case 17:
                    zzdVar = (com.google.android.gms.internal.location.zzd) SafeParcelReader.q(parcel, iF, com.google.android.gms.internal.location.zzd.CREATOR);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new LocationRequest(iH, jK, jK2, jK3, jK4, jK5, iH2, fD, zY, jK6, iH3, iH4, strR, zY2, workSource, zzdVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new LocationRequest[i];
    }
}
