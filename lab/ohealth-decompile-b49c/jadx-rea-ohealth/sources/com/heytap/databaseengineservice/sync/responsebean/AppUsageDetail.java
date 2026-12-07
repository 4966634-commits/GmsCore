package com.heytap.databaseengineservice.sync.responsebean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@Keep
/* loaded from: classes8.dex */
public class AppUsageDetail {

    @SerializedName("date")
    int date;

    @SerializedName("details")
    List<PackageDetail> details;

    @SerializedName("deviceUniqueId")
    String deviceUniqueId;

    @SerializedName("startTimestamp")
    long startTimestamp;

    public int getDate() {
        return this.date;
    }

    public List<PackageDetail> getDetails() {
        return this.details;
    }

    public String getDeviceUniqueId() {
        return this.deviceUniqueId;
    }

    public long getStartTimestamp() {
        return this.startTimestamp;
    }

    public void setDate(int i) {
        this.date = i;
    }

    public void setDetails(List<PackageDetail> list) {
        this.details = list;
    }

    public void setDeviceUniqueId(String str) {
        this.deviceUniqueId = str;
    }

    public void setStartTimestamp(long j) {
        this.startTimestamp = j;
    }
}
