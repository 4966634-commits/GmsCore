package com.google.android.gms.internal.wear_companion;

import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzva {
    public static final zzuz zza = new zzuz(null);
    private final zzux zzb;

    public /* synthetic */ zzva(zzux zzuxVar, DefaultConstructorMarker defaultConstructorMarker) {
        this.zzb = zzuxVar;
    }

    @PublishedApi
    public final /* synthetic */ zzuy zza() {
        zzjjo zzjjoVarZzR = this.zzb.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zzuy) zzjjoVarZzR;
    }

    @JvmName(name = "setIncludePlayWhenReadyChangedTimestamp")
    public final void zzb(boolean z) {
        this.zzb.zza(true);
    }

    @JvmName(name = "setIncludeIsPlayingChangedTimestamp")
    public final void zzc(boolean z) {
        this.zzb.zzb(true);
    }

    @JvmName(name = "setIncludeControllerConnectedTimestamp")
    public final void zzd(boolean z) {
        this.zzb.zzc(true);
    }
}
