package com.heytap.health.protocol.fitness;

import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes11.dex */
public interface FitnessProtoV2$PhysicalMentalHealthIndexDataItmeOrBuilder extends MessageLiteOrBuilder {
    FitnessProtoV2$Achievement getAchievementData();

    int getAvgHrv();

    int getAvgStressState();

    int getAvgStressValue();

    int getDayStartTime();

    boolean hasAchievementData();
}
