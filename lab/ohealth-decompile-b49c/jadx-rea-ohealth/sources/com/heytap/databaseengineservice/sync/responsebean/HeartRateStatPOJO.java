package com.heytap.databaseengineservice.sync.responsebean;

import androidx.annotation.Keep;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b \n\u0002\u0010\t\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u00101\u001a\u00020\u0005H\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0016\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR\u001a\u0010\u0019\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000fR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001e\u0010\"\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010'\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001e\u0010(\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010'\u001a\u0004\b)\u0010$\"\u0004\b*\u0010&R\u001a\u0010+\u001a\u00020,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u00062"}, d2 = {"Lcom/heytap/databaseengineservice/sync/responsebean/HeartRateStatPOJO;", "", "<init>", "()V", "deviceUniqueId", "", "getDeviceUniqueId", "()Ljava/lang/String;", "setDeviceUniqueId", "(Ljava/lang/String;)V", "date", "", "getDate", "()I", "setDate", "(I)V", "maxHeartRate", "getMaxHeartRate", "setMaxHeartRate", "minHeartRate", "getMinHeartRate", "setMinHeartRate", "averageHeartRate", "getAverageHeartRate", "setAverageHeartRate", "restHeartRate", "getRestHeartRate", "setRestHeartRate", "metadata", "getMetadata", "setMetadata", "timezone", "getTimezone", "setTimezone", "sleepBaseAvgHeartRate", "getSleepBaseAvgHeartRate", "()Ljava/lang/Integer;", "setSleepBaseAvgHeartRate", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "walkingAvgHeartRate", "getWalkingAvgHeartRate", "setWalkingAvgHeartRate", "modifiedTimestamp", "", "getModifiedTimestamp", "()J", "setModifiedTimestamp", "(J)V", "toString", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class HeartRateStatPOJO {
    private int averageHeartRate;
    private int date = 20190101;

    @Nullable
    private String deviceUniqueId;
    private int maxHeartRate;

    @Nullable
    private String metadata;
    private int minHeartRate;
    private long modifiedTimestamp;
    private int restHeartRate;

    @Nullable
    private Integer sleepBaseAvgHeartRate;

    @Nullable
    private String timezone;

    @Nullable
    private Integer walkingAvgHeartRate;

    public final int getAverageHeartRate() {
        return this.averageHeartRate;
    }

    public final int getDate() {
        return this.date;
    }

    @Nullable
    public final String getDeviceUniqueId() {
        return this.deviceUniqueId;
    }

    public final int getMaxHeartRate() {
        return this.maxHeartRate;
    }

    @Nullable
    public final String getMetadata() {
        return this.metadata;
    }

    public final int getMinHeartRate() {
        return this.minHeartRate;
    }

    public final long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    public final int getRestHeartRate() {
        return this.restHeartRate;
    }

    @Nullable
    public final Integer getSleepBaseAvgHeartRate() {
        return this.sleepBaseAvgHeartRate;
    }

    @Nullable
    public final String getTimezone() {
        return this.timezone;
    }

    @Nullable
    public final Integer getWalkingAvgHeartRate() {
        return this.walkingAvgHeartRate;
    }

    public final void setAverageHeartRate(int i) {
        this.averageHeartRate = i;
    }

    public final void setDate(int i) {
        this.date = i;
    }

    public final void setDeviceUniqueId(@Nullable String str) {
        this.deviceUniqueId = str;
    }

    public final void setMaxHeartRate(int i) {
        this.maxHeartRate = i;
    }

    public final void setMetadata(@Nullable String str) {
        this.metadata = str;
    }

    public final void setMinHeartRate(int i) {
        this.minHeartRate = i;
    }

    public final void setModifiedTimestamp(long j) {
        this.modifiedTimestamp = j;
    }

    public final void setRestHeartRate(int i) {
        this.restHeartRate = i;
    }

    public final void setSleepBaseAvgHeartRate(@Nullable Integer num) {
        this.sleepBaseAvgHeartRate = num;
    }

    public final void setTimezone(@Nullable String str) {
        this.timezone = str;
    }

    public final void setWalkingAvgHeartRate(@Nullable Integer num) {
        this.walkingAvgHeartRate = num;
    }

    @NotNull
    public String toString() {
        return "HeartRateStatPOJO(deviceUniqueId=" + this.deviceUniqueId + ", date=" + this.date + ", maxHeartRate=" + this.maxHeartRate + ", minHeartRate=" + this.minHeartRate + ", averageHeartRate=" + this.averageHeartRate + ", restHeartRate=" + this.restHeartRate + ", metadata=" + this.metadata + ", timezone=" + this.timezone + ", sleepBaseAvgHeartRate=" + this.sleepBaseAvgHeartRate + ", walkingAvgHeartRate=" + this.walkingAvgHeartRate + ", modifiedTimestamp=" + this.modifiedTimestamp + ")";
    }
}
