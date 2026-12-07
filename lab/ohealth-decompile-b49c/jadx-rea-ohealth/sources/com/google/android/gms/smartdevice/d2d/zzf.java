package com.google.android.gms.smartdevice.d2d;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.HashSet;

/* loaded from: classes3.dex */
public final class zzf implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        HashSet hashSet = new HashSet();
        byte bA = 0;
        int iH = 0;
        String strR = null;
        String strR2 = null;
        String strR3 = null;
        byte[] bArrG = null;
        int iH2 = 0;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 2:
                    iH2 = SafeParcelReader.H(parcel, iF);
                    hashSet.add(2);
                    break;
                case 3:
                    strR = SafeParcelReader.r(parcel, iF);
                    hashSet.add(3);
                    break;
                case 4:
                    strR2 = SafeParcelReader.r(parcel, iF);
                    hashSet.add(4);
                    break;
                case 5:
                    bA = SafeParcelReader.A(parcel, iF);
                    hashSet.add(5);
                    break;
                case 6:
                    strR3 = SafeParcelReader.r(parcel, iF);
                    hashSet.add(6);
                    break;
                case 7:
                    bArrG = SafeParcelReader.g(parcel, iF);
                    hashSet.add(7);
                    break;
                case 8:
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
                case 9:
                    iH = SafeParcelReader.H(parcel, iF);
                    hashSet.add(9);
                    break;
            }
        }
        if (parcel.dataPosition() == iP) {
            return new D2DDevice(hashSet, iH2, strR, strR2, bA, strR3, bArrG, iH);
        }
        throw new SafeParcelReader.ParseException("Overread allowed size end=" + iP, parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new D2DDevice[i];
    }
}
