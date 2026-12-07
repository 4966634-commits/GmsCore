package com.heytap.databaseengineservice.sync.responsebean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;

@Keep
/* loaded from: classes8.dex */
public class PullSportHealthDataTimeParams {

    @SerializedName("endTimestamp")
    private long endTimestamp;

    @SerializedName("startTimestamp")
    private long startTimestamp;

    public PullSportHealthDataTimeParams(long j, long j2) {
        this.startTimestamp = j;
        this.endTimestamp = j2;
    }
}
