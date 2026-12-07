package com.heytap.sports.record.list.bean;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003JE\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020\u0003HÖ\u0001J\t\u0010(\u001a\u00020)HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0013¨\u0006*"}, d2 = {"Lcom/heytap/sports/record/list/bean/RecordStatisticsBean;", "Ljava/io/Serializable;", "sportMode", "", "totalDistance", "", "totalDuration", "longestDistance", "fastAvgPace", "maxDuration", "<init>", "(IJJJJJ)V", "getSportMode", "()I", "setSportMode", "(I)V", "getTotalDistance", "()J", "setTotalDistance", "(J)V", "getTotalDuration", "setTotalDuration", "getLongestDistance", "setLongestDistance", "getFastAvgPace", "setFastAvgPace", "getMaxDuration", "setMaxDuration", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "toString", "", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class RecordStatisticsBean implements Serializable {
    public static final int $stable = 8;
    private long fastAvgPace;
    private long longestDistance;
    private long maxDuration;
    private int sportMode;
    private long totalDistance;
    private long totalDuration;

    public RecordStatisticsBean() {
        this(0, 0L, 0L, 0L, 0L, 0L, 63, null);
    }

    public static /* synthetic */ RecordStatisticsBean copy$default(RecordStatisticsBean recordStatisticsBean, int i, long j, long j2, long j3, long j4, long j5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = recordStatisticsBean.sportMode;
        }
        if ((i2 & 2) != 0) {
            j = recordStatisticsBean.totalDistance;
        }
        if ((i2 & 4) != 0) {
            j2 = recordStatisticsBean.totalDuration;
        }
        if ((i2 & 8) != 0) {
            j3 = recordStatisticsBean.longestDistance;
        }
        if ((i2 & 16) != 0) {
            j4 = recordStatisticsBean.fastAvgPace;
        }
        if ((i2 & 32) != 0) {
            j5 = recordStatisticsBean.maxDuration;
        }
        long j6 = j5;
        long j7 = j4;
        long j8 = j3;
        return recordStatisticsBean.copy(i, j, j2, j8, j7, j6);
    }

    /* renamed from: component1, reason: from getter */
    public final int getSportMode() {
        return this.sportMode;
    }

    /* renamed from: component2, reason: from getter */
    public final long getTotalDistance() {
        return this.totalDistance;
    }

    /* renamed from: component3, reason: from getter */
    public final long getTotalDuration() {
        return this.totalDuration;
    }

    /* renamed from: component4, reason: from getter */
    public final long getLongestDistance() {
        return this.longestDistance;
    }

    /* renamed from: component5, reason: from getter */
    public final long getFastAvgPace() {
        return this.fastAvgPace;
    }

    /* renamed from: component6, reason: from getter */
    public final long getMaxDuration() {
        return this.maxDuration;
    }

    @NotNull
    public final RecordStatisticsBean copy(int sportMode, long totalDistance, long totalDuration, long longestDistance, long fastAvgPace, long maxDuration) {
        return new RecordStatisticsBean(sportMode, totalDistance, totalDuration, longestDistance, fastAvgPace, maxDuration);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecordStatisticsBean)) {
            return false;
        }
        RecordStatisticsBean recordStatisticsBean = (RecordStatisticsBean) other;
        return this.sportMode == recordStatisticsBean.sportMode && this.totalDistance == recordStatisticsBean.totalDistance && this.totalDuration == recordStatisticsBean.totalDuration && this.longestDistance == recordStatisticsBean.longestDistance && this.fastAvgPace == recordStatisticsBean.fastAvgPace && this.maxDuration == recordStatisticsBean.maxDuration;
    }

    public final long getFastAvgPace() {
        return this.fastAvgPace;
    }

    public final long getLongestDistance() {
        return this.longestDistance;
    }

    public final long getMaxDuration() {
        return this.maxDuration;
    }

    public final int getSportMode() {
        return this.sportMode;
    }

    public final long getTotalDistance() {
        return this.totalDistance;
    }

    public final long getTotalDuration() {
        return this.totalDuration;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.sportMode) * 31) + Long.hashCode(this.totalDistance)) * 31) + Long.hashCode(this.totalDuration)) * 31) + Long.hashCode(this.longestDistance)) * 31) + Long.hashCode(this.fastAvgPace)) * 31) + Long.hashCode(this.maxDuration);
    }

    public final void setFastAvgPace(long j) {
        this.fastAvgPace = j;
    }

    public final void setLongestDistance(long j) {
        this.longestDistance = j;
    }

    public final void setMaxDuration(long j) {
        this.maxDuration = j;
    }

    public final void setSportMode(int i) {
        this.sportMode = i;
    }

    public final void setTotalDistance(long j) {
        this.totalDistance = j;
    }

    public final void setTotalDuration(long j) {
        this.totalDuration = j;
    }

    @NotNull
    public String toString() {
        return "RecordStatisticsBean(sportMode=" + this.sportMode + ", totalDistance=" + this.totalDistance + ", totalDuration=" + this.totalDuration + ", longestDistance=" + this.longestDistance + ", fastAvgPace=" + this.fastAvgPace + ", maxDuration=" + this.maxDuration + ")";
    }

    public RecordStatisticsBean(int i, long j, long j2, long j3, long j4, long j5) {
        this.sportMode = i;
        this.totalDistance = j;
        this.totalDuration = j2;
        this.longestDistance = j3;
        this.fastAvgPace = j4;
        this.maxDuration = j5;
    }

    public /* synthetic */ RecordStatisticsBean(int i, long j, long j2, long j3, long j4, long j5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? 0L : j, (i2 & 4) != 0 ? 0L : j2, (i2 & 8) != 0 ? 0L : j3, (i2 & 16) != 0 ? 0L : j4, (i2 & 32) != 0 ? 0L : j5);
    }
}
