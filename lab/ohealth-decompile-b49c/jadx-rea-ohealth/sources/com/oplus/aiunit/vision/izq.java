package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzax;

/* loaded from: classes3.dex */
public final class izq implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        int iH = 0;
        String strR = null;
        String strR2 = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                strR = SafeParcelReader.r(parcel, iF);
            } else if (iX == 2) {
                strR2 = SafeParcelReader.r(parcel, iF);
            } else if (iX != 3) {
                SafeParcelReader.O(parcel, iF);
            } else {
                iH = SafeParcelReader.H(parcel, iF);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new zzax(strR, strR2, iH);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzax[i];
    }
}
