package com.google.android.gms.wearable;

import android.net.Uri;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes3.dex */
public final class zzc implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        byte[] bArrG = null;
        String strR = null;
        ParcelFileDescriptor parcelFileDescriptor = null;
        Uri uri = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 2) {
                bArrG = SafeParcelReader.g(parcel, iF);
            } else if (iX == 3) {
                strR = SafeParcelReader.r(parcel, iF);
            } else if (iX == 4) {
                parcelFileDescriptor = (ParcelFileDescriptor) SafeParcelReader.q(parcel, iF, ParcelFileDescriptor.CREATOR);
            } else if (iX != 5) {
                SafeParcelReader.O(parcel, iF);
            } else {
                uri = (Uri) SafeParcelReader.q(parcel, iF, Uri.CREATOR);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new Asset(bArrG, strR, parcelFileDescriptor, uri);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new Asset[i];
    }
}
