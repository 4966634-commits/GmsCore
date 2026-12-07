package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.esim.ProfileActivation;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzdfq extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzdft zzb;
    int zzc;
    String zzd;
    ProfileActivation zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdfq(zzdft zzdftVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzdftVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return this.zzb.zzo(null, null, this);
    }
}
