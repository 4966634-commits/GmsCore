package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.location.zzds;
import java.util.List;

/* loaded from: classes3.dex */
public final class t9r implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        List listZzk = zzds.zzk();
        int iH = 0;
        int iH2 = 0;
        int iH3 = 0;
        String strR = null;
        String strR2 = null;
        String strR3 = null;
        com.google.android.gms.internal.location.zzd zzdVar = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 1:
                    iH = SafeParcelReader.H(parcel, iF);
                    break;
                case 2:
                    iH2 = SafeParcelReader.H(parcel, iF);
                    break;
                case 3:
                    strR = SafeParcelReader.r(parcel, iF);
                    break;
                case 4:
                    strR2 = SafeParcelReader.r(parcel, iF);
                    break;
                case 5:
                    iH3 = SafeParcelReader.H(parcel, iF);
                    break;
                case 6:
                    strR3 = SafeParcelReader.r(parcel, iF);
                    break;
                case 7:
                    zzdVar = (com.google.android.gms.internal.location.zzd) SafeParcelReader.q(parcel, iF, com.google.android.gms.internal.location.zzd.CREATOR);
                    break;
                case 8:
                    listZzk = SafeParcelReader.v(parcel, iF, Feature.CREATOR);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new com.google.android.gms.internal.location.zzd(iH, iH2, strR, strR2, strR3, iH3, listZzk, zzdVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new com.google.android.gms.internal.location.zzd[i];
    }
}
