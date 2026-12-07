package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
public final class zzdvq implements FlowCollector {
    final /* synthetic */ FlowCollector zza;
    final /* synthetic */ zzekp zzb;

    public zzdvq(FlowCollector flowCollector, zzekp zzekpVar) {
        this.zza = flowCollector;
        this.zzb = zzekpVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        zzdvp zzdvpVar;
        if (continuation instanceof zzdvp) {
            zzdvpVar = (zzdvp) continuation;
            int i = zzdvpVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdvpVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzdvpVar = new zzdvp(this, continuation);
            }
        }
        Object obj2 = zzdvpVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdvpVar.zzb;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FlowCollector flowCollector = this.zza;
            zzear zzearVar = new zzear(zzdwv.zza.zza(this.zzb));
            zzdvpVar.zzb = 1;
            if (flowCollector.emit(zzearVar, zzdvpVar) == coroutine_suspended) {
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
