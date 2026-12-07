package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
public final class zzhxa implements FlowCollector {
    final /* synthetic */ FlowCollector zza;

    public zzhxa(FlowCollector flowCollector) {
        this.zza = flowCollector;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        zzhwz zzhwzVar;
        if (continuation instanceof zzhwz) {
            zzhwzVar = (zzhwz) continuation;
            int i = zzhwzVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhwzVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzhwzVar = new zzhwz(this, continuation);
            }
        }
        Object obj2 = zzhwzVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhwzVar.zzb;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FlowCollector flowCollector = this.zza;
            Object zza = ((Result) obj).getZza();
            if (true == (zza instanceof com.google.android.libraries.wear.common.result.zza)) {
                zza = null;
            }
            if (zza != null) {
                zzhwzVar.zzb = 1;
                if (flowCollector.emit(zza, zzhwzVar) == coroutine_suspended) {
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
