package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.maps.model.StampStyle;
import com.google.android.gms.maps.model.StrokeStyle;

/* loaded from: classes3.dex */
public final class niq implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        StampStyle stampStyle = null;
        int iH = 0;
        int iH2 = 0;
        boolean zY = false;
        float fD = 0.0f;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 2) {
                fD = SafeParcelReader.D(parcel, iF);
            } else if (iX == 3) {
                iH = SafeParcelReader.H(parcel, iF);
            } else if (iX == 4) {
                iH2 = SafeParcelReader.H(parcel, iF);
            } else if (iX == 5) {
                zY = SafeParcelReader.y(parcel, iF);
            } else if (iX != 6) {
                SafeParcelReader.O(parcel, iF);
            } else {
                stampStyle = (StampStyle) SafeParcelReader.q(parcel, iF, StampStyle.CREATOR);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new StrokeStyle(fD, iH, iH2, zY, stampStyle);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new StrokeStyle[i];
    }
}
