package com.google.android.gms.internal.wear_companion;

import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
public final class zzemd implements FlowCollector {
    final /* synthetic */ FlowCollector zza;
    final /* synthetic */ zzemi zzb;
    final /* synthetic */ zzaal zzc;
    final /* synthetic */ zzenb zzd;

    public zzemd(FlowCollector flowCollector, zzemi zzemiVar, zzaal zzaalVar, zzenb zzenbVar) {
        this.zza = flowCollector;
        this.zzb = zzemiVar;
        this.zzc = zzaalVar;
        this.zzd = zzenbVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        zzemc zzemcVar;
        if (continuation instanceof zzemc) {
            zzemcVar = (zzemc) continuation;
            int i = zzemcVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzemcVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzemcVar = new zzemc(this, continuation);
            }
        }
        Object obj2 = zzemcVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzemcVar.zzb;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FlowCollector flowCollector = this.zza;
            zzemi zzemiVar = this.zzb;
            String strZza = this.zzc.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getRequestId(...)");
            zzaao zzaaoVarZzh = zzemiVar.zzh(strZza, this.zzd.zzd(), (List) obj);
            zzemcVar.zzb = 1;
            if (flowCollector.emit(zzaaoVarZzh, zzemcVar) == coroutine_suspended) {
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
