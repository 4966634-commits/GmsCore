package com.google.android.gms.internal.wear_companion;

import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzarr {
    public static final zzarq zza = new zzarq(null);
    private final zzark zzb;

    public /* synthetic */ zzarr(zzark zzarkVar, DefaultConstructorMarker defaultConstructorMarker) {
        this.zzb = zzarkVar;
    }

    @PublishedApi
    public final /* synthetic */ zzarp zza() {
        zzjjo zzjjoVarZzR = this.zzb.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zzarp) zzjjoVarZzR;
    }

    @JvmName(name = "setComplication")
    public final void zzb(zzarm value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zza(value);
    }

    @JvmName(name = "setUserStyleSetting")
    public final void zzc(zzaro value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zzb(value);
    }
}
