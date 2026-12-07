package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
public final class zzdwf implements FlowCollector {
    final /* synthetic */ FlowCollector zza;
    final /* synthetic */ zzekp zzb;

    public zzdwf(FlowCollector flowCollector, zzekp zzekpVar) {
        this.zza = flowCollector;
        this.zzb = zzekpVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        zzdwe zzdweVar;
        if (continuation instanceof zzdwe) {
            zzdweVar = (zzdwe) continuation;
            int i = zzdweVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdweVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzdweVar = new zzdwe(this, continuation);
            }
        }
        Object obj2 = zzdweVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdweVar.zzb;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FlowCollector flowCollector = this.zza;
            zzean zzeanVar = new zzean(zzdwv.zza.zza(this.zzb));
            zzdweVar.zzb = 1;
            if (flowCollector.emit(zzeanVar, zzdweVar) == coroutine_suspended) {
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
