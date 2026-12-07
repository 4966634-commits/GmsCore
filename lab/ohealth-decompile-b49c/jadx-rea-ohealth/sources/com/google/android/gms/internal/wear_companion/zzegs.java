package com.google.android.gms.internal.wear_companion;

import androidx.media3.session.SessionToken;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzegs extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzehb zzb;
    int zzc;
    SessionToken zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzegs(zzehb zzehbVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzehbVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return this.zzb.zze(null, null, this);
    }
}
