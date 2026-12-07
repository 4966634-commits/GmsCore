package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.watch.routing.CastEndpoint;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001c\u0010\u0010R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0015\u0010\u000eR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001f\u001a\u0004\b\u001d\u0010 ¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/y3h;", "", "Lcom/heytap/sports/cast/watch/routing/CastEndpoint;", "endpoint", "", "sportType", "goalType", "goalValue", "", "courseId", "sportDurationSeconds", "<init>", "(Lcom/heytap/sports/cast/watch/routing/CastEndpoint;IIILjava/lang/String;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/cast/watch/routing/CastEndpoint;", "b", "()Lcom/heytap/sports/cast/watch/routing/CastEndpoint;", "I", "f", "c", "d", "e", "Ljava/lang/String;", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.y3h, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class ReverseStartRequest {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final CastEndpoint endpoint;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int sportType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int goalType;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int goalValue;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final String courseId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer sportDurationSeconds;

    public ReverseStartRequest(@NotNull CastEndpoint endpoint, int i, int i2, int i3, @Nullable String str, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        this.endpoint = endpoint;
        this.sportType = i;
        this.goalType = i2;
        this.goalValue = i3;
        this.courseId = str;
        this.sportDurationSeconds = num;
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final String getCourseId() {
        return this.courseId;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final CastEndpoint getEndpoint() {
        return this.endpoint;
    }

    /* renamed from: c, reason: from getter */
    public final int getGoalType() {
        return this.goalType;
    }

    /* renamed from: d, reason: from getter */
    public final int getGoalValue() {
        return this.goalValue;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final Integer getSportDurationSeconds() {
        return this.sportDurationSeconds;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReverseStartRequest)) {
            return false;
        }
        ReverseStartRequest reverseStartRequest = (ReverseStartRequest) other;
        return this.endpoint == reverseStartRequest.endpoint && this.sportType == reverseStartRequest.sportType && this.goalType == reverseStartRequest.goalType && this.goalValue == reverseStartRequest.goalValue && Intrinsics.areEqual(this.courseId, reverseStartRequest.courseId) && Intrinsics.areEqual(this.sportDurationSeconds, reverseStartRequest.sportDurationSeconds);
    }

    /* renamed from: f, reason: from getter */
    public final int getSportType() {
        return this.sportType;
    }

    public int hashCode() {
        int iHashCode = ((((((this.endpoint.hashCode() * 31) + Integer.hashCode(this.sportType)) * 31) + Integer.hashCode(this.goalType)) * 31) + Integer.hashCode(this.goalValue)) * 31;
        String str = this.courseId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.sportDurationSeconds;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ReverseStartRequest(endpoint=" + this.endpoint + ", sportType=" + this.sportType + ", goalType=" + this.goalType + ", goalValue=" + this.goalValue + ", courseId=" + this.courseId + ", sportDurationSeconds=" + this.sportDurationSeconds + ")";
    }
}
