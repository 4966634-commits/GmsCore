package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes3.dex */
final class zzbvm implements ActivityResultCallback {
    final /* synthetic */ ComponentActivity zza;
    final /* synthetic */ zzbvt zzb;
    final /* synthetic */ CancellableContinuation zzc;

    public zzbvm(ComponentActivity componentActivity, zzbvt zzbvtVar, CancellableContinuation cancellableContinuation) {
        this.zza = componentActivity;
        this.zzb = zzbvtVar;
        this.zzc = cancellableContinuation;
    }

    @Override // androidx.activity.result.ActivityResultCallback
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final void onActivityResult(ActivityResult activityResult) {
        Pair pair;
        Intrinsics.checkNotNullParameter(activityResult, "activityResult");
        this.zza.finish();
        int resultCode = activityResult.getResultCode();
        if (resultCode == -1) {
            pair = TuplesKt.to(zzbuw.zza, null);
        } else if (resultCode == 0) {
            pair = TuplesKt.to(zzbuw.zzc, zzbuv.zza);
        } else if (resultCode != 7) {
            String[] strArrZzg = this.zzb.zzg();
            if (Log.isLoggable(strArrZzg[0], 6)) {
                int length = (4063 - strArrZzg[1].length()) - strArrZzg[0].length();
                StringBuilder sb = new StringBuilder(String.valueOf(resultCode).length() + 55);
                sb.append("Restore flow activity returned with error. Result code:");
                sb.append(resultCode);
                for (String str : StringsKt.chunked(sb.toString(), length)) {
                    String str2 = strArrZzg[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb2.append(str2);
                    sb2.append(" ");
                    sb2.append(str);
                    Log.e(strArrZzg[0], sb2.toString());
                }
            }
            pair = TuplesKt.to(zzbuw.zzd, zzbuv.zza);
        } else {
            pair = TuplesKt.to(zzbuw.zzb, zzbuv.zzc);
        }
        zzbuw zzbuwVar = (zzbuw) pair.component1();
        zzbuv zzbuvVar = (zzbuv) pair.component2();
        if (zzbuvVar != null) {
            this.zzb.zzk().setValue(zzbuvVar);
        }
        this.zzc.resumeWith(Result.m4889constructorimpl(zzbuwVar));
    }
}
