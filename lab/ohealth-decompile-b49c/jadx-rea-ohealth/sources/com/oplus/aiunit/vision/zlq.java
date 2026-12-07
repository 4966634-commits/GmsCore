package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.pay.zzah;
import com.google.android.gms.pay.zzcd;
import com.google.android.gms.pay.zzch;

/* loaded from: classes3.dex */
public final class zlq implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        zzcd[] zzcdVarArr = null;
        Bitmap bitmap = null;
        Bitmap bitmap2 = null;
        zzch[] zzchVarArr = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                zzcdVarArr = (zzcd[]) SafeParcelReader.u(parcel, iF, zzcd.CREATOR);
            } else if (iX == 2) {
                bitmap = (Bitmap) SafeParcelReader.q(parcel, iF, Bitmap.CREATOR);
            } else if (iX == 3) {
                bitmap2 = (Bitmap) SafeParcelReader.q(parcel, iF, Bitmap.CREATOR);
            } else if (iX != 4) {
                SafeParcelReader.O(parcel, iF);
            } else {
                zzchVarArr = (zzch[]) SafeParcelReader.u(parcel, iF, zzch.CREATOR);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new zzah(zzcdVarArr, bitmap, bitmap2, zzchVarArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzah[i];
    }
}
