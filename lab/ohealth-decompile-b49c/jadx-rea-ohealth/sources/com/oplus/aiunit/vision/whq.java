package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.stats.WakeLockEvent;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class whq implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        int iH = 0;
        int iH2 = 0;
        int iH3 = 0;
        int iH4 = 0;
        boolean zY = false;
        String strR = null;
        ArrayList<String> arrayListT = null;
        String strR2 = null;
        String strR3 = null;
        String strR4 = null;
        String strR5 = null;
        long jK = 0;
        long jK2 = 0;
        long jK3 = 0;
        float fD = 0.0f;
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
                case 7:
                case 9:
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
                case 4:
                    strR = SafeParcelReader.r(parcel, iF);
                    break;
                case 5:
                    iH3 = SafeParcelReader.H(parcel, iF);
                    break;
                case 6:
                    arrayListT = SafeParcelReader.t(parcel, iF);
                    break;
                case 8:
                    jK2 = SafeParcelReader.K(parcel, iF);
                    break;
                case 10:
                    strR3 = SafeParcelReader.r(parcel, iF);
                    break;
                case 11:
                    iH2 = SafeParcelReader.H(parcel, iF);
                    break;
                case 12:
                    strR2 = SafeParcelReader.r(parcel, iF);
                    break;
                case 13:
                    strR4 = SafeParcelReader.r(parcel, iF);
                    break;
                case 14:
                    iH4 = SafeParcelReader.H(parcel, iF);
                    break;
                case 15:
                    fD = SafeParcelReader.D(parcel, iF);
                    break;
                case 16:
                    jK3 = SafeParcelReader.K(parcel, iF);
                    break;
                case 17:
                    strR5 = SafeParcelReader.r(parcel, iF);
                    break;
                case 18:
                    zY = SafeParcelReader.y(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new WakeLockEvent(iH, jK, iH2, strR, iH3, arrayListT, strR2, jK2, iH4, strR3, strR4, fD, jK3, strR5, zY);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new WakeLockEvent[i];
    }
}
