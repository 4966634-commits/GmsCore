package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0018\u001a\u0004\b\u001c\u0010\n¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/srg;", "", "Ljava/time/LocalDate;", "beforeStartDate", "beforeEndDate", "startDate", "endDate", "<init>", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/time/LocalDate;", "b", "c", "d", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Ljava/time/LocalDate;", "f", "e", CmcdData.STREAMING_FORMAT_HLS, "g", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.srg, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class RelativeDateRange {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final LocalDate beforeStartDate;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final LocalDate beforeEndDate;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final LocalDate startDate;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final LocalDate endDate;

    public RelativeDateRange(@NotNull LocalDate beforeStartDate, @NotNull LocalDate beforeEndDate, @NotNull LocalDate startDate, @NotNull LocalDate endDate) {
        Intrinsics.checkNotNullParameter(beforeStartDate, "beforeStartDate");
        Intrinsics.checkNotNullParameter(beforeEndDate, "beforeEndDate");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        this.beforeStartDate = beforeStartDate;
        this.beforeEndDate = beforeEndDate;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final LocalDate getBeforeStartDate() {
        return this.beforeStartDate;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final LocalDate getBeforeEndDate() {
        return this.beforeEndDate;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final LocalDate getStartDate() {
        return this.startDate;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final LocalDate getEndDate() {
        return this.endDate;
    }

    @NotNull
    public final LocalDate e() {
        return this.beforeEndDate;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RelativeDateRange)) {
            return false;
        }
        RelativeDateRange relativeDateRange = (RelativeDateRange) other;
        return Intrinsics.areEqual(this.beforeStartDate, relativeDateRange.beforeStartDate) && Intrinsics.areEqual(this.beforeEndDate, relativeDateRange.beforeEndDate) && Intrinsics.areEqual(this.startDate, relativeDateRange.startDate) && Intrinsics.areEqual(this.endDate, relativeDateRange.endDate);
    }

    @NotNull
    public final LocalDate f() {
        return this.beforeStartDate;
    }

    @NotNull
    public final LocalDate g() {
        return this.endDate;
    }

    @NotNull
    public final LocalDate h() {
        return this.startDate;
    }

    public int hashCode() {
        return (((((this.beforeStartDate.hashCode() * 31) + this.beforeEndDate.hashCode()) * 31) + this.startDate.hashCode()) * 31) + this.endDate.hashCode();
    }

    @NotNull
    public String toString() {
        return "RelativeDateRange(beforeStartDate=" + this.beforeStartDate + ", beforeEndDate=" + this.beforeEndDate + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ")";
    }
}
