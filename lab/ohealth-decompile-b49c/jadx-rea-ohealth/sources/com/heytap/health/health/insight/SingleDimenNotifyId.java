package com.heytap.health.health.insight;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b ¨\u0006!"}, d2 = {"Lcom/heytap/health/health/insight/SingleDimenNotifyId;", "", "id", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getId", "()Ljava/lang/String;", "STEP_TRENT_WEEK", "STEP_TRENT_MONTH", "STEP_REACH_GOAL_WEEK", "STEP_REACH_GOAL_MONTH", "STEP_DISTANCE_WEEK", "STEP_DISTANCE_MONTH", "CALORIE_TRENT_WEEK", "CALORIE_TRENT_MONTH", "CALORIE_REACH_GOAL_WEEK", "CALORIE_REACH_GOAL_MONTH", "SLEEP_SCORE_WEEK", "SLEEP_DURATION_WEEK", "SLEEP_LAW_WEEK", "SNORE_RISK_WEEK", "SNORE_DURATION_WEEK", "SNORE_TIMES_WEEK", "SNORE_DECIBEL_WEEK", "HEART_SLEEP_BASE_MONTH", "HEART_REST_MONTH", "HEART_WALK_MONTH", "HEART_SLEEP_BASE_WEEK", "HEART_REST_WEEK", "HEART_WALK_WEEK", "HRV_WEEK", "HRV_MONTH", "health_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class SingleDimenNotifyId {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SingleDimenNotifyId[] $VALUES;

    @NotNull
    private final String id;
    public static final SingleDimenNotifyId STEP_TRENT_WEEK = new SingleDimenNotifyId("STEP_TRENT_WEEK", 0, "stepTrentWeek");
    public static final SingleDimenNotifyId STEP_TRENT_MONTH = new SingleDimenNotifyId("STEP_TRENT_MONTH", 1, "stepTrentMonth");
    public static final SingleDimenNotifyId STEP_REACH_GOAL_WEEK = new SingleDimenNotifyId("STEP_REACH_GOAL_WEEK", 2, "stepReachGoalWeek");
    public static final SingleDimenNotifyId STEP_REACH_GOAL_MONTH = new SingleDimenNotifyId("STEP_REACH_GOAL_MONTH", 3, "stepReachGoalMonth");
    public static final SingleDimenNotifyId STEP_DISTANCE_WEEK = new SingleDimenNotifyId("STEP_DISTANCE_WEEK", 4, "stepDistanceWeek");
    public static final SingleDimenNotifyId STEP_DISTANCE_MONTH = new SingleDimenNotifyId("STEP_DISTANCE_MONTH", 5, "stepDistanceMonth");
    public static final SingleDimenNotifyId CALORIE_TRENT_WEEK = new SingleDimenNotifyId("CALORIE_TRENT_WEEK", 6, "calorieTrentWeek");
    public static final SingleDimenNotifyId CALORIE_TRENT_MONTH = new SingleDimenNotifyId("CALORIE_TRENT_MONTH", 7, "calorieTrentMonth");
    public static final SingleDimenNotifyId CALORIE_REACH_GOAL_WEEK = new SingleDimenNotifyId("CALORIE_REACH_GOAL_WEEK", 8, "calorieReachGoalWeek");
    public static final SingleDimenNotifyId CALORIE_REACH_GOAL_MONTH = new SingleDimenNotifyId("CALORIE_REACH_GOAL_MONTH", 9, "calorieReachGoalMonth");
    public static final SingleDimenNotifyId SLEEP_SCORE_WEEK = new SingleDimenNotifyId("SLEEP_SCORE_WEEK", 10, "sleepScoreWeek");
    public static final SingleDimenNotifyId SLEEP_DURATION_WEEK = new SingleDimenNotifyId("SLEEP_DURATION_WEEK", 11, "sleepDurationWeek");
    public static final SingleDimenNotifyId SLEEP_LAW_WEEK = new SingleDimenNotifyId("SLEEP_LAW_WEEK", 12, "sleepLawWeek");
    public static final SingleDimenNotifyId SNORE_RISK_WEEK = new SingleDimenNotifyId("SNORE_RISK_WEEK", 13, "snoreRiskWeek");
    public static final SingleDimenNotifyId SNORE_DURATION_WEEK = new SingleDimenNotifyId("SNORE_DURATION_WEEK", 14, "snoreDurationWeek");
    public static final SingleDimenNotifyId SNORE_TIMES_WEEK = new SingleDimenNotifyId("SNORE_TIMES_WEEK", 15, "snoreTimesWeek");
    public static final SingleDimenNotifyId SNORE_DECIBEL_WEEK = new SingleDimenNotifyId("SNORE_DECIBEL_WEEK", 16, "snoreDecibelWeek");
    public static final SingleDimenNotifyId HEART_SLEEP_BASE_MONTH = new SingleDimenNotifyId("HEART_SLEEP_BASE_MONTH", 17, "heartSleepBaseMonth");
    public static final SingleDimenNotifyId HEART_REST_MONTH = new SingleDimenNotifyId("HEART_REST_MONTH", 18, "heartRestMonth");
    public static final SingleDimenNotifyId HEART_WALK_MONTH = new SingleDimenNotifyId("HEART_WALK_MONTH", 19, "heartWalkMonth");
    public static final SingleDimenNotifyId HEART_SLEEP_BASE_WEEK = new SingleDimenNotifyId("HEART_SLEEP_BASE_WEEK", 20, "heartSleepBaseWeek");
    public static final SingleDimenNotifyId HEART_REST_WEEK = new SingleDimenNotifyId("HEART_REST_WEEK", 21, "heartRestWeek");
    public static final SingleDimenNotifyId HEART_WALK_WEEK = new SingleDimenNotifyId("HEART_WALK_WEEK", 22, "heartWalkWeek");
    public static final SingleDimenNotifyId HRV_WEEK = new SingleDimenNotifyId("HRV_WEEK", 23, "hrvWeek");
    public static final SingleDimenNotifyId HRV_MONTH = new SingleDimenNotifyId("HRV_MONTH", 24, "hrvMonth");

    private static final /* synthetic */ SingleDimenNotifyId[] $values() {
        return new SingleDimenNotifyId[]{STEP_TRENT_WEEK, STEP_TRENT_MONTH, STEP_REACH_GOAL_WEEK, STEP_REACH_GOAL_MONTH, STEP_DISTANCE_WEEK, STEP_DISTANCE_MONTH, CALORIE_TRENT_WEEK, CALORIE_TRENT_MONTH, CALORIE_REACH_GOAL_WEEK, CALORIE_REACH_GOAL_MONTH, SLEEP_SCORE_WEEK, SLEEP_DURATION_WEEK, SLEEP_LAW_WEEK, SNORE_RISK_WEEK, SNORE_DURATION_WEEK, SNORE_TIMES_WEEK, SNORE_DECIBEL_WEEK, HEART_SLEEP_BASE_MONTH, HEART_REST_MONTH, HEART_WALK_MONTH, HEART_SLEEP_BASE_WEEK, HEART_REST_WEEK, HEART_WALK_WEEK, HRV_WEEK, HRV_MONTH};
    }

    static {
        SingleDimenNotifyId[] singleDimenNotifyIdArr$values = $values();
        $VALUES = singleDimenNotifyIdArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(singleDimenNotifyIdArr$values);
    }

    private SingleDimenNotifyId(String str, int i, String str2) {
        this.id = str2;
    }

    @NotNull
    public static EnumEntries<SingleDimenNotifyId> getEntries() {
        return $ENTRIES;
    }

    public static SingleDimenNotifyId valueOf(String str) {
        return (SingleDimenNotifyId) Enum.valueOf(SingleDimenNotifyId.class, str);
    }

    public static SingleDimenNotifyId[] values() {
        return (SingleDimenNotifyId[]) $VALUES.clone();
    }

    @NotNull
    public final String getId() {
        return this.id;
    }
}
