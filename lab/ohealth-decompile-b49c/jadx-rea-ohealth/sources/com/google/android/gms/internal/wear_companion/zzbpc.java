package com.google.android.gms.internal.wear_companion;

import androidx.annotation.VisibleForTesting;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.LiveDataReactiveStreams;
import com.google.android.libraries.wear.common.stream.StreamDisposable;
import com.google.android.libraries.wear.common.stream.ValueStream;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@VisibleForTesting(otherwise = 4)
/* loaded from: classes3.dex */
public final class zzbpc<T> implements ValueStream<T> {
    private final zzjtc zza;
    private final Function0 zzb;

    public zzbpc(zzjtc flowable, Function0 currentValueProvider) {
        Intrinsics.checkNotNullParameter(flowable, "flowable");
        Intrinsics.checkNotNullParameter(currentValueProvider, "currentValueProvider");
        this.zza = flowable;
        this.zzb = currentValueProvider;
    }

    public static /* synthetic */ Object zza(zzbpc zzbpcVar, Function1 function1) {
        Object objInvoke = zzbpcVar.zzb.invoke();
        if (objInvoke == null) {
            return null;
        }
        return function1.invoke(objInvoke);
    }

    @Override // com.google.android.libraries.wear.common.stream.ValueStream
    public final T getCurrentValue() {
        return (T) this.zzb.invoke();
    }

    @Override // com.google.android.libraries.wear.common.stream.ValueStream
    public final /* synthetic */ ValueStream map(final Function1 mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        zzjvn zzjvnVar = new zzjvn(this.zza, new zzjua() { // from class: com.google.android.gms.internal.wear_companion.zzbpb
            @Override // com.google.android.gms.internal.wear_companion.zzjua
            public final /* synthetic */ Object zza(Object t) {
                Intrinsics.checkNotNullParameter(t, "t");
                return mapper.invoke(t);
            }
        });
        zzjwz.zzd(zzjvnVar);
        Intrinsics.checkNotNullExpressionValue(zzjvnVar, "map(...)");
        return new zzbpc(zzjvnVar, new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzboz
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzbpc.zza(this.zza, mapper);
            }
        });
    }

    @Override // com.google.android.libraries.wear.common.stream.ValueStream
    public final StreamDisposable subscribe(final Function1<? super T, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        zzjtz zzjtzVar = new zzjtz() { // from class: com.google.android.gms.internal.wear_companion.zzbpa
            @Override // com.google.android.gms.internal.wear_companion.zzjtz
            public final /* synthetic */ void zza(Object obj) {
                subscriber.invoke(obj);
            }
        };
        zzjtz zzjtzVar2 = zzjut.zzf;
        zzjtv zzjtvVar = zzjut.zzc;
        zzjvk zzjvkVar = zzjvk.INSTANCE;
        zzjuv.zza(zzjvkVar, "onSubscribe is null");
        zzjwl zzjwlVar = new zzjwl(zzjtzVar, zzjtzVar2, zzjtvVar, zzjvkVar);
        this.zza.zzb(zzjwlVar);
        Intrinsics.checkNotNullExpressionValue(zzjwlVar, "subscribe(...)");
        return new zzboy(zzjwlVar);
    }

    @Override // com.google.android.libraries.wear.common.stream.ValueStream
    public final LiveData<T> toLiveData() {
        return LiveDataReactiveStreams.fromPublisher(this.zza);
    }
}
