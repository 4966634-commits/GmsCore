package com.google.android.gms.internal.wear_companion;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
final class zzemb implements FlowCollector {
    final /* synthetic */ zzemi zza;
    final /* synthetic */ String zzb;

    public zzemb(zzemi zzemiVar, String str) {
        this.zza = zzemiVar;
        this.zzb = str;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final /* synthetic */ Object emit(Object obj, Continuation continuation) {
        this.zza.zzg(this.zzb, (zzaao) obj);
        return Unit.INSTANCE;
    }
}
