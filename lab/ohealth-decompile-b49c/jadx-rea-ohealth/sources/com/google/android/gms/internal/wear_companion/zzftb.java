package com.google.android.gms.internal.wear_companion;

import android.bluetooth.BluetoothServerSocket;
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
final class zzftb extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzftd zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzftb(zzftd zzftdVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzftdVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzftb(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzftb) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzftd zzftdVar = this.zzb;
            Channel channel = zzftdVar.zzl;
            BluetoothServerSocket bluetoothServerSocketZzF = zzftdVar.zzF("Flow15", zzftdVar.zzt);
            String string = zzftdVar.zzt.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            this.zza = 1;
            if (zzftdVar.zzD(channel, bluetoothServerSocketZzF, string, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
