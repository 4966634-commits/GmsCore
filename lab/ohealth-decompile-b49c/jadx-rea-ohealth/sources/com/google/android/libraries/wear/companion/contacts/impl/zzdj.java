package com.google.android.libraries.wear.companion.contacts.impl;

import com.google.android.libraries.wear.companion.battery.BatteryStatistics;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes4.dex */
final class zzdj extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzdm zzb;
    int zzc;
    BatteryStatistics zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdj(zzdm zzdmVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzdmVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return this.zzb.zza(this);
    }
}
