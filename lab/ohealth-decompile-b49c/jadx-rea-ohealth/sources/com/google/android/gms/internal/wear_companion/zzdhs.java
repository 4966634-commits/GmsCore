package com.google.android.gms.internal.wear_companion;

import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
final class zzdhs implements FlowCollector {
    final /* synthetic */ zzdic zza;

    public zzdhs(zzdic zzdicVar) {
        this.zza = zzdicVar;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final /* synthetic */ Object emit(Object obj, Continuation continuation) {
        zzdic zzdicVar = this.zza;
        zzdicVar.zzz.zzb((Map) obj);
        zzdicVar.updateSupportedFlowsValueStream();
        return Unit.INSTANCE;
    }
}
