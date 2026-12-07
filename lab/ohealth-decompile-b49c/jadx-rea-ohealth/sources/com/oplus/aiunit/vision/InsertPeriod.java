package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0017\u001a\u0004\b\u0019\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\u001a\u001a\u0004\b\u0006\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/z7a;", "", "Ljava/time/LocalDate;", "startDate", "endDate", "", "isPeriod", "<init>", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Z)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/time/LocalDate;", "b", "c", "()Z", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Ljava/time/LocalDate;", "getStartDate", "getEndDate", "Z", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.z7a, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class InsertPeriod {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final LocalDate startDate;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final LocalDate endDate;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean isPeriod;

    public InsertPeriod(@NotNull LocalDate startDate, @NotNull LocalDate endDate, boolean z) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        this.startDate = startDate;
        this.endDate = endDate;
        this.isPeriod = z;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final LocalDate getStartDate() {
        return this.startDate;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final LocalDate getEndDate() {
        return this.endDate;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getIsPeriod() {
        return this.isPeriod;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsertPeriod)) {
            return false;
        }
        InsertPeriod insertPeriod = (InsertPeriod) other;
        return Intrinsics.areEqual(this.startDate, insertPeriod.startDate) && Intrinsics.areEqual(this.endDate, insertPeriod.endDate) && this.isPeriod == insertPeriod.isPeriod;
    }

    public int hashCode() {
        return (((this.startDate.hashCode() * 31) + this.endDate.hashCode()) * 31) + Boolean.hashCode(this.isPeriod);
    }

    @NotNull
    public String toString() {
        return "InsertPeriod(startDate=" + this.startDate + ", endDate=" + this.endDate + ", isPeriod=" + this.isPeriod + ")";
    }
}
