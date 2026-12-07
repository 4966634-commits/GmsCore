package com.google.android.gms.internal.wear_companion;

import android.bluetooth.BluetoothServerSocket;
import com.google.android.libraries.wear.common.result.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

/* loaded from: classes3.dex */
final class zzfsy extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzftd zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfsy(zzftd zzftdVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzftdVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzfsy(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfsy) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003d, code lost:
    
        if (r5.zzE(r1, r2, r4) == r0) goto L14;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Exception {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            if (i == 1) {
                ((Result) obj).getZza();
            }
            return Unit.INSTANCE;
        }
        zzbib zzbibVar = this.zzb.zzh;
        this.zza = 1;
        if (zzbibVar.zza("l2cap_sysproxy_server", this) != coroutine_suspended) {
        }
        return coroutine_suspended;
        zzftd zzftdVar = this.zzb;
        zzftdVar.zzg.zza();
        Channel channel = zzftdVar.zzl;
        BluetoothServerSocket bluetoothServerSocketZzG = zzftdVar.zzG();
        this.zza = 2;
    }
}
