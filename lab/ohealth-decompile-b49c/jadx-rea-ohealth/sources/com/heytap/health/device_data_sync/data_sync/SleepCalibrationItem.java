package com.heytap.health.device_data_sync.data_sync;

import androidx.annotation.Keep;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes10.dex */
public class SleepCalibrationItem {
    private int calibrateType;
    private int endTimestamp;
    private int startTimestamp;
    private int status;

    public int getCalibrateType() {
        return this.calibrateType;
    }

    public int getEndTimestamp() {
        return this.endTimestamp;
    }

    public int getStartTimestamp() {
        return this.startTimestamp;
    }

    public int getStatus() {
        return this.status;
    }

    public void setCalibrateType(int i) {
        this.calibrateType = i;
    }

    public void setEndTimestamp(int i) {
        this.endTimestamp = i;
    }

    public void setStartTimestamp(int i) {
        this.startTimestamp = i;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public String toString() {
        return "SleepCalibrationItem{calibrateType=" + this.calibrateType + ", startTimestamp=" + this.startTimestamp + ", endTimestamp=" + this.endTimestamp + ", status=" + this.status + AbstractJsonLexerKt.END_OBJ;
    }
}
