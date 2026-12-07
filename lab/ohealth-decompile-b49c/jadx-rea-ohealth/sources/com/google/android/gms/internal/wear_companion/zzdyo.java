package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
public final class zzdyo implements FlowCollector {
    final /* synthetic */ FlowCollector zza;
    final /* synthetic */ zzdyq zzb;

    public zzdyo(FlowCollector flowCollector, zzdyq zzdyqVar) {
        this.zza = flowCollector;
        this.zzb = zzdyqVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        zzdyn zzdynVar;
        if (continuation instanceof zzdyn) {
            zzdynVar = (zzdyn) continuation;
            int i = zzdynVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdynVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzdynVar = new zzdyn(this, continuation);
            }
        }
        Object obj2 = zzdynVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdynVar.zzb;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FlowCollector flowCollector = this.zza;
            zzdxk zzdxkVar = (zzdxk) obj;
            if (zzdxkVar instanceof zzdxj) {
                if (!this.zzb.zzb.zzb()) {
                    String str = zzdyq.zzd;
                    if (Log.isLoggable(str, 6)) {
                        Iterator<String> it = StringsKt.chunked("Out of tokens - can't send the media update.", 4064 - str.length()).iterator();
                        while (it.hasNext()) {
                            Log.e(str, it.next());
                        }
                    }
                }
            } else if (!(zzdxkVar instanceof zzdxi)) {
                throw new NoWhenBranchMatchedException();
            }
            zzdynVar.zzb = 1;
            if (flowCollector.emit(obj, zzdynVar) == coroutine_suspended) {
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
