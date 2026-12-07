package com.heytap.health.menstrual_period.view.compose;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u0018\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001c\u001a\u0004\b\u0014\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/heytap/health/menstrual_period/view/compose/b;", "", "Lcom/heytap/health/menstrual_period/view/compose/PhaseType;", "type", "Ljava/time/LocalDate;", "startDate", "endDate", "", "days", "<init>", "(Lcom/heytap/health/menstrual_period/view/compose/PhaseType;Ljava/time/LocalDate;Ljava/time/LocalDate;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/menstrual_period/view/compose/PhaseType;", "d", "()Lcom/heytap/health/menstrual_period/view/compose/PhaseType;", "b", "Ljava/time/LocalDate;", "c", "()Ljava/time/LocalDate;", "I", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.heytap.health.menstrual_period.view.compose.b, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class PhaseSegment {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final PhaseType type;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final LocalDate startDate;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final LocalDate endDate;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int days;

    public PhaseSegment(@NotNull PhaseType type, @NotNull LocalDate startDate, @NotNull LocalDate endDate, int i) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        this.type = type;
        this.startDate = startDate;
        this.endDate = endDate;
        this.days = i;
    }

    /* renamed from: a, reason: from getter */
    public final int getDays() {
        return this.days;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final LocalDate getEndDate() {
        return this.endDate;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final LocalDate getStartDate() {
        return this.startDate;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final PhaseType getType() {
        return this.type;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhaseSegment)) {
            return false;
        }
        PhaseSegment phaseSegment = (PhaseSegment) other;
        return this.type == phaseSegment.type && Intrinsics.areEqual(this.startDate, phaseSegment.startDate) && Intrinsics.areEqual(this.endDate, phaseSegment.endDate) && this.days == phaseSegment.days;
    }

    public int hashCode() {
        return (((((this.type.hashCode() * 31) + this.startDate.hashCode()) * 31) + this.endDate.hashCode()) * 31) + Integer.hashCode(this.days);
    }

    @NotNull
    public String toString() {
        return "PhaseSegment(type=" + this.type + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ", days=" + this.days + ")";
    }
}
