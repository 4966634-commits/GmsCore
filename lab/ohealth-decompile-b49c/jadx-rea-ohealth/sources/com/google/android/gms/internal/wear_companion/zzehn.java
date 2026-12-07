package com.google.android.gms.internal.wear_companion;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
final class zzehn implements zzehd {
    private final Flow zza = FlowKt.flowOf(CollectionsKt.emptyList());
    private final List zzb = CollectionsKt.emptyList();

    @Override // com.google.android.gms.internal.wear_companion.zzehd
    public final Flow zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzehd
    public final List zzb() {
        return this.zzb;
    }
}
