package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
public final class zzbvq implements FlowCollector {
    final /* synthetic */ FlowCollector zza;
    final /* synthetic */ zzbvt zzb;

    public zzbvq(FlowCollector flowCollector, zzbvt zzbvtVar) {
        this.zza = flowCollector;
        this.zzb = zzbvtVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        zzbvp zzbvpVar;
        if (continuation instanceof zzbvp) {
            zzbvpVar = (zzbvp) continuation;
            int i = zzbvpVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbvpVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzbvpVar = new zzbvp(this, continuation);
            }
        }
        Object obj2 = zzbvpVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbvpVar.zzb;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FlowCollector flowCollector = this.zza;
            if (((Boolean) obj).booleanValue()) {
                zzbvpVar.zzb = 1;
                if (flowCollector.emit(obj, zzbvpVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                String[] strArrZzg = this.zzb.zzg();
                if (Log.isLoggable(strArrZzg[0], 5)) {
                    for (String str : StringsKt.chunked("Finish called for a different node id", (4063 - strArrZzg[1].length()) - strArrZzg[0].length())) {
                        String str2 = strArrZzg[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                        sb.append(str2);
                        sb.append(" ");
                        sb.append(str);
                        Log.w(strArrZzg[0], sb.toString());
                    }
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
