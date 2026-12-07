package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/see;", "", "", "", "periodDays", "follicularDays", "ovulationDays", "lutealDays", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "d", "()Ljava/util/List;", "b", "c", "menstrual_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.see, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class PhaseDaysResult {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Integer> periodDays;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Integer> follicularDays;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Integer> ovulationDays;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Integer> lutealDays;

    public PhaseDaysResult(@NotNull List<Integer> periodDays, @NotNull List<Integer> follicularDays, @NotNull List<Integer> ovulationDays, @NotNull List<Integer> lutealDays) {
        Intrinsics.checkNotNullParameter(periodDays, "periodDays");
        Intrinsics.checkNotNullParameter(follicularDays, "follicularDays");
        Intrinsics.checkNotNullParameter(ovulationDays, "ovulationDays");
        Intrinsics.checkNotNullParameter(lutealDays, "lutealDays");
        this.periodDays = periodDays;
        this.follicularDays = follicularDays;
        this.ovulationDays = ovulationDays;
        this.lutealDays = lutealDays;
    }

    @NotNull
    public final List<Integer> a() {
        return this.follicularDays;
    }

    @NotNull
    public final List<Integer> b() {
        return this.lutealDays;
    }

    @NotNull
    public final List<Integer> c() {
        return this.ovulationDays;
    }

    @NotNull
    public final List<Integer> d() {
        return this.periodDays;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhaseDaysResult)) {
            return false;
        }
        PhaseDaysResult phaseDaysResult = (PhaseDaysResult) other;
        return Intrinsics.areEqual(this.periodDays, phaseDaysResult.periodDays) && Intrinsics.areEqual(this.follicularDays, phaseDaysResult.follicularDays) && Intrinsics.areEqual(this.ovulationDays, phaseDaysResult.ovulationDays) && Intrinsics.areEqual(this.lutealDays, phaseDaysResult.lutealDays);
    }

    public int hashCode() {
        return (((((this.periodDays.hashCode() * 31) + this.follicularDays.hashCode()) * 31) + this.ovulationDays.hashCode()) * 31) + this.lutealDays.hashCode();
    }

    @NotNull
    public String toString() {
        return "PhaseDaysResult(periodDays=" + this.periodDays + ", follicularDays=" + this.follicularDays + ", ovulationDays=" + this.ovulationDays + ", lutealDays=" + this.lutealDays + ")";
    }
}
