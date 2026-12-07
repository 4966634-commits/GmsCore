package com.google.android.gms.smartdevice.directtransfer;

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
        int iH = 0;
        int iH2 = 0;
        int iH3 = 0;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 2) {
                iH = SafeParcelReader.H(parcel, iF);
                hashSet.add(2);
            } else if (iX == 3) {
                iH2 = SafeParcelReader.H(parcel, iF);
                hashSet.add(3);
            } else if (iX != 4) {
                SafeParcelReader.O(parcel, iF);
            } else {
                iH3 = SafeParcelReader.H(parcel, iF);
                hashSet.add(4);
            }
        }
        if (parcel.dataPosition() == iP) {
            return new UiCustomization(hashSet, iH, iH2, iH3);
        }
        throw new SafeParcelReader.ParseException("Overread allowed size end=" + iP, parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new UiCustomization[i];
    }
}
