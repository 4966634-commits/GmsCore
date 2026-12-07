package com.google.android.gms.internal.wear_companion;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
final class zzeuh extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ ConcurrentHashMap zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzeuh(ConcurrentHashMap concurrentHashMap, Continuation continuation) {
        super(2, continuation);
        this.zzb = concurrentHashMap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzeuh zzeuhVar = new zzeuh(this.zzb, continuation);
        zzeuhVar.zza = obj;
        return zzeuhVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzeuh) create((zzbjb) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zzbjb zzbjbVar = (zzbjb) this.zza;
        String host = zzbjbVar.zza().getHost();
        if (host == null) {
            return Unit.INSTANCE;
        }
        com.google.android.clockwork.api.common.settings.zzu zzuVarZza = com.google.android.clockwork.api.common.settings.zzu.zza(zzbjbVar.zzb());
        ConcurrentHashMap concurrentHashMap = this.zzb;
        if (!concurrentHashMap.containsKey(host)) {
            concurrentHashMap.put(host, Boxing.boxBoolean(zzuVarZza.zzb()));
        }
        return Unit.INSTANCE;
    }
}
