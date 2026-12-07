package com.google.android.gms.internal.wear_companion;

import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzyn {
    public static final zzym zza = new zzym(null);
    private final zzyk zzb;

    public /* synthetic */ zzyn(zzyk zzykVar, DefaultConstructorMarker defaultConstructorMarker) {
        this.zzb = zzykVar;
    }

    @PublishedApi
    public final /* synthetic */ zzyl zza() {
        zzjjo zzjjoVarZzR = this.zzb.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zzyl) zzjjoVarZzR;
    }

    @JvmName(name = "setIncludeSessionId")
    public final void zzb(boolean z) {
        this.zzb.zza(true);
    }

    @JvmName(name = "setIncludePackageName")
    public final void zzc(boolean z) {
        this.zzb.zzb(true);
    }

    @JvmName(name = "setIncludeCertificateHistory")
    public final void zzd(boolean z) {
        this.zzb.zzc(true);
    }

    @JvmName(name = "setIncludeApplicationLabel")
    public final void zze(boolean z) {
        this.zzb.zzd(true);
    }

    @JvmName(name = "setIncludeApplicationIcon")
    public final void zzf(boolean z) {
        this.zzb.zze(true);
    }

    @JvmName(name = "setIncludeMonochromeIcon")
    public final void zzg(boolean z) {
        this.zzb.zzf(true);
    }

    @JvmName(name = "setIncludeDeviceVolume")
    public final void zzh(boolean z) {
        this.zzb.zzg(true);
    }

    @JvmName(name = "setIncludePlayWhenReady")
    public final void zzi(boolean z) {
        this.zzb.zzh(true);
    }

    @JvmName(name = "setIncludePlaybackState")
    public final void zzj(boolean z) {
        this.zzb.zzi(true);
    }

    @JvmName(name = "setIncludePlaybackPosition")
    public final void zzk(boolean z) {
        this.zzb.zzj(true);
    }

    @JvmName(name = "setIncludePlaybackSpeed")
    public final void zzl(boolean z) {
        this.zzb.zzk(true);
    }

    @JvmName(name = "setIncludeCurrentMediaItemIndex")
    public final void zzm(boolean z) {
        this.zzb.zzl(true);
    }

    @JvmName(name = "setMediaMetadataFieldMask")
    public final void zzn(zzvr value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zzo(value);
    }

    @JvmName(name = "setQueueItemFieldMask")
    public final void zzo(zzxc value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zzr(value);
    }

    @JvmName(name = "setCustomActionFieldMask")
    public final void zzp(zztt value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zzu(value);
    }

    @JvmName(name = "setPlayerCommandsFieldMask")
    public final void zzq(zzwx value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zzx(value);
    }

    @JvmName(name = "setIncludeReserveSpaceForPrevious")
    public final void zzr(boolean z) {
        this.zzb.zzy(true);
    }

    @JvmName(name = "setIncludeReserveSpaceForNext")
    public final void zzs(boolean z) {
        this.zzb.zzz(true);
    }

    @JvmName(name = "setIncludeMediaNotificationActive")
    public final void zzt(boolean z) {
        this.zzb.zzA(true);
    }

    @JvmName(name = "setIncludeWearMediaBundle")
    public final void zzu(boolean z) {
        this.zzb.zzB(true);
    }

    @JvmName(name = "setIncludePlaybackType")
    public final void zzv(boolean z) {
        this.zzb.zzC(true);
    }

    @JvmName(name = "setSelectedMediaRouteMask")
    public final void zzw(zzxy value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zzF(value);
    }

    @JvmName(name = "setIncludeIsPlaying")
    public final void zzx(boolean z) {
        this.zzb.zzG(true);
    }

    @JvmName(name = "setLatestEventTimestampsFieldMask")
    public final void zzy(zzuy value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zzJ(value);
    }
}
