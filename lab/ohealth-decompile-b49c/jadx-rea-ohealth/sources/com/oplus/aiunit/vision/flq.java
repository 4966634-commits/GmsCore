package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.pay.zzaf;
import com.google.android.gms.pay.zzcb;

/* loaded from: classes3.dex */
public final class flq implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        zzcb[] zzcbVarArr = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            if (SafeParcelReader.x(iF) != 1) {
                SafeParcelReader.O(parcel, iF);
            } else {
                zzcbVarArr = (zzcb[]) SafeParcelReader.u(parcel, iF, zzcb.CREATOR);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new zzaf(zzcbVarArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzaf[i];
    }
}
