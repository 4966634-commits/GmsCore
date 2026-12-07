package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.esim.PhoneSubscription;
import com.google.android.libraries.wear.companion.esim.model.EsimModel;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzdho extends ContinuationImpl {
    Object zza;
    Object zzb;
    Object zzc;
    /* synthetic */ Object zzd;
    final /* synthetic */ zzdic zze;
    int zzf;
    zzdic zzg;
    EsimModel.CompanionServiceType zzh;
    PhoneSubscription zzi;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdho(zzdic zzdicVar, Continuation continuation) {
        super(continuation);
        this.zze = zzdicVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzd = obj;
        this.zzf |= Integer.MIN_VALUE;
        return zzdic.zza(this.zze, null, this);
    }
}
