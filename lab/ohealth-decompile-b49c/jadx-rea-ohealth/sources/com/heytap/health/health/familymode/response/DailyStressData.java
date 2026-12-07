package com.heytap.health.health.familymode.response;

import androidx.annotation.Keep;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes10.dex */
public class DailyStressData {
    private int maxStress;
    private int minStress;
    private double stressBalance;

    public int getMaxStress() {
        return this.maxStress;
    }

    public int getMinStress() {
        return this.minStress;
    }

    public double getStressBalance() {
        return this.stressBalance;
    }

    public String toString() {
        return "DailyStressData{minStress=" + this.minStress + ", maxStress=" + this.maxStress + ", stressBalance=" + this.stressBalance + AbstractJsonLexerKt.END_OBJ;
    }
}
