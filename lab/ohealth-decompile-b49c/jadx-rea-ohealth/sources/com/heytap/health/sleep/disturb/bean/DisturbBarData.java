package com.heytap.health.sleep.disturb.bean;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes11.dex */
public class DisturbBarData {
    private List<Integer> durations;
    private long timestamp;

    public DisturbBarData() {
    }

    public List<Integer> getDurations() {
        return this.durations;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setDurations(List<Integer> list) {
        this.durations = list;
    }

    public void setTimestamp(long j) {
        this.timestamp = j;
    }

    @NonNull
    public String toString() {
        return "DisturbBarData{timestamp=" + this.timestamp + ", durations=" + this.durations + AbstractJsonLexerKt.END_OBJ;
    }

    public DisturbBarData(long j, List<Integer> list) {
        this.timestamp = j;
        this.durations = list;
    }
}
