package com.google.android.gms.internal.wear_companion;

import androidx.lifecycle.CoroutineLiveDataKt;
import androidx.lifecycle.LiveData;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.StreamDisposable;
import java.util.Objects;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* loaded from: classes3.dex */
public final class zzcjt<T> implements SingleValueStream<T> {
    private final Deferred zza;
    private final CoroutineContext zzb;
    private final CoroutineScope zzc;

    public zzcjt(Deferred deferred, CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(deferred, "deferred");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        this.zza = deferred;
        this.zzb = coroutineContext;
        this.zzc = zzckb.zza(coroutineContext);
    }

    @Override // com.google.android.libraries.wear.common.stream.SingleValueStream
    public final Object await(Continuation<? super T> continuation) {
        return this.zza.await(continuation);
    }

    @Override // com.google.android.libraries.wear.common.stream.SingleValueStream
    public final T awaitBlocking() {
        return (T) BuildersKt__BuildersKt.runBlocking$default(null, new zzcjp(this, null), 1, null);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzcjt) {
            zzcjt zzcjtVar = (zzcjt) obj;
            if (Intrinsics.areEqual(this.zza, zzcjtVar.zza) && Intrinsics.areEqual(this.zzb, zzcjtVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.wear.common.stream.ValueStream
    public final T getCurrentValue() {
        try {
            return (T) this.zza.getCompleted();
        } catch (Exception unused) {
            return null;
        }
    }

    public final int hashCode() {
        return Objects.hash(this.zza, this.zzb);
    }

    @Override // com.google.android.libraries.wear.common.stream.SingleValueStream, com.google.android.libraries.wear.common.stream.ValueStream
    public final /* synthetic */ StreamDisposable subscribe(Function1 subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        return new zzcka(BuildersKt__Builders_commonKt.launch$default(this.zzc, null, null, new zzcjr(subscriber, this, null), 3, null));
    }

    @Override // com.google.android.libraries.wear.common.stream.ValueStream
    public final LiveData<T> toLiveData() {
        return CoroutineLiveDataKt.liveData$default(this.zzb, 0L, new zzcjs(this, null), 2, (Object) null);
    }

    public final Deferred zza() {
        return this.zza;
    }

    @Override // com.google.android.libraries.wear.common.stream.ValueStream
    /* renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final zzcjt map(Function1 mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new zzcjt(BuildersKt__Builders_commonKt.async$default(this.zzc, null, null, new zzcjq(mapper, this, null), 3, null), this.zzb);
    }
}
