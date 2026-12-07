package com.heytap.health.health.familymode.response;

import androidx.annotation.Keep;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes10.dex */
public class DailySleepData {
    private int averageSleepBloodOxygen;
    private int maxSleepTime;
    private int minSleepTime;
    private int sleepScore;
    private int snoreRiskLevel;
    private long totalSleepTime;

    public int getAverageSleepBloodOxygen() {
        return this.averageSleepBloodOxygen;
    }

    public int getMaxSleepTime() {
        return this.maxSleepTime;
    }

    public int getMinSleepTime() {
        return this.minSleepTime;
    }

    public int getSleepScore() {
        return this.sleepScore;
    }

    public int getSnoreRiskLevel() {
        return this.snoreRiskLevel;
    }

    public long getTotalSleepTime() {
        return this.totalSleepTime;
    }

    public String toString() {
        return "DailySleepData{totalSleepTime=" + this.totalSleepTime + ", minSleepTime=" + this.minSleepTime + ", maxSleepTime=" + this.maxSleepTime + ", sleepScore=" + this.sleepScore + ", snoreRiskLevel=" + this.snoreRiskLevel + ", averageSleepBloodOxygen=" + this.averageSleepBloodOxygen + AbstractJsonLexerKt.END_OBJ;
    }
}
