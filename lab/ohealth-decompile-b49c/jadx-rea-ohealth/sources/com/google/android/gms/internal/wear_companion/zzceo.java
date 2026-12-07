package com.google.android.gms.internal.wear_companion;

import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes3.dex */
public final class zzceo {
    final /* synthetic */ zzcet zza;
    final /* synthetic */ CancellableContinuation zzb;

    public zzceo(zzcet zzcetVar, CancellableContinuation cancellableContinuation) {
        this.zza = zzcetVar;
        this.zzb = cancellableContinuation;
    }

    public final void zza(zzced call) {
        Intrinsics.checkNotNullParameter(call, "call");
        zzcet zzcetVar = this.zza;
        if (zzcetVar.zzn(call) && (call instanceof com.google.android.libraries.wear.companion.calling.service.zzo) && zzcetVar.zzo((com.google.android.libraries.wear.companion.calling.service.zzo) call)) {
            zzcetVar.zzd.zzk(this);
            this.zzb.resumeWith(Result.m4889constructorimpl(call));
        }
    }
}
