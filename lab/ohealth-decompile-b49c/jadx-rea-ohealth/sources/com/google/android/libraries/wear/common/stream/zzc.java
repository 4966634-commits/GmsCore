package com.google.android.libraries.wear.common.stream;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes4.dex */
final class zzc extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzc = 0;
    int zza;
    final /* synthetic */ ValueStream zzb;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzc(ValueStream valueStream, Continuation continuation) {
        super(2, continuation);
        this.zzb = valueStream;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzc zzcVar = new zzc(this.zzb, continuation);
        zzcVar.zzd = obj;
        return zzcVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzc) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            final ProducerScope producerScope = (ProducerScope) this.zzd;
            final StreamDisposable streamDisposableSubscribe = this.zzb.subscribe(new Function1() { // from class: com.google.android.libraries.wear.common.stream.zzb
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Object invoke(Object obj2) {
                    ChannelsKt.trySendBlocking(producerScope, obj2);
                    return Unit.INSTANCE;
                }
            });
            Function0 function0 = new Function0() { // from class: com.google.android.libraries.wear.common.stream.zza
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    streamDisposableSubscribe.dispose();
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
