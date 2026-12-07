package com.google.android.gms.internal.wear_companion;

import androidx.camera.video.AudioStats;
import com.google.android.libraries.wear.common.result.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
final class zzcjk extends ContinuationImpl {
    Object zza;
    Object zzb;
    long zzc;
    double zzd;
    /* synthetic */ Object zze;
    int zzf;
    Ref.LongRef zzg;
    Ref.ObjectRef zzh;
    Ref.ObjectRef zzi;

    public zzcjk(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zze = obj;
        this.zzf |= Integer.MIN_VALUE;
        Object objZze = zzcjl.zze(null, 0L, 0L, AudioStats.AUDIO_AMPLITUDE_NONE, null, this);
        return objZze == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZze : Result.m4794boximpl(objZze);
    }
}
