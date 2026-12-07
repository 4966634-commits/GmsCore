package com.google.android.gms.internal.wear_companion;

import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
final class zzgfi implements FlowCollector {
    final /* synthetic */ Map zza;
    final /* synthetic */ FlowCollector zzb;

    public zzgfi(Map map, FlowCollector flowCollector) {
        this.zza = map;
        this.zzb = flowCollector;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final Object emit(zzges zzgesVar, Continuation continuation) {
        if (zzgesVar instanceof zzgep) {
            throw new IllegalStateException("Listener does not emit Initial");
        }
        if (zzgesVar instanceof zzger) {
            zzgag zzgagVarZza = ((zzger) zzgesVar).zza();
        } else {
            if (!(zzgesVar instanceof zzgeq)) {
                throw new NoWhenBranchMatchedException();
            }
        }
        Object objEmit = this.zzb.emit(CollectionsKt.toList(this.zza.values()), continuation);
        return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }
}
