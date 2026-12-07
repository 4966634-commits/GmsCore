package com.google.android.gms.internal.wear_companion;

import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzizp {
    public static final zzizo zza = new zzizo(null);
    private final zziun zzb;

    public /* synthetic */ zzizp(zziun zziunVar, DefaultConstructorMarker defaultConstructorMarker) {
        this.zzb = zziunVar;
    }

    @PublishedApi
    public final /* synthetic */ zziys zza() {
        zzjjo zzjjoVarZzR = this.zzb.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zziys) zzjjoVarZzR;
    }

    @JvmName(name = "getSetup")
    public final zziye zzb() {
        zziye zziyeVarZzc = this.zzb.zzc();
        Intrinsics.checkNotNullExpressionValue(zziyeVarZzc, "getSetup(...)");
        return zziyeVarZzc;
    }

    @JvmName(name = "setSetup")
    public final void zzc(zziye value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zzd(value);
    }

    @JvmName(name = "setMediaSession")
    public final void zzd(zziwg value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zzf(value);
    }

    @JvmName(name = "setProxyService")
    public final void zze(zzixt value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zzh(value);
    }

    @JvmName(name = "setApp")
    public final void zzf(zzium value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zzi(value);
    }
}
