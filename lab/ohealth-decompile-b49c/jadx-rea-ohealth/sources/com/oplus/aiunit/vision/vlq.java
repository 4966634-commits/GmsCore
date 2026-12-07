package com.oplus.aiunit.vision;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.maps.model.TileOverlayOptions;

/* loaded from: classes3.dex */
public final class vlq implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        float fD = 0.0f;
        float fD2 = 0.0f;
        boolean zY = true;
        boolean zY2 = false;
        IBinder iBinderG = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 2) {
                iBinderG = SafeParcelReader.G(parcel, iF);
            } else if (iX == 3) {
                zY2 = SafeParcelReader.y(parcel, iF);
            } else if (iX == 4) {
                fD = SafeParcelReader.D(parcel, iF);
            } else if (iX == 5) {
                zY = SafeParcelReader.y(parcel, iF);
            } else if (iX != 6) {
                SafeParcelReader.O(parcel, iF);
            } else {
                fD2 = SafeParcelReader.D(parcel, iF);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new TileOverlayOptions(iBinderG, zY2, fD, zY, fD2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new TileOverlayOptions[i];
    }
}
