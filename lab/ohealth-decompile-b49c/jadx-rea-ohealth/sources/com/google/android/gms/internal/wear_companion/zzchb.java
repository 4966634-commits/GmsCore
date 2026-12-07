package com.google.android.gms.internal.wear_companion;

import android.os.SystemClock;
import com.google.common.collect.EvictingQueue;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;

/* loaded from: classes3.dex */
public final class zzchb {
    private final long zza;
    private final EvictingQueue zzb;
    private final zzbhg zzc;

    public /* synthetic */ zzchb(int i, long j, zzbhg clock, DefaultConstructorMarker defaultConstructorMarker) {
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.zzc = clock;
        this.zza = Duration.m6224getInWholeMillisecondsimpl(j);
        EvictingQueue evictingQueueCreate = EvictingQueue.create(i);
        Intrinsics.checkNotNullExpressionValue(evictingQueueCreate, "create(...)");
        this.zzb = evictingQueueCreate;
    }

    public final void zza() {
        this.zzb.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean zzb() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Long lValueOf = Long.valueOf(jElapsedRealtime);
        EvictingQueue evictingQueue = this.zzb;
        evictingQueue.add(lValueOf);
        if (evictingQueue.remainingCapacity() != 0) {
            return false;
        }
        Long l = (Long) evictingQueue.peek();
        return jElapsedRealtime - (l != null ? l.longValue() : -this.zza) < this.zza;
    }
}
