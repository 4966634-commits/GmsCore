package com.google.android.gms.smartdevice.postsetup;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.HashSet;

/* loaded from: classes3.dex */
public final class zzc implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        HashSet hashSet = new HashSet();
        byte[] bArrG = null;
        HandshakeData handshakeData = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 2) {
                bArrG = SafeParcelReader.g(parcel, iF);
                hashSet.add(2);
            } else if (iX != 3) {
                SafeParcelReader.O(parcel, iF);
            } else {
                handshakeData = (HandshakeData) SafeParcelReader.q(parcel, iF, HandshakeData.CREATOR);
                hashSet.add(3);
            }
        }
        if (parcel.dataPosition() == iP) {
            return new PostSetupAuthData(hashSet, bArrG, handshakeData);
        }
        throw new SafeParcelReader.ParseException("Overread allowed size end=" + iP, parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new PostSetupAuthData[i];
    }
}
