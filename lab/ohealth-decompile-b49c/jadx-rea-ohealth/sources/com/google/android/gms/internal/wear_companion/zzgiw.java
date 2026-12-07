package com.google.android.gms.internal.wear_companion;

import android.companion.DeviceNotAssociatedException;
import com.google.android.libraries.wear.common.result.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzgiw extends ContinuationImpl {
    Object zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzgja zzc;
    int zzd;
    zzgja zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgiw(zzgja zzgjaVar, Continuation continuation) {
        super(continuation);
        this.zzc = zzgjaVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws DeviceNotAssociatedException {
        this.zzb = obj;
        this.zzd |= Integer.MIN_VALUE;
        Object objZzf = zzgja.zzf(this.zzc, this);
        return objZzf == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzf : Result.m4794boximpl(objZzf);
    }
}
