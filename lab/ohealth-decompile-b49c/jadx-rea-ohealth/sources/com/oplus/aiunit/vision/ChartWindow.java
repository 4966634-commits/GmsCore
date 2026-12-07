package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0016\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/c53;", "", "", "startMs", "endMs", "<init>", "(JJ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "c", "()J", "b", "durationMs", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.c53, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class ChartWindow {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long startMs;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final long endMs;

    public ChartWindow(long j, long j2) {
        this.startMs = j;
        this.endMs = j2;
    }

    public final long a() {
        return this.endMs - this.startMs;
    }

    /* renamed from: b, reason: from getter */
    public final long getEndMs() {
        return this.endMs;
    }

    /* renamed from: c, reason: from getter */
    public final long getStartMs() {
        return this.startMs;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChartWindow)) {
            return false;
        }
        ChartWindow chartWindow = (ChartWindow) other;
        return this.startMs == chartWindow.startMs && this.endMs == chartWindow.endMs;
    }

    public int hashCode() {
        return (Long.hashCode(this.startMs) * 31) + Long.hashCode(this.endMs);
    }

    @NotNull
    public String toString() {
        return "ChartWindow(startMs=" + this.startMs + ", endMs=" + this.endMs + ")";
    }
}
