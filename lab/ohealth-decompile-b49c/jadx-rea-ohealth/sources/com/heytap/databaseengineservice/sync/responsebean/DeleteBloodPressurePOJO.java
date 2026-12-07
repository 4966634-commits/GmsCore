package com.heytap.databaseengineservice.sync.responsebean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;

@Keep
/* loaded from: classes8.dex */
public class DeleteBloodPressurePOJO {

    @SerializedName("deviceUniqueId")
    private String deviceUniqueId;

    @SerializedName("measureTimestamp")
    private long measureTimestamp;

    public DeleteBloodPressurePOJO(String str, long j) {
        this.deviceUniqueId = str;
        this.measureTimestamp = j;
    }
}
