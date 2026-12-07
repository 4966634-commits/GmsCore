package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzhvw extends ContinuationImpl {
    Object zza;
    Object zzb;
    Object zzc;
    /* synthetic */ Object zzd;
    final /* synthetic */ zzhwf zze;
    int zzf;
    zzhtx zzg;
    zzhwf zzh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhvw(zzhwf zzhwfVar, Continuation continuation) {
        super(continuation);
        this.zze = zzhwfVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzd = obj;
        this.zzf |= Integer.MIN_VALUE;
        return this.zze.zzF(null, this);
    }
}
