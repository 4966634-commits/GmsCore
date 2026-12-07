package com.google.android.gms.internal.wear_companion;

import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzga {
    public static final zzfz zza = new zzfz(null);
    private final zzfq zzb;

    public /* synthetic */ zzga(zzfq zzfqVar, DefaultConstructorMarker defaultConstructorMarker) {
        this.zzb = zzfqVar;
    }

    @PublishedApi
    public final /* synthetic */ zzfr zza() {
        zzjjo zzjjoVarZzR = this.zzb.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zzfr) zzjjoVarZzR;
    }

    @JvmName(name = "setState")
    public final void zzb(zzhg value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zza(value);
    }

    @JvmName(name = "setCallId")
    public final void zzc(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zzb(value);
    }

    @JvmName(name = "setHandleUri")
    public final void zzd(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zzc(value);
    }

    @JvmName(name = "setHandlePresentation")
    public final void zze(zzgx value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zzd(value);
    }

    @JvmName(name = "setCallerDisplayNamePresentation")
    public final void zzf(zzgx value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zzf(value);
    }

    @JvmName(name = "setCallCapabilities")
    public final void zzg(int i) {
        this.zzb.zzg(i);
    }

    @JvmName(name = "setCallProperties")
    public final void zzh(int i) {
        this.zzb.zzh(i);
    }

    @JvmName(name = "setDisconnectCause")
    public final void zzi(zzgj value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zzi(value);
    }

    @JvmName(name = "setConnectTimeMillis")
    public final void zzj(long j) {
        this.zzb.zzj(j);
    }

    @JvmName(name = "setVideoState")
    public final void zzk(int i) {
        this.zzb.zzk(i);
    }

    @JvmName(name = "setCreationTimeMillis")
    public final void zzl(long j) {
        this.zzb.zzl(j);
    }

    @JvmName(name = "setCallDirection")
    public final void zzm(zzfy value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zzn(value);
    }

    @JvmName(name = "setCompanionCanAnswerCalls")
    public final void zzn(boolean z) {
        this.zzb.zzo(true);
    }
}
