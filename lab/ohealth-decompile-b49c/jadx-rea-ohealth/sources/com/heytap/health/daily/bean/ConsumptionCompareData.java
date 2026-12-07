package com.heytap.health.daily.bean;

import android.text.format.DateFormat;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010%\u001a\u00020&H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\u000fR\u001a\u0010\"\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\r\"\u0004\b$\u0010\u000f¨\u0006'"}, d2 = {"Lcom/heytap/health/daily/bean/ConsumptionCompareData;", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "<init>", "()V", "monthAverageCalorie", "", "getMonthAverageCalorie", "()D", "setMonthAverageCalorie", "(D)V", "totalValidDays", "", "getTotalValidDays", "()I", "setTotalValidDays", "(I)V", "calorie", "getCalorie", "setCalorie", "monthTotalCalorie", "getMonthTotalCalorie", "setMonthTotalCalorie", "calorieGoal", "getCalorieGoal", "setCalorieGoal", "duration", "", "getDuration", "()J", "setDuration", "(J)V", "reachGoalDays", "getReachGoalDays", "setReachGoalDays", "monthTotalValidDays", "getMonthTotalValidDays", "setMonthTotalValidDays", "toString", "", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ConsumptionCompareData extends TimeStampedData {
    private double calorie;
    private int calorieGoal = -1;
    private long duration = -1;
    private double monthAverageCalorie;
    private double monthTotalCalorie;
    private int monthTotalValidDays;
    private int reachGoalDays;
    private int totalValidDays;

    public final double getCalorie() {
        return this.calorie;
    }

    public final int getCalorieGoal() {
        return this.calorieGoal;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final double getMonthAverageCalorie() {
        return this.monthAverageCalorie;
    }

    public final double getMonthTotalCalorie() {
        return this.monthTotalCalorie;
    }

    public final int getMonthTotalValidDays() {
        return this.monthTotalValidDays;
    }

    public final int getReachGoalDays() {
        return this.reachGoalDays;
    }

    public final int getTotalValidDays() {
        return this.totalValidDays;
    }

    public final void setCalorie(double d) {
        this.calorie = d;
    }

    public final void setCalorieGoal(int i) {
        this.calorieGoal = i;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setMonthAverageCalorie(double d) {
        this.monthAverageCalorie = d;
    }

    public final void setMonthTotalCalorie(double d) {
        this.monthTotalCalorie = d;
    }

    public final void setMonthTotalValidDays(int i) {
        this.monthTotalValidDays = i;
    }

    public final void setReachGoalDays(int i) {
        this.reachGoalDays = i;
    }

    public final void setTotalValidDays(int i) {
        this.totalValidDays = i;
    }

    @Override // com.heytap.health.core.widget.charts.data.TimeStampedData
    @NotNull
    public String toString() {
        long j = this.timestamp;
        CharSequence charSequence = DateFormat.format("yyyy/MM/dd:HH:mm:ss", j);
        return "ConsumptionCompareData{timestamp=" + j + "/" + ((Object) charSequence) + ", calorie=" + this.calorie + ", calorieGoal=" + this.calorieGoal + ", reachGoalDays=" + this.reachGoalDays + ", totalValidDays=" + this.totalValidDays + ", monthAverageCalorie=" + this.monthAverageCalorie + ", monthTotalCalorie=" + this.monthTotalCalorie + ", monthTotalValidDays=" + this.monthTotalValidDays + "}" + super.toString();
    }
}
