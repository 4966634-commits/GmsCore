package com.heytap.databaseengineservice.sync.responsebean;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\b\n\u0002\bi\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010|\u001a\u00020\u0005H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\u001a\u0010\u001c\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u0018R\u001a\u0010\u001f\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0016\"\u0004\b!\u0010\u0018R\u001a\u0010\"\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\r\"\u0004\b$\u0010\u000fR\u001a\u0010%\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0016\"\u0004\b'\u0010\u0018R\u001a\u0010(\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\r\"\u0004\b*\u0010\u000fR\u001a\u0010+\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0016\"\u0004\b-\u0010\u0018R\u001e\u0010.\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u00103\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001a\u00104\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0016\"\u0004\b6\u0010\u0018R\u001a\u00107\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0016\"\u0004\b9\u0010\u0018R\u001a\u0010:\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\r\"\u0004\b<\u0010\u000fR\u001a\u0010=\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0016\"\u0004\b?\u0010\u0018R\u001a\u0010@\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0016\"\u0004\bB\u0010\u0018R\u001a\u0010C\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\u0016\"\u0004\bE\u0010\u0018R\u001a\u0010F\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\u0016\"\u0004\bH\u0010\u0018R\u001a\u0010I\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010\u0016\"\u0004\bK\u0010\u0018R\u001a\u0010L\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010\u0016\"\u0004\bN\u0010\u0018R\u001a\u0010O\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010\u0016\"\u0004\bQ\u0010\u0018R\u001a\u0010R\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010\u0016\"\u0004\bT\u0010\u0018R\u001a\u0010U\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010\u0016\"\u0004\bW\u0010\u0018R\u001a\u0010X\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010\r\"\u0004\bZ\u0010\u000fR\u001a\u0010[\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010\r\"\u0004\b]\u0010\u000fR\u001a\u0010^\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010\r\"\u0004\b`\u0010\u000fR\u001a\u0010a\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010\u0016\"\u0004\bc\u0010\u0018R\u001a\u0010d\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010\u0016\"\u0004\bf\u0010\u0018R\u001a\u0010g\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010\u0016\"\u0004\bi\u0010\u0018R\u001e\u0010j\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u0010\n\u0002\u0010o\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\u001e\u0010p\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u0010\n\u0002\u0010o\u001a\u0004\bq\u0010l\"\u0004\br\u0010nR\u001c\u0010s\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u0010\u0007\"\u0004\bu\u0010\tR\u001a\u0010v\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bw\u0010\u0016\"\u0004\bx\u0010\u0018R\u001a\u0010y\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bz\u0010\r\"\u0004\b{\u0010\u000f¨\u0006}"}, d2 = {"Lcom/heytap/databaseengineservice/sync/responsebean/StepsStatPOJO;", "", "<init>", "()V", "ssoid", "", "getSsoid", "()Ljava/lang/String;", "setSsoid", "(Ljava/lang/String;)V", "startTimestamp", "", "getStartTimestamp", "()J", "setStartTimestamp", "(J)V", "endTimestamp", "getEndTimestamp", "setEndTimestamp", "date", "", "getDate", "()I", "setDate", "(I)V", "sportMode", "getSportMode", "setSportMode", "totalSteps", "getTotalSteps", "setTotalSteps", "totalDistance", "getTotalDistance", "setTotalDistance", "totalCalories", "getTotalCalories", "setTotalCalories", "totalAltitudeOffset", "getTotalAltitudeOffset", "setTotalAltitudeOffset", "totalDuration", "getTotalDuration", "setTotalDuration", "totalWorkoutMinutes", "getTotalWorkoutMinutes", "setTotalWorkoutMinutes", "totalFragmentedWorkoutCount", "getTotalFragmentedWorkoutCount", "()Ljava/lang/Long;", "setTotalFragmentedWorkoutCount", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "totalMoveAboutTimes", "getTotalMoveAboutTimes", "setTotalMoveAboutTimes", "display", "getDisplay", "setDisplay", "modifiedTime", "getModifiedTime", "setModifiedTime", "currentDayStepsGoal", "getCurrentDayStepsGoal", "setCurrentDayStepsGoal", "stepsGoalComplete", "getStepsGoalComplete", "setStepsGoalComplete", "currentDayCaloriesGoal", "getCurrentDayCaloriesGoal", "setCurrentDayCaloriesGoal", "caloriesGoalComplete", "getCaloriesGoalComplete", "setCaloriesGoalComplete", "exerciseGoal", "getExerciseGoal", "setExerciseGoal", "exerciseGoalComplete", "getExerciseGoalComplete", "setExerciseGoalComplete", "activitiesGoal", "getActivitiesGoal", "setActivitiesGoal", "activitiesGoalComplete", "getActivitiesGoalComplete", "setActivitiesGoalComplete", "dayGoalComplete", "getDayGoalComplete", "setDayGoalComplete", "sedentaryTime", "getSedentaryTime", "setSedentaryTime", "sedentaryCounts", "getSedentaryCounts", "setSedentaryCounts", "totalStaticCal", "getTotalStaticCal", "setTotalStaticCal", "mjkTotalCaloriesGoal", "getMjkTotalCaloriesGoal", "setMjkTotalCaloriesGoal", "mjkIntakeCaloriesGoal", "getMjkIntakeCaloriesGoal", "setMjkIntakeCaloriesGoal", "staticCalSource", "getStaticCalSource", "setStaticCalSource", "minStrideFrequency", "getMinStrideFrequency", "()Ljava/lang/Integer;", "setMinStrideFrequency", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "maxStrideFrequency", "getMaxStrideFrequency", "setMaxStrideFrequency", "extension", "getExtension", "setExtension", "updated", "getUpdated", "setUpdated", "updateTimestamp", "getUpdateTimestamp", "setUpdateTimestamp", "toString", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class StepsStatPOJO {
    private int activitiesGoal;
    private int activitiesGoalComplete;
    private int caloriesGoalComplete;
    private int currentDayCaloriesGoal;
    private int currentDayStepsGoal;
    private int date;
    private int dayGoalComplete;
    private int display;
    private long endTimestamp;
    private int exerciseGoal;
    private int exerciseGoalComplete;

    @Nullable
    private String extension;

    @Nullable
    private Integer maxStrideFrequency;

    @Nullable
    private Integer minStrideFrequency;
    private int mjkIntakeCaloriesGoal;
    private int mjkTotalCaloriesGoal;
    private long modifiedTime;
    private long sedentaryCounts;
    private long sedentaryTime;
    private int sportMode;

    @NotNull
    private String ssoid = "";
    private long startTimestamp;
    private int staticCalSource;
    private int stepsGoalComplete;
    private int totalAltitudeOffset;
    private long totalCalories;
    private int totalDistance;
    private long totalDuration;

    @Nullable
    private Long totalFragmentedWorkoutCount;
    private int totalMoveAboutTimes;
    private long totalStaticCal;
    private int totalSteps;
    private int totalWorkoutMinutes;
    private long updateTimestamp;
    private int updated;

    public final int getActivitiesGoal() {
        return this.activitiesGoal;
    }

    public final int getActivitiesGoalComplete() {
        return this.activitiesGoalComplete;
    }

    public final int getCaloriesGoalComplete() {
        return this.caloriesGoalComplete;
    }

    public final int getCurrentDayCaloriesGoal() {
        return this.currentDayCaloriesGoal;
    }

    public final int getCurrentDayStepsGoal() {
        return this.currentDayStepsGoal;
    }

    public final int getDate() {
        return this.date;
    }

    public final int getDayGoalComplete() {
        return this.dayGoalComplete;
    }

    public final int getDisplay() {
        return this.display;
    }

    public final long getEndTimestamp() {
        return this.endTimestamp;
    }

    public final int getExerciseGoal() {
        return this.exerciseGoal;
    }

    public final int getExerciseGoalComplete() {
        return this.exerciseGoalComplete;
    }

    @Nullable
    public final String getExtension() {
        return this.extension;
    }

    @Nullable
    public final Integer getMaxStrideFrequency() {
        return this.maxStrideFrequency;
    }

    @Nullable
    public final Integer getMinStrideFrequency() {
        return this.minStrideFrequency;
    }

    public final int getMjkIntakeCaloriesGoal() {
        return this.mjkIntakeCaloriesGoal;
    }

    public final int getMjkTotalCaloriesGoal() {
        return this.mjkTotalCaloriesGoal;
    }

    public final long getModifiedTime() {
        return this.modifiedTime;
    }

    public final long getSedentaryCounts() {
        return this.sedentaryCounts;
    }

    public final long getSedentaryTime() {
        return this.sedentaryTime;
    }

    public final int getSportMode() {
        return this.sportMode;
    }

    @NotNull
    public final String getSsoid() {
        return this.ssoid;
    }

    public final long getStartTimestamp() {
        return this.startTimestamp;
    }

    public final int getStaticCalSource() {
        return this.staticCalSource;
    }

    public final int getStepsGoalComplete() {
        return this.stepsGoalComplete;
    }

    public final int getTotalAltitudeOffset() {
        return this.totalAltitudeOffset;
    }

    public final long getTotalCalories() {
        return this.totalCalories;
    }

    public final int getTotalDistance() {
        return this.totalDistance;
    }

    public final long getTotalDuration() {
        return this.totalDuration;
    }

    @Nullable
    public final Long getTotalFragmentedWorkoutCount() {
        return this.totalFragmentedWorkoutCount;
    }

    public final int getTotalMoveAboutTimes() {
        return this.totalMoveAboutTimes;
    }

    public final long getTotalStaticCal() {
        return this.totalStaticCal;
    }

    public final int getTotalSteps() {
        return this.totalSteps;
    }

    public final int getTotalWorkoutMinutes() {
        return this.totalWorkoutMinutes;
    }

    public final long getUpdateTimestamp() {
        return this.updateTimestamp;
    }

    public final int getUpdated() {
        return this.updated;
    }

    public final void setActivitiesGoal(int i) {
        this.activitiesGoal = i;
    }

    public final void setActivitiesGoalComplete(int i) {
        this.activitiesGoalComplete = i;
    }

    public final void setCaloriesGoalComplete(int i) {
        this.caloriesGoalComplete = i;
    }

    public final void setCurrentDayCaloriesGoal(int i) {
        this.currentDayCaloriesGoal = i;
    }

    public final void setCurrentDayStepsGoal(int i) {
        this.currentDayStepsGoal = i;
    }

    public final void setDate(int i) {
        this.date = i;
    }

    public final void setDayGoalComplete(int i) {
        this.dayGoalComplete = i;
    }

    public final void setDisplay(int i) {
        this.display = i;
    }

    public final void setEndTimestamp(long j) {
        this.endTimestamp = j;
    }

    public final void setExerciseGoal(int i) {
        this.exerciseGoal = i;
    }

    public final void setExerciseGoalComplete(int i) {
        this.exerciseGoalComplete = i;
    }

    public final void setExtension(@Nullable String str) {
        this.extension = str;
    }

    public final void setMaxStrideFrequency(@Nullable Integer num) {
        this.maxStrideFrequency = num;
    }

    public final void setMinStrideFrequency(@Nullable Integer num) {
        this.minStrideFrequency = num;
    }

    public final void setMjkIntakeCaloriesGoal(int i) {
        this.mjkIntakeCaloriesGoal = i;
    }

    public final void setMjkTotalCaloriesGoal(int i) {
        this.mjkTotalCaloriesGoal = i;
    }

    public final void setModifiedTime(long j) {
        this.modifiedTime = j;
    }

    public final void setSedentaryCounts(long j) {
        this.sedentaryCounts = j;
    }

    public final void setSedentaryTime(long j) {
        this.sedentaryTime = j;
    }

    public final void setSportMode(int i) {
        this.sportMode = i;
    }

    public final void setSsoid(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ssoid = str;
    }

    public final void setStartTimestamp(long j) {
        this.startTimestamp = j;
    }

    public final void setStaticCalSource(int i) {
        this.staticCalSource = i;
    }

    public final void setStepsGoalComplete(int i) {
        this.stepsGoalComplete = i;
    }

    public final void setTotalAltitudeOffset(int i) {
        this.totalAltitudeOffset = i;
    }

    public final void setTotalCalories(long j) {
        this.totalCalories = j;
    }

    public final void setTotalDistance(int i) {
        this.totalDistance = i;
    }

    public final void setTotalDuration(long j) {
        this.totalDuration = j;
    }

    public final void setTotalFragmentedWorkoutCount(@Nullable Long l) {
        this.totalFragmentedWorkoutCount = l;
    }

    public final void setTotalMoveAboutTimes(int i) {
        this.totalMoveAboutTimes = i;
    }

    public final void setTotalStaticCal(long j) {
        this.totalStaticCal = j;
    }

    public final void setTotalSteps(int i) {
        this.totalSteps = i;
    }

    public final void setTotalWorkoutMinutes(int i) {
        this.totalWorkoutMinutes = i;
    }

    public final void setUpdateTimestamp(long j) {
        this.updateTimestamp = j;
    }

    public final void setUpdated(int i) {
        this.updated = i;
    }

    @NotNull
    public String toString() {
        return "StepsStatPOJO(startTimestamp=" + this.startTimestamp + ", endTimestamp=" + this.endTimestamp + ", date=" + this.date + ", sportMode=" + this.sportMode + ", totalSteps=" + this.totalSteps + ", totalDistance=" + this.totalDistance + ", totalCalories=" + this.totalCalories + ", totalAltitudeOffset=" + this.totalAltitudeOffset + ", totalDuration=" + this.totalDuration + ", totalWorkoutMinutes=" + this.totalWorkoutMinutes + ", totalFragmentedWorkoutCount=" + this.totalFragmentedWorkoutCount + ", totalMoveAboutTimes=" + this.totalMoveAboutTimes + ", display=" + this.display + ", modifiedTime=" + this.modifiedTime + ", currentDayStepsGoal=" + this.currentDayStepsGoal + ", stepsGoalComplete=" + this.stepsGoalComplete + ", currentDayCaloriesGoal=" + this.currentDayCaloriesGoal + ", caloriesGoalComplete=" + this.caloriesGoalComplete + ", exerciseGoal=" + this.exerciseGoal + ", exerciseGoalComplete=" + this.exerciseGoalComplete + ", activitiesGoal=" + this.activitiesGoal + ", activitiesGoalComplete=" + this.activitiesGoalComplete + ", dayGoalComplete=" + this.dayGoalComplete + ", sedentaryTime=" + this.sedentaryTime + ", sedentaryCounts=" + this.sedentaryCounts + ", totalStaticCal=" + this.totalStaticCal + ", mjkTotalCaloriesGoal=" + this.mjkTotalCaloriesGoal + ", mjkIntakeCaloriesGoal=" + this.mjkIntakeCaloriesGoal + ", staticCalSource=" + this.staticCalSource + ", minStrideFrequency=" + this.minStrideFrequency + ", maxStrideFrequency=" + this.maxStrideFrequency + ", extension=" + this.extension + ", updated=" + this.updated + ", updateTimestamp=" + this.updateTimestamp + ")";
    }
}
