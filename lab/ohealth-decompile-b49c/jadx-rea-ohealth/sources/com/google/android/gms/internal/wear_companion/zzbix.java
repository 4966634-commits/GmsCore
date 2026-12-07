package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.lfd;
import com.oplus.aiunit.vision.nkm;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes3.dex */
final class zzbix implements lfd {
    final /* synthetic */ CancellableContinuation zza;

    public zzbix(CancellableContinuation cancellableContinuation) {
        this.zza = cancellableContinuation;
    }

    @Override // com.oplus.aiunit.vision.lfd
    public final void onComplete(nkm task) {
        Intrinsics.checkNotNullParameter(task, "task");
        CancellableContinuation cancellableContinuation = this.zza;
        Result.Companion companion = Result.INSTANCE;
        cancellableContinuation.resumeWith(Result.m4889constructorimpl(com.google.android.libraries.wear.common.result.Result.m4794boximpl(zzbiy.zza(task))));
    }
}
