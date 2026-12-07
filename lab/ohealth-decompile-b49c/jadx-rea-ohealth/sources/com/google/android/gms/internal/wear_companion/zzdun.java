package com.google.android.gms.internal.wear_companion;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
final class zzdun implements FlowCollector {
    final /* synthetic */ zzduw zza;

    public zzdun(zzduw zzduwVar) {
        this.zza = zzduwVar;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final /* synthetic */ Object emit(Object obj, Continuation continuation) {
        if (((Boolean) obj).booleanValue()) {
            this.zza.zzp();
        } else {
            this.zza.zzq();
        }
        return Unit.INSTANCE;
    }
}
