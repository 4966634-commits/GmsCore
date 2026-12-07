package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.MessageEvent;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
final class zzdxa implements FlowCollector {
    final /* synthetic */ zzdxb zza;

    public zzdxa(zzdxb zzdxbVar) {
        this.zza = zzdxbVar;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final /* synthetic */ Object emit(Object obj, Continuation continuation) {
        MessageEvent messageEvent = (MessageEvent) obj;
        Intrinsics.checkNotNull(messageEvent);
        this.zza.zzd(messageEvent);
        return Unit.INSTANCE;
    }
}
