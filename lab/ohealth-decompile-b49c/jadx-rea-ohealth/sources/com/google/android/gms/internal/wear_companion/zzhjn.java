package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
final class zzhjn extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzhju zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhjn(zzhju zzhjuVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzhjuVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzhjn(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhjn) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzhju zzhjuVar = this.zzb;
            zzcpx zzcpxVar = zzhjuVar.zzd;
            zzbzc zzbzcVar = zzhjuVar.zzx;
            if (zzbzcVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pairedBluetoothDevice");
                zzbzcVar = null;
            }
            Flow flowOnCompletion = FlowKt.onCompletion(zzcpxVar.zzf(zzbzcVar.zza().zza()), new zzhjd(null));
            zzhjm zzhjmVar = new zzhjm(zzhjuVar);
            this.zza = 1;
            if (flowOnCompletion.collect(zzhjmVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
