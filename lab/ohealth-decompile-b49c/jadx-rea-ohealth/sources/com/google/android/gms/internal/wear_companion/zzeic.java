package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.init.configuration.MediaBridgingConfiguration;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzeic extends ContinuationImpl {
    Object zza;
    Object zzb;
    /* synthetic */ Object zzc;
    final /* synthetic */ zzeid zzd;
    int zze;
    zzyl zzf;
    MediaBridgingConfiguration zzg;
    String zzh;
    String zzi;
    zztk zzj;
    String zzk;
    zzedv zzl;
    zzedv zzm;
    zzub zzn;
    Boolean zzo;
    zzwr zzp;
    zzwo zzq;
    Float zzr;
    zzwu zzs;
    Integer zzt;
    zzehu zzu;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzeic(zzeid zzeidVar, Continuation continuation) {
        super(continuation);
        this.zzd = zzeidVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzc = obj;
        this.zze |= Integer.MIN_VALUE;
        return this.zzd.zza(null, null, null, this);
    }
}
