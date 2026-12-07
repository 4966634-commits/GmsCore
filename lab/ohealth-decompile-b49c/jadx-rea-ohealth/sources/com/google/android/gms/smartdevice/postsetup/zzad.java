package com.google.android.gms.smartdevice.postsetup;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.HashSet;

/* loaded from: classes3.dex */
public final class zzad implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        HashSet hashSet = new HashSet();
        int iH = 0;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            if (SafeParcelReader.x(iF) != 1) {
                SafeParcelReader.O(parcel, iF);
            } else {
                iH = SafeParcelReader.H(parcel, iF);
                hashSet.add(1);
            }
        }
        if (parcel.dataPosition() == iP) {
            return new StartServiceResponse(hashSet, iH);
        }
        throw new SafeParcelReader.ParseException("Overread allowed size end=" + iP, parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new StartServiceResponse[i];
    }
}
