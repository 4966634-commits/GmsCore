package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbr;

/* loaded from: classes3.dex */
public final class dwq implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        boolean zY = false;
        boolean zY2 = false;
        boolean zY3 = false;
        float fD = 0.0f;
        byte[] bArrG = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                zY = SafeParcelReader.y(parcel, iF);
            } else if (iX == 2) {
                bArrG = SafeParcelReader.g(parcel, iF);
            } else if (iX == 3) {
                zY2 = SafeParcelReader.y(parcel, iF);
            } else if (iX == 4) {
                fD = SafeParcelReader.D(parcel, iF);
            } else if (iX != 5) {
                SafeParcelReader.O(parcel, iF);
            } else {
                zY3 = SafeParcelReader.y(parcel, iF);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new zzbr(zY, bArrG, zY2, fD, zY3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzbr[i];
    }
}
