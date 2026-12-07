package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
public final class zzhba implements FlowCollector {
    final /* synthetic */ FlowCollector zza;

    public zzhba(FlowCollector flowCollector) {
        this.zza = flowCollector;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        zzhaz zzhazVar;
        if (continuation instanceof zzhaz) {
            zzhazVar = (zzhaz) continuation;
            int i = zzhazVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhazVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzhazVar = new zzhaz(this, continuation);
            }
        }
        Object obj2 = zzhazVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhazVar.zzb;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FlowCollector flowCollector = this.zza;
            if (((zzham) obj) != zzham.zza) {
                zzhazVar.zzb = 1;
                if (flowCollector.emit(obj, zzhazVar) == coroutine_suspended) {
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
