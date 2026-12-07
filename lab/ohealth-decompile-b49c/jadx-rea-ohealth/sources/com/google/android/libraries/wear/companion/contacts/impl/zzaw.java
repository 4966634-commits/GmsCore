package com.google.android.libraries.wear.companion.contacts.impl;

import com.google.android.gms.internal.wear_companion.zzcxb;
import com.google.android.gms.internal.wear_companion.zzil;
import com.google.android.gms.internal.wear_companion.zzja;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes4.dex */
final class zzaw extends ContinuationImpl {
    Object zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzax zzc;
    int zzd;
    zzcxb zze;
    zzja zzf;
    zzja zzg;
    zzil zzh;
    zzil zzi;
    zzja zzj;
    String zzk;
    String zzl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaw(zzax zzaxVar, Continuation continuation) {
        super(continuation);
        this.zzc = zzaxVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzb = obj;
        this.zzd |= Integer.MIN_VALUE;
        return this.zzc.zzb(null, this);
    }
}
