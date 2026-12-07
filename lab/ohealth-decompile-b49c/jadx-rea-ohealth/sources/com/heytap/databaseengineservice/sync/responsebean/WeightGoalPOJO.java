package com.heytap.databaseengineservice.sync.responsebean;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0018\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u00101\u001a\u00020\u0014H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001eR\u001a\u0010\"\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001a\u0010%\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001c\"\u0004\b'\u0010\u001eR\u001a\u0010(\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0007\"\u0004\b*\u0010\tR\u001a\u0010+\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u001c\"\u0004\b-\u0010\u001eR\u001a\u0010.\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u001c\"\u0004\b0\u0010\u001e¨\u00062"}, d2 = {"Lcom/heytap/databaseengineservice/sync/responsebean/WeightGoalPOJO;", "", "<init>", "()V", "latestWeightTimestamp", "", "getLatestWeightTimestamp", "()J", "setLatestWeightTimestamp", "(J)V", "actualEndDate", "getActualEndDate", "setActualEndDate", "createdAt", "getCreatedAt", "setCreatedAt", "modifiedTime", "getModifiedTime", "setModifiedTime", "userTagId", "", "getUserTagId", "()Ljava/lang/String;", "setUserTagId", "(Ljava/lang/String;)V", "targetState", "", "getTargetState", "()I", "setTargetState", "(I)V", "targetWeight", "getTargetWeight", "setTargetWeight", "effectiveDate", "getEffectiveDate", "setEffectiveDate", "initialWeight", "getInitialWeight", "setInitialWeight", "expectedAchieveDate", "getExpectedAchieveDate", "setExpectedAchieveDate", "goalDirection", "getGoalDirection", "setGoalDirection", "latestWeight", "getLatestWeight", "setLatestWeight", "toString", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class WeightGoalPOJO {
    private long actualEndDate;
    private long createdAt;
    private long effectiveDate;
    private long expectedAchieveDate;
    private int goalDirection;
    private int initialWeight;
    private int latestWeight;
    private long latestWeightTimestamp;
    private long modifiedTime;
    private int targetState;
    private int targetWeight;

    @NotNull
    private String userTagId = "";

    public final long getActualEndDate() {
        return this.actualEndDate;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final long getEffectiveDate() {
        return this.effectiveDate;
    }

    public final long getExpectedAchieveDate() {
        return this.expectedAchieveDate;
    }

    public final int getGoalDirection() {
        return this.goalDirection;
    }

    public final int getInitialWeight() {
        return this.initialWeight;
    }

    public final int getLatestWeight() {
        return this.latestWeight;
    }

    public final long getLatestWeightTimestamp() {
        return this.latestWeightTimestamp;
    }

    public final long getModifiedTime() {
        return this.modifiedTime;
    }

    public final int getTargetState() {
        return this.targetState;
    }

    public final int getTargetWeight() {
        return this.targetWeight;
    }

    @NotNull
    public final String getUserTagId() {
        return this.userTagId;
    }

    public final void setActualEndDate(long j) {
        this.actualEndDate = j;
    }

    public final void setCreatedAt(long j) {
        this.createdAt = j;
    }

    public final void setEffectiveDate(long j) {
        this.effectiveDate = j;
    }

    public final void setExpectedAchieveDate(long j) {
        this.expectedAchieveDate = j;
    }

    public final void setGoalDirection(int i) {
        this.goalDirection = i;
    }

    public final void setInitialWeight(int i) {
        this.initialWeight = i;
    }

    public final void setLatestWeight(int i) {
        this.latestWeight = i;
    }

    public final void setLatestWeightTimestamp(long j) {
        this.latestWeightTimestamp = j;
    }

    public final void setModifiedTime(long j) {
        this.modifiedTime = j;
    }

    public final void setTargetState(int i) {
        this.targetState = i;
    }

    public final void setTargetWeight(int i) {
        this.targetWeight = i;
    }

    public final void setUserTagId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.userTagId = str;
    }

    @NotNull
    public String toString() {
        return "WeightGoalPOJO(latestWeightTimestamp=" + this.latestWeightTimestamp + ", actualEndDate=" + this.actualEndDate + ", createdAt=" + this.createdAt + ", modifiedTime=" + this.modifiedTime + ", userTagId='" + this.userTagId + "', targetState=" + this.targetState + ", targetWeight=" + this.targetWeight + ", effectiveDate=" + this.effectiveDate + ", initialWeight=" + this.initialWeight + ", expectedAchieveDate=" + this.expectedAchieveDate + ", goalDirection=" + this.goalDirection + ", latestWeight=" + this.latestWeight + ")";
    }
}
