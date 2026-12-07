package com.google.android.gms.internal.wear_companion;

import androidx.annotation.VisibleForTesting;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.LiveDataReactiveStreams;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.StreamDisposable;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CancellableContinuationImpl;

@VisibleForTesting(otherwise = 4)
/* loaded from: classes3.dex */
public final class zzbox<T> implements SingleValueStream<T> {
    private final zzjtg zza;
    private final Function0 zzb;

    public zzbox(zzjtg single, Function0 currentValueProvider) {
        Intrinsics.checkNotNullParameter(single, "single");
        Intrinsics.checkNotNullParameter(currentValueProvider, "currentValueProvider");
        this.zza = single;
        this.zzb = currentValueProvider;
    }

    public static /* synthetic */ Object zza(zzbox zzboxVar, Function1 function1) {
        Object objInvoke = zzboxVar.zzb.invoke();
        if (objInvoke == null) {
            return null;
        }
        return function1.invoke(objInvoke);
    }

    @Override // com.google.android.libraries.wear.common.stream.SingleValueStream
    public final Object await(Continuation<? super T> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        this.zza.zzd(new zzbov(cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    @Override // com.google.android.libraries.wear.common.stream.SingleValueStream
    @Deprecated(message = "Deprecated in parent.")
    public final T awaitBlocking() {
        return (T) BuildersKt__BuildersKt.runBlocking$default(null, new zzbow(this, null), 1, null);
    }

    @Override // com.google.android.libraries.wear.common.stream.ValueStream
    public final T getCurrentValue() {
        return (T) this.zzb.invoke();
    }

    @Override // com.google.android.libraries.wear.common.stream.ValueStream
    public final <U> SingleValueStream<U> map(final Function1<? super T, ? extends U> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        zzjwf zzjwfVar = new zzjwf(this.zza, new zzjua() { // from class: com.google.android.gms.internal.wear_companion.zzbot
            @Override // com.google.android.gms.internal.wear_companion.zzjua
            public final /* synthetic */ Object zza(Object t) {
                Intrinsics.checkNotNullParameter(t, "t");
                return mapper.invoke(t);
            }
        });
        zzjwz.zzf(zzjwfVar);
        Intrinsics.checkNotNullExpressionValue(zzjwfVar, "map(...)");
        return new zzbox(zzjwfVar, new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzbor
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzbox.zza(this.zza, mapper);
            }
        });
    }

    @Override // com.google.android.libraries.wear.common.stream.SingleValueStream, com.google.android.libraries.wear.common.stream.ValueStream
    public final StreamDisposable subscribe(final Function1<? super T, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        zzjuz zzjuzVar = new zzjuz(new zzjtz() { // from class: com.google.android.gms.internal.wear_companion.zzbos
            @Override // com.google.android.gms.internal.wear_companion.zzjtz
            public final /* synthetic */ void zza(Object obj) {
                subscriber.invoke(obj);
            }
        }, zzjut.zzf);
        this.zza.zzd(zzjuzVar);
        Intrinsics.checkNotNullExpressionValue(zzjuzVar, "subscribe(...)");
        return new zzboy(zzjuzVar);
    }

    @Override // com.google.android.libraries.wear.common.stream.ValueStream
    public final LiveData<T> toLiveData() {
        zzjtc zzjtcVarZza;
        zzjti zzjtiVar = this.zza;
        if (zzjtiVar instanceof zzjux) {
            zzjtcVarZza = ((zzjux) zzjtiVar).zza();
        } else {
            zzjwh zzjwhVar = new zzjwh(zzjtiVar);
            zzjwz.zzd(zzjwhVar);
            zzjtcVarZza = zzjwhVar;
        }
        Intrinsics.checkNotNullExpressionValue(zzjtcVarZza, "toFlowable(...)");
        return LiveDataReactiveStreams.fromPublisher(zzjtcVarZza);
    }
}
