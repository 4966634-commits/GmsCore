package com.google.android.gms.internal.wear_companion;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
final class zzejd extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzc = 0;
    int zza;
    final /* synthetic */ zzejm zzb;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzejd(zzejm zzejmVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzejmVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzejd zzejdVar = new zzejd(this.zzb, continuation);
        zzejdVar.zzd = obj;
        return zzejdVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzejd) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            ProducerScope producerScope = (ProducerScope) this.zzd;
            final zzejm zzejmVar = this.zzb;
            List listZza = zzejmVar.zzb.zza();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listZza) {
                if (zzejmVar.zzg((zzekp) obj2)) {
                    arrayList.add(obj2);
                } else {
                    arrayList2.add(obj2);
                }
            }
            Pair pair = new Pair(arrayList, arrayList2);
            List list = (List) pair.component1();
            zzejmVar.zzf((List) pair.component2(), list);
            Object objTrySendBlocking = ChannelsKt.trySendBlocking(producerScope, list);
            if (!ChannelResult.m6388isSuccessimpl(objTrySendBlocking) && !ChannelResult.m6386isClosedimpl(objTrySendBlocking)) {
                throw new IllegalStateException("trySendBlocking is guaranteed to work on a conflated channel, unless it is closed");
            }
            final zzejc zzejcVar = new zzejc(zzejmVar, producerScope);
            zzejmVar.zzb.zzb(zzejcVar);
            Function0 function0 = new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzejb
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    zzejmVar.zzb.zzc(zzejcVar);
                    return Unit.INSTANCE;
                }
            };
            this.zza = 1;
            if (ProduceKt.awaitClose(producerScope, function0, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
