package com.google.android.gms.smartdevice.quickstart;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes3.dex */
public final class zzk implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        WifiNetworkDetails wifiNetworkDetails = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            if (SafeParcelReader.x(iF) != 1) {
                SafeParcelReader.O(parcel, iF);
            } else {
                wifiNetworkDetails = (WifiNetworkDetails) SafeParcelReader.q(parcel, iF, WifiNetworkDetails.CREATOR);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new WifiTransferResult(wifiNetworkDetails);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new WifiTransferResult[i];
    }
}
