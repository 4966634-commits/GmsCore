package com.google.android.gms.internal.wear_companion;

import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
public final class zzdra implements FlowCollector {
    final /* synthetic */ FlowCollector zza;
    final /* synthetic */ zzdrc zzb;

    public zzdra(FlowCollector flowCollector, zzdrc zzdrcVar) {
        this.zza = flowCollector;
        this.zzb = zzdrcVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        zzdqz zzdqzVar;
        if (continuation instanceof zzdqz) {
            zzdqzVar = (zzdqz) continuation;
            int i = zzdqzVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdqzVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzdqzVar = new zzdqz(this, continuation);
            }
        }
        Object obj2 = zzdqzVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdqzVar.zzb;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FlowCollector flowCollector = this.zza;
            List listZzc = this.zzb.zzc((zzbjb) obj);
            if (listZzc != null) {
                zzdqzVar.zzb = 1;
                if (flowCollector.emit(listZzc, zzdqzVar) == coroutine_suspended) {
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
