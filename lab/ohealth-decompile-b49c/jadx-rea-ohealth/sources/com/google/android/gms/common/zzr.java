package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.azq;
import com.oplus.aiunit.vision.exs;
import com.oplus.aiunit.vision.f7t;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzr> CREATOR = new exs();
    private final boolean zza;
    private final String zzb;
    private final int zzc;
    private final int zzd;
    private final long zze;

    public zzr(boolean z, String str, int i, int i2, long j) {
        this.zza = z;
        this.zzb = str;
        this.zzc = f7t.a(i) - 1;
        this.zzd = azq.a(i2) - 1;
        this.zze = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.g(parcel, 1, this.zza);
        xoh.H(parcel, 2, this.zzb, false);
        xoh.u(parcel, 3, this.zzc);
        xoh.u(parcel, 4, this.zzd);
        xoh.z(parcel, 5, this.zze);
        xoh.b(parcel, iA);
    }

    public final boolean zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }

    public final long zzc() {
        return this.zze;
    }

    public final int zzd() {
        return f7t.a(this.zzc);
    }

    public final int zze() {
        return azq.a(this.zzd);
    }
}
