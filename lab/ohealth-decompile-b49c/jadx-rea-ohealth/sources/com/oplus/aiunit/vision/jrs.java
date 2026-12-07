package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class jrs implements Parcelable.Creator<com.google.android.gms.measurement.internal.zzn> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ com.google.android.gms.measurement.internal.zzn createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        String strR = null;
        String strR2 = null;
        String strR3 = null;
        String strR4 = null;
        String strR5 = null;
        String strR6 = null;
        String strR7 = null;
        Boolean boolZ = null;
        ArrayList<String> arrayListT = null;
        String strR8 = null;
        String strR9 = null;
        String strR10 = null;
        long jK = 0;
        long jK2 = 0;
        long jK3 = 0;
        long jK4 = 0;
        long jK5 = 0;
        long jK6 = 0;
        long jK7 = 0;
        boolean zY = true;
        boolean zY2 = true;
        boolean zY3 = false;
        int iH = 0;
        boolean zY4 = false;
        boolean zY5 = false;
        int iH2 = 0;
        long jK8 = -2147483648L;
        String strR11 = "";
        String strR12 = strR11;
        String strR13 = strR12;
        String strR14 = strR13;
        int iH3 = 100;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 2:
                    strR = SafeParcelReader.r(parcel, iF);
                    break;
                case 3:
                    strR2 = SafeParcelReader.r(parcel, iF);
                    break;
                case 4:
                    strR3 = SafeParcelReader.r(parcel, iF);
                    break;
                case 5:
                    strR4 = SafeParcelReader.r(parcel, iF);
                    break;
                case 6:
                    jK = SafeParcelReader.K(parcel, iF);
                    break;
                case 7:
                    jK2 = SafeParcelReader.K(parcel, iF);
                    break;
                case 8:
                    strR5 = SafeParcelReader.r(parcel, iF);
                    break;
                case 9:
                    zY = SafeParcelReader.y(parcel, iF);
                    break;
                case 10:
                    zY3 = SafeParcelReader.y(parcel, iF);
                    break;
                case 11:
                    jK8 = SafeParcelReader.K(parcel, iF);
                    break;
                case 12:
                    strR6 = SafeParcelReader.r(parcel, iF);
                    break;
                case 13:
                    jK3 = SafeParcelReader.K(parcel, iF);
                    break;
                case 14:
                    jK4 = SafeParcelReader.K(parcel, iF);
                    break;
                case 15:
                    iH = SafeParcelReader.H(parcel, iF);
                    break;
                case 16:
                    zY2 = SafeParcelReader.y(parcel, iF);
                    break;
                case 17:
                case 20:
                case 33:
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
                case 18:
                    zY4 = SafeParcelReader.y(parcel, iF);
                    break;
                case 19:
                    strR7 = SafeParcelReader.r(parcel, iF);
                    break;
                case 21:
                    boolZ = SafeParcelReader.z(parcel, iF);
                    break;
                case 22:
                    jK5 = SafeParcelReader.K(parcel, iF);
                    break;
                case 23:
                    arrayListT = SafeParcelReader.t(parcel, iF);
                    break;
                case 24:
                    strR8 = SafeParcelReader.r(parcel, iF);
                    break;
                case 25:
                    strR11 = SafeParcelReader.r(parcel, iF);
                    break;
                case 26:
                    strR12 = SafeParcelReader.r(parcel, iF);
                    break;
                case 27:
                    strR9 = SafeParcelReader.r(parcel, iF);
                    break;
                case 28:
                    zY5 = SafeParcelReader.y(parcel, iF);
                    break;
                case 29:
                    jK6 = SafeParcelReader.K(parcel, iF);
                    break;
                case 30:
                    iH3 = SafeParcelReader.H(parcel, iF);
                    break;
                case 31:
                    strR13 = SafeParcelReader.r(parcel, iF);
                    break;
                case 32:
                    iH2 = SafeParcelReader.H(parcel, iF);
                    break;
                case 34:
                    jK7 = SafeParcelReader.K(parcel, iF);
                    break;
                case 35:
                    strR10 = SafeParcelReader.r(parcel, iF);
                    break;
                case 36:
                    strR14 = SafeParcelReader.r(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new com.google.android.gms.measurement.internal.zzn(strR, strR2, strR3, strR4, jK, jK2, strR5, zY, zY3, jK8, strR6, jK3, jK4, iH, zY2, zY4, strR7, boolZ, jK5, arrayListT, strR8, strR11, strR12, strR9, zY5, jK6, iH3, strR13, iH2, jK7, strR10, strR14);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ com.google.android.gms.measurement.internal.zzn[] newArray(int i) {
        return new com.google.android.gms.measurement.internal.zzn[i];
    }
}
