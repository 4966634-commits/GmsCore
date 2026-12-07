package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.protogen.manager.SettingResult;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
public final class zzfrv implements FlowCollector {
    final /* synthetic */ FlowCollector zza;
    final /* synthetic */ Object zzb;

    public zzfrv(FlowCollector flowCollector, Object obj) {
        this.zza = flowCollector;
        this.zzb = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        zzfru zzfruVar;
        if (continuation instanceof zzfru) {
            zzfruVar = (zzfru) continuation;
            int i = zzfruVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzfruVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzfruVar = new zzfru(this, continuation);
            }
        }
        Object obj2 = zzfruVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzfruVar.zzb;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FlowCollector flowCollector = this.zza;
            Object value = ((SettingResult) obj).getValue();
            if (value == null) {
                value = this.zzb;
            }
            zzfruVar.zzb = 1;
            if (flowCollector.emit(value, zzfruVar) == coroutine_suspended) {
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
