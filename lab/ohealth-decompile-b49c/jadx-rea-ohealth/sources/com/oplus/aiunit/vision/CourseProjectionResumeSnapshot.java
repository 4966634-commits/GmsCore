package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0081\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/c94;", "", "", "hasReturnIntent", "exerciseActive", "", "sportMode", "<init>", "(ZZLjava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "b", "()Z", "c", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.c94, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class CourseProjectionResumeSnapshot {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean hasReturnIntent;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean exerciseActive;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer sportMode;

    public CourseProjectionResumeSnapshot(boolean z, boolean z2, @Nullable Integer num) {
        this.hasReturnIntent = z;
        this.exerciseActive = z2;
        this.sportMode = num;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getExerciseActive() {
        return this.exerciseActive;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getHasReturnIntent() {
        return this.hasReturnIntent;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final Integer getSportMode() {
        return this.sportMode;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CourseProjectionResumeSnapshot)) {
            return false;
        }
        CourseProjectionResumeSnapshot courseProjectionResumeSnapshot = (CourseProjectionResumeSnapshot) other;
        return this.hasReturnIntent == courseProjectionResumeSnapshot.hasReturnIntent && this.exerciseActive == courseProjectionResumeSnapshot.exerciseActive && Intrinsics.areEqual(this.sportMode, courseProjectionResumeSnapshot.sportMode);
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.hasReturnIntent) * 31) + Boolean.hashCode(this.exerciseActive)) * 31;
        Integer num = this.sportMode;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    @NotNull
    public String toString() {
        return "CourseProjectionResumeSnapshot(hasReturnIntent=" + this.hasReturnIntent + ", exerciseActive=" + this.exerciseActive + ", sportMode=" + this.sportMode + ")";
    }
}
