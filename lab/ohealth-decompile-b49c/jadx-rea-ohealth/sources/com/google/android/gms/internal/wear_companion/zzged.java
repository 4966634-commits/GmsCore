package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.settings.notifications.AppType;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzged extends ContinuationImpl {
    Object zza;
    Object zzb;
    Object zzc;
    /* synthetic */ Object zzd;
    final /* synthetic */ zzgeh zze;
    int zzf;
    String zzg;
    AppType zzh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzged(zzgeh zzgehVar, Continuation continuation) {
        super(continuation);
        this.zze = zzgehVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzd = obj;
        this.zzf |= Integer.MIN_VALUE;
        return this.zze.zzm(null, null, this);
    }
}
