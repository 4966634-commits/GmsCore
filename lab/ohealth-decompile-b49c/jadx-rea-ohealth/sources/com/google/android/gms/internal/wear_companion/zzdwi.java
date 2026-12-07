package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
public final class zzdwi implements FlowCollector {
    final /* synthetic */ FlowCollector zza;
    final /* synthetic */ zzdwk zzb;

    public zzdwi(FlowCollector flowCollector, zzdwk zzdwkVar) {
        this.zza = flowCollector;
        this.zzb = zzdwkVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        zzdwh zzdwhVar;
        if (continuation instanceof zzdwh) {
            zzdwhVar = (zzdwh) continuation;
            int i = zzdwhVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdwhVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzdwhVar = new zzdwh(this, continuation);
            }
        }
        Object obj2 = zzdwhVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdwhVar.zzb;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FlowCollector flowCollector = this.zza;
            zzdxk zzdxkVarZzl = zzdwk.zzl(this.zzb, (zzeas) obj);
            if (zzdxkVarZzl != null) {
                zzdwhVar.zzb = 1;
                if (flowCollector.emit(zzdxkVarZzl, zzdwhVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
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
