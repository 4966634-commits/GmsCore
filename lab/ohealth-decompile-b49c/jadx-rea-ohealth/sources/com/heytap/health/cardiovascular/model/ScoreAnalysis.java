package com.heytap.health.cardiovascular.model;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003JD\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/heytap/health/cardiovascular/model/ScoreAnalysis;", "", "timestamp", "", "lastAvgScore", "", "curAvgScore", "details", "", "Lcom/heytap/health/cardiovascular/model/ScoreResult;", "<init>", "(Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;)V", "getTimestamp", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getLastAvgScore", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCurAvgScore", "getDetails", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;)Lcom/heytap/health/cardiovascular/model/ScoreAnalysis;", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* data */ class ScoreAnalysis {
    public static final int $stable = 8;

    @Nullable
    private final Integer curAvgScore;

    @Nullable
    private final List<ScoreResult> details;

    @Nullable
    private final Integer lastAvgScore;

    @Nullable
    private final Long timestamp;

    public ScoreAnalysis() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ScoreAnalysis copy$default(ScoreAnalysis scoreAnalysis, Long l, Integer num, Integer num2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            l = scoreAnalysis.timestamp;
        }
        if ((i & 2) != 0) {
            num = scoreAnalysis.lastAvgScore;
        }
        if ((i & 4) != 0) {
            num2 = scoreAnalysis.curAvgScore;
        }
        if ((i & 8) != 0) {
            list = scoreAnalysis.details;
        }
        return scoreAnalysis.copy(l, num, num2, list);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Long getTimestamp() {
        return this.timestamp;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Integer getLastAvgScore() {
        return this.lastAvgScore;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Integer getCurAvgScore() {
        return this.curAvgScore;
    }

    @Nullable
    public final List<ScoreResult> component4() {
        return this.details;
    }

    @NotNull
    public final ScoreAnalysis copy(@Nullable Long timestamp, @Nullable Integer lastAvgScore, @Nullable Integer curAvgScore, @Nullable List<ScoreResult> details) {
        return new ScoreAnalysis(timestamp, lastAvgScore, curAvgScore, details);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScoreAnalysis)) {
            return false;
        }
        ScoreAnalysis scoreAnalysis = (ScoreAnalysis) other;
        return Intrinsics.areEqual(this.timestamp, scoreAnalysis.timestamp) && Intrinsics.areEqual(this.lastAvgScore, scoreAnalysis.lastAvgScore) && Intrinsics.areEqual(this.curAvgScore, scoreAnalysis.curAvgScore) && Intrinsics.areEqual(this.details, scoreAnalysis.details);
    }

    @Nullable
    public final Integer getCurAvgScore() {
        return this.curAvgScore;
    }

    @Nullable
    public final List<ScoreResult> getDetails() {
        return this.details;
    }

    @Nullable
    public final Integer getLastAvgScore() {
        return this.lastAvgScore;
    }

    @Nullable
    public final Long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        Long l = this.timestamp;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Integer num = this.lastAvgScore;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.curAvgScore;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<ScoreResult> list = this.details;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ScoreAnalysis(timestamp=" + this.timestamp + ", lastAvgScore=" + this.lastAvgScore + ", curAvgScore=" + this.curAvgScore + ", details=" + this.details + ")";
    }

    public ScoreAnalysis(@Nullable Long l, @Nullable Integer num, @Nullable Integer num2, @Nullable List<ScoreResult> list) {
        this.timestamp = l;
        this.lastAvgScore = num;
        this.curAvgScore = num2;
        this.details = list;
    }

    public /* synthetic */ ScoreAnalysis(Long l, Integer num, Integer num2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : num2, (i & 8) != 0 ? null : list);
    }
}
