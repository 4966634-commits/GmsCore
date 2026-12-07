package com.heytap.health.protocol.fitness;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes11.dex */
public interface FitnessProto$SleepDataOrBuilder extends MessageLiteOrBuilder {
    int getIndex();

    int getStartTime();

    ByteString getState();
}
