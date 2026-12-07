package com.heytap.health.protocol.fitness;

import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes11.dex */
public interface FitnessProtoV2$SHSettingsDataOrBuilder extends MessageLiteOrBuilder {
    FitnessProtoV2$SettingsEnableData getAFib();

    FitnessProtoV2$SettingsGoalData getActivityGoal();

    FitnessProtoV2$SettingsEnableData getActivityGoalComplete();

    FitnessProtoV2$SettingsEnableData getBreatheRate();

    FitnessProtoV2$SettingsEnableData getButtonToPauseOrResume();

    FitnessProtoV2$SettingsGoalData getCalorie();

    FitnessProtoV2$SettingsEnableData getContinueSportReminder();

    FitnessProtoV2$SettingsEnableData getEndSportReminder();

    FitnessProtoV2$SettingsGoalData getExerciseTimeGoal();

    FitnessProtoV2$SettingsEnableData getHealthDailyReport();

    FitnessProtoV2$SettingsEnableData getHealthWeekReport();

    FitnessProtoV2$AutoMeasureHeartRateSettingsData getHeartRate();

    FitnessProtoV2$SettingsEnableData getOsa();

    FitnessProtoV2$QuietHeartRateSettingsData getQuietHeartRate();

    FitnessProtoV2$SedentaryReminderSettingsData getSedentary();

    FitnessProtoV2$SettingsEnableData getSleepRem();

    FitnessProtoV2$SettingsEnableData getSpo2AllDayMonitor();

    FitnessProtoV2$Spo2LowWarningSettingsData getSpo2LowWarning();

    FitnessProtoV2$SettingsEnableData getSportsAutoPause();

    FitnessProtoV2$SportsAutoRecognizeSettingsData getSportsAutoRecognize();

    FitnessProtoV2$SettingsEnableData getSportsDoubleVoiceBroadcast();

    FitnessProtoV2$SportsHeartRateSettingsData getSportsHeartRate();

    FitnessProtoV2$SettingsEnableData getSportsVoiceBroadcast();

    FitnessProtoV2$SettingsGoalData getStep();

    FitnessProtoV2$StressSettingsData getStress();

    FitnessProtoV2$SettingsEnableData getTumble();

    boolean hasAFib();

    boolean hasActivityGoal();

    boolean hasActivityGoalComplete();

    boolean hasBreatheRate();

    boolean hasButtonToPauseOrResume();

    boolean hasCalorie();

    boolean hasContinueSportReminder();

    boolean hasEndSportReminder();

    boolean hasExerciseTimeGoal();

    boolean hasHealthDailyReport();

    boolean hasHealthWeekReport();

    boolean hasHeartRate();

    boolean hasOsa();

    boolean hasQuietHeartRate();

    boolean hasSedentary();

    boolean hasSleepRem();

    boolean hasSpo2AllDayMonitor();

    boolean hasSpo2LowWarning();

    boolean hasSportsAutoPause();

    boolean hasSportsAutoRecognize();

    boolean hasSportsDoubleVoiceBroadcast();

    boolean hasSportsHeartRate();

    boolean hasSportsVoiceBroadcast();

    boolean hasStep();

    boolean hasStress();

    boolean hasTumble();
}
