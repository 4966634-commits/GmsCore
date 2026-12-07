package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.esim.EsimProfile;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzdfx extends ContinuationImpl {
    Object zza;
    Object zzb;
    Object zzc;
    /* synthetic */ Object zzd;
    final /* synthetic */ zzdgc zze;
    int zzf;
    String zzg;
    EsimProfile zzh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdfx(zzdgc zzdgcVar, Continuation continuation) {
        super(continuation);
        this.zze = zzdgcVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzd = obj;
        this.zzf |= Integer.MIN_VALUE;
        return this.zze.zzi(null, null, null, this);
    }
}
