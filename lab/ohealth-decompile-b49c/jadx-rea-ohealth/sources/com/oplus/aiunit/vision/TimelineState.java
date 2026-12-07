package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\\\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b\"\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010\u0017R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+R\u0017\u0010\u000e\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b \u0010$\u001a\u0004\b#\u0010&¨\u0006,"}, d2 = {"Lcom/oplus/aiunit/vision/uhn;", "", "", "durationMs", "Lcom/oplus/aiunit/vision/bwn;", "trim", "indicatorTimeMs", "", "scrubbing", "", "segmentWidthPx", "", "Lcom/oplus/aiunit/vision/icn;", "thumbnails", "loading", "<init>", "(JLcom/oplus/aiunit/vision/bwn;JZILjava/util/List;Z)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JLcom/oplus/aiunit/vision/bwn;JZILjava/util/List;Z)Lcom/oplus/aiunit/vision/uhn;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "J", "c", "()J", "b", "Lcom/oplus/aiunit/vision/bwn;", "g", "()Lcom/oplus/aiunit/vision/bwn;", "getIndicatorTimeMs", "d", "Z", "getScrubbing", "()Z", "e", "I", "f", "Ljava/util/List;", "()Ljava/util/List;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.uhn, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class TimelineState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long durationMs;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final TrimRange trim;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final long indicatorTimeMs;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean scrubbing;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int segmentWidthPx;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ThumbnailFrame> thumbnails;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final boolean loading;

    public TimelineState() {
        this(0L, null, 0L, false, 0, null, false, 127, null);
    }

    public static /* synthetic */ TimelineState b(TimelineState timelineState, long j, TrimRange trimRange, long j2, boolean z, int i, List list, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = timelineState.durationMs;
        }
        long j3 = j;
        if ((i2 & 2) != 0) {
            trimRange = timelineState.trim;
        }
        TrimRange trimRange2 = trimRange;
        if ((i2 & 4) != 0) {
            j2 = timelineState.indicatorTimeMs;
        }
        return timelineState.a(j3, trimRange2, j2, (i2 & 8) != 0 ? timelineState.scrubbing : z, (i2 & 16) != 0 ? timelineState.segmentWidthPx : i, (i2 & 32) != 0 ? timelineState.thumbnails : list, (i2 & 64) != 0 ? timelineState.loading : z2);
    }

    @NotNull
    public final TimelineState a(long durationMs, @NotNull TrimRange trim, long indicatorTimeMs, boolean scrubbing, int segmentWidthPx, @NotNull List<ThumbnailFrame> thumbnails, boolean loading) {
        Intrinsics.checkNotNullParameter(trim, "trim");
        Intrinsics.checkNotNullParameter(thumbnails, "thumbnails");
        return new TimelineState(durationMs, trim, indicatorTimeMs, scrubbing, segmentWidthPx, thumbnails, loading);
    }

    /* renamed from: c, reason: from getter */
    public final long getDurationMs() {
        return this.durationMs;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getLoading() {
        return this.loading;
    }

    /* renamed from: e, reason: from getter */
    public final int getSegmentWidthPx() {
        return this.segmentWidthPx;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimelineState)) {
            return false;
        }
        TimelineState timelineState = (TimelineState) other;
        return this.durationMs == timelineState.durationMs && Intrinsics.areEqual(this.trim, timelineState.trim) && this.indicatorTimeMs == timelineState.indicatorTimeMs && this.scrubbing == timelineState.scrubbing && this.segmentWidthPx == timelineState.segmentWidthPx && Intrinsics.areEqual(this.thumbnails, timelineState.thumbnails) && this.loading == timelineState.loading;
    }

    @NotNull
    public final List<ThumbnailFrame> f() {
        return this.thumbnails;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final TrimRange getTrim() {
        return this.trim;
    }

    public int hashCode() {
        return (((((((((((Long.hashCode(this.durationMs) * 31) + this.trim.hashCode()) * 31) + Long.hashCode(this.indicatorTimeMs)) * 31) + Boolean.hashCode(this.scrubbing)) * 31) + Integer.hashCode(this.segmentWidthPx)) * 31) + this.thumbnails.hashCode()) * 31) + Boolean.hashCode(this.loading);
    }

    @NotNull
    public String toString() {
        return "TimelineState(durationMs=" + this.durationMs + ", trim=" + this.trim + ", indicatorTimeMs=" + this.indicatorTimeMs + ", scrubbing=" + this.scrubbing + ", segmentWidthPx=" + this.segmentWidthPx + ", thumbnails=" + this.thumbnails + ", loading=" + this.loading + ")";
    }

    public TimelineState(long j, @NotNull TrimRange trim, long j2, boolean z, int i, @NotNull List<ThumbnailFrame> thumbnails, boolean z2) {
        Intrinsics.checkNotNullParameter(trim, "trim");
        Intrinsics.checkNotNullParameter(thumbnails, "thumbnails");
        this.durationMs = j;
        this.trim = trim;
        this.indicatorTimeMs = j2;
        this.scrubbing = z;
        this.segmentWidthPx = i;
        this.thumbnails = thumbnails;
        this.loading = z2;
    }

    public /* synthetic */ TimelineState(long j, TrimRange trimRange, long j2, boolean z, int i, List list, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : j, (i2 & 2) != 0 ? new TrimRange(0L, 0L, 3, null) : trimRange, (i2 & 4) == 0 ? j2 : 0L, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? 0 : i, (i2 & 32) != 0 ? CollectionsKt.emptyList() : list, (i2 & 64) != 0 ? false : z2);
    }
}
