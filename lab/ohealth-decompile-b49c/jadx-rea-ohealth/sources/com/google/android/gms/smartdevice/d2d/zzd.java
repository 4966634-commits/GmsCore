package com.google.android.gms.smartdevice.d2d;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.HashSet;

/* loaded from: classes3.dex */
public final class zzd implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        HashSet hashSet = new HashSet();
        String strR = null;
        String strR2 = null;
        String strR3 = null;
        String strR4 = null;
        boolean zY = false;
        boolean zY2 = false;
        String strR5 = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 2:
                    strR5 = SafeParcelReader.r(parcel, iF);
                    hashSet.add(2);
                    break;
                case 3:
                    strR = SafeParcelReader.r(parcel, iF);
                    hashSet.add(3);
                    break;
                case 4:
                    zY = SafeParcelReader.y(parcel, iF);
                    hashSet.add(4);
                    break;
                case 5:
                    strR2 = SafeParcelReader.r(parcel, iF);
                    hashSet.add(5);
                    break;
                case 6:
                    zY2 = SafeParcelReader.y(parcel, iF);
                    hashSet.add(6);
                    break;
                case 7:
                    strR3 = SafeParcelReader.r(parcel, iF);
                    hashSet.add(7);
                    break;
                case 8:
                    strR4 = SafeParcelReader.r(parcel, iF);
                    hashSet.add(8);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        if (parcel.dataPosition() == iP) {
            return new BootstrapAccount(hashSet, strR5, strR, zY, strR2, zY2, strR3, strR4);
        }
        throw new SafeParcelReader.ParseException("Overread allowed size end=" + iP, parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new BootstrapAccount[i];
    }
}
