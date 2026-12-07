package com.google.android.gms.smartdevice.postsetup;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.HashSet;

/* loaded from: classes3.dex */
public final class zzb implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        HashSet hashSet = new HashSet();
        byte[] bArrG = null;
        byte[] bArrG2 = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 2) {
                bArrG = SafeParcelReader.g(parcel, iF);
                hashSet.add(2);
            } else if (iX != 3) {
                SafeParcelReader.O(parcel, iF);
            } else {
                bArrG2 = SafeParcelReader.g(parcel, iF);
                hashSet.add(3);
            }
        }
        if (parcel.dataPosition() == iP) {
            return new HandshakeData(hashSet, bArrG, bArrG2);
        }
        throw new SafeParcelReader.ParseException("Overread allowed size end=" + iP, parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new HandshakeData[i];
    }
}
