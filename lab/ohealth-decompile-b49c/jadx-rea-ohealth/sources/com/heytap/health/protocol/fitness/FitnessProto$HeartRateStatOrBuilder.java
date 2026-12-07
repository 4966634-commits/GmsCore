package com.heytap.health.protocol.fitness;

import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes11.dex */
public interface FitnessProto$HeartRateStatOrBuilder extends MessageLiteOrBuilder {
    int getAvgWalkHeartRate();

    int getRestHeartRate();

    int getSleepHeartRate();

    int getTimestamp();
}
