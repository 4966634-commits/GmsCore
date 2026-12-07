package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
final class zzdfh extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ Ref.ObjectRef zzb;
    final /* synthetic */ zzdft zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdfh(Ref.ObjectRef objectRef, zzdft zzdftVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = objectRef;
        this.zzc = zzdftVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzdfh zzdfhVar = new zzdfh(this.zzb, this.zzc, continuation);
        zzdfhVar.zza = obj;
        return zzdfhVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdfh) create((zzbjb) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, com.google.android.libraries.wear.companion.esim.ProfileActivation] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zzbjb zzbjbVar = (zzbjb) this.zza;
        if (zzbjbVar == null) {
            return Unit.INSTANCE;
        }
        this.zzb.element = this.zzc.zzL(zzbjbVar);
        return Unit.INSTANCE;
    }
}
