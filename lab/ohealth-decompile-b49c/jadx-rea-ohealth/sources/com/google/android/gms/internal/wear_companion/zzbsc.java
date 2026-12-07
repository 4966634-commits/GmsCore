package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzbsc extends SuspendLambda implements Function2 {
    final /* synthetic */ zzbse zza;
    final /* synthetic */ com.google.android.libraries.wear.companion.accounts.internal.zzs zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbsc(zzbse zzbseVar, com.google.android.libraries.wear.companion.accounts.internal.zzs zzsVar, Continuation continuation) {
        super(2, continuation);
        this.zza = zzbseVar;
        this.zzb = zzsVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbsc(this.zza, this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbsc) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        this.zza.zzw(((com.google.android.libraries.wear.companion.accounts.internal.zzq) this.zzb).zza());
        return Unit.INSTANCE;
    }
}
