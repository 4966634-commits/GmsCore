package com.heytap.databaseengineservice.sync.responsebean.bloodsugar;

import androidx.annotation.Keep;
import com.heytap.databaseengine.apiv3.data.Element;
import com.oplus.aiunit.vision.h55;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b#\n\u0002\u0010\t\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010C\u001a\u00020\u0005H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR\u001a\u0010\u001f\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001bR\u001a\u0010\"\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0010\"\u0004\b$\u0010\u0012R\u001a\u0010%\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0010\"\u0004\b'\u0010\u0012R\u001a\u0010(\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0010\"\u0004\b*\u0010\u0012R\u001a\u0010+\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0010\"\u0004\b-\u0010\u0012R\u001a\u0010.\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0010\"\u0004\b0\u0010\u0012R\u001a\u00101\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0019\"\u0004\b3\u0010\u001bR\u001a\u00104\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0019\"\u0004\b6\u0010\u001bR\u001a\u00107\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0010\"\u0004\b9\u0010\u0012R\u001a\u0010:\u001a\u00020;X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001a\u0010@\u001a\u00020;X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010=\"\u0004\bB\u0010?¨\u0006D"}, d2 = {"Lcom/heytap/databaseengineservice/sync/responsebean/bloodsugar/BloodSugarStatPOJO;", "", "<init>", "()V", "dataClient", "", "getDataClient", "()Ljava/lang/String;", "setDataClient", "(Ljava/lang/String;)V", "clientModel", "getClientModel", "setClientModel", "date", "", "getDate", "()I", "setDate", "(I)V", "timezone", "getTimezone", "setTimezone", Element.ELEMENT_NAME_AVERAGE, "", "getAverage", "()D", "setAverage", "(D)V", "min", "getMin", "setMin", "max", "getMax", "setMax", "warningCounts", "getWarningCounts", "setWarningCounts", "highCounts", "getHighCounts", "setHighCounts", "normalCounts", "getNormalCounts", "setNormalCounts", "lowCounts", "getLowCounts", "setLowCounts", "normalPercent", "getNormalPercent", "setNormalPercent", "lowThreshold", "getLowThreshold", "setLowThreshold", "highThreshold", "getHighThreshold", "setHighThreshold", "goalAchieved", "getGoalAchieved", "setGoalAchieved", "deviceActiveTime", "", "getDeviceActiveTime", "()J", "setDeviceActiveTime", "(J)V", "modifiedTimestamp", "getModifiedTimestamp", "setModifiedTimestamp", "toString", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class BloodSugarStatPOJO {
    private double average;
    private int date;
    private long deviceActiveTime;
    private int goalAchieved;
    private int highCounts;
    private double highThreshold;
    private int lowCounts;
    private double lowThreshold;
    private double max;
    private double min;
    private long modifiedTimestamp;
    private int normalCounts;
    private int normalPercent;

    @NotNull
    private String timezone;
    private int warningCounts;

    @NotNull
    private String dataClient = "";

    @NotNull
    private String clientModel = "";

    public BloodSugarStatPOJO() {
        String strS = h55.s(null);
        Intrinsics.checkNotNullExpressionValue(strS, "getTimeZone(...)");
        this.timezone = strS;
    }

    public final double getAverage() {
        return this.average;
    }

    @NotNull
    public final String getClientModel() {
        return this.clientModel;
    }

    @NotNull
    public final String getDataClient() {
        return this.dataClient;
    }

    public final int getDate() {
        return this.date;
    }

    public final long getDeviceActiveTime() {
        return this.deviceActiveTime;
    }

    public final int getGoalAchieved() {
        return this.goalAchieved;
    }

    public final int getHighCounts() {
        return this.highCounts;
    }

    public final double getHighThreshold() {
        return this.highThreshold;
    }

    public final int getLowCounts() {
        return this.lowCounts;
    }

    public final double getLowThreshold() {
        return this.lowThreshold;
    }

    public final double getMax() {
        return this.max;
    }

    public final double getMin() {
        return this.min;
    }

    public final long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    public final int getNormalCounts() {
        return this.normalCounts;
    }

    public final int getNormalPercent() {
        return this.normalPercent;
    }

    @NotNull
    public final String getTimezone() {
        return this.timezone;
    }

    public final int getWarningCounts() {
        return this.warningCounts;
    }

    public final void setAverage(double d) {
        this.average = d;
    }

    public final void setClientModel(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.clientModel = str;
    }

    public final void setDataClient(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dataClient = str;
    }

    public final void setDate(int i) {
        this.date = i;
    }

    public final void setDeviceActiveTime(long j) {
        this.deviceActiveTime = j;
    }

    public final void setGoalAchieved(int i) {
        this.goalAchieved = i;
    }

    public final void setHighCounts(int i) {
        this.highCounts = i;
    }

    public final void setHighThreshold(double d) {
        this.highThreshold = d;
    }

    public final void setLowCounts(int i) {
        this.lowCounts = i;
    }

    public final void setLowThreshold(double d) {
        this.lowThreshold = d;
    }

    public final void setMax(double d) {
        this.max = d;
    }

    public final void setMin(double d) {
        this.min = d;
    }

    public final void setModifiedTimestamp(long j) {
        this.modifiedTimestamp = j;
    }

    public final void setNormalCounts(int i) {
        this.normalCounts = i;
    }

    public final void setNormalPercent(int i) {
        this.normalPercent = i;
    }

    public final void setTimezone(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.timezone = str;
    }

    public final void setWarningCounts(int i) {
        this.warningCounts = i;
    }

    @NotNull
    public String toString() {
        return "BloodSugarStatPOJO(dataClient='" + this.dataClient + "', clientModel='" + this.clientModel + "', date=" + this.date + ", timezone='" + this.timezone + "', average=" + this.average + ", min=" + this.min + ", max=" + this.max + ", warningCounts=" + this.warningCounts + ", highCounts=" + this.highCounts + ", normalCounts=" + this.normalCounts + ", lowCounts=" + this.lowCounts + ", normalPercent=" + this.normalPercent + ", lowThreshold=" + this.lowThreshold + ", highThreshold=" + this.highThreshold + ", goalAchieved=" + this.goalAchieved + ", deviceActiveTime=" + this.deviceActiveTime + ", modifiedTimestamp=" + this.modifiedTimestamp + ")";
    }
}
