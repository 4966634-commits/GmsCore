package com.heytap.databaseengineservice.sync.responsebean;

import androidx.annotation.Keep;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u001e\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010,\u001a\u00020\u0005H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0014\u0010\u000e\u001a\u00020\u000fX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000fX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u000fX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u000fX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0014\u0010\u0018\u001a\u00020\u000fX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0014\u0010\u001a\u001a\u00020\u000fX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011R\u0014\u0010\u001c\u001a\u00020\u000fX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0011R\u0015\u0010\u001e\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0015\u0010\"\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010!\u001a\u0004\b#\u0010 R\u0013\u0010$\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0007R\u0014\u0010&\u001a\u00020\u000fX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0011R\u0014\u0010(\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u000bR\u0014\u0010*\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u000b¨\u0006-"}, d2 = {"Lcom/heytap/databaseengineservice/sync/responsebean/SleepStatPOJO;", "", "<init>", "()V", "deviceUniqueId", "", "getDeviceUniqueId", "()Ljava/lang/String;", "date", "", "getDate", "()I", "timezone", "getTimezone", "fallAsleep", "", "getFallAsleep", "()J", "sleepOut", "getSleepOut", "totalSleepTime", "getTotalSleepTime", "totalDeepSleepTime", "getTotalDeepSleepTime", "totalLightlySleepTime", "getTotalLightlySleepTime", "totalRemTime", "getTotalRemTime", "totalWakeUpTime", "getTotalWakeUpTime", "sleepScore", "getSleepScore", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "checkedSleepScore", "getCheckedSleepScore", "metadata", "getMetadata", "modifiedTimestamp", "getModifiedTimestamp", "updated", "getUpdated", "display", "getDisplay", "toString", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class SleepStatPOJO {

    @Nullable
    private final Integer checkedSleepScore;
    private final int date;

    @NotNull
    private final String deviceUniqueId = "";
    private final int display;
    private final long fallAsleep;

    @Nullable
    private final String metadata;
    private final long modifiedTimestamp;
    private final long sleepOut;

    @Nullable
    private final Integer sleepScore;

    @Nullable
    private final String timezone;
    private final long totalDeepSleepTime;
    private final long totalLightlySleepTime;
    private final long totalRemTime;
    private final long totalSleepTime;
    private final long totalWakeUpTime;
    private final int updated;

    @Nullable
    public final Integer getCheckedSleepScore() {
        return this.checkedSleepScore;
    }

    public final int getDate() {
        return this.date;
    }

    @NotNull
    public final String getDeviceUniqueId() {
        return this.deviceUniqueId;
    }

    public final int getDisplay() {
        return this.display;
    }

    public final long getFallAsleep() {
        return this.fallAsleep;
    }

    @Nullable
    public final String getMetadata() {
        return this.metadata;
    }

    public final long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    public final long getSleepOut() {
        return this.sleepOut;
    }

    @Nullable
    public final Integer getSleepScore() {
        return this.sleepScore;
    }

    @Nullable
    public final String getTimezone() {
        return this.timezone;
    }

    public final long getTotalDeepSleepTime() {
        return this.totalDeepSleepTime;
    }

    public final long getTotalLightlySleepTime() {
        return this.totalLightlySleepTime;
    }

    public final long getTotalRemTime() {
        return this.totalRemTime;
    }

    public final long getTotalSleepTime() {
        return this.totalSleepTime;
    }

    public final long getTotalWakeUpTime() {
        return this.totalWakeUpTime;
    }

    public final int getUpdated() {
        return this.updated;
    }

    @NotNull
    public String toString() {
        return "SleepStatPOJO(deviceUniqueId='" + this.deviceUniqueId + "', date=" + this.date + ", timezone=" + this.timezone + ", fallAsleep=" + this.fallAsleep + ", sleepOut=" + this.sleepOut + ", totalSleepTime=" + this.totalSleepTime + ", totalDeepSleepTime=" + this.totalDeepSleepTime + ", totalLightlySleepTime=" + this.totalLightlySleepTime + ", totalRemTime=" + this.totalRemTime + ", totalWakeUpTime=" + this.totalWakeUpTime + ", sleepScore=" + this.sleepScore + ", checkedSleepScore=" + this.checkedSleepScore + ", metadata=" + this.metadata + ", modifiedTimestamp=" + this.modifiedTimestamp + ", updated=" + this.updated + ", display=" + this.display + ")";
    }
}
