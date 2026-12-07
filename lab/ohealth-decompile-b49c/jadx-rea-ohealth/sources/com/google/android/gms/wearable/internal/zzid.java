package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.wearable.AppTheme;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzid extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzid> CREATOR = new zzie();
    public final int zza;
    public final AppTheme zzb;

    public zzid(int i, AppTheme appTheme) {
        this.zza = i;
        this.zzb = appTheme;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.zza;
        int iA = xoh.a(parcel);
        xoh.u(parcel, 2, i2);
        xoh.F(parcel, 3, this.zzb, i, false);
        xoh.b(parcel, iA);
    }
}
