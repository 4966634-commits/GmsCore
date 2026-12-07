package com.google.android.gms.smartdevice.d2d;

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
        SupervisedAccountInfo supervisedAccountInfo = null;
        int iH = 0;
        int iH2 = 0;
        BootstrapAccount bootstrapAccount = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 2) {
                bootstrapAccount = (BootstrapAccount) SafeParcelReader.q(parcel, iF, BootstrapAccount.CREATOR);
                hashSet.add(2);
            } else if (iX == 3) {
                iH = SafeParcelReader.H(parcel, iF);
                hashSet.add(3);
            } else if (iX == 4) {
                iH2 = SafeParcelReader.H(parcel, iF);
                hashSet.add(4);
            } else if (iX != 5) {
                SafeParcelReader.O(parcel, iF);
            } else {
                supervisedAccountInfo = (SupervisedAccountInfo) SafeParcelReader.q(parcel, iF, SupervisedAccountInfo.CREATOR);
                hashSet.add(5);
            }
        }
        if (parcel.dataPosition() == iP) {
            return new AccountTransferResult(hashSet, bootstrapAccount, iH, iH2, supervisedAccountInfo);
        }
        throw new SafeParcelReader.ParseException("Overread allowed size end=" + iP, parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new AccountTransferResult[i];
    }
}
