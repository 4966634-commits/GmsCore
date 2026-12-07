package com.google.android.gms.internal.wear_companion;

import androidx.media3.session.SessionToken;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzeeo extends ContinuationImpl {
    Object zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzeeq zzc;
    int zzd;
    SessionToken zze;
    zzeld zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzeeo(zzeeq zzeeqVar, Continuation continuation) {
        super(continuation);
        this.zzc = zzeeqVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzb = obj;
        this.zzd |= Integer.MIN_VALUE;
        return this.zzc.zza(null, null, this);
    }
}
