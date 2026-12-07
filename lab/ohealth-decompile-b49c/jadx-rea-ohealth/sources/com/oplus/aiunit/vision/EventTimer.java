package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\b\u0080\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0014\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u000e\u001a\u0004\b\r\u0010\u0010\"\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/v07;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "b", "()J", "startTime", "c", "(J)V", "endTime", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* renamed from: com.oplus.aiunit.vision.v07, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class EventTimer {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long startTime;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public long endTime;

    /* renamed from: a, reason: from getter */
    public final long getEndTime() {
        return this.endTime;
    }

    /* renamed from: b, reason: from getter */
    public final long getStartTime() {
        return this.startTime;
    }

    public final void c(long j) {
        this.endTime = j;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventTimer)) {
            return false;
        }
        EventTimer eventTimer = (EventTimer) other;
        return this.startTime == eventTimer.startTime && this.endTime == eventTimer.endTime;
    }

    public int hashCode() {
        return (Long.hashCode(this.startTime) * 31) + Long.hashCode(this.endTime);
    }

    @NotNull
    public String toString() {
        return "EventTimer(startTime=" + this.startTime + ", endTime=" + this.endTime + ")";
    }
}
