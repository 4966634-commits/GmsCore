package com.google.android.gms.wearable;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class zzk implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        int iH = 0;
        int iH2 = 0;
        boolean zY = false;
        boolean zY2 = false;
        boolean zY3 = false;
        int iH3 = 0;
        boolean zY4 = false;
        int iH4 = 0;
        int iH5 = 0;
        boolean zY5 = false;
        String strR = null;
        String strR2 = null;
        String strR3 = null;
        String strR4 = null;
        String strR5 = null;
        ArrayList<String> arrayListT = null;
        ConnectionRestrictions connectionRestrictions = null;
        ConnectionDelayFilters connectionDelayFilters = null;
        boolean zY6 = true;
        boolean zY7 = true;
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
                    iH = SafeParcelReader.H(parcel, iF);
                    break;
                case 5:
                    iH2 = SafeParcelReader.H(parcel, iF);
                    break;
                case 6:
                    zY = SafeParcelReader.y(parcel, iF);
                    break;
                case 7:
                    zY2 = SafeParcelReader.y(parcel, iF);
                    break;
                case 8:
                    strR3 = SafeParcelReader.r(parcel, iF);
                    break;
                case 9:
                    zY3 = SafeParcelReader.y(parcel, iF);
                    break;
                case 10:
                    strR4 = SafeParcelReader.r(parcel, iF);
                    break;
                case 11:
                    strR5 = SafeParcelReader.r(parcel, iF);
                    break;
                case 12:
                    iH3 = SafeParcelReader.H(parcel, iF);
                    break;
                case 13:
                    arrayListT = SafeParcelReader.t(parcel, iF);
                    break;
                case 14:
                    zY4 = SafeParcelReader.y(parcel, iF);
                    break;
                case 15:
                    zY6 = SafeParcelReader.y(parcel, iF);
                    break;
                case 16:
                    connectionRestrictions = (ConnectionRestrictions) SafeParcelReader.q(parcel, iF, ConnectionRestrictions.CREATOR);
                    break;
                case 17:
                    zY7 = SafeParcelReader.y(parcel, iF);
                    break;
                case 18:
                    connectionDelayFilters = (ConnectionDelayFilters) SafeParcelReader.q(parcel, iF, ConnectionDelayFilters.CREATOR);
                    break;
                case 19:
                    iH4 = SafeParcelReader.H(parcel, iF);
                    break;
                case 20:
                    iH5 = SafeParcelReader.H(parcel, iF);
                    break;
                case 21:
                    zY5 = SafeParcelReader.y(parcel, iF);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new ConnectionConfiguration(strR, strR2, iH, iH2, zY, zY2, strR3, zY3, strR4, strR5, iH3, arrayListT, zY4, zY6, connectionRestrictions, zY7, connectionDelayFilters, iH4, iH5, zY5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new ConnectionConfiguration[i];
    }
}
