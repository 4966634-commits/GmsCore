package com.google.android.gms.internal.wear_companion;

import androidx.lifecycle.FlowLiveDataConversions;
import androidx.lifecycle.LiveData;
import com.google.android.libraries.wear.common.stream.StreamDisposable;
import com.google.android.libraries.wear.common.stream.ValueStream;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* loaded from: classes3.dex */
public final class zzcjz<T> implements ValueStream<T> {
    private final CoroutineContext zza;
    private final SharingStarted zzb;
    private final CoroutineScope zzc;
    private final SharedFlow zzd;

    public zzcjz(Flow flow, CoroutineContext coroutineContext, SharingStarted sharing) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(sharing, "sharing");
        this.zza = coroutineContext;
        this.zzb = sharing;
        CoroutineScope coroutineScopeZza = zzckb.zza(coroutineContext);
        this.zzc = coroutineScopeZza;
        this.zzd = FlowKt.shareIn(flow, coroutineScopeZza, sharing, 1);
    }

    @Override // com.google.android.libraries.wear.common.stream.ValueStream
    public final T getCurrentValue() {
        return (T) CollectionsKt.lastOrNull((List) this.zzd.getReplayCache());
    }

    @Override // com.google.android.libraries.wear.common.stream.ValueStream
    public final /* synthetic */ ValueStream map(Function1 mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new zzcjz(new zzcjw(this.zzd, mapper), this.zza, this.zzb);
    }

    @Override // com.google.android.libraries.wear.common.stream.ValueStream
    public final StreamDisposable subscribe(Function1<? super T, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        return new zzcka(BuildersKt__Builders_commonKt.launch$default(this.zzc, null, null, new zzcjy(this, subscriber, null), 3, null));
    }

    @Override // com.google.android.libraries.wear.common.stream.ValueStream
    public final Flow<T> toFlow() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.wear.common.stream.ValueStream
    public final LiveData<T> toLiveData() {
        return FlowLiveDataConversions.asLiveData$default(this.zzd, this.zza, 0L, 2, (Object) null);
    }

    public final SharedFlow zza() {
        return this.zzd;
    }
}
