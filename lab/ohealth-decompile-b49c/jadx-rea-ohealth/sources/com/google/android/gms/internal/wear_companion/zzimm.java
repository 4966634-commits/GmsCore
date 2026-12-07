package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzimm implements Function1 {
    final /* synthetic */ zzimv zza;
    final /* synthetic */ zzimo zzb;

    public zzimm(zzimv zzimvVar, zzimo zzimoVar) {
        this.zza = zzimvVar;
        this.zzb = zzimoVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        zza((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void zza(Throwable th) {
        zzimv zzimvVar = this.zza;
        String[] strArr = zzimvVar.zzi;
        if (Log.isLoggable(strArr[0], 5)) {
            for (String str : StringsKt.chunked("Add Network Cancelled - unregistering listener", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.w(strArr[0], sb.toString());
            }
        }
        zzbkz zzbkzVarZzc = zzimvVar.zzc();
        String strZza = zzbbn.zzg.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        zzbkzVarZzc.zzb(strZza, this.zzb);
    }
}
