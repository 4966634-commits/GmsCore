package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.watch.protocol.CastGoalType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0012\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/g1k;", "", "Lcom/heytap/sports/cast/watch/protocol/CastGoalType;", "goalType", "", "goalValue", "goalProgress", "<init>", "(Lcom/heytap/sports/cast/watch/protocol/CastGoalType;II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/cast/watch/protocol/CastGoalType;", "b", "()Lcom/heytap/sports/cast/watch/protocol/CastGoalType;", "I", "c", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.g1k, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class SportCastGoal {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final CastGoalType goalType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int goalValue;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int goalProgress;

    public SportCastGoal(@NotNull CastGoalType goalType, int i, int i2) {
        Intrinsics.checkNotNullParameter(goalType, "goalType");
        this.goalType = goalType;
        this.goalValue = i;
        this.goalProgress = i2;
    }

    /* renamed from: a, reason: from getter */
    public final int getGoalProgress() {
        return this.goalProgress;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final CastGoalType getGoalType() {
        return this.goalType;
    }

    /* renamed from: c, reason: from getter */
    public final int getGoalValue() {
        return this.goalValue;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportCastGoal)) {
            return false;
        }
        SportCastGoal sportCastGoal = (SportCastGoal) other;
        return this.goalType == sportCastGoal.goalType && this.goalValue == sportCastGoal.goalValue && this.goalProgress == sportCastGoal.goalProgress;
    }

    public int hashCode() {
        return (((this.goalType.hashCode() * 31) + Integer.hashCode(this.goalValue)) * 31) + Integer.hashCode(this.goalProgress);
    }

    @NotNull
    public String toString() {
        return "SportCastGoal(goalType=" + this.goalType + ", goalValue=" + this.goalValue + ", goalProgress=" + this.goalProgress + ")";
    }
}
