package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.companion.wificonnection.ConnectionError;
import com.google.android.libraries.wear.companion.wificonnection.WifiAddingState;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes3.dex */
final class zziml implements Function1 {
    final /* synthetic */ zzimv zza;
    final /* synthetic */ zzimo zzb;
    final /* synthetic */ CancellableContinuation zzc;

    public zziml(zzimv zzimvVar, zzimo zzimoVar, CancellableContinuation cancellableContinuation) {
        this.zza = zzimvVar;
        this.zzb = zzimoVar;
        this.zzc = cancellableContinuation;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        zza((SuccessOrFailure) obj);
        return Unit.INSTANCE;
    }

    public final void zza(SuccessOrFailure it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.isSuccess()) {
            return;
        }
        zzimv zzimvVar = this.zza;
        String[] strArr = zzimvVar.zzi;
        if (Log.isLoggable(strArr[0], 5)) {
            for (String str : StringsKt.chunked("Failed to add networks", (4063 - strArr[1].length()) - strArr[0].length())) {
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
        this.zzc.resumeWith(Result.m4889constructorimpl(new WifiAddingState.Failure(ConnectionError.COMMUNICATION_ERROR)));
    }
}
