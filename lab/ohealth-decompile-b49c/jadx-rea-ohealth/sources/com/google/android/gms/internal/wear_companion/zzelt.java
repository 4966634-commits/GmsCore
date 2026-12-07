package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzelt extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzelx zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzaay zzd;
    final /* synthetic */ long zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzelt(zzelx zzelxVar, String str, zzaay zzaayVar, long j, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzelxVar;
        this.zzc = str;
        this.zzd = zzaayVar;
        this.zze = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzelt(this.zzb, this.zzc, this.zzd, this.zze, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzelt) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzelx zzelxVar = this.zzb;
            String str = this.zzc;
            zzaay zzaayVar = this.zzd;
            long rawValue = ((Duration) ComparisonsKt.minOf(Duration.m6211boximpl(this.zze), Duration.m6211boximpl(zzelx.zzi))).getRawValue();
            this.zza = 1;
            if (zzelxVar.zzk(str, zzaayVar, rawValue, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
