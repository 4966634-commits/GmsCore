package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
final class zzcyt extends ContinuationImpl {
    Object zza;
    int zzb;
    int zzc;
    long zzd;
    double zze;
    /* synthetic */ Object zzf;
    final /* synthetic */ zzcyv zzg;
    int zzh;
    String zzi;
    String[] zzj;
    Ref.ObjectRef zzk;
    Ref.ObjectRef zzl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcyt(zzcyv zzcyvVar, Continuation continuation) {
        super(continuation);
        this.zzg = zzcyvVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzf = obj;
        this.zzh |= Integer.MIN_VALUE;
        Object objZza = this.zzg.zza(null, this);
        return objZza == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZza : Result.m4794boximpl(objZza);
    }
}
