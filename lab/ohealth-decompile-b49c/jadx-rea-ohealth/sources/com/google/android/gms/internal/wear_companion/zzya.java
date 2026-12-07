package com.google.android.gms.internal.wear_companion;

import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzya {
    public static final zzxz zza = new zzxz(null);
    private final zzxx zzb;

    public /* synthetic */ zzya(zzxx zzxxVar, DefaultConstructorMarker defaultConstructorMarker) {
        this.zzb = zzxxVar;
    }

    @PublishedApi
    public final /* synthetic */ zzxy zza() {
        zzjjo zzjjoVarZzR = this.zzb.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zzxy) zzjjoVarZzR;
    }

    @JvmName(name = "setIncludeRouteId")
    public final void zzb(boolean z) {
        this.zzb.zza(true);
    }

    @JvmName(name = "setIncludeRouteName")
    public final void zzc(boolean z) {
        this.zzb.zzb(true);
    }

    @JvmName(name = "setIncludeRouteType")
    public final void zzd(boolean z) {
        this.zzb.zzc(true);
    }
}
