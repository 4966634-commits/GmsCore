package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

/* loaded from: classes3.dex */
final class zzijo extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zziju zzb;
    final /* synthetic */ zzaus zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzijo(zziju zzijuVar, zzaus zzausVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzijuVar;
        this.zzc = zzausVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzijo(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzijo) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            Channel channel = this.zzb.zzn;
            if (channel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoSyncChannel");
                channel = null;
            }
            zzaus zzausVar = this.zzc;
            zzauo zzauoVarZzd = zzaup.zzd();
            zzauoVarZzd.zza(zzausVar);
            zzjjo zzjjoVarZzR = zzauoVarZzd.zzR();
            Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
            this.zza = 1;
            if (channel.send(zzjjoVarZzR, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
