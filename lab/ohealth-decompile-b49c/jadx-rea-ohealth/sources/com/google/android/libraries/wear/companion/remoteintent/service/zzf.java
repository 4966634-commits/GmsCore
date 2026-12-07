package com.google.android.libraries.wear.companion.remoteintent.service;

import android.util.Log;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import java.util.Iterator;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes4.dex */
final class zzf implements Function1 {
    final /* synthetic */ OpenRemoteIntentService zza;
    final /* synthetic */ zzg zzb;
    final /* synthetic */ CancellableContinuation zzc;
    final /* synthetic */ String zzd;

    public zzf(OpenRemoteIntentService openRemoteIntentService, zzg zzgVar, CancellableContinuation cancellableContinuation, String str) {
        this.zza = openRemoteIntentService;
        this.zzb = zzgVar;
        this.zzc = cancellableContinuation;
        this.zzd = str;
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
        String str = this.zzd;
        String str2 = OpenRemoteIntentService.zzg;
        if (Log.isLoggable(str2, 5)) {
            Iterator<String> it2 = StringsKt.chunked("Failed to send RemoteIntent to ".concat(String.valueOf(str)), 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.w(str2, it2.next());
            }
        }
        OpenRemoteIntentService openRemoteIntentService = this.zza;
        openRemoteIntentService.zza().zzb("/remote_intent/result", this.zzb);
        CancellableContinuation cancellableContinuation = this.zzc;
        Result.Companion companion = Result.INSTANCE;
        cancellableContinuation.resumeWith(Result.m4889constructorimpl(Boolean.FALSE));
    }
}
