package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
public final class zzcjv implements FlowCollector {
    final /* synthetic */ FlowCollector zza;
    final /* synthetic */ Function1 zzb;

    public zzcjv(FlowCollector flowCollector, Function1 function1) {
        this.zza = flowCollector;
        this.zzb = function1;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        zzcju zzcjuVar;
        if (continuation instanceof zzcju) {
            zzcjuVar = (zzcju) continuation;
            int i = zzcjuVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcjuVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzcjuVar = new zzcju(this, continuation);
            }
        }
        Object obj2 = zzcjuVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcjuVar.zzb;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FlowCollector flowCollector = this.zza;
            Object objInvoke = this.zzb.invoke(obj);
            zzcjuVar.zzb = 1;
            if (flowCollector.emit(objInvoke, zzcjuVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj2);
        }
        return Unit.INSTANCE;
    }
}
