package com.heytap.databaseengineservice.sync.responsebean.physicalmental;

import androidx.annotation.Keep;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b5\n\u0002\u0010\t\n\u0002\b-\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010p\u001a\u00020\u0005H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u001a\u0010\u0016\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\u001a\u0010\u0019\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u0012R\u001a\u0010\u001c\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R\u001a\u0010\u001f\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0010\"\u0004\b!\u0010\u0012R\u001a\u0010\"\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0010\"\u0004\b$\u0010\u0012R\u001a\u0010%\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0010\"\u0004\b'\u0010\u0012R\u001a\u0010(\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0010\"\u0004\b*\u0010\u0012R\u001a\u0010+\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0010\"\u0004\b-\u0010\u0012R\u001a\u0010.\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0010\"\u0004\b0\u0010\u0012R\u001a\u00101\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0010\"\u0004\b3\u0010\u0012R\u001a\u00104\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0010\"\u0004\b6\u0010\u0012R\u001a\u00107\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0010\"\u0004\b9\u0010\u0012R\u001a\u0010:\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u0010\"\u0004\b<\u0010\u0012R\u001a\u0010=\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0010\"\u0004\b?\u0010\u0012R\u001a\u0010@\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0010\"\u0004\bB\u0010\u0012R\u001a\u0010C\u001a\u00020DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u001e\u0010I\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010N\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001e\u0010O\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010N\u001a\u0004\bP\u0010K\"\u0004\bQ\u0010MR\u001e\u0010R\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010N\u001a\u0004\bS\u0010K\"\u0004\bT\u0010MR\u001e\u0010U\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010N\u001a\u0004\bV\u0010K\"\u0004\bW\u0010MR\u001e\u0010X\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010N\u001a\u0004\bY\u0010K\"\u0004\bZ\u0010MR\u001e\u0010[\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010N\u001a\u0004\b\\\u0010K\"\u0004\b]\u0010MR\u001e\u0010^\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010N\u001a\u0004\b_\u0010K\"\u0004\b`\u0010MR\u001e\u0010a\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010N\u001a\u0004\bb\u0010K\"\u0004\bc\u0010MR\u001e\u0010d\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010N\u001a\u0004\be\u0010K\"\u0004\bf\u0010MR\u001e\u0010g\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010N\u001a\u0004\bh\u0010K\"\u0004\bi\u0010MR\u001e\u0010j\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010N\u001a\u0004\bk\u0010K\"\u0004\bl\u0010MR\u001c\u0010m\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u0010\u0007\"\u0004\bo\u0010\t¨\u0006q"}, d2 = {"Lcom/heytap/databaseengineservice/sync/responsebean/physicalmental/PhysicalMentalAchievementPOJO;", "", "<init>", "()V", "dataClient", "", "getDataClient", "()Ljava/lang/String;", "setDataClient", "(Ljava/lang/String;)V", "clientModel", "getClientModel", "setClientModel", "date", "", "getDate", "()I", "setDate", "(I)V", DBPhysicalMentalAchievement.LEVEL, "getLevel", "setLevel", "progress", "getProgress", "setProgress", "physicalMentalAvg", "getPhysicalMentalAvg", "setPhysicalMentalAvg", "statusLevel", "getStatusLevel", "setStatusLevel", "vitalityAvg", "getVitalityAvg", "setVitalityAvg", "vitalityGoal", "getVitalityGoal", "setVitalityGoal", "step", "getStep", "setStep", "stepGoal", "getStepGoal", "setStepGoal", "activityCount", "getActivityCount", "setActivityCount", "activityCountGoal", "getActivityCountGoal", "setActivityCountGoal", "sleepDuration", "getSleepDuration", "setSleepDuration", "sleepDurationGoalMin", "getSleepDurationGoalMin", "setSleepDurationGoalMin", "sleepDurationGoalMax", "getSleepDurationGoalMax", "setSleepDurationGoalMax", "relaxDuration", "getRelaxDuration", "setRelaxDuration", "relaxDurationGoal", "getRelaxDurationGoal", "setRelaxDurationGoal", "display", "getDisplay", "setDisplay", "modifiedTimestamp", "", "getModifiedTimestamp", "()J", "setModifiedTimestamp", "(J)V", "statsVersion", "getStatsVersion", "()Ljava/lang/Integer;", "setStatsVersion", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "shouldSkipToday", "getShouldSkipToday", "setShouldSkipToday", "todaySkipReason", "getTodaySkipReason", "setTodaySkipReason", DBPhysicalMentalAchievement.SUNSHINE, "getSunshine", "setSunshine", "sunshineGoal", "getSunshineGoal", "setSunshineGoal", "regularBedtime", "getRegularBedtime", "setRegularBedtime", "regularBedtimeGoal", "getRegularBedtimeGoal", "setRegularBedtimeGoal", DBPhysicalMentalAchievement.EXERCISE, "getExercise", "setExercise", "exerciseGoal", "getExerciseGoal", "setExerciseGoal", "calorie", "getCalorie", "setCalorie", "calorieGoal", "getCalorieGoal", "setCalorieGoal", "targetItemDisplayConfig", "getTargetItemDisplayConfig", "setTargetItemDisplayConfig", "toString", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class PhysicalMentalAchievementPOJO {
    private int activityCount;
    private int activityCountGoal;

    @Nullable
    private Integer calorie;

    @Nullable
    private Integer calorieGoal;

    @Nullable
    private String clientModel;

    @NotNull
    private String dataClient = "";
    private int date;
    private int display;

    @Nullable
    private Integer exercise;

    @Nullable
    private Integer exerciseGoal;
    private int level;
    private long modifiedTimestamp;
    private int physicalMentalAvg;
    private int progress;

    @Nullable
    private Integer regularBedtime;

    @Nullable
    private Integer regularBedtimeGoal;
    private int relaxDuration;
    private int relaxDurationGoal;

    @Nullable
    private Integer shouldSkipToday;
    private int sleepDuration;
    private int sleepDurationGoalMax;
    private int sleepDurationGoalMin;

    @Nullable
    private Integer statsVersion;
    private int statusLevel;
    private int step;
    private int stepGoal;

    @Nullable
    private Integer sunshine;

    @Nullable
    private Integer sunshineGoal;

    @Nullable
    private String targetItemDisplayConfig;

    @Nullable
    private Integer todaySkipReason;
    private int vitalityAvg;
    private int vitalityGoal;

    public final int getActivityCount() {
        return this.activityCount;
    }

    public final int getActivityCountGoal() {
        return this.activityCountGoal;
    }

    @Nullable
    public final Integer getCalorie() {
        return this.calorie;
    }

    @Nullable
    public final Integer getCalorieGoal() {
        return this.calorieGoal;
    }

    @Nullable
    public final String getClientModel() {
        return this.clientModel;
    }

    @NotNull
    public final String getDataClient() {
        return this.dataClient;
    }

    public final int getDate() {
        return this.date;
    }

    public final int getDisplay() {
        return this.display;
    }

    @Nullable
    public final Integer getExercise() {
        return this.exercise;
    }

    @Nullable
    public final Integer getExerciseGoal() {
        return this.exerciseGoal;
    }

    public final int getLevel() {
        return this.level;
    }

    public final long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    public final int getPhysicalMentalAvg() {
        return this.physicalMentalAvg;
    }

    public final int getProgress() {
        return this.progress;
    }

    @Nullable
    public final Integer getRegularBedtime() {
        return this.regularBedtime;
    }

    @Nullable
    public final Integer getRegularBedtimeGoal() {
        return this.regularBedtimeGoal;
    }

    public final int getRelaxDuration() {
        return this.relaxDuration;
    }

    public final int getRelaxDurationGoal() {
        return this.relaxDurationGoal;
    }

    @Nullable
    public final Integer getShouldSkipToday() {
        return this.shouldSkipToday;
    }

    public final int getSleepDuration() {
        return this.sleepDuration;
    }

    public final int getSleepDurationGoalMax() {
        return this.sleepDurationGoalMax;
    }

    public final int getSleepDurationGoalMin() {
        return this.sleepDurationGoalMin;
    }

    @Nullable
    public final Integer getStatsVersion() {
        return this.statsVersion;
    }

    public final int getStatusLevel() {
        return this.statusLevel;
    }

    public final int getStep() {
        return this.step;
    }

    public final int getStepGoal() {
        return this.stepGoal;
    }

    @Nullable
    public final Integer getSunshine() {
        return this.sunshine;
    }

    @Nullable
    public final Integer getSunshineGoal() {
        return this.sunshineGoal;
    }

    @Nullable
    public final String getTargetItemDisplayConfig() {
        return this.targetItemDisplayConfig;
    }

    @Nullable
    public final Integer getTodaySkipReason() {
        return this.todaySkipReason;
    }

    public final int getVitalityAvg() {
        return this.vitalityAvg;
    }

    public final int getVitalityGoal() {
        return this.vitalityGoal;
    }

    public final void setActivityCount(int i) {
        this.activityCount = i;
    }

    public final void setActivityCountGoal(int i) {
        this.activityCountGoal = i;
    }

    public final void setCalorie(@Nullable Integer num) {
        this.calorie = num;
    }

    public final void setCalorieGoal(@Nullable Integer num) {
        this.calorieGoal = num;
    }

    public final void setClientModel(@Nullable String str) {
        this.clientModel = str;
    }

    public final void setDataClient(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dataClient = str;
    }

    public final void setDate(int i) {
        this.date = i;
    }

    public final void setDisplay(int i) {
        this.display = i;
    }

    public final void setExercise(@Nullable Integer num) {
        this.exercise = num;
    }

    public final void setExerciseGoal(@Nullable Integer num) {
        this.exerciseGoal = num;
    }

    public final void setLevel(int i) {
        this.level = i;
    }

    public final void setModifiedTimestamp(long j) {
        this.modifiedTimestamp = j;
    }

    public final void setPhysicalMentalAvg(int i) {
        this.physicalMentalAvg = i;
    }

    public final void setProgress(int i) {
        this.progress = i;
    }

    public final void setRegularBedtime(@Nullable Integer num) {
        this.regularBedtime = num;
    }

    public final void setRegularBedtimeGoal(@Nullable Integer num) {
        this.regularBedtimeGoal = num;
    }

    public final void setRelaxDuration(int i) {
        this.relaxDuration = i;
    }

    public final void setRelaxDurationGoal(int i) {
        this.relaxDurationGoal = i;
    }

    public final void setShouldSkipToday(@Nullable Integer num) {
        this.shouldSkipToday = num;
    }

    public final void setSleepDuration(int i) {
        this.sleepDuration = i;
    }

    public final void setSleepDurationGoalMax(int i) {
        this.sleepDurationGoalMax = i;
    }

    public final void setSleepDurationGoalMin(int i) {
        this.sleepDurationGoalMin = i;
    }

    public final void setStatsVersion(@Nullable Integer num) {
        this.statsVersion = num;
    }

    public final void setStatusLevel(int i) {
        this.statusLevel = i;
    }

    public final void setStep(int i) {
        this.step = i;
    }

    public final void setStepGoal(int i) {
        this.stepGoal = i;
    }

    public final void setSunshine(@Nullable Integer num) {
        this.sunshine = num;
    }

    public final void setSunshineGoal(@Nullable Integer num) {
        this.sunshineGoal = num;
    }

    public final void setTargetItemDisplayConfig(@Nullable String str) {
        this.targetItemDisplayConfig = str;
    }

    public final void setTodaySkipReason(@Nullable Integer num) {
        this.todaySkipReason = num;
    }

    public final void setVitalityAvg(int i) {
        this.vitalityAvg = i;
    }

    public final void setVitalityGoal(int i) {
        this.vitalityGoal = i;
    }

    @NotNull
    public String toString() {
        return "PhysicalMentalAchievementPOJO(activityCount=" + this.activityCount + ", dataClient='" + this.dataClient + "', clientModel=" + this.clientModel + ", date=" + this.date + ", level=" + this.level + ", progress=" + this.progress + ", physicalMentalAvg=" + this.physicalMentalAvg + ", statusLevel=" + this.statusLevel + ", vitalityAvg=" + this.vitalityAvg + ", vitalityGoal=" + this.vitalityGoal + ", step=" + this.step + ", stepGoal=" + this.stepGoal + ", activityCountGoal=" + this.activityCountGoal + ", sleepDuration=" + this.sleepDuration + ", sleepDurationGoalMin=" + this.sleepDurationGoalMin + ", sleepDurationGoalMax=" + this.sleepDurationGoalMax + ", relaxDuration=" + this.relaxDuration + ", relaxDurationGoal=" + this.relaxDurationGoal + ", display=" + this.display + ", modifiedTimestamp=" + this.modifiedTimestamp + ", statsVersion=" + this.statsVersion + ", shouldSkipToday=" + this.shouldSkipToday + ", todaySkipReason=" + this.todaySkipReason + ", sunshine=" + this.sunshine + ", sunshineGoal=" + this.sunshineGoal + ", regularBedtime=" + this.regularBedtime + ", regularBedtimeGoal=" + this.regularBedtimeGoal + ", exercise=" + this.exercise + ", exerciseGoal=" + this.exerciseGoal + ", calorie=" + this.calorie + ", calorieGoal=" + this.calorieGoal + ", targetItemDisplayConfig=" + this.targetItemDisplayConfig + ")";
    }
}
