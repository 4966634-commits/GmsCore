package com.heytap.databaseengineservice.sync.responsebean.newsleep;

import androidx.annotation.Keep;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010%\u001a\u00020&H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0015\u0010\u000eR\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000eR\u001a\u0010\u0019\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001e\u0010\u001c\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u001d\u0010\f\"\u0004\b\u001e\u0010\u000eR\u001a\u0010\u001f\u001a\u00020 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/heytap/databaseengineservice/sync/responsebean/newsleep/SleepHeartRateStatPOJO;", "", "<init>", "()V", "date", "", "getDate", "()I", "setDate", "(I)V", "minHeartRate", "getMinHeartRate", "()Ljava/lang/Integer;", "setMinHeartRate", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "maxHeartRate", "getMaxHeartRate", "setMaxHeartRate", "reasonableRangeLow", "getReasonableRangeLow", "setReasonableRangeLow", "reasonableRangeHigh", "getReasonableRangeHigh", "setReasonableRangeHigh", "warningNumber", "getWarningNumber", "setWarningNumber", "avgSleepHeartRate", "getAvgSleepHeartRate", "setAvgSleepHeartRate", "modifiedTimestamp", "", "getModifiedTimestamp", "()J", "setModifiedTimestamp", "(J)V", "toString", "", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class SleepHeartRateStatPOJO {

    @Nullable
    private Integer avgSleepHeartRate;
    private int date;

    @Nullable
    private Integer maxHeartRate;

    @Nullable
    private Integer minHeartRate;
    private long modifiedTimestamp;

    @Nullable
    private Integer reasonableRangeHigh;

    @Nullable
    private Integer reasonableRangeLow;
    private int warningNumber;

    @Nullable
    public final Integer getAvgSleepHeartRate() {
        return this.avgSleepHeartRate;
    }

    public final int getDate() {
        return this.date;
    }

    @Nullable
    public final Integer getMaxHeartRate() {
        return this.maxHeartRate;
    }

    @Nullable
    public final Integer getMinHeartRate() {
        return this.minHeartRate;
    }

    public final long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    @Nullable
    public final Integer getReasonableRangeHigh() {
        return this.reasonableRangeHigh;
    }

    @Nullable
    public final Integer getReasonableRangeLow() {
        return this.reasonableRangeLow;
    }

    public final int getWarningNumber() {
        return this.warningNumber;
    }

    public final void setAvgSleepHeartRate(@Nullable Integer num) {
        this.avgSleepHeartRate = num;
    }

    public final void setDate(int i) {
        this.date = i;
    }

    public final void setMaxHeartRate(@Nullable Integer num) {
        this.maxHeartRate = num;
    }

    public final void setMinHeartRate(@Nullable Integer num) {
        this.minHeartRate = num;
    }

    public final void setModifiedTimestamp(long j) {
        this.modifiedTimestamp = j;
    }

    public final void setReasonableRangeHigh(@Nullable Integer num) {
        this.reasonableRangeHigh = num;
    }

    public final void setReasonableRangeLow(@Nullable Integer num) {
        this.reasonableRangeLow = num;
    }

    public final void setWarningNumber(int i) {
        this.warningNumber = i;
    }

    @NotNull
    public String toString() {
        return "SleepHeartRateStatPOJO(date=" + this.date + ", minHeartRate=" + this.minHeartRate + ", maxHeartRate=" + this.maxHeartRate + ", reasonableRangeLow=" + this.reasonableRangeLow + ", reasonableRangeHigh=" + this.reasonableRangeHigh + ", warningNumber=" + this.warningNumber + ", avgSleepHeartRate=" + this.avgSleepHeartRate + ", modifiedTimestamp=" + this.modifiedTimestamp + ")";
    }
}
