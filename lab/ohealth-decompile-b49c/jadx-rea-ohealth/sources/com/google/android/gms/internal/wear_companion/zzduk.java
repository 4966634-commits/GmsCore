package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
final class zzduk extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ zzduw zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzduk(zzduw zzduwVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzduwVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzduk zzdukVar = new zzduk(this.zzb, continuation);
        zzdukVar.zza = obj;
        return zzdukVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzduk) create((zzeau) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        this.zzb.zzl.zza(((zzeau) this.zza).zzc());
        return Unit.INSTANCE;
    }
}
