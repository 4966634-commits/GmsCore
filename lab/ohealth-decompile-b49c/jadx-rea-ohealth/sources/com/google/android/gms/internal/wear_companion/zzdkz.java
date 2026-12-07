package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.esim.EsimDeviceInfo;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzdkz extends ContinuationImpl {
    Object zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzdlt zzc;
    int zzd;
    String zze;
    String zzf;
    EsimDeviceInfo zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdkz(zzdlt zzdltVar, Continuation continuation) {
        super(continuation);
        this.zzc = zzdltVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzb = obj;
        this.zzd |= Integer.MIN_VALUE;
        return this.zzc.zzm(null, null, null, this);
    }
}
