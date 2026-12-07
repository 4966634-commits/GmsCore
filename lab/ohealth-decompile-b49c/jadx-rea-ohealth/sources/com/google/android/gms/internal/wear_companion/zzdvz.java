package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
public final class zzdvz implements FlowCollector {
    final /* synthetic */ FlowCollector zza;
    final /* synthetic */ zzekp zzb;

    public zzdvz(FlowCollector flowCollector, zzekp zzekpVar) {
        this.zza = flowCollector;
        this.zzb = zzekpVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        zzdvy zzdvyVar;
        if (continuation instanceof zzdvy) {
            zzdvyVar = (zzdvy) continuation;
            int i = zzdvyVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdvyVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzdvyVar = new zzdvy(this, continuation);
            }
        }
        Object obj2 = zzdvyVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdvyVar.zzb;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FlowCollector flowCollector = this.zza;
            zzeao zzeaoVar = new zzeao(zzdwv.zza.zza(this.zzb), (zzekh) obj);
            zzdvyVar.zzb = 1;
            if (flowCollector.emit(zzeaoVar, zzdvyVar) == coroutine_suspended) {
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
