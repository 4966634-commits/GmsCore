package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes3.dex */
public final class zzbmo implements zzjsm {
    private final zzjss zza;

    private zzbmo(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzbmo zzc(zzjss zzjssVar) {
        return new zzbmo(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzbmc zzb() {
        CoroutineDispatcher defaultDispatcher = zzbmn.zzc();
        Intrinsics.checkNotNullParameter(defaultDispatcher, "defaultDispatcher");
        return new zzbmc(defaultDispatcher);
    }
}
