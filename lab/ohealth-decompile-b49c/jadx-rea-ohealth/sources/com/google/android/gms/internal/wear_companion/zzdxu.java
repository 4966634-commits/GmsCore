package com.google.android.gms.internal.wear_companion;

import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
public final class zzdxu implements FlowCollector {
    final /* synthetic */ FlowCollector zza;
    final /* synthetic */ List zzb;

    public zzdxu(FlowCollector flowCollector, List list) {
        this.zza = flowCollector;
        this.zzb = list;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        zzdxt zzdxtVar;
        if (continuation instanceof zzdxt) {
            zzdxtVar = (zzdxt) continuation;
            int i = zzdxtVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdxtVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzdxtVar = new zzdxt(this, continuation);
            }
        }
        Object obj2 = zzdxtVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdxtVar.zzb;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FlowCollector flowCollector = this.zza;
            List list = this.zzb;
            zzdxtVar.zzb = 1;
            if (flowCollector.emit(list, zzdxtVar) == coroutine_suspended) {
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
