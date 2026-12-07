package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
public final class zzdqe implements FlowCollector {
    final /* synthetic */ FlowCollector zza;

    public zzdqe(FlowCollector flowCollector) {
        this.zza = flowCollector;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        zzdqd zzdqdVar;
        Object obj2;
        if (continuation instanceof zzdqd) {
            zzdqdVar = (zzdqd) continuation;
            int i = zzdqdVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdqdVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzdqdVar = new zzdqd(this, continuation);
            }
        }
        Object obj3 = zzdqdVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdqdVar.zzb;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj3);
            FlowCollector flowCollector = this.zza;
            Object zza = ((Result) obj).getZza();
            if (Result.m4803isSuccessimpl(zza)) {
                List list = (List) zza;
                if (!list.isEmpty()) {
                    zzdqdVar.zzd = zza;
                    zzdqdVar.zzb = 1;
                    if (flowCollector.emit(list, zzdqdVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            obj2 = zza;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj2 = zzdqdVar.zzd;
            ResultKt.throwOnFailure(obj3);
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(obj2);
        if (objM4798errorOrNullimpl != null) {
            WatchApi.PairedWatchesError pairedWatchesError = (WatchApi.PairedWatchesError) objM4798errorOrNullimpl;
            String[] strArr = zzdqj.zzh;
            if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                new StringBuilder(pairedWatchesError.toString().length() + 22);
                pairedWatchesError.toString();
                for (String str : StringsKt.chunked("Paired watches error: ".concat(pairedWatchesError.toString()), length)) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.d(strArr[0], sb.toString());
                }
            }
        }
        return Unit.INSTANCE;
    }
}
