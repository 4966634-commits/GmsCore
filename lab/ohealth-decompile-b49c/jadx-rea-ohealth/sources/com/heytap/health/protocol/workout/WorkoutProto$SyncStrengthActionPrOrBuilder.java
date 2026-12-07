package com.heytap.health.protocol.workout;

import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes11.dex */
public interface WorkoutProto$SyncStrengthActionPrOrBuilder extends MessageLiteOrBuilder {
    WorkoutProto$StrengthPrSyncAction getAction();

    int getActionValue();

    WorkoutProto$StrengthActionPrData getPrData();

    int getProtocolVersion();

    int getResultCode();

    int getUpdatedAt();

    boolean hasPrData();

    boolean hasResultCode();
}
