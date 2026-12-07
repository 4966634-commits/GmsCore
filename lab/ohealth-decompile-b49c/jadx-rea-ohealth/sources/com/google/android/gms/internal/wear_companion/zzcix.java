package com.google.android.gms.internal.wear_companion;

import androidx.camera.video.AudioStats;
import com.google.android.libraries.wear.common.result.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzcix extends ContinuationImpl {
    Object zza;
    long zzb;
    long zzc;
    int zzd;
    int zze;
    int zzf;
    int zzg;
    double zzh;
    /* synthetic */ Object zzi;
    int zzj;
    String zzk;
    String zzl;
    byte[] zzm;

    public zzcix(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzi = obj;
        this.zzj |= Integer.MIN_VALUE;
        Object objZza = zzciz.zza(null, null, null, null, 0, 0L, AudioStats.AUDIO_AMPLITUDE_NONE, 0L, this);
        return objZza == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZza : Result.m4794boximpl(objZza);
    }
}
