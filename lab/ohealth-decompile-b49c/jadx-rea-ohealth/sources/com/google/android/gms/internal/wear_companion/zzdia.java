package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.esim.WatchProfileInfo;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzdia extends ContinuationImpl {
    Object zza;
    Object zzb;
    Object zzc;
    /* synthetic */ Object zzd;
    final /* synthetic */ zzdic zze;
    int zzf;
    WatchProfileInfo zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdia(zzdic zzdicVar, Continuation continuation) {
        super(continuation);
        this.zze = zzdicVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzd = obj;
        this.zzf |= Integer.MIN_VALUE;
        return this.zze.zzV(null, this);
    }
}
