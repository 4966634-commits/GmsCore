package com.google.android.libraries.wear.companion.esim.service;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzcjn;
import com.google.android.libraries.wear.common.result.Result;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final class zza {
    private zza() {
        throw null;
    }

    public final void zza(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(zzcjn.zza.zza(context, new Intent(context, (Class<?>) EsimProfileHandlingService.class)));
        if (objM4798errorOrNullimpl != null) {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            String[] strArr = EsimProfileHandlingService.zzc;
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str : StringsKt.chunked("Failed to start service", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.w(strArr[0], sb.toString(), exc);
                }
            }
        }
    }

    public /* synthetic */ zza(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
