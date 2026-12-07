package com.heytap.databaseengineservice.sync.responsebean.physicalmental;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\t\n\u0002\b9\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010[\u001a\u00020\u0005H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u001a\u0010\u0016\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\u001a\u0010\u0019\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u0012R\u001a\u0010\u001c\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R\u001a\u0010\u001f\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0010\"\u0004\b!\u0010\u0012R\u001a\u0010\"\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010(\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0010\"\u0004\b*\u0010\u0012R\u001a\u0010+\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010%\"\u0004\b-\u0010'R\u001e\u0010.\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u00103\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001a\u00104\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0010\"\u0004\b6\u0010\u0012R\u001a\u00107\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0010\"\u0004\b9\u0010\u0012R\u001a\u0010:\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u0010\"\u0004\b<\u0010\u0012R\u001a\u0010=\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0010\"\u0004\b?\u0010\u0012R\u001a\u0010@\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0010\"\u0004\bB\u0010\u0012R\u001a\u0010C\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\u0010\"\u0004\bE\u0010\u0012R\u001a\u0010F\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\u0010\"\u0004\bH\u0010\u0012R\u001a\u0010I\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010\u0010\"\u0004\bK\u0010\u0012R\u001a\u0010L\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010\u0010\"\u0004\bN\u0010\u0012R\u001e\u0010O\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u00103\u001a\u0004\bP\u00100\"\u0004\bQ\u00102R\u001a\u0010R\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010\u0010\"\u0004\bT\u0010\u0012R\u001a\u0010U\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010\u0010\"\u0004\bW\u0010\u0012R\u001a\u0010X\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010%\"\u0004\bZ\u0010'¨\u0006\\"}, d2 = {"Lcom/heytap/databaseengineservice/sync/responsebean/physicalmental/PhysicalMentalStatPOJO;", "", "<init>", "()V", "dataClient", "", "getDataClient", "()Ljava/lang/String;", "setDataClient", "(Ljava/lang/String;)V", "clientModel", "getClientModel", "setClientModel", "date", "", "getDate", "()I", "setDate", "(I)V", "avgHrv", "getAvgHrv", "setAvgHrv", "minHrv", "getMinHrv", "setMinHrv", "maxHrv", "getMaxHrv", "setMaxHrv", "avgStress", "getAvgStress", "setAvgStress", "minStress", "getMinStress", "setMinStress", "minStressTimestamp", "", "getMinStressTimestamp", "()J", "setMinStressTimestamp", "(J)V", "maxStress", "getMaxStress", "setMaxStress", "maxStressTimestamp", "getMaxStressTimestamp", "setMaxStressTimestamp", "stressState", "getStressState", "()Ljava/lang/Integer;", "setStressState", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "baseLineLow", "getBaseLineLow", "setBaseLineLow", "baseLineMiddle", "getBaseLineMiddle", "setBaseLineMiddle", "baseLineHigh", "getBaseLineHigh", "setBaseLineHigh", "baseHrv", "getBaseHrv", "setBaseHrv", "avgSleepHrv", "getAvgSleepHrv", "setAvgSleepHrv", "minSleepHrv", "getMinSleepHrv", "setMinSleepHrv", "maxSleepHrv", "getMaxSleepHrv", "setMaxSleepHrv", "hrvReasonableRangeLow", "getHrvReasonableRangeLow", "setHrvReasonableRangeLow", "hrvReasonableRangeHigh", "getHrvReasonableRangeHigh", "setHrvReasonableRangeHigh", "avgRestingHeartRate", "getAvgRestingHeartRate", "setAvgRestingHeartRate", "stressReminder", "getStressReminder", "setStressReminder", "display", "getDisplay", "setDisplay", "modifiedTimestamp", "getModifiedTimestamp", "setModifiedTimestamp", "toString", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class PhysicalMentalStatPOJO {
    private int avgHrv;

    @Nullable
    private Integer avgRestingHeartRate;
    private int avgSleepHrv;
    private int avgStress;
    private int baseHrv;
    private int baseLineHigh;
    private int baseLineLow;
    private int baseLineMiddle;
    private int date;
    private int display;
    private int hrvReasonableRangeHigh;
    private int hrvReasonableRangeLow;
    private int maxHrv;
    private int maxSleepHrv;
    private int maxStress;
    private long maxStressTimestamp;
    private int minHrv;
    private int minSleepHrv;
    private int minStress;
    private long minStressTimestamp;
    private long modifiedTimestamp;
    private int stressReminder;

    @Nullable
    private Integer stressState;

    @NotNull
    private String dataClient = "";

    @NotNull
    private String clientModel = "";

    public final int getAvgHrv() {
        return this.avgHrv;
    }

    @Nullable
    public final Integer getAvgRestingHeartRate() {
        return this.avgRestingHeartRate;
    }

    public final int getAvgSleepHrv() {
        return this.avgSleepHrv;
    }

    public final int getAvgStress() {
        return this.avgStress;
    }

    public final int getBaseHrv() {
        return this.baseHrv;
    }

    public final int getBaseLineHigh() {
        return this.baseLineHigh;
    }

    public final int getBaseLineLow() {
        return this.baseLineLow;
    }

    public final int getBaseLineMiddle() {
        return this.baseLineMiddle;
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

    public final int getDisplay() {
        return this.display;
    }

    public final int getHrvReasonableRangeHigh() {
        return this.hrvReasonableRangeHigh;
    }

    public final int getHrvReasonableRangeLow() {
        return this.hrvReasonableRangeLow;
    }

    public final int getMaxHrv() {
        return this.maxHrv;
    }

    public final int getMaxSleepHrv() {
        return this.maxSleepHrv;
    }

    public final int getMaxStress() {
        return this.maxStress;
    }

    public final long getMaxStressTimestamp() {
        return this.maxStressTimestamp;
    }

    public final int getMinHrv() {
        return this.minHrv;
    }

    public final int getMinSleepHrv() {
        return this.minSleepHrv;
    }

    public final int getMinStress() {
        return this.minStress;
    }

    public final long getMinStressTimestamp() {
        return this.minStressTimestamp;
    }

    public final long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    public final int getStressReminder() {
        return this.stressReminder;
    }

    @Nullable
    public final Integer getStressState() {
        return this.stressState;
    }

    public final void setAvgHrv(int i) {
        this.avgHrv = i;
    }

    public final void setAvgRestingHeartRate(@Nullable Integer num) {
        this.avgRestingHeartRate = num;
    }

    public final void setAvgSleepHrv(int i) {
        this.avgSleepHrv = i;
    }

    public final void setAvgStress(int i) {
        this.avgStress = i;
    }

    public final void setBaseHrv(int i) {
        this.baseHrv = i;
    }

    public final void setBaseLineHigh(int i) {
        this.baseLineHigh = i;
    }

    public final void setBaseLineLow(int i) {
        this.baseLineLow = i;
    }

    public final void setBaseLineMiddle(int i) {
        this.baseLineMiddle = i;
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

    public final void setDisplay(int i) {
        this.display = i;
    }

    public final void setHrvReasonableRangeHigh(int i) {
        this.hrvReasonableRangeHigh = i;
    }

    public final void setHrvReasonableRangeLow(int i) {
        this.hrvReasonableRangeLow = i;
    }

    public final void setMaxHrv(int i) {
        this.maxHrv = i;
    }

    public final void setMaxSleepHrv(int i) {
        this.maxSleepHrv = i;
    }

    public final void setMaxStress(int i) {
        this.maxStress = i;
    }

    public final void setMaxStressTimestamp(long j) {
        this.maxStressTimestamp = j;
    }

    public final void setMinHrv(int i) {
        this.minHrv = i;
    }

    public final void setMinSleepHrv(int i) {
        this.minSleepHrv = i;
    }

    public final void setMinStress(int i) {
        this.minStress = i;
    }

    public final void setMinStressTimestamp(long j) {
        this.minStressTimestamp = j;
    }

    public final void setModifiedTimestamp(long j) {
        this.modifiedTimestamp = j;
    }

    public final void setStressReminder(int i) {
        this.stressReminder = i;
    }

    public final void setStressState(@Nullable Integer num) {
        this.stressState = num;
    }

    @NotNull
    public String toString() {
        return "PhysicalMentalStatPOJO(dataClient='" + this.dataClient + "', clientModel='" + this.clientModel + "', date=" + this.date + ", avgHrv=" + this.avgHrv + ", minHrv=" + this.minHrv + ", maxHrv=" + this.maxHrv + ", avgStress=" + this.avgStress + ", minStress=" + this.minStress + ", minStressTimestamp=" + this.minStressTimestamp + ", maxStress=" + this.maxStress + ", maxStressTimestamp=" + this.maxStressTimestamp + ", stressState=" + this.stressState + ", baseLineLow=" + this.baseLineLow + ", baseLineMiddle=" + this.baseLineMiddle + ", baseLineHigh=" + this.baseLineHigh + ", baseHrv=" + this.baseHrv + ", avgSleepHrv=" + this.avgSleepHrv + ", minSleepHrv=" + this.minSleepHrv + ", maxSleepHrv=" + this.maxSleepHrv + ", hrvReasonableRangeLow=" + this.hrvReasonableRangeLow + ", hrvReasonableRangeHigh=" + this.hrvReasonableRangeHigh + ", avgRestingHeartRate=" + this.avgRestingHeartRate + ", stressReminder=" + this.stressReminder + ", display=" + this.display + ", modifiedTimestamp=" + this.modifiedTimestamp + ")";
    }
}
