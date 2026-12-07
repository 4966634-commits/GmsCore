package com.google.android.gms.internal.wear_companion;

import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzwz {
    public static final zzwy zza = new zzwy(null);
    private final zzww zzb;

    public /* synthetic */ zzwz(zzww zzwwVar, DefaultConstructorMarker defaultConstructorMarker) {
        this.zzb = zzwwVar;
    }

    @PublishedApi
    public final /* synthetic */ zzwx zza() {
        zzjjo zzjjoVarZzR = this.zzb.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zzwx) zzjjoVarZzR;
    }

    @JvmName(name = "setIncludeSupportsPlayPause")
    public final void zzb(boolean z) {
        this.zzb.zza(true);
    }

    @JvmName(name = "setIncludeSupportsSeekInCurrentMediaItem")
    public final void zzc(boolean z) {
        this.zzb.zzb(true);
    }

    @JvmName(name = "setIncludeSupportsSeekToPreviousMediaItem")
    public final void zzd(boolean z) {
        this.zzb.zzc(true);
    }

    @JvmName(name = "setIncludeSupportsSeekToPrevious")
    public final void zze(boolean z) {
        this.zzb.zzd(true);
    }

    @JvmName(name = "setIncludeSupportsSeekToNextMediaItem")
    public final void zzf(boolean z) {
        this.zzb.zze(true);
    }

    @JvmName(name = "setIncludeSupportsSeekToNext")
    public final void zzg(boolean z) {
        this.zzb.zzf(true);
    }

    @JvmName(name = "setIncludeSupportsSeekBack")
    public final void zzh(boolean z) {
        this.zzb.zzg(true);
    }

    @JvmName(name = "setIncludeSupportsSeekForward")
    public final void zzi(boolean z) {
        this.zzb.zzh(true);
    }

    @JvmName(name = "setIncludeSupportsSetDeviceVolume")
    public final void zzj(boolean z) {
        this.zzb.zzi(true);
    }

    @JvmName(name = "setIncludeSupportsAdjustDeviceVolume")
    public final void zzk(boolean z) {
        this.zzb.zzj(true);
    }
}
