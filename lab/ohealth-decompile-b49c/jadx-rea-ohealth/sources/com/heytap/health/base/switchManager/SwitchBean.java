package com.heytap.health.base.switchManager;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;

@Keep
/* loaded from: classes8.dex */
public class SwitchBean {
    private String config;
    private long endTimestamp;
    private int switchStatus;
    private long validTimestamp;

    public String getConfig() {
        return this.config;
    }

    public long getEndTimestamp() {
        return this.endTimestamp;
    }

    public int getSwitchStatus() {
        return this.switchStatus;
    }

    public long getValidTimestamp() {
        return this.validTimestamp;
    }

    public void setConfig(String str) {
        this.config = str;
    }

    public void setEndTimestamp(long j) {
        this.endTimestamp = j;
    }

    public void setSwitchStatus(int i) {
        this.switchStatus = i;
    }

    public void setValidTimestamp(long j) {
        this.validTimestamp = j;
    }

    @NonNull
    public String toString() {
        return "SwitchBean = { switchStatus=" + this.switchStatus + " config=" + this.config + " validTimestamp=" + this.validTimestamp + " endTimestamp=" + this.endTimestamp + "}";
    }
}
