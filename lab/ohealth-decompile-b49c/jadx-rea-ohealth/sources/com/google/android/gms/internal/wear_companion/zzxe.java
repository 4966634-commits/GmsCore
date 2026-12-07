package com.google.android.gms.internal.wear_companion;

import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzxe {
    public static final zzxd zza = new zzxd(null);
    private final zzxb zzb;

    public /* synthetic */ zzxe(zzxb zzxbVar, DefaultConstructorMarker defaultConstructorMarker) {
        this.zzb = zzxbVar;
    }

    @PublishedApi
    public final /* synthetic */ zzxc zza() {
        zzjjo zzjjoVarZzR = this.zzb.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zzxc) zzjjoVarZzR;
    }

    @JvmName(name = "setIncludeIsSeekable")
    public final void zzb(boolean z) {
        this.zzb.zza(true);
    }

    @JvmName(name = "setIncludeIsPlaceholder")
    public final void zzc(boolean z) {
        this.zzb.zzb(true);
    }

    @JvmName(name = "setMediaMetadataFieldMask")
    public final void zzd(zzvr value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zze(value);
    }
}
