package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes3.dex */
public abstract class zzcxu {
    private long zza;
    private long zzb;
    private boolean zzc;
    private boolean zzd;

    private zzcxu() {
        throw null;
    }

    public final void zzA(boolean z) {
        this.zzc = z;
    }

    public final boolean zzB() {
        return this.zzd;
    }

    public final void zzC(boolean z) {
        this.zzd = z;
    }

    public abstract void zzg(zzcxg zzcxgVar);

    public final long zzv() {
        return this.zza;
    }

    public final void zzw(long j) {
        this.zza = j;
    }

    public final long zzx() {
        return this.zzb;
    }

    public final void zzy(long j) {
        this.zzb = j;
    }

    public final boolean zzz() {
        return this.zzc;
    }

    public /* synthetic */ zzcxu(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
