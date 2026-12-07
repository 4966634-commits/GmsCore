package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzis extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzis> CREATOR = new zzir();
    public final int zza;
    public final boolean zzb;
    public final boolean zzc;

    public zzis(int i, boolean z, boolean z2) {
        this.zza = i;
        this.zzb = z;
        this.zzc = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.zza;
        int iA = xoh.a(parcel);
        xoh.u(parcel, 2, i2);
        xoh.g(parcel, 3, this.zzb);
        xoh.g(parcel, 4, this.zzc);
        xoh.b(parcel, iA);
    }
}
