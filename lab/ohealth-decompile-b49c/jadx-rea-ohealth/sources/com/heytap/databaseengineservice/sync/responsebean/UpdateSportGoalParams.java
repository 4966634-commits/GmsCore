package com.heytap.databaseengineservice.sync.responsebean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;

@Keep
/* loaded from: classes8.dex */
public class UpdateSportGoalParams {

    @SerializedName("endTime")
    private long endTime;

    @SerializedName("goalStr")
    private String goalStr;

    @SerializedName("goalType")
    private int goalType;

    @SerializedName("modifiedTime")
    private long modifiedTime;

    @SerializedName("startTime")
    private long startTime;

    public UpdateSportGoalParams(int i, String str, long j, long j2, long j3) {
        this.goalType = i;
        this.goalStr = str;
        this.startTime = j;
        this.endTime = j2;
        this.modifiedTime = j3;
    }
}
