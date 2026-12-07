package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.pay.zzaz;
import com.google.android.gms.pay.zzt;

/* loaded from: classes3.dex */
public final class b1t implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        zzaz[] zzazVarArr = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            if (SafeParcelReader.x(iF) != 2) {
                SafeParcelReader.O(parcel, iF);
            } else {
                zzazVarArr = (zzaz[]) SafeParcelReader.u(parcel, iF, zzaz.CREATOR);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new zzt(zzazVarArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzt[i];
    }
}
