package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.location.CurrentLocationRequest;

/* loaded from: classes3.dex */
public final class h2s implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        WorkSource workSource = new WorkSource();
        long jK = Long.MAX_VALUE;
        long jK2 = Long.MAX_VALUE;
        int iH = 0;
        boolean zY = false;
        int iH2 = 0;
        int iH3 = 102;
        String strR = null;
        com.google.android.gms.internal.location.zzd zzdVar = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 1:
                    jK = SafeParcelReader.K(parcel, iF);
                    break;
                case 2:
                    iH = SafeParcelReader.H(parcel, iF);
                    break;
                case 3:
                    iH3 = SafeParcelReader.H(parcel, iF);
                    break;
                case 4:
                    jK2 = SafeParcelReader.K(parcel, iF);
                    break;
                case 5:
                    zY = SafeParcelReader.y(parcel, iF);
                    break;
                case 6:
                    workSource = (WorkSource) SafeParcelReader.q(parcel, iF, WorkSource.CREATOR);
                    break;
                case 7:
                    iH2 = SafeParcelReader.H(parcel, iF);
                    break;
                case 8:
                    strR = SafeParcelReader.r(parcel, iF);
                    break;
                case 9:
                    zzdVar = (com.google.android.gms.internal.location.zzd) SafeParcelReader.q(parcel, iF, com.google.android.gms.internal.location.zzd.CREATOR);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new CurrentLocationRequest(jK, iH, iH3, jK2, zY, iH2, strR, workSource, zzdVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new CurrentLocationRequest[i];
    }
}
