package com.google.android.gms.internal.wear_companion;

import java.lang.reflect.Method;
import kotlin.KotlinNullPointerException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes3.dex */
public final class zzjyq implements zzjxu {
    final /* synthetic */ CancellableContinuation zza;

    public zzjyq(CancellableContinuation cancellableContinuation) {
        this.zza = cancellableContinuation;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zza(zzjxr call, zzkac response) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(response, "response");
        if (!response.zzg()) {
            CancellableContinuation cancellableContinuation = this.zza;
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m4889constructorimpl(ResultKt.createFailure(new zzjyj(response))));
            return;
        }
        Object objZzh = response.zzh();
        if (objZzh != null) {
            this.zza.resumeWith(Result.m4889constructorimpl(objZzh));
            return;
        }
        Object objTag = call.zze().tag(zzjyo.class);
        Intrinsics.checkNotNull(objTag);
        Method methodZza = ((zzjyo) objTag).zza();
        String name = methodZza.getDeclaringClass().getName();
        String name2 = methodZza.getName();
        StringBuilder sb = new StringBuilder(name.length() + 15 + String.valueOf(name2).length() + 57);
        sb.append("Response from ");
        sb.append(name);
        sb.append(".");
        sb.append(name2);
        sb.append(" was null but response body type was declared as non-null");
        KotlinNullPointerException kotlinNullPointerException = new KotlinNullPointerException(sb.toString());
        CancellableContinuation cancellableContinuation2 = this.zza;
        Result.Companion companion2 = Result.INSTANCE;
        cancellableContinuation2.resumeWith(Result.m4889constructorimpl(ResultKt.createFailure(kotlinNullPointerException)));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zzb(zzjxr call, Throwable t) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(t, "t");
        CancellableContinuation cancellableContinuation = this.zza;
        Result.Companion companion = Result.INSTANCE;
        cancellableContinuation.resumeWith(Result.m4889constructorimpl(ResultKt.createFailure(t)));
    }
}
