package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.pay.zzar;

/* loaded from: classes3.dex */
public final class cos implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        zzar[] zzarVarArr = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            if (SafeParcelReader.x(iF) != 1) {
                SafeParcelReader.O(parcel, iF);
            } else {
                zzarVarArr = (zzar[]) SafeParcelReader.u(parcel, iF, zzar.CREATOR);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new com.google.android.gms.pay.zzn(zzarVarArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new com.google.android.gms.pay.zzn[i];
    }
}
