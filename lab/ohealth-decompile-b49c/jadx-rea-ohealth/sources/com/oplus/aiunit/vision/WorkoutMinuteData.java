package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0015\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/tvp;", "", "", "startTime", "endTime", "workout", "<init>", "(JJJ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "()J", "b", "getEndTime", "c", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.tvp, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class WorkoutMinuteData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long startTime;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final long endTime;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final long workout;

    public WorkoutMinuteData(long j, long j2, long j3) {
        this.startTime = j;
        this.endTime = j2;
        this.workout = j3;
    }

    /* renamed from: a, reason: from getter */
    public final long getStartTime() {
        return this.startTime;
    }

    /* renamed from: b, reason: from getter */
    public final long getWorkout() {
        return this.workout;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkoutMinuteData)) {
            return false;
        }
        WorkoutMinuteData workoutMinuteData = (WorkoutMinuteData) other;
        return this.startTime == workoutMinuteData.startTime && this.endTime == workoutMinuteData.endTime && this.workout == workoutMinuteData.workout;
    }

    public int hashCode() {
        return (((Long.hashCode(this.startTime) * 31) + Long.hashCode(this.endTime)) * 31) + Long.hashCode(this.workout);
    }

    @NotNull
    public String toString() {
        return "WorkoutMinuteData(startTime=" + this.startTime + ", endTime=" + this.endTime + ", workout=" + this.workout + ")";
    }
}
