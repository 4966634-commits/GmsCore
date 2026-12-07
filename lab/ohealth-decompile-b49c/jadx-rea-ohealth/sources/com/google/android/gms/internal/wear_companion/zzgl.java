package com.google.android.gms.internal.wear_companion;

import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzgl {
    public static final zzgk zza = new zzgk(null);
    private final zzgi zzb;

    public /* synthetic */ zzgl(zzgi zzgiVar, DefaultConstructorMarker defaultConstructorMarker) {
        this.zzb = zzgiVar;
    }

    @PublishedApi
    public final /* synthetic */ zzgj zza() {
        zzjjo zzjjoVarZzR = this.zzb.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zzgj) zzjjoVarZzR;
    }

    @JvmName(name = "setDisconnectCode")
    public final void zzb(zzgo value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zza(value);
    }
}
