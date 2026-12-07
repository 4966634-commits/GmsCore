package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
public final class zzecp implements FlowCollector {
    final /* synthetic */ FlowCollector zza;
    final /* synthetic */ zzebz zzb;

    public zzecp(FlowCollector flowCollector, zzebz zzebzVar) {
        this.zza = flowCollector;
        this.zzb = zzebzVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        zzeco zzecoVar;
        if (continuation instanceof zzeco) {
            zzecoVar = (zzeco) continuation;
            int i = zzecoVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzecoVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzecoVar = new zzeco(this, continuation);
            }
        }
        Object obj2 = zzecoVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzecoVar.zzb;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FlowCollector flowCollector = this.zza;
            zzebz zzebzVar = this.zzb;
            zzecoVar.zzb = 1;
            if (flowCollector.emit(zzebzVar, zzecoVar) == coroutine_suspended) {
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
