package com.heytap.sports.recommend.bean;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003JE\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\r\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\r\"\u0004\b\u0014\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\r\"\u0004\b\u0016\u0010\u0010R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006("}, d2 = {"Lcom/heytap/sports/recommend/bean/TodaySport;", "", "startTime", "", "sportMode", "duration", "durationSecond", "avgHeartRate", "totalCalories", "", "<init>", "(IIIIIJ)V", "getStartTime", "()I", "getSportMode", "setSportMode", "(I)V", "getDuration", "setDuration", "getDurationSecond", "setDurationSecond", "getAvgHeartRate", "setAvgHeartRate", "getTotalCalories", "()J", "setTotalCalories", "(J)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class TodaySport {
    public static final int $stable = 8;
    private int avgHeartRate;
    private int duration;
    private int durationSecond;
    private int sportMode;
    private final int startTime;
    private long totalCalories;

    public TodaySport(int i, int i2, int i3, int i4, int i5, long j) {
        this.startTime = i;
        this.sportMode = i2;
        this.duration = i3;
        this.durationSecond = i4;
        this.avgHeartRate = i5;
        this.totalCalories = j;
    }

    public static /* synthetic */ TodaySport copy$default(TodaySport todaySport, int i, int i2, int i3, int i4, int i5, long j, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i = todaySport.startTime;
        }
        if ((i6 & 2) != 0) {
            i2 = todaySport.sportMode;
        }
        if ((i6 & 4) != 0) {
            i3 = todaySport.duration;
        }
        if ((i6 & 8) != 0) {
            i4 = todaySport.durationSecond;
        }
        if ((i6 & 16) != 0) {
            i5 = todaySport.avgHeartRate;
        }
        if ((i6 & 32) != 0) {
            j = todaySport.totalCalories;
        }
        long j2 = j;
        int i7 = i5;
        int i8 = i3;
        return todaySport.copy(i, i2, i8, i4, i7, j2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getStartTime() {
        return this.startTime;
    }

    /* renamed from: component2, reason: from getter */
    public final int getSportMode() {
        return this.sportMode;
    }

    /* renamed from: component3, reason: from getter */
    public final int getDuration() {
        return this.duration;
    }

    /* renamed from: component4, reason: from getter */
    public final int getDurationSecond() {
        return this.durationSecond;
    }

    /* renamed from: component5, reason: from getter */
    public final int getAvgHeartRate() {
        return this.avgHeartRate;
    }

    /* renamed from: component6, reason: from getter */
    public final long getTotalCalories() {
        return this.totalCalories;
    }

    @NotNull
    public final TodaySport copy(int startTime, int sportMode, int duration, int durationSecond, int avgHeartRate, long totalCalories) {
        return new TodaySport(startTime, sportMode, duration, durationSecond, avgHeartRate, totalCalories);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TodaySport)) {
            return false;
        }
        TodaySport todaySport = (TodaySport) other;
        return this.startTime == todaySport.startTime && this.sportMode == todaySport.sportMode && this.duration == todaySport.duration && this.durationSecond == todaySport.durationSecond && this.avgHeartRate == todaySport.avgHeartRate && this.totalCalories == todaySport.totalCalories;
    }

    public final int getAvgHeartRate() {
        return this.avgHeartRate;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final int getDurationSecond() {
        return this.durationSecond;
    }

    public final int getSportMode() {
        return this.sportMode;
    }

    public final int getStartTime() {
        return this.startTime;
    }

    public final long getTotalCalories() {
        return this.totalCalories;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.startTime) * 31) + Integer.hashCode(this.sportMode)) * 31) + Integer.hashCode(this.duration)) * 31) + Integer.hashCode(this.durationSecond)) * 31) + Integer.hashCode(this.avgHeartRate)) * 31) + Long.hashCode(this.totalCalories);
    }

    public final void setAvgHeartRate(int i) {
        this.avgHeartRate = i;
    }

    public final void setDuration(int i) {
        this.duration = i;
    }

    public final void setDurationSecond(int i) {
        this.durationSecond = i;
    }

    public final void setSportMode(int i) {
        this.sportMode = i;
    }

    public final void setTotalCalories(long j) {
        this.totalCalories = j;
    }

    @NotNull
    public String toString() {
        return "TodaySport(startTime=" + this.startTime + ", sportMode=" + this.sportMode + ", duration=" + this.duration + ", durationSecond=" + this.durationSecond + ", avgHeartRate=" + this.avgHeartRate + ", totalCalories=" + this.totalCalories + ")";
    }
}
