package com.google.android.gms.internal.wear_companion;

import androidx.camera.video.AudioStats;
import com.google.android.libraries.wear.common.result.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzcji extends ContinuationImpl {
    /* synthetic */ Object zza;
    int zzb;

    public zzcji(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzb |= Integer.MIN_VALUE;
        Object objZzb = zzcjl.zzb(null, 0L, 0L, AudioStats.AUDIO_AMPLITUDE_NONE, null, this);
        return objZzb == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzb : Result.m4794boximpl(objZzb);
    }
}
