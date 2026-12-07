package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.pay.zzaz;
import com.google.android.gms.pay.zzbb;

/* loaded from: classes3.dex */
public final class psq implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        zzbb zzbbVar = null;
        Bitmap bitmap = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                zzbbVar = (zzbb) SafeParcelReader.q(parcel, iF, zzbb.CREATOR);
            } else if (iX != 2) {
                SafeParcelReader.O(parcel, iF);
            } else {
                bitmap = (Bitmap) SafeParcelReader.q(parcel, iF, Bitmap.CREATOR);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new zzaz(zzbbVar, bitmap);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzaz[i];
    }
}
