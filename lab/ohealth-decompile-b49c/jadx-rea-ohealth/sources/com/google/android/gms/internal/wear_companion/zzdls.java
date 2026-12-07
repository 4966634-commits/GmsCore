package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.esim.ProfileActivation;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzdls extends ContinuationImpl {
    Object zza;
    Object zzb;
    int zzc;
    /* synthetic */ Object zzd;
    final /* synthetic */ zzdlt zze;
    int zzf;
    String zzg;
    ProfileActivation.Status zzh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdls(zzdlt zzdltVar, Continuation continuation) {
        super(continuation);
        this.zze = zzdltVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzd = obj;
        this.zzf |= Integer.MIN_VALUE;
        return this.zze.zzab(null, null, this);
    }
}
