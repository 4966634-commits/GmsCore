package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/qb7;", "", "", "startMs", "endMs", "", "fps", "<init>", "(JLjava/lang/Long;I)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JLjava/lang/Long;I)Lcom/oplus/aiunit/vision/qb7;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "J", "e", "()J", "b", "Ljava/lang/Long;", "c", "()Ljava/lang/Long;", "I", "d", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.qb7, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class ExportTimeRange {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long startMs;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final Long endMs;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int fps;

    public ExportTimeRange(long j, @Nullable Long l, int i) {
        this.startMs = j;
        this.endMs = l;
        this.fps = i;
    }

    public static /* synthetic */ ExportTimeRange b(ExportTimeRange exportTimeRange, long j, Long l, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = exportTimeRange.startMs;
        }
        if ((i2 & 2) != 0) {
            l = exportTimeRange.endMs;
        }
        if ((i2 & 4) != 0) {
            i = exportTimeRange.fps;
        }
        return exportTimeRange.a(j, l, i);
    }

    @NotNull
    public final ExportTimeRange a(long startMs, @Nullable Long endMs, int fps) {
        return new ExportTimeRange(startMs, endMs, fps);
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final Long getEndMs() {
        return this.endMs;
    }

    /* renamed from: d, reason: from getter */
    public final int getFps() {
        return this.fps;
    }

    /* renamed from: e, reason: from getter */
    public final long getStartMs() {
        return this.startMs;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExportTimeRange)) {
            return false;
        }
        ExportTimeRange exportTimeRange = (ExportTimeRange) other;
        return this.startMs == exportTimeRange.startMs && Intrinsics.areEqual(this.endMs, exportTimeRange.endMs) && this.fps == exportTimeRange.fps;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.startMs) * 31;
        Long l = this.endMs;
        return ((iHashCode + (l == null ? 0 : l.hashCode())) * 31) + Integer.hashCode(this.fps);
    }

    @NotNull
    public String toString() {
        return "ExportTimeRange(startMs=" + this.startMs + ", endMs=" + this.endMs + ", fps=" + this.fps + ")";
    }
}
