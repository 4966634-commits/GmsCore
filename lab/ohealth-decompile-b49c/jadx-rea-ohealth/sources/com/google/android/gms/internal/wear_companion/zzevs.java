package com.google.android.gms.internal.wear_companion;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
final class zzevs implements FlowCollector {
    final /* synthetic */ zzevu zza;

    public zzevs(zzevu zzevuVar) {
        this.zza = zzevuVar;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final /* synthetic */ Object emit(Object obj, Continuation continuation) {
        return zza(((Boolean) obj).booleanValue(), continuation);
    }

    public final Object zza(boolean z, Continuation continuation) {
        Object objZze = this.zza.zze(z, continuation);
        return objZze == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZze : Unit.INSTANCE;
    }
}
