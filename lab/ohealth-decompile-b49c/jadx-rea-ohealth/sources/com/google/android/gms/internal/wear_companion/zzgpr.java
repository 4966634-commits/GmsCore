package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes3.dex */
public final class zzgpr implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;

    private zzgpr(zzjss zzjssVar, zzjss zzjssVar2) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
    }

    public static zzgpr zzc(zzjss zzjssVar, zzjss zzjssVar2) {
        return new zzgpr(zzjssVar, zzjssVar2);
    }

    public static zzbny zzd(CoroutineDispatcher backgroundDispatcher, Context context) {
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(context, "context");
        return new zzbok(context, backgroundDispatcher);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzbny zzb() {
        return zzd(zzbmq.zzc(), (Context) this.zzb.zzb());
    }
}
