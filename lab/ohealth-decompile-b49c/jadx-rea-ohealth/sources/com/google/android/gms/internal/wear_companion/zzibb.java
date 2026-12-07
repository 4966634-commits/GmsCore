package com.google.android.gms.internal.wear_companion;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final class zzibb {
    static final /* synthetic */ zzibb zza = new zzibb();
    private static final zzase zzb;

    static {
        zzasd zzasdVarZza = zzase.zza();
        zzasdVarZza.zza(CollectionsKt.listOf((Object[]) new zzaud[]{zzaud.WATCH_FACE_LAYER_BASE, zzaud.WATCH_FACE_LAYER_COMPLICATIONS, zzaud.WATCH_FACE_LAYER_COMPLICATIONS_OVERLAY}));
        zzjjo zzjjoVarZzR = zzasdVarZza.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        zzb = (zzase) zzjjoVarZzR;
    }

    private zzibb() {
    }
}
