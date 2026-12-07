package com.heytap.health.insight.net;

import androidx.annotation.Keep;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Keep
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b1\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3¨\u00064"}, d2 = {"Lcom/heytap/health/insight/net/InsightNetConstant;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "TIME_STAMP", "SIGNS_WRIST_TEMPER", "SIGNS_WRIST_TEMPER_BASE", "SIGNS_WRIST_TEMPER_SAFE_UP", "SIGNS_WRIST_TEMPER_Y_DESC", "SIGNS_SLEEP_HR", "SIGNS_SLEEP_HR_BASE", "SIGNS_SLEEP_HR_SAFE_UP", "SIGNS_SLEEP_HR_Y_DESC", "CROSS_SLEEP_SCORE", "CROSS_SLEEP_SCORE_Y_DESC", "CROSS_SLEEP_SCORE_BASE", "CROSS_SLEEP_IN_TS", "CROSS_SLEEP_IN_TS_BASE", "CROSS_SLEEP_IN_TS_Y_DESC", "CROSS_SLEEP_IN_TS_DURATION", "CROSS_STEPS", "CROSS_DEEP_SLEEP_RATE", "CROSS_WAKE_MINUTE", "CROSS_WAKE_COUNT", "CROSS_SPORT_MINUTES", "CROSS_SPORT_HR", "SIGNS_CODE_FEVER_START", "SIGNS_CODE_FEVER_UN_BASE", "SIGNS_CODE_FEVER_INCREMENT", "SIGNS_CODE_FEVER_DECREMENT", "SIGNS_CODE_FEVER_END", "SIGNS_CODE_FEVER_HEALTH", "CROSS_CODE_SLEEP_UN_BASE", "CROSS_CODE_SLEEP_IN_SCORE", "CROSS_CODE_SLEEP_IN_LOW", "CROSS_CODE_SLEEP_IN_HIGH", "CROSS_CODE_STEP_SLEEP_UN_BASE", "CROSS_CODE_STEP_SLEEP_SCORE", "CROSS_CODE_STEP_SLEEP_DEEP", "CROSS_CODE_STEP_SLEEP_WAKE_TIME", "CROSS_CODE_STEP_SLEEP_WAKE_COUNT", "CROSS_CODE_RUN_SLEEP_UN_BASE", "CROSS_CODE_RUN_SLEEP_SCORE_UP", "CROSS_CODE_RUN_SLEEP_SCORE_DOWN", "CROSS_CODE_RUN_SLEEP_DEEP_UP", "CROSS_CODE_RUN_SLEEP_DEEP_DOWN", "CROSS_CODE_SLEEP_HR_UP", "CROSS_CODE_SLEEP_HR_UPS", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class InsightNetConstant {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ InsightNetConstant[] $VALUES;

    @NotNull
    private final String key;
    public static final InsightNetConstant TIME_STAMP = new InsightNetConstant("TIME_STAMP", 0, "timestamp");
    public static final InsightNetConstant SIGNS_WRIST_TEMPER = new InsightNetConstant("SIGNS_WRIST_TEMPER", 1, "wristTemp");
    public static final InsightNetConstant SIGNS_WRIST_TEMPER_BASE = new InsightNetConstant("SIGNS_WRIST_TEMPER_BASE", 2, "wristTempBase");
    public static final InsightNetConstant SIGNS_WRIST_TEMPER_SAFE_UP = new InsightNetConstant("SIGNS_WRIST_TEMPER_SAFE_UP", 3, "wristTempUp");
    public static final InsightNetConstant SIGNS_WRIST_TEMPER_Y_DESC = new InsightNetConstant("SIGNS_WRIST_TEMPER_Y_DESC", 4, "wristTempYDesc");
    public static final InsightNetConstant SIGNS_SLEEP_HR = new InsightNetConstant("SIGNS_SLEEP_HR", 5, "sleepHR");
    public static final InsightNetConstant SIGNS_SLEEP_HR_BASE = new InsightNetConstant("SIGNS_SLEEP_HR_BASE", 6, "sleepHrBase");
    public static final InsightNetConstant SIGNS_SLEEP_HR_SAFE_UP = new InsightNetConstant("SIGNS_SLEEP_HR_SAFE_UP", 7, "sleepHrUp");
    public static final InsightNetConstant SIGNS_SLEEP_HR_Y_DESC = new InsightNetConstant("SIGNS_SLEEP_HR_Y_DESC", 8, "sleepHRYDesc");
    public static final InsightNetConstant CROSS_SLEEP_SCORE = new InsightNetConstant("CROSS_SLEEP_SCORE", 9, "sleepScore");
    public static final InsightNetConstant CROSS_SLEEP_SCORE_Y_DESC = new InsightNetConstant("CROSS_SLEEP_SCORE_Y_DESC", 10, "sleepScoreYDesc");
    public static final InsightNetConstant CROSS_SLEEP_SCORE_BASE = new InsightNetConstant("CROSS_SLEEP_SCORE_BASE", 11, "sleepScoreBase");
    public static final InsightNetConstant CROSS_SLEEP_IN_TS = new InsightNetConstant("CROSS_SLEEP_IN_TS", 12, "sleepInTs");
    public static final InsightNetConstant CROSS_SLEEP_IN_TS_BASE = new InsightNetConstant("CROSS_SLEEP_IN_TS_BASE", 13, "sleepInBase");
    public static final InsightNetConstant CROSS_SLEEP_IN_TS_Y_DESC = new InsightNetConstant("CROSS_SLEEP_IN_TS_Y_DESC", 14, "sleepInTsYDesc");
    public static final InsightNetConstant CROSS_SLEEP_IN_TS_DURATION = new InsightNetConstant("CROSS_SLEEP_IN_TS_DURATION", 15, "sleepTotalTime");
    public static final InsightNetConstant CROSS_STEPS = new InsightNetConstant("CROSS_STEPS", 16, DBTableConstants.DBSportDetailTable.STEPS);
    public static final InsightNetConstant CROSS_DEEP_SLEEP_RATE = new InsightNetConstant("CROSS_DEEP_SLEEP_RATE", 17, "deepRate");
    public static final InsightNetConstant CROSS_WAKE_MINUTE = new InsightNetConstant("CROSS_WAKE_MINUTE", 18, "wakeMinute");
    public static final InsightNetConstant CROSS_WAKE_COUNT = new InsightNetConstant("CROSS_WAKE_COUNT", 19, "wakeCount");
    public static final InsightNetConstant CROSS_SPORT_MINUTES = new InsightNetConstant("CROSS_SPORT_MINUTES", 20, "sportMinutes");
    public static final InsightNetConstant CROSS_SPORT_HR = new InsightNetConstant("CROSS_SPORT_HR", 21, RecordCombinedLineChart.KEY_HEART_RATE);
    public static final InsightNetConstant SIGNS_CODE_FEVER_START = new InsightNetConstant("SIGNS_CODE_FEVER_START", 22, "feverStart");
    public static final InsightNetConstant SIGNS_CODE_FEVER_UN_BASE = new InsightNetConstant("SIGNS_CODE_FEVER_UN_BASE", 23, "feverUnBase");
    public static final InsightNetConstant SIGNS_CODE_FEVER_INCREMENT = new InsightNetConstant("SIGNS_CODE_FEVER_INCREMENT", 24, "feverIncr");
    public static final InsightNetConstant SIGNS_CODE_FEVER_DECREMENT = new InsightNetConstant("SIGNS_CODE_FEVER_DECREMENT", 25, "feverDecr");
    public static final InsightNetConstant SIGNS_CODE_FEVER_END = new InsightNetConstant("SIGNS_CODE_FEVER_END", 26, "feverEnd");
    public static final InsightNetConstant SIGNS_CODE_FEVER_HEALTH = new InsightNetConstant("SIGNS_CODE_FEVER_HEALTH", 27, "feverHealth");
    public static final InsightNetConstant CROSS_CODE_SLEEP_UN_BASE = new InsightNetConstant("CROSS_CODE_SLEEP_UN_BASE", 28, "sleepInUnBase");
    public static final InsightNetConstant CROSS_CODE_SLEEP_IN_SCORE = new InsightNetConstant("CROSS_CODE_SLEEP_IN_SCORE", 29, "sleepInScore");
    public static final InsightNetConstant CROSS_CODE_SLEEP_IN_LOW = new InsightNetConstant("CROSS_CODE_SLEEP_IN_LOW", 30, "sleepInLow");
    public static final InsightNetConstant CROSS_CODE_SLEEP_IN_HIGH = new InsightNetConstant("CROSS_CODE_SLEEP_IN_HIGH", 31, "sleepInHigh");
    public static final InsightNetConstant CROSS_CODE_STEP_SLEEP_UN_BASE = new InsightNetConstant("CROSS_CODE_STEP_SLEEP_UN_BASE", 32, "stepSleepUnBase");
    public static final InsightNetConstant CROSS_CODE_STEP_SLEEP_SCORE = new InsightNetConstant("CROSS_CODE_STEP_SLEEP_SCORE", 33, "stepSleepScore");
    public static final InsightNetConstant CROSS_CODE_STEP_SLEEP_DEEP = new InsightNetConstant("CROSS_CODE_STEP_SLEEP_DEEP", 34, "stepSleepDeep");
    public static final InsightNetConstant CROSS_CODE_STEP_SLEEP_WAKE_TIME = new InsightNetConstant("CROSS_CODE_STEP_SLEEP_WAKE_TIME", 35, "stepWakeTime");
    public static final InsightNetConstant CROSS_CODE_STEP_SLEEP_WAKE_COUNT = new InsightNetConstant("CROSS_CODE_STEP_SLEEP_WAKE_COUNT", 36, "stepWakeCount");
    public static final InsightNetConstant CROSS_CODE_RUN_SLEEP_UN_BASE = new InsightNetConstant("CROSS_CODE_RUN_SLEEP_UN_BASE", 37, "runSleepUnBase");
    public static final InsightNetConstant CROSS_CODE_RUN_SLEEP_SCORE_UP = new InsightNetConstant("CROSS_CODE_RUN_SLEEP_SCORE_UP", 38, "runSleepScoreUp");
    public static final InsightNetConstant CROSS_CODE_RUN_SLEEP_SCORE_DOWN = new InsightNetConstant("CROSS_CODE_RUN_SLEEP_SCORE_DOWN", 39, "runSleepScoreDown");
    public static final InsightNetConstant CROSS_CODE_RUN_SLEEP_DEEP_UP = new InsightNetConstant("CROSS_CODE_RUN_SLEEP_DEEP_UP", 40, "runSleepDeepUp");
    public static final InsightNetConstant CROSS_CODE_RUN_SLEEP_DEEP_DOWN = new InsightNetConstant("CROSS_CODE_RUN_SLEEP_DEEP_DOWN", 41, "runSleepDeepDown");
    public static final InsightNetConstant CROSS_CODE_SLEEP_HR_UP = new InsightNetConstant("CROSS_CODE_SLEEP_HR_UP", 42, "sleepHr");
    public static final InsightNetConstant CROSS_CODE_SLEEP_HR_UPS = new InsightNetConstant("CROSS_CODE_SLEEP_HR_UPS", 43, "sleepHrs");

    private static final /* synthetic */ InsightNetConstant[] $values() {
        return new InsightNetConstant[]{TIME_STAMP, SIGNS_WRIST_TEMPER, SIGNS_WRIST_TEMPER_BASE, SIGNS_WRIST_TEMPER_SAFE_UP, SIGNS_WRIST_TEMPER_Y_DESC, SIGNS_SLEEP_HR, SIGNS_SLEEP_HR_BASE, SIGNS_SLEEP_HR_SAFE_UP, SIGNS_SLEEP_HR_Y_DESC, CROSS_SLEEP_SCORE, CROSS_SLEEP_SCORE_Y_DESC, CROSS_SLEEP_SCORE_BASE, CROSS_SLEEP_IN_TS, CROSS_SLEEP_IN_TS_BASE, CROSS_SLEEP_IN_TS_Y_DESC, CROSS_SLEEP_IN_TS_DURATION, CROSS_STEPS, CROSS_DEEP_SLEEP_RATE, CROSS_WAKE_MINUTE, CROSS_WAKE_COUNT, CROSS_SPORT_MINUTES, CROSS_SPORT_HR, SIGNS_CODE_FEVER_START, SIGNS_CODE_FEVER_UN_BASE, SIGNS_CODE_FEVER_INCREMENT, SIGNS_CODE_FEVER_DECREMENT, SIGNS_CODE_FEVER_END, SIGNS_CODE_FEVER_HEALTH, CROSS_CODE_SLEEP_UN_BASE, CROSS_CODE_SLEEP_IN_SCORE, CROSS_CODE_SLEEP_IN_LOW, CROSS_CODE_SLEEP_IN_HIGH, CROSS_CODE_STEP_SLEEP_UN_BASE, CROSS_CODE_STEP_SLEEP_SCORE, CROSS_CODE_STEP_SLEEP_DEEP, CROSS_CODE_STEP_SLEEP_WAKE_TIME, CROSS_CODE_STEP_SLEEP_WAKE_COUNT, CROSS_CODE_RUN_SLEEP_UN_BASE, CROSS_CODE_RUN_SLEEP_SCORE_UP, CROSS_CODE_RUN_SLEEP_SCORE_DOWN, CROSS_CODE_RUN_SLEEP_DEEP_UP, CROSS_CODE_RUN_SLEEP_DEEP_DOWN, CROSS_CODE_SLEEP_HR_UP, CROSS_CODE_SLEEP_HR_UPS};
    }

    static {
        InsightNetConstant[] insightNetConstantArr$values = $values();
        $VALUES = insightNetConstantArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(insightNetConstantArr$values);
    }

    private InsightNetConstant(String str, int i, String str2) {
        this.key = str2;
    }

    @NotNull
    public static EnumEntries<InsightNetConstant> getEntries() {
        return $ENTRIES;
    }

    public static InsightNetConstant valueOf(String str) {
        return (InsightNetConstant) Enum.valueOf(InsightNetConstant.class, str);
    }

    public static InsightNetConstant[] values() {
        return (InsightNetConstant[]) $VALUES.clone();
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }
}
