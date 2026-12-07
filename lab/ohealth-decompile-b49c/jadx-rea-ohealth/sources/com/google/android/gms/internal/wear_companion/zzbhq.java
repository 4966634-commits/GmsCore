package com.google.android.gms.internal.wear_companion;

import com.google.common.collect.ImmutableList;
import com.oplus.aiunit.vision.jse;

/* loaded from: classes3.dex */
public final class zzbhq {
    private final ImmutableList.a zza = ImmutableList.builder();
    private final ImmutableList.a zzb = ImmutableList.builder();
    private Boolean zzc;

    private zzbhq() {
    }

    public final zzbhq zza() {
        jse.z(this.zzc == null, "A SourcePolicy can only set internal() or external() once.");
        this.zzc = Boolean.TRUE;
        return this;
    }

    public final zzbhq zzb() {
        jse.z(this.zzc == null, "A SourcePolicy can only set internal() or external() once.");
        this.zzc = Boolean.FALSE;
        return this;
    }

    public final zzbhq zzc(zzbhv zzbhvVar) {
        jse.t(this.zzc, "Must call internal() or external() before appending rules.");
        this.zza.a(zzbhvVar);
        return this;
    }

    public final zzbhr zzd() {
        jse.t(this.zzc, "Must call internal() or external() when building a SourcePolicy.");
        return new zzbhr(this.zzc.booleanValue(), false, this.zza.e(), this.zzb.e(), null);
    }

    public /* synthetic */ zzbhq(byte[] bArr) {
    }
}
