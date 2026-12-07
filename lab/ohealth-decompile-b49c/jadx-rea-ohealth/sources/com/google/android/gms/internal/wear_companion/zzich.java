package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
final class zzich implements FlowCollector {
    final /* synthetic */ zzicq zza;

    public zzich(zzicq zzicqVar) {
        this.zza = zzicqVar;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final /* synthetic */ Object emit(Object obj, Continuation continuation) {
        return zza(((Number) obj).intValue(), continuation);
    }

    public final Object zza(int i, Continuation continuation) {
        String[] strArr = this.zza.zzg;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 28);
            sb.append("Last received requestNumber=");
            sb.append(i);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.d(strArr[0], sb2.toString());
            }
        }
        return Unit.INSTANCE;
    }
}
