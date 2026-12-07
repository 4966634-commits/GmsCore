package com.google.android.gms.internal.wear_companion;

import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes3.dex */
final class zzgtg implements ActivityResultCallback {
    final /* synthetic */ ComponentActivity zza;
    final /* synthetic */ CancellableContinuation zzb;

    public zzgtg(ComponentActivity componentActivity, CancellableContinuation cancellableContinuation) {
        this.zza = componentActivity;
        this.zzb = cancellableContinuation;
    }

    @Override // androidx.activity.result.ActivityResultCallback
    public final /* synthetic */ void onActivityResult(Object obj) {
        ActivityResult it = (ActivityResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        zzgtp.zza.zzg(new zzgtf(it));
        this.zza.finish();
        CancellableContinuation cancellableContinuation = this.zzb;
        Result.Companion companion = Result.INSTANCE;
        cancellableContinuation.resumeWith(Result.m4889constructorimpl(Boolean.valueOf(it.getResultCode() == -1)));
    }
}
