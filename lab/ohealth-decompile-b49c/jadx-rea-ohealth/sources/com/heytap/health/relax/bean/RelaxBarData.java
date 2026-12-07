package com.heytap.health.relax.bean;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes11.dex */
public class RelaxBarData {
    private long breath;
    private long meditation;
    private long timestamp;

    public RelaxBarData(long j, long j2, long j3) {
        this.timestamp = j;
        this.meditation = j2;
        this.breath = j3;
    }

    public long getBreath() {
        return this.breath;
    }

    public long getMeditation() {
        return this.meditation;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public long getTotalDuration() {
        return this.meditation + this.breath;
    }

    public boolean isEmptyData() {
        return this.meditation == 0 && this.breath == 0;
    }

    public void setBreath(long j) {
        this.breath = j;
    }

    public void setMeditation(long j) {
        this.meditation = j;
    }

    public void setTimestamp(long j) {
        this.timestamp = j;
    }

    @NonNull
    public String toString() {
        return "RelaxBarData{timestamp=" + this.timestamp + ", meditation=" + this.meditation + ", breath=" + this.breath + AbstractJsonLexerKt.END_OBJ;
    }
}
