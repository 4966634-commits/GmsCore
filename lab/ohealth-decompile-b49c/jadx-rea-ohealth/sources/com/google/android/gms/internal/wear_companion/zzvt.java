package com.google.android.gms.internal.wear_companion;

import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzvt {
    public static final zzvs zza = new zzvs(null);
    private final zzvq zzb;

    public /* synthetic */ zzvt(zzvq zzvqVar, DefaultConstructorMarker defaultConstructorMarker) {
        this.zzb = zzvqVar;
    }

    @PublishedApi
    public final /* synthetic */ zzvr zza() {
        zzjjo zzjjoVarZzR = this.zzb.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zzvr) zzjjoVarZzR;
    }

    @JvmName(name = "setIncludeTitle")
    public final void zzb(boolean z) {
        this.zzb.zza(true);
    }

    @JvmName(name = "setIncludeSubtitle")
    public final void zzc(boolean z) {
        this.zzb.zzb(true);
    }

    @JvmName(name = "setIncludeDescription")
    public final void zzd(boolean z) {
        this.zzb.zzc(true);
    }

    @JvmName(name = "setIncludeArtist")
    public final void zze(boolean z) {
        this.zzb.zzd(true);
    }

    @JvmName(name = "setIncludeDuration")
    public final void zzf(boolean z) {
        this.zzb.zze(true);
    }

    @JvmName(name = "setIncludeArtwork")
    public final void zzg(boolean z) {
        this.zzb.zzf(true);
    }

    @JvmName(name = "setIncludeColorScheme")
    public final void zzh(boolean z) {
        this.zzb.zzg(true);
    }

    @JvmName(name = "setIncludeMediaUri")
    public final void zzi(boolean z) {
        this.zzb.zzh(true);
    }
}
