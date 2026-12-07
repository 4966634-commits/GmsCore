package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
final class zzggb extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ Deferred zzb;
    final /* synthetic */ ProducerScope zzc;
    final /* synthetic */ zzggv zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzggb(Deferred deferred, ProducerScope producerScope, zzggv zzggvVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = deferred;
        this.zzc = producerScope;
        this.zzd = zzggvVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzggb(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzggb) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
    
        if (r1.send(r4, r3) == r0) goto L23;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            if (i != 1) {
                this.zzd.zzx();
            }
            return Unit.INSTANCE;
        }
        Deferred deferred = this.zzb;
        this.zza = 1;
        obj = deferred.await(this);
        if (obj != coroutine_suspended) {
        }
        return coroutine_suspended;
        zzgfv zzgfvVar = (zzgfv) obj;
        if (zzgfvVar == null) {
            zzggv zzggvVar = this.zzd;
            Deferred deferred2 = this.zzb;
            synchronized (zzggvVar.zzr) {
                zzggvVar.zzs.remove(deferred2);
                Unit unit = Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
        ProducerScope producerScope = this.zzc;
        this.zza = 2;
    }
}
