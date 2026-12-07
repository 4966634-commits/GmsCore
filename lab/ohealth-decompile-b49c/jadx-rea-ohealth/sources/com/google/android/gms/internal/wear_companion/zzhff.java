package com.google.android.gms.internal.wear_companion;

import android.content.IntentFilter;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzhff extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzhfn zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhff(zzhfn zzhfnVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzhfnVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzhff(this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhff) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zzb != 0) {
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        zzhfn zzhfnVar = this.zzc;
        this.zza = zzhfnVar;
        this.zzb = 1;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), 1);
        cancellableContinuationImpl.initCancellability();
        zzhfnVar.zzc.registerReceiver(new zzhfe(zzhfnVar, cancellableContinuationImpl), new IntentFilter("android.bluetooth.device.action.BOND_STATE_CHANGED"));
        zzhfn.zzo.zzg(new zzhfa(zzhfnVar.zze.zze(zzhfnVar.zza())));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(this);
        }
        return result == coroutine_suspended ? coroutine_suspended : result;
    }
}
