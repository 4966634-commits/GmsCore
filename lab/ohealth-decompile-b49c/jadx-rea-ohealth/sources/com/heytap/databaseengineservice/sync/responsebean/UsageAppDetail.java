package com.heytap.databaseengineservice.sync.responsebean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;

@Keep
/* loaded from: classes8.dex */
public class UsageAppDetail {

    @SerializedName("startTime")
    long startTimestamp;

    @SerializedName("useTime")
    int useTime;

    public long getStartTimestamp() {
        return this.startTimestamp;
    }

    public int getUseTime() {
        return this.useTime;
    }

    public void setStartTimestamp(long j) {
        this.startTimestamp = j;
    }

    public void setUseTime(int i) {
        this.useTime = i;
    }
}
