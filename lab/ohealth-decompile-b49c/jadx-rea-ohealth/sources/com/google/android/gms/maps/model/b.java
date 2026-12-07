package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.maps.model.PinConfig;

/* loaded from: classes3.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        PinConfig.Glyph glyph = null;
        int iH = 0;
        int iH2 = 0;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 2) {
                iH = SafeParcelReader.H(parcel, iF);
            } else if (iX == 3) {
                iH2 = SafeParcelReader.H(parcel, iF);
            } else if (iX != 4) {
                SafeParcelReader.O(parcel, iF);
            } else {
                glyph = (PinConfig.Glyph) SafeParcelReader.q(parcel, iF, PinConfig.Glyph.CREATOR);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new PinConfig(iH, iH2, glyph);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new PinConfig[i];
    }
}
