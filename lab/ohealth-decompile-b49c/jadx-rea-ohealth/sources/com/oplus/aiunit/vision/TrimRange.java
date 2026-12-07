package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\t\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/bwn;", "", "", "trimInMs", "trimOutMs", "<init>", "(JJ)V", "timeMs", "durationMs", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JJ)J", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "J", "getTrimInMs", "()J", "b", "getTrimOutMs", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.bwn, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class TrimRange {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long trimInMs;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final long trimOutMs;

    public TrimRange() {
        this(0L, 0L, 3, null);
    }

    public final long a(long timeMs, long durationMs) {
        return RangesKt.coerceIn(timeMs, RangesKt.coerceAtLeast(this.trimInMs, 0L), RangesKt.coerceAtLeast(RangesKt.coerceAtMost(this.trimOutMs, durationMs), this.trimInMs));
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrimRange)) {
            return false;
        }
        TrimRange trimRange = (TrimRange) other;
        return this.trimInMs == trimRange.trimInMs && this.trimOutMs == trimRange.trimOutMs;
    }

    public int hashCode() {
        return (Long.hashCode(this.trimInMs) * 31) + Long.hashCode(this.trimOutMs);
    }

    @NotNull
    public String toString() {
        return "TrimRange(trimInMs=" + this.trimInMs + ", trimOutMs=" + this.trimOutMs + ")";
    }

    public TrimRange(long j, long j2) {
        this.trimInMs = j;
        this.trimOutMs = j2;
    }

    public /* synthetic */ TrimRange(long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? Long.MAX_VALUE : j2);
    }
}
