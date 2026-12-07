package com.heytap.health.core.widget.charts.data;

import java.util.Objects;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes10.dex */
public class HeartRateLineData {
    private int count;
    private long timestamp;

    public HeartRateLineData() {
    }

    public boolean deepEquals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HeartRateLineData)) {
            return false;
        }
        HeartRateLineData heartRateLineData = (HeartRateLineData) obj;
        return this.timestamp == heartRateLineData.timestamp && this.count == heartRateLineData.count;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HeartRateLineData) && this.timestamp == ((HeartRateLineData) obj).timestamp;
    }

    public int getCount() {
        return this.count;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.timestamp));
    }

    public void setCount(int i) {
        this.count = i;
    }

    public void setTimestamp(long j) {
        this.timestamp = j;
    }

    public String toString() {
        return "HeartRateLineData{timestamp=" + this.timestamp + ", count=" + this.count + AbstractJsonLexerKt.END_OBJ;
    }

    public HeartRateLineData(long j, int i) {
        this.timestamp = j;
        this.count = i;
    }
}
