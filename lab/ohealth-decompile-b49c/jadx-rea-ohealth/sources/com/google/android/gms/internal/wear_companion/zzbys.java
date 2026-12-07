package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
final class zzbys extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzbyw zzb;
    final /* synthetic */ zzbgz zzc;
    final /* synthetic */ long zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbys(zzbyw zzbywVar, zzbgz zzbgzVar, long j, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzbywVar;
        this.zzc = zzbgzVar;
        this.zzd = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbys(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbys) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                zzbyw zzbywVar = this.zzb;
                this.zza = 1;
                if (CoroutineScopeKt.coroutineScope(new zzbyv(zzbywVar, null), this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                ResultKt.throwOnFailure(obj);
                return (SuccessOrFailure) obj;
            }
            ResultKt.throwOnFailure(obj);
            zzbyw zzbywVar2 = this.zzb;
            zzbgz zzbgzVar = this.zzc;
            Duration.Companion companion = Duration.INSTANCE;
            long duration = DurationKt.toDuration(this.zzd, DurationUnit.MILLISECONDS);
            this.zza = 2;
            obj = CoroutineScopeKt.coroutineScope(new zzbyo(zzbywVar2, zzbgzVar, duration, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            return (SuccessOrFailure) obj;
        } catch (CancellationException e) {
            zzbyw zzbywVar3 = this.zzb;
            if (zzbywVar3.zzb.zzb(this.zzc)) {
                throw e;
            }
            String str = zzbyw.zzh;
            if (!Log.isLoggable(str, 5)) {
                throw e;
            }
            Iterator<String> it = StringsKt.chunked("Failed to cancel bonding process", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.w(str, it.next());
            }
            throw e;
        }
    }
}
