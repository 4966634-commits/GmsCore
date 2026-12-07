package com.heytap.health.protocol.fitness;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import com.heytap.health.protocol.fitness.FitnessProto$PushData;

/* loaded from: classes11.dex */
public interface FitnessProto$PushDataOrBuilder extends MessageLiteOrBuilder {
    FitnessProto$DailyActivityContent getActivityContent();

    FitnessProto$AFibContent getAfibContent();

    FitnessProto$PushData.ContentCase getContentCase();

    FitnessProto$ECGReportContent getEcgReportContent();

    FitnessProto$FallRecord getFallRecordContent();

    FitnessProto$HeartRateContent getHeartRateContent();

    FitnessProto$PraiseContent getPraiseContent();

    int getTime();

    FitnessProto$PushDataType getType();

    int getTypeValue();

    String getUserId();

    ByteString getUserIdBytes();

    String getUserNickname();

    ByteString getUserNicknameBytes();

    boolean hasActivityContent();

    boolean hasAfibContent();

    boolean hasEcgReportContent();

    boolean hasFallRecordContent();

    boolean hasHeartRateContent();

    boolean hasPraiseContent();
}
