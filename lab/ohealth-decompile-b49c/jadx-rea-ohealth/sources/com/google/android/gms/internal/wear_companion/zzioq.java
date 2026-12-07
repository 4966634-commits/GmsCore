package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
final class zzioq extends ContinuationImpl {
    Object zza;
    Object zzb;
    int zzc;
    int zzd;
    int zze;
    long zzf;
    double zzg;
    /* synthetic */ Object zzh;
    final /* synthetic */ zziot zzi;
    int zzj;
    String zzk;
    zziok zzl;
    Ref.ObjectRef zzm;
    Ref.ObjectRef zzn;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzioq(zziot zziotVar, Continuation continuation) {
        super(continuation);
        this.zzi = zziotVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzh = obj;
        this.zzj |= Integer.MIN_VALUE;
        return this.zzi.zzl(null, null, null, this);
    }
}
