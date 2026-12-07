package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzih extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzih> CREATOR = new zzii();
    public final int zza;
    public final boolean zzb;
    public final zzmo[] zzc;

    public zzih(int i, boolean z, zzmo[] zzmoVarArr) {
        this.zza = i;
        this.zzb = z;
        this.zzc = zzmoVarArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.zza;
        int iA = xoh.a(parcel);
        xoh.u(parcel, 2, i2);
        xoh.g(parcel, 3, this.zzb);
        xoh.K(parcel, 4, this.zzc, i, false);
        xoh.b(parcel, iA);
    }
}
