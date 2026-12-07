package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
final class zzdxy extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzc = 0;
    int zza;
    final /* synthetic */ zzekr zzb;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdxy(zzekr zzekrVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzekrVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzdxy zzdxyVar = new zzdxy(this.zzb, continuation);
        zzdxyVar.zzd = obj;
        return zzdxyVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdxy) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            ProducerScope producerScope = (ProducerScope) this.zzd;
            final zzekr zzekrVar = this.zzb;
            final zzdxx zzdxxVar = new zzdxx(producerScope, zzekrVar);
            zzekrVar.zzb(zzdxxVar);
            Function0 function0 = new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzdxw
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    zzekrVar.zzc(zzdxxVar);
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
