package com.google.android.gms.internal.wear_companion;

import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.Job;

/* loaded from: classes3.dex */
final class zzebf extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ zzebk zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzebf(zzebk zzebkVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzebkVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzebf zzebfVar = new zzebf(this.zzb, continuation);
        zzebfVar.zza = obj;
        return zzebfVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzebf) create((zzebd) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zzebd zzebdVar = (zzebd) this.zza;
        String id = zzebdVar.zzb().getId();
        StringBuilder sb = new StringBuilder(String.valueOf(id).length() + 41);
        sb.append("Stopping adaptive bridging job for node ");
        sb.append(id);
        sb.append(".");
        this.zzb.zzh(sb.toString());
        Job.DefaultImpls.cancel$default(zzebdVar.zzc(), (CancellationException) null, 1, (Object) null);
        return Unit.INSTANCE;
    }
}
