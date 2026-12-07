package com.google.android.gms.smartdevice.directtransfer;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.HashSet;

/* loaded from: classes3.dex */
public final class zza implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        HashSet hashSet = new HashSet();
        String strR = null;
        boolean zY = false;
        boolean zY2 = false;
        boolean zY3 = false;
        boolean zY4 = false;
        boolean zY5 = true;
        String strR2 = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 2:
                    strR2 = SafeParcelReader.r(parcel, iF);
                    hashSet.add(2);
                    break;
                case 3:
                    strR = SafeParcelReader.r(parcel, iF);
                    hashSet.add(3);
                    break;
                case 4:
                    zY5 = SafeParcelReader.y(parcel, iF);
                    hashSet.add(4);
                    break;
                case 5:
                    zY = SafeParcelReader.y(parcel, iF);
                    hashSet.add(5);
                    break;
                case 6:
                    zY2 = SafeParcelReader.y(parcel, iF);
                    hashSet.add(6);
                    break;
                case 7:
                    zY3 = SafeParcelReader.y(parcel, iF);
                    hashSet.add(7);
                    break;
                case 8:
                    zY4 = SafeParcelReader.y(parcel, iF);
                    hashSet.add(8);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        if (parcel.dataPosition() == iP) {
            return new AccountPickerOptions(hashSet, strR2, strR, zY5, zY, zY2, zY3, zY4);
        }
        throw new SafeParcelReader.ParseException("Overread allowed size end=" + iP, parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new AccountPickerOptions[i];
    }
}
