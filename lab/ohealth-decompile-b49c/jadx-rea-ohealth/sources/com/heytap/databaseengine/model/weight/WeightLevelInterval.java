package com.heytap.databaseengine.model.weight;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes8.dex */
public class WeightLevelInterval implements Serializable {

    @SerializedName("endValue")
    private double endValue;

    @SerializedName("levelIntervalName")
    private String levelIntervalName;

    @SerializedName("startValue")
    private double startValue;

    public double getEndValue() {
        return this.endValue;
    }

    public String getLevelIntervalName() {
        return this.levelIntervalName;
    }

    public double getStartValue() {
        return this.startValue;
    }

    public void setEndValue(double d) {
        this.endValue = d;
    }

    public void setLevelIntervalName(String str) {
        this.levelIntervalName = str;
    }

    public void setStartValue(double d) {
        this.startValue = d;
    }

    public String toString() {
        return "WeightLevelInterval{levelIntervalName='" + this.levelIntervalName + "', startValue=" + this.startValue + ", endValue=" + this.endValue + AbstractJsonLexerKt.END_OBJ;
    }
}
