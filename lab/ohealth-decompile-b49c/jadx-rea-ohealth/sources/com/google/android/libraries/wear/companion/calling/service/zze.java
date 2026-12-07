package com.google.android.libraries.wear.companion.calling.service;

import android.telecom.Call;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes4.dex */
public final class zze extends Call.Callback {
    final /* synthetic */ zzk zza;
    final /* synthetic */ CancellableContinuation zzb;

    public zze(zzk zzkVar, CancellableContinuation cancellableContinuation) {
        this.zza = zzkVar;
        this.zzb = cancellableContinuation;
    }

    @Override // android.telecom.Call.Callback
    public final void onStateChanged(Call call, int i) {
        Intrinsics.checkNotNullParameter(call, "call");
        if (i == 4) {
            this.zza.zzd(this);
            CancellableContinuation cancellableContinuation = this.zzb;
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m4889constructorimpl(Unit.INSTANCE));
        }
    }
}
