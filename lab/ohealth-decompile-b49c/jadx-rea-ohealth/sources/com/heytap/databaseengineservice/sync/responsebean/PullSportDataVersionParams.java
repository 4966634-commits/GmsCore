package com.heytap.databaseengineservice.sync.responsebean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;

@Keep
/* loaded from: classes8.dex */
public class PullSportDataVersionParams {

    @SerializedName("modifiedTime")
    private long modifiedTime;

    public PullSportDataVersionParams(long j) {
        this.modifiedTime = j;
    }
}
