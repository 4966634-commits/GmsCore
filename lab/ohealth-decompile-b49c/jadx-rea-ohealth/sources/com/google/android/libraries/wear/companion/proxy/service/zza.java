package com.google.android.libraries.wear.companion.proxy.service;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbpj;
import com.google.android.gms.internal.wear_companion.zzcjm;
import com.google.android.gms.internal.wear_companion.zzcjn;
import com.google.android.gms.internal.wear_companion.zzcom;
import com.google.android.gms.internal.wear_companion.zzdtv;
import com.google.android.libraries.wear.common.result.Result;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final class zza {
    private zza() {
        throw null;
    }

    public final Object zza(Context context, zzbpj eventLogger, zzcom startReasonCounter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventLogger, "eventLogger");
        Intrinsics.checkNotNullParameter(startReasonCounter, "startReasonCounter");
        String[] strArr = WearProxyService.zzr;
        if (Log.isLoggable(strArr[0], 3)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            String strZza = zzdtv.zza.zza();
            String strZzb = startReasonCounter.zzb();
            StringBuilder sb = new StringBuilder(String.valueOf(strZza).length() + 19 + String.valueOf(strZzb).length());
            sb.append("startProxyService:");
            sb.append(strZza);
            sb.append(" ");
            sb.append(strZzb);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.d(strArr[0], sb2.toString());
            }
        }
        Intent intent = new Intent(context, (Class<?>) WearProxyService.class);
        intent.putExtra("START_COUNTER", startReasonCounter);
        Object objZza = zzcjn.zza.zza(context, intent);
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZza);
        if (objM4798errorOrNullimpl != null) {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            String[] strArr2 = WearProxyService.zzr;
            if (Log.isLoggable(strArr2[0], 6)) {
                for (String str3 : StringsKt.chunked("Failed to start WearProxyService!", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str4 = strArr2[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb3.append(str4);
                    sb3.append(" ");
                    sb3.append(str3);
                    Log.e(strArr2[0], sb3.toString(), exc);
                }
            }
            Throwable cause = exc.getCause();
            if (cause instanceof IllegalStateException) {
                zzbpj.zzb(eventLogger, zzcom.zzl, null, 0L, 6, null);
                return objZza;
            }
            if (cause instanceof SecurityException) {
                zzbpj.zzb(eventLogger, zzcom.zzm, null, 0L, 6, null);
            }
        }
        return objZza;
    }

    public final Object zzb(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        zzcjm zzcjmVar = zzcjn.zza;
        Intent intent = new Intent(context, (Class<?>) WearProxyService.class);
        intent.putExtra("SETUP_ACTIVE", z);
        Unit unit = Unit.INSTANCE;
        Object objZza = zzcjmVar.zza(context, intent);
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZza);
        if (objM4798errorOrNullimpl != null) {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            String[] strArr = WearProxyService.zzr;
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str : StringsKt.chunked("Failed to update setup state in WearProxyService!", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.w(strArr[0], sb.toString(), exc);
                }
            }
        }
        return objZza;
    }

    public /* synthetic */ zza(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
