package com.google.android.gms.internal.wear_companion;

import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferred;

/* loaded from: classes3.dex */
final class zzigf extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ zziic zzb;
    final /* synthetic */ CompletableDeferred zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzigf(zziic zziicVar, CompletableDeferred completableDeferred, Continuation continuation) {
        super(2, continuation);
        this.zzb = zziicVar;
        this.zzc = completableDeferred;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzigf zzigfVar = new zzigf(this.zzb, this.zzc, continuation);
        zzigfVar.zza = obj;
        return zzigfVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzigf) create((List) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        this.zzb.zzw = (List) this.zza;
        CompletableDeferred completableDeferred = this.zzc;
        Unit unit = Unit.INSTANCE;
        completableDeferred.complete(unit);
        return unit;
    }
}
