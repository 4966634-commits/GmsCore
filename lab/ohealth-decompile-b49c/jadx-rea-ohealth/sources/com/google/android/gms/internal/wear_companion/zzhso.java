package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
public final class zzhso implements FlowCollector {
    final /* synthetic */ FlowCollector zza;

    public zzhso(FlowCollector flowCollector) {
        this.zza = flowCollector;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        zzhsn zzhsnVar;
        if (continuation instanceof zzhsn) {
            zzhsnVar = (zzhsn) continuation;
            int i = zzhsnVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhsnVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzhsnVar = new zzhsn(this, continuation);
            }
        }
        Object obj2 = zzhsnVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhsnVar.zzb;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FlowCollector flowCollector = this.zza;
            zzhru zzhruVar = (zzhru) obj;
            com.google.android.libraries.wear.companion.setup.watchsetupstatus.zza zzaVar = zzhruVar == null ? null : new com.google.android.libraries.wear.companion.setup.watchsetupstatus.zza(zzhruVar.zzb, zzhruVar.zzc, zzhruVar.zzd);
            zzhsnVar.zzb = 1;
            if (flowCollector.emit(zzaVar, zzhsnVar) == coroutine_suspended) {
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
