package com.heytap.health.protocol.cardiovascular;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes11.dex */
public interface CardiovascularProto$AssessmentRecordDataOrBuilder extends MessageLiteOrBuilder {
    CardiovascularProto$BloodPressureInfo getBloodPressureInfo();

    CardiovascularProto$BodyRecoveryInfo getBodyRecoveryInfo();

    CardiovascularProto$CardioHistoryInfo getCardioHistoryInfo();

    int getDegreeVascularElasticity();

    int getEcgDiagnosisResults();

    String getEcgId();

    ByteString getEcgIdBytes();

    int getEndTime();

    String getExtra();

    ByteString getExtraBytes();

    String getFocusMeasurementItems();

    ByteString getFocusMeasurementItemsBytes();

    int getHeartRate();

    CardiovascularProto$HrvInfo getHrvInfo();

    float getPwv();

    String getPwvId();

    ByteString getPwvIdBytes();

    CardiovascularProto$ScoreAnalysisV1 getScoreAnalysis();

    CardiovascularProto$SingleOsaInfoV1 getSingleOsaInfo();

    CardiovascularProto$SingleSleepInfoV1 getSingleSleepInfo();

    CardiovascularProto$MultipleSignsAnalysisV1 getSleepCrossAnalysis();

    CardiovascularProto$SnoreAnalysisV1 getSnoreAnalysis();

    int getSpo2();

    int getStartTime();

    int getStress();

    CardiovascularProto$TempCrossAnalysisV1 getTempCrossAnalysis();

    int getTotalMeasurementItems();

    CardiovascularProto$UserBodyInfoV1 getUserBodyInfo();

    String getValidMeasurementItems();

    ByteString getValidMeasurementItemsBytes();

    CardiovascularProto$VascularAgeInfo getVascularAge();

    int getVersion();

    CardiovascularProto$WristTemperatureInfoV1 getWristTemperatureInfo();

    boolean hasBloodPressureInfo();

    boolean hasBodyRecoveryInfo();

    boolean hasCardioHistoryInfo();

    boolean hasHrvInfo();

    boolean hasScoreAnalysis();

    boolean hasSingleOsaInfo();

    boolean hasSingleSleepInfo();

    boolean hasSleepCrossAnalysis();

    boolean hasSnoreAnalysis();

    boolean hasTempCrossAnalysis();

    boolean hasUserBodyInfo();

    boolean hasVascularAge();

    boolean hasWristTemperatureInfo();
}
