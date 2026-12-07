package com.heytap.databaseengineservice.sync.syncdata;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\bA\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bC¨\u0006D"}, d2 = {"Lcom/heytap/databaseengineservice/sync/syncdata/MergeVersionType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "VERSION_STEP_DETAIL", "VERSION_STEP_STAT", "VERSION_SLEEP_DETAIL", "VERSION_SLEEP_STAT", "VERSION_HEART_RATE_DETAIL", "VERSION_HEART_RATE_STAT", "VERSION_SPORT_RECORD_STAT", "VERSION_SPORT_RECORD", "VERSION_ATRIAL_FIBRIL_DETAIL", "VERSION_ATRIAL_WARNING_DETAIL", "VERSION_BLOOD_PRESSURE_DETAIL", "VERSION_BLOOD_PRESSURE_STAT", "VERSION_AUDITION_RECORD_DETAIL", "VERSION_AUDITION_RECORD_STAT", "VERSION_HEART_RATE_VAR_DETAIL", "VERSION_SNORE_STAT", "VERSION_STRESS_DETAIL", "VERSION_STRESS_STAT", "VERSION_STRESS_RELAX_DETAIL", "VERSION_COURSE_STAT", "VERSION_FIT_COURSE", "VERSION_FIT_PLAN", "VERSION_ORIGIN_DATA_DETAIL", "VERSION_BLOOD_OXYGEN_DETAIL", "VERSION_BLOOD_OXYGEN_STAT", "VERSION_HEART_RATE_WARNING_DETAIL", "VERSION_SNORE_FEATURE", "VERSION_SNORE_ENV_NOISE", "VERSION_SENSOR_OSA", "VERSION_SPO2_WARNING_DETAIL", "VERSION_SLEEP_INDEX", "VERSION_BREATH_RATE_DETAIL", "VERSION_ASSESSMENT_RECORD", "VERSION_SLEEP_DAY_STAT", "VERSION_CERVICAL_SPINE_ACTION", "VERSION_CERVICAL_SPINE", "VERSION_WRIST_TEMPERATURE", "VERSION_WRIST_TEMPERATURE_STAT", "VERSION_MENSTRUAL_CYCLE", "VERSION_MENSTRUAL_CYCLE_SYMPTOM", "VERSION_BLOOD_SUGAR", "VERSION_BLOOD_SUGAR_STAT", "VERSION_BLOOD_SUGAR_WARNING", "VERSION_SNORE_OSA_MODEL", "VERSION_SNORE_OSA_SUM", "VERSION_SEDENTARY", "VERSION_SLEEP_RR_INTERVAL", "VERSION_PHYSICAL_MENTAL", "VERSION_PHYSICAL_MENTAL_STAT", "VERSION_SLEEP_HEART_RATE_STAT", "VERSION_SLEEP_ADVICE", "VERSION_PHYSICAL_MENTAL_ACHIEVEMENT", "VERSION_SUNSHINE_STAT", "VERSION_SUNSHINE_DETAIL", "VERSION_EXERCISE_INTENSITY", "VERSION_VITAMIN", "VERSION_OVULATION", "VERSION_WEIGHT_GOAL", "VERSION_STRENGTH_TRAINING_ACTION", "VERSION_METRIC_DATA", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class MergeVersionType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MergeVersionType[] $VALUES;
    private final int value;
    public static final MergeVersionType VERSION_STEP_DETAIL = new MergeVersionType("VERSION_STEP_DETAIL", 0, 1);
    public static final MergeVersionType VERSION_STEP_STAT = new MergeVersionType("VERSION_STEP_STAT", 1, 2);
    public static final MergeVersionType VERSION_SLEEP_DETAIL = new MergeVersionType("VERSION_SLEEP_DETAIL", 2, 3);
    public static final MergeVersionType VERSION_SLEEP_STAT = new MergeVersionType("VERSION_SLEEP_STAT", 3, 4);
    public static final MergeVersionType VERSION_HEART_RATE_DETAIL = new MergeVersionType("VERSION_HEART_RATE_DETAIL", 4, 5);
    public static final MergeVersionType VERSION_HEART_RATE_STAT = new MergeVersionType("VERSION_HEART_RATE_STAT", 5, 6);
    public static final MergeVersionType VERSION_SPORT_RECORD_STAT = new MergeVersionType("VERSION_SPORT_RECORD_STAT", 6, 7);
    public static final MergeVersionType VERSION_SPORT_RECORD = new MergeVersionType("VERSION_SPORT_RECORD", 7, 8);
    public static final MergeVersionType VERSION_ATRIAL_FIBRIL_DETAIL = new MergeVersionType("VERSION_ATRIAL_FIBRIL_DETAIL", 8, 10);
    public static final MergeVersionType VERSION_ATRIAL_WARNING_DETAIL = new MergeVersionType("VERSION_ATRIAL_WARNING_DETAIL", 9, 11);
    public static final MergeVersionType VERSION_BLOOD_PRESSURE_DETAIL = new MergeVersionType("VERSION_BLOOD_PRESSURE_DETAIL", 10, 12);
    public static final MergeVersionType VERSION_BLOOD_PRESSURE_STAT = new MergeVersionType("VERSION_BLOOD_PRESSURE_STAT", 11, 13);
    public static final MergeVersionType VERSION_AUDITION_RECORD_DETAIL = new MergeVersionType("VERSION_AUDITION_RECORD_DETAIL", 12, 14);
    public static final MergeVersionType VERSION_AUDITION_RECORD_STAT = new MergeVersionType("VERSION_AUDITION_RECORD_STAT", 13, 15);
    public static final MergeVersionType VERSION_HEART_RATE_VAR_DETAIL = new MergeVersionType("VERSION_HEART_RATE_VAR_DETAIL", 14, 16);
    public static final MergeVersionType VERSION_SNORE_STAT = new MergeVersionType("VERSION_SNORE_STAT", 15, 17);
    public static final MergeVersionType VERSION_STRESS_DETAIL = new MergeVersionType("VERSION_STRESS_DETAIL", 16, 18);
    public static final MergeVersionType VERSION_STRESS_STAT = new MergeVersionType("VERSION_STRESS_STAT", 17, 19);
    public static final MergeVersionType VERSION_STRESS_RELAX_DETAIL = new MergeVersionType("VERSION_STRESS_RELAX_DETAIL", 18, 20);
    public static final MergeVersionType VERSION_COURSE_STAT = new MergeVersionType("VERSION_COURSE_STAT", 19, 21);
    public static final MergeVersionType VERSION_FIT_COURSE = new MergeVersionType("VERSION_FIT_COURSE", 20, 22);
    public static final MergeVersionType VERSION_FIT_PLAN = new MergeVersionType("VERSION_FIT_PLAN", 21, 23);
    public static final MergeVersionType VERSION_ORIGIN_DATA_DETAIL = new MergeVersionType("VERSION_ORIGIN_DATA_DETAIL", 22, 24);
    public static final MergeVersionType VERSION_BLOOD_OXYGEN_DETAIL = new MergeVersionType("VERSION_BLOOD_OXYGEN_DETAIL", 23, 25);
    public static final MergeVersionType VERSION_BLOOD_OXYGEN_STAT = new MergeVersionType("VERSION_BLOOD_OXYGEN_STAT", 24, 26);
    public static final MergeVersionType VERSION_HEART_RATE_WARNING_DETAIL = new MergeVersionType("VERSION_HEART_RATE_WARNING_DETAIL", 25, 27);
    public static final MergeVersionType VERSION_SNORE_FEATURE = new MergeVersionType("VERSION_SNORE_FEATURE", 26, 28);
    public static final MergeVersionType VERSION_SNORE_ENV_NOISE = new MergeVersionType("VERSION_SNORE_ENV_NOISE", 27, 29);
    public static final MergeVersionType VERSION_SENSOR_OSA = new MergeVersionType("VERSION_SENSOR_OSA", 28, 30);
    public static final MergeVersionType VERSION_SPO2_WARNING_DETAIL = new MergeVersionType("VERSION_SPO2_WARNING_DETAIL", 29, 31);
    public static final MergeVersionType VERSION_SLEEP_INDEX = new MergeVersionType("VERSION_SLEEP_INDEX", 30, 32);
    public static final MergeVersionType VERSION_BREATH_RATE_DETAIL = new MergeVersionType("VERSION_BREATH_RATE_DETAIL", 31, 33);
    public static final MergeVersionType VERSION_ASSESSMENT_RECORD = new MergeVersionType("VERSION_ASSESSMENT_RECORD", 32, 34);
    public static final MergeVersionType VERSION_SLEEP_DAY_STAT = new MergeVersionType("VERSION_SLEEP_DAY_STAT", 33, 35);
    public static final MergeVersionType VERSION_CERVICAL_SPINE_ACTION = new MergeVersionType("VERSION_CERVICAL_SPINE_ACTION", 34, 36);
    public static final MergeVersionType VERSION_CERVICAL_SPINE = new MergeVersionType("VERSION_CERVICAL_SPINE", 35, 37);
    public static final MergeVersionType VERSION_WRIST_TEMPERATURE = new MergeVersionType("VERSION_WRIST_TEMPERATURE", 36, 38);
    public static final MergeVersionType VERSION_WRIST_TEMPERATURE_STAT = new MergeVersionType("VERSION_WRIST_TEMPERATURE_STAT", 37, 39);
    public static final MergeVersionType VERSION_MENSTRUAL_CYCLE = new MergeVersionType("VERSION_MENSTRUAL_CYCLE", 38, 40);
    public static final MergeVersionType VERSION_MENSTRUAL_CYCLE_SYMPTOM = new MergeVersionType("VERSION_MENSTRUAL_CYCLE_SYMPTOM", 39, 41);
    public static final MergeVersionType VERSION_BLOOD_SUGAR = new MergeVersionType("VERSION_BLOOD_SUGAR", 40, 42);
    public static final MergeVersionType VERSION_BLOOD_SUGAR_STAT = new MergeVersionType("VERSION_BLOOD_SUGAR_STAT", 41, 43);
    public static final MergeVersionType VERSION_BLOOD_SUGAR_WARNING = new MergeVersionType("VERSION_BLOOD_SUGAR_WARNING", 42, 44);
    public static final MergeVersionType VERSION_SNORE_OSA_MODEL = new MergeVersionType("VERSION_SNORE_OSA_MODEL", 43, 45);
    public static final MergeVersionType VERSION_SNORE_OSA_SUM = new MergeVersionType("VERSION_SNORE_OSA_SUM", 44, 46);
    public static final MergeVersionType VERSION_SEDENTARY = new MergeVersionType("VERSION_SEDENTARY", 45, 47);
    public static final MergeVersionType VERSION_SLEEP_RR_INTERVAL = new MergeVersionType("VERSION_SLEEP_RR_INTERVAL", 46, 48);
    public static final MergeVersionType VERSION_PHYSICAL_MENTAL = new MergeVersionType("VERSION_PHYSICAL_MENTAL", 47, 50);
    public static final MergeVersionType VERSION_PHYSICAL_MENTAL_STAT = new MergeVersionType("VERSION_PHYSICAL_MENTAL_STAT", 48, 51);
    public static final MergeVersionType VERSION_SLEEP_HEART_RATE_STAT = new MergeVersionType("VERSION_SLEEP_HEART_RATE_STAT", 49, 52);
    public static final MergeVersionType VERSION_SLEEP_ADVICE = new MergeVersionType("VERSION_SLEEP_ADVICE", 50, 53);
    public static final MergeVersionType VERSION_PHYSICAL_MENTAL_ACHIEVEMENT = new MergeVersionType("VERSION_PHYSICAL_MENTAL_ACHIEVEMENT", 51, 54);
    public static final MergeVersionType VERSION_SUNSHINE_STAT = new MergeVersionType("VERSION_SUNSHINE_STAT", 52, 56);
    public static final MergeVersionType VERSION_SUNSHINE_DETAIL = new MergeVersionType("VERSION_SUNSHINE_DETAIL", 53, 57);
    public static final MergeVersionType VERSION_EXERCISE_INTENSITY = new MergeVersionType("VERSION_EXERCISE_INTENSITY", 54, 58);
    public static final MergeVersionType VERSION_VITAMIN = new MergeVersionType("VERSION_VITAMIN", 55, 59);
    public static final MergeVersionType VERSION_OVULATION = new MergeVersionType("VERSION_OVULATION", 56, 60);
    public static final MergeVersionType VERSION_WEIGHT_GOAL = new MergeVersionType("VERSION_WEIGHT_GOAL", 57, 64);
    public static final MergeVersionType VERSION_STRENGTH_TRAINING_ACTION = new MergeVersionType("VERSION_STRENGTH_TRAINING_ACTION", 58, 67);
    public static final MergeVersionType VERSION_METRIC_DATA = new MergeVersionType("VERSION_METRIC_DATA", 59, 70);

    private static final /* synthetic */ MergeVersionType[] $values() {
        return new MergeVersionType[]{VERSION_STEP_DETAIL, VERSION_STEP_STAT, VERSION_SLEEP_DETAIL, VERSION_SLEEP_STAT, VERSION_HEART_RATE_DETAIL, VERSION_HEART_RATE_STAT, VERSION_SPORT_RECORD_STAT, VERSION_SPORT_RECORD, VERSION_ATRIAL_FIBRIL_DETAIL, VERSION_ATRIAL_WARNING_DETAIL, VERSION_BLOOD_PRESSURE_DETAIL, VERSION_BLOOD_PRESSURE_STAT, VERSION_AUDITION_RECORD_DETAIL, VERSION_AUDITION_RECORD_STAT, VERSION_HEART_RATE_VAR_DETAIL, VERSION_SNORE_STAT, VERSION_STRESS_DETAIL, VERSION_STRESS_STAT, VERSION_STRESS_RELAX_DETAIL, VERSION_COURSE_STAT, VERSION_FIT_COURSE, VERSION_FIT_PLAN, VERSION_ORIGIN_DATA_DETAIL, VERSION_BLOOD_OXYGEN_DETAIL, VERSION_BLOOD_OXYGEN_STAT, VERSION_HEART_RATE_WARNING_DETAIL, VERSION_SNORE_FEATURE, VERSION_SNORE_ENV_NOISE, VERSION_SENSOR_OSA, VERSION_SPO2_WARNING_DETAIL, VERSION_SLEEP_INDEX, VERSION_BREATH_RATE_DETAIL, VERSION_ASSESSMENT_RECORD, VERSION_SLEEP_DAY_STAT, VERSION_CERVICAL_SPINE_ACTION, VERSION_CERVICAL_SPINE, VERSION_WRIST_TEMPERATURE, VERSION_WRIST_TEMPERATURE_STAT, VERSION_MENSTRUAL_CYCLE, VERSION_MENSTRUAL_CYCLE_SYMPTOM, VERSION_BLOOD_SUGAR, VERSION_BLOOD_SUGAR_STAT, VERSION_BLOOD_SUGAR_WARNING, VERSION_SNORE_OSA_MODEL, VERSION_SNORE_OSA_SUM, VERSION_SEDENTARY, VERSION_SLEEP_RR_INTERVAL, VERSION_PHYSICAL_MENTAL, VERSION_PHYSICAL_MENTAL_STAT, VERSION_SLEEP_HEART_RATE_STAT, VERSION_SLEEP_ADVICE, VERSION_PHYSICAL_MENTAL_ACHIEVEMENT, VERSION_SUNSHINE_STAT, VERSION_SUNSHINE_DETAIL, VERSION_EXERCISE_INTENSITY, VERSION_VITAMIN, VERSION_OVULATION, VERSION_WEIGHT_GOAL, VERSION_STRENGTH_TRAINING_ACTION, VERSION_METRIC_DATA};
    }

    static {
        MergeVersionType[] mergeVersionTypeArr$values = $values();
        $VALUES = mergeVersionTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(mergeVersionTypeArr$values);
    }

    private MergeVersionType(String str, int i, int i2) {
        this.value = i2;
    }

    @NotNull
    public static EnumEntries<MergeVersionType> getEntries() {
        return $ENTRIES;
    }

    public static MergeVersionType valueOf(String str) {
        return (MergeVersionType) Enum.valueOf(MergeVersionType.class, str);
    }

    public static MergeVersionType[] values() {
        return (MergeVersionType[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
