package com.google.android.gms.internal.wear_companion;

import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzajy {
    public static final zzajx zza = new zzajx(null);
    private final zzajs zzb;

    public /* synthetic */ zzajy(zzajs zzajsVar, DefaultConstructorMarker defaultConstructorMarker) {
        this.zzb = zzajsVar;
    }

    @PublishedApi
    public final /* synthetic */ zzajw zza() {
        zzjjo zzjjoVarZzR = this.zzb.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zzajw) zzjjoVarZzR;
    }

    @JvmName(name = "setType")
    public final void zzb(zzajv value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zza(value);
    }

    @JvmName(name = "setCommand")
    public final void zzc(zzagq value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zzb(value);
    }

    @JvmName(name = "setEvent")
    public final void zzd(zzahq value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zzd(value);
    }
}
