package com.heytap.databaseengineservice.sync.responsebean;

import androidx.annotation.Keep;

@Keep
/* loaded from: classes8.dex */
public class HrvCloudData {
    private String clientDataId;
    private long dataCreatedTimestamp;
    private String deviceUniqueId;
    private int display;
    private long endTimestamp;
    private int heartRateVarValue;
    private String metadata;
    private long modifiedTimestamp;
    private long startTimestamp;
    private int updated;

    public String getClientDataId() {
        return this.clientDataId;
    }

    public long getDataCreatedTimestamp() {
        return this.dataCreatedTimestamp;
    }

    public String getDeviceUniqueId() {
        return this.deviceUniqueId;
    }

    public int getDisplay() {
        return this.display;
    }

    public long getEndTimestamp() {
        return this.endTimestamp;
    }

    public int getHeartRateVarValue() {
        return this.heartRateVarValue;
    }

    public String getMetadata() {
        return this.metadata;
    }

    public long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    public long getStartTimestamp() {
        return this.startTimestamp;
    }

    public int getUpdated() {
        return this.updated;
    }

    public void setClientDataId(String str) {
        this.clientDataId = str;
    }

    public void setDataCreatedTimestamp(long j) {
        this.dataCreatedTimestamp = j;
    }

    public void setDeviceUniqueId(String str) {
        this.deviceUniqueId = str;
    }

    public void setDisplay(int i) {
        this.display = i;
    }

    public void setEndTimestamp(long j) {
        this.endTimestamp = j;
    }

    public void setHeartRateVarValue(int i) {
        this.heartRateVarValue = i;
    }

    public void setMetadata(String str) {
        this.metadata = str;
    }

    public void setModifiedTimestamp(long j) {
        this.modifiedTimestamp = j;
    }

    public void setStartTimestamp(long j) {
        this.startTimestamp = j;
    }

    public void setUpdated(int i) {
        this.updated = i;
    }
}
