package com.heytap.databaseengineservice.sync.responsebean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@Keep
/* loaded from: classes8.dex */
public class AppUsageStat {

    @SerializedName("date")
    int date;

    @SerializedName("deviceUniqueId")
    String deviceUniqueId;

    @SerializedName("stats")
    List<PackageStat> stats;

    public int getDate() {
        return this.date;
    }

    public String getDeviceUniqueId() {
        return this.deviceUniqueId;
    }

    public List<PackageStat> getStats() {
        return this.stats;
    }

    public void setDate(int i) {
        this.date = i;
    }

    public void setDeviceUniqueId(String str) {
        this.deviceUniqueId = str;
    }

    public void setStats(List<PackageStat> list) {
        this.stats = list;
    }
}
