package com.google.android.gms.internal.wear_companion;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
final class zzetw implements FlowCollector {
    final /* synthetic */ zzetz zza;

    public zzetw(zzetz zzetzVar) {
        this.zza = zzetzVar;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final /* synthetic */ Object emit(Object obj, Continuation continuation) {
        zzetz zzetzVar = this.zza;
        zzets zzetsVar = (zzets) obj;
        zzbmz.zza(zzetzVar.zzd(), zzetsVar);
        zzetzVar.zzd.zze(zzetsVar.zza());
        return Unit.INSTANCE;
    }
}
