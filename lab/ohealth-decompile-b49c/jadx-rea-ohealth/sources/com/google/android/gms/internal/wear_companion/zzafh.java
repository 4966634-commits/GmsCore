package com.google.android.gms.internal.wear_companion;

import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzafh {
    public static final zzafg zza = new zzafg(null);
    private final zzafe zzb;

    public /* synthetic */ zzafh(zzafe zzafeVar, DefaultConstructorMarker defaultConstructorMarker) {
        this.zzb = zzafeVar;
    }

    @PublishedApi
    public final /* synthetic */ zzaff zza() {
        zzjjo zzjjoVarZzR = this.zzb.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zzaff) zzjjoVarZzR;
    }

    @JvmName(name = "setEventId")
    public final void zzb(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zza(value);
    }

    @JvmName(name = "setIsSuccess")
    public final void zzc(boolean z) {
        this.zzb.zzb(z);
    }

    @JvmName(name = "setFailureCode")
    public final void zzd(zzaew value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zzc(value);
    }

    @JvmName(name = "setFailureMessage")
    public final void zze(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zzd(value);
    }
}
