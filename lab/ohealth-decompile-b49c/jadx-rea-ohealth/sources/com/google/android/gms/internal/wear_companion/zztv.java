package com.google.android.gms.internal.wear_companion;

import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zztv {
    public static final zztu zza = new zztu(null);
    private final zzts zzb;

    public /* synthetic */ zztv(zzts zztsVar, DefaultConstructorMarker defaultConstructorMarker) {
        this.zzb = zztsVar;
    }

    @PublishedApi
    public final /* synthetic */ zztt zza() {
        zzjjo zzjjoVarZzR = this.zzb.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zztt) zzjjoVarZzR;
    }

    @JvmName(name = "setIncludeIsEnabled")
    public final void zzb(boolean z) {
        this.zzb.zza(true);
    }

    @JvmName(name = "setIncludeName")
    public final void zzc(boolean z) {
        this.zzb.zzb(true);
    }

    @JvmName(name = "setIncludeAction")
    public final void zzd(boolean z) {
        this.zzb.zzc(true);
    }

    @JvmName(name = "setIncludeDisplayIcon")
    public final void zze(boolean z) {
        this.zzb.zzd(true);
    }
}
