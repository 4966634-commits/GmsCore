package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fitness.data.Session;

/* loaded from: classes3.dex */
public final class clq implements Parcelable.Creator<Session> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Session createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        long jK = 0;
        long jK2 = 0;
        String strR = null;
        String strR2 = null;
        String strR3 = null;
        com.google.android.gms.fitness.data.zza zzaVar = null;
        Long L = null;
        int iH = 0;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 1:
                    jK = SafeParcelReader.K(parcel, iF);
                    break;
                case 2:
                    jK2 = SafeParcelReader.K(parcel, iF);
                    break;
                case 3:
                    strR = SafeParcelReader.r(parcel, iF);
                    break;
                case 4:
                    strR2 = SafeParcelReader.r(parcel, iF);
                    break;
                case 5:
                    strR3 = SafeParcelReader.r(parcel, iF);
                    break;
                case 6:
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
                case 7:
                    iH = SafeParcelReader.H(parcel, iF);
                    break;
                case 8:
                    zzaVar = (com.google.android.gms.fitness.data.zza) SafeParcelReader.q(parcel, iF, com.google.android.gms.fitness.data.zza.CREATOR);
                    break;
                case 9:
                    L = SafeParcelReader.L(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new Session(jK, jK2, strR, strR2, strR3, iH, zzaVar, L);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Session[] newArray(int i) {
        return new Session[i];
    }
}
