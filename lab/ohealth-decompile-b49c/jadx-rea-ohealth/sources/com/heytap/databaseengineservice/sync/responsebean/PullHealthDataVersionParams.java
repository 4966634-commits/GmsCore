package com.heytap.databaseengineservice.sync.responsebean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;

@Keep
/* loaded from: classes8.dex */
public class PullHealthDataVersionParams {

    @SerializedName("modifiedTimestamp")
    private long modifiedTimestamp;

    public PullHealthDataVersionParams(long j) {
        this.modifiedTimestamp = j;
    }
}
