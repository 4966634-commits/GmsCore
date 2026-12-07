package com.google.android.gms.internal.wear_companion;

import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzizr {
    public static final zzizq zza = new zzizq(null);
    private final zziwf zzb;

    public /* synthetic */ zzizr(zziwf zziwfVar, DefaultConstructorMarker defaultConstructorMarker) {
        this.zzb = zziwfVar;
    }

    @PublishedApi
    public final /* synthetic */ zziwg zza() {
        zzjjo zzjjoVarZzR = this.zzb.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zziwg) zzjjoVarZzR;
    }

    @JvmName(name = "setAppPackage")
    public final void zzb(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zza(value);
    }
}
