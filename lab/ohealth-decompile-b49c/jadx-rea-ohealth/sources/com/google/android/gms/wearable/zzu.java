package com.google.android.gms.wearable;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes3.dex */
public final class zzu implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        long jK = 0;
        Uri uri = null;
        Bundle bundleF = null;
        byte[] bArrG = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 2) {
                uri = (Uri) SafeParcelReader.q(parcel, iF, Uri.CREATOR);
            } else if (iX == 4) {
                bundleF = SafeParcelReader.f(parcel, iF);
            } else if (iX == 5) {
                bArrG = SafeParcelReader.g(parcel, iF);
            } else if (iX != 6) {
                SafeParcelReader.O(parcel, iF);
            } else {
                jK = SafeParcelReader.K(parcel, iF);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new PutDataRequest(uri, bundleF, bArrG, jK);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new PutDataRequest[i];
    }
}
