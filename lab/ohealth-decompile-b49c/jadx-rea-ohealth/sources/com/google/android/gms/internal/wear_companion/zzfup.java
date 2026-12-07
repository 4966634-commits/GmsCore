package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
final class zzfup implements FlowCollector {
    final /* synthetic */ zzfut zza;
    final /* synthetic */ Ref.ObjectRef zzb;

    public zzfup(zzfut zzfutVar, Ref.ObjectRef objectRef) {
        this.zza = zzfutVar;
        this.zzb = objectRef;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final /* synthetic */ Object emit(Object obj, Continuation continuation) {
        return zza(((Result) obj).getZza(), continuation);
    }

    public final Object zza(Object obj, Continuation continuation) {
        if (Result.m4803isSuccessimpl(obj)) {
            Ref.ObjectRef objectRef = this.zzb;
            zzfut zzfutVar = this.zza;
            BuildersKt__Builders_commonKt.launch$default(zzfutVar.zzh, null, null, new zzfuo((List) obj, objectRef, zzfutVar, null), 3, null);
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(obj);
        if (objM4798errorOrNullimpl != null) {
            WatchApi.PairedWatchesError pairedWatchesError = (WatchApi.PairedWatchesError) objM4798errorOrNullimpl;
            String[] strArr = zzfut.zzn;
            if (Log.isLoggable(strArr[0], 5)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                new StringBuilder(pairedWatchesError.toString().length() + 44);
                pairedWatchesError.toString();
                for (String str : StringsKt.chunked("Failure paired watches subscription update: ".concat(pairedWatchesError.toString()), length)) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.w(strArr[0], sb.toString());
                }
            }
        }
        return Unit.INSTANCE;
    }
}
