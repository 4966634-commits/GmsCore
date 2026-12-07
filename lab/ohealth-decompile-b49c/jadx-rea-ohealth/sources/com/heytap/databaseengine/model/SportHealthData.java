package com.heytap.databaseengine.model;

import androidx.annotation.Keep;

@Keep
/* loaded from: classes8.dex */
public abstract class SportHealthData {
    public int getDate() {
        return 20190101;
    }

    public String getDeviceUniqueId() {
        return "";
    }

    public long getEndTimestamp() {
        return 0L;
    }

    public String getSsoid() {
        return "";
    }

    public long getStartTimestamp() {
        return 0L;
    }

    public abstract String toString();
}
