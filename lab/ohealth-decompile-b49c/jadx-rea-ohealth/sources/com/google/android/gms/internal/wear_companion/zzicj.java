package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.SendChannel;

/* loaded from: classes3.dex */
final class zzicj extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzicq zzb;
    final /* synthetic */ int zzc;
    final /* synthetic */ zzash zzd;
    final /* synthetic */ CompletableDeferred zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzicj(zzicq zzicqVar, int i, zzash zzashVar, CompletableDeferred completableDeferred, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzicqVar;
        this.zzc = i;
        this.zzd = zzashVar;
        this.zze = completableDeferred;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzicj(this.zzb, this.zzc, this.zzd, this.zze, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzicj) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            SendChannel sendChannel = this.zzb.zzt;
            if (sendChannel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("channelCommunicator");
                sendChannel = null;
            }
            zzica zzicaVar = new zzica(this.zzc, this.zzd, this.zze);
            this.zza = 1;
            if (sendChannel.send(zzicaVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
