package com.google.android.libraries.wear.companion.contacts.impl;

import com.google.android.gms.internal.wear_companion.zzcxb;
import com.google.android.gms.internal.wear_companion.zziv;
import com.google.android.gms.internal.wear_companion.zziys;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes4.dex */
final class zzcg extends ContinuationImpl {
    long zza;
    long zzb;
    boolean zzc;
    boolean zzd;
    boolean zze;
    int zzf;
    int zzg;
    int zzh;
    int zzi;
    Object zzj;
    Object zzk;
    Object zzl;
    /* synthetic */ Object zzm;
    final /* synthetic */ zzck zzn;
    int zzo;
    String zzp;
    String zzq;
    zzcxb zzr;
    zziys zzs;
    String zzt;
    zziv zzu;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcg(zzck zzckVar, Continuation continuation) {
        super(continuation);
        this.zzn = zzckVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzm = obj;
        this.zzo |= Integer.MIN_VALUE;
        return this.zzn.zzQ(0L, 0L, false, 0, 0, null, null, null, null, false, this);
    }
}
