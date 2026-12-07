package com.lifesense.plugin.ble.data.tracker.setting;

import androidx.media3.extractor.ts.TsExtractor;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;

/* loaded from: classes7.dex */
public enum ATDataQueryCmd {
    All(255),
    BuriedPoint(240),
    BuriedPointSummary(241),
    HeartRate(1),
    Sleep(2),
    ExerciseSpeed(3),
    ExerciseHeartRate(4),
    ExerciseCalories(5),
    RestingHeartRate(6),
    StepRecordOfHistory(7),
    StepRecord(8),
    HeartRateRecord(9),
    CharageRecord(10),
    BacklightBrightness(11),
    DialStyle(12),
    ExerciseStep(13),
    ExerciseSpeedWithImperial(14),
    HeartRateZone(15),
    StepOfHour(129),
    StepOfDay(130),
    Exercise(FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE),
    BloodOxygen(132),
    Meditation(FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE),
    SleepReport(134),
    BloodOxygenRecord(135),
    CustomHeartRate(TsExtractor.TS_STREAM_TYPE_DTS_HD),
    ContinuousBloodOxygen(137);

    private int value;

    ATDataQueryCmd(int i) {
        this.value = i;
    }

    public static ATDataQueryCmd getDataType(int i) {
        for (ATDataQueryCmd aTDataQueryCmd : values()) {
            if (aTDataQueryCmd.getValue() == i) {
                return aTDataQueryCmd;
            }
        }
        return All;
    }

    public int getValue() {
        return this.value;
    }
}
