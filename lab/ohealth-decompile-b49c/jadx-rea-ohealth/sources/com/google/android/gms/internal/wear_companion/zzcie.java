package com.google.android.gms.internal.wear_companion;

import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcie {
    public static final zzcid zza = new zzcid(null);
    private final zzcib zzb;

    public /* synthetic */ zzcie(zzcib zzcibVar, DefaultConstructorMarker defaultConstructorMarker) {
        this.zzb = zzcibVar;
    }

    @PublishedApi
    public final /* synthetic */ zzcic zza() {
        zzjjo zzjjoVarZzR = this.zzb.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zzcic) zzjjoVarZzR;
    }

    @JvmName(name = "setIsTimeChanged")
    public final void zzb(boolean z) {
        this.zzb.zza(false);
    }

    @JvmName(name = "setIsTimeZoneChanged")
    public final void zzc(boolean z) {
        this.zzb.zzb(false);
    }
}
