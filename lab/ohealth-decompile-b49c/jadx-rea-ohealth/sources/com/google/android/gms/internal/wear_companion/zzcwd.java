package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.init.configuration.StyleConfiguration;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzcwd extends ContinuationImpl {
    boolean zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzcwm zzc;
    int zzd;
    String zze;
    String zzf;
    StyleConfiguration zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcwd(zzcwm zzcwmVar, Continuation continuation) {
        super(continuation);
        this.zzc = zzcwmVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzb = obj;
        this.zzd |= Integer.MIN_VALUE;
        return this.zzc.zzt(null, false, this);
    }
}
