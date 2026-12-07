package com.google.android.libraries.wear.companion.watch.impl;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes4.dex */
final class zzu extends ContinuationImpl {
    Object zza;
    Object zzb;
    boolean zzc;
    boolean zzd;
    boolean zze;
    /* synthetic */ Object zzf;
    final /* synthetic */ zzw zzg;
    int zzh;
    String zzi;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzu(zzw zzwVar, Continuation continuation) {
        super(continuation);
        this.zzg = zzwVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzf = obj;
        this.zzh |= Integer.MIN_VALUE;
        return this.zzg.zzb(null, false, false, false, false, this);
    }
}
