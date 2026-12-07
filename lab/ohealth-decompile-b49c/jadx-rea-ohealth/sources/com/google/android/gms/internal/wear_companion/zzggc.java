package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
final class zzggc extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzggd zzb;
    final /* synthetic */ zzggv zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ CoroutineScope zze;
    final /* synthetic */ long zzf;
    private /* synthetic */ Object zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzggc(zzggd zzggdVar, zzggv zzggvVar, long j, CoroutineScope coroutineScope, long j2, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzggdVar;
        this.zzc = zzggvVar;
        this.zzd = j;
        this.zze = coroutineScope;
        this.zzf = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzggc zzggcVar = new zzggc(this.zzb, this.zzc, this.zzd, this.zze, this.zzf, continuation);
        zzggcVar.zzg = obj;
        return zzggcVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzggc) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zza != 0) {
            producerScope = (ProducerScope) this.zzg;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            producerScope = (ProducerScope) this.zzg;
        }
        while (this.zzb.zzb()) {
            zzggv zzggvVar = this.zzc;
            Duration.Companion companion = Duration.INSTANCE;
            long j = this.zzd;
            DurationUnit durationUnit = DurationUnit.MILLISECONDS;
            long duration = DurationKt.toDuration(j, durationUnit);
            CoroutineScope scope = this.zze;
            Intrinsics.checkNotNullParameter(scope, "scope");
            Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(scope, null, null, new zzggl(zzggvVar, duration, null), 3, null);
            synchronized (zzggvVar.zzr) {
                zzggvVar.zzs.add(deferredAsync$default);
            }
            BuildersKt__Builders_commonKt.launch$default(scope, null, null, new zzggb(deferredAsync$default, producerScope, zzggvVar, null), 3, null);
            long duration2 = DurationKt.toDuration(this.zzf, durationUnit);
            this.zzg = producerScope;
            this.zza = 1;
            if (DelayKt.m6353delayVtjQ1oo(duration2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        zzggv zzggvVar2 = this.zzc;
        String[] strArr = zzggvVar2.zzl;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("[HB] Canceling requesting heartbeats from watch ".concat(String.valueOf(zzggvVar2.zzH)), (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        CoroutineScopeKt.cancel$default(producerScope, null, 1, null);
        return Unit.INSTANCE;
    }
}
