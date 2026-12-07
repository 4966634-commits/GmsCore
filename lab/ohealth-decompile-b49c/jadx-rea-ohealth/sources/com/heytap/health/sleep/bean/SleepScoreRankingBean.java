package com.heytap.health.sleep.bean;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0016\u001a\u00020\u0011H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/sleep/bean/SleepScoreRankingBean;", "", "<init>", "()V", "ageGroup", "", "getAgeGroup", "()I", "setAgeGroup", "(I)V", "ageRangeMin", "getAgeRangeMin", "setAgeRangeMin", "ageRangeMax", "getAgeRangeMax", "setAgeRangeMax", "scoreDistinct", "", "getScoreDistinct", "()Ljava/lang/String;", "setScoreDistinct", "(Ljava/lang/String;)V", "toString", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SleepScoreRankingBean {
    public static final int $stable = 8;
    private int ageGroup;
    private int ageRangeMax;
    private int ageRangeMin;

    @NotNull
    private String scoreDistinct = "";

    public final int getAgeGroup() {
        return this.ageGroup;
    }

    public final int getAgeRangeMax() {
        return this.ageRangeMax;
    }

    public final int getAgeRangeMin() {
        return this.ageRangeMin;
    }

    @NotNull
    public final String getScoreDistinct() {
        return this.scoreDistinct;
    }

    public final void setAgeGroup(int i) {
        this.ageGroup = i;
    }

    public final void setAgeRangeMax(int i) {
        this.ageRangeMax = i;
    }

    public final void setAgeRangeMin(int i) {
        this.ageRangeMin = i;
    }

    public final void setScoreDistinct(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.scoreDistinct = str;
    }

    @NotNull
    public String toString() {
        return "SleepScoreRankingBean(ageGroup=" + this.ageGroup + ", ageRangeMin=" + this.ageRangeMin + ", ageRangeMax=" + this.ageRangeMax + ", scoreDistinct='" + this.scoreDistinct + "')";
    }
}
