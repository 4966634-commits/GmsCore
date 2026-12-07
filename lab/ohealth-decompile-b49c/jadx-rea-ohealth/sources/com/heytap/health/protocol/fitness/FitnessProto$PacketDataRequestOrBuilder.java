package com.heytap.health.protocol.fitness;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes11.dex */
public interface FitnessProto$PacketDataRequestOrBuilder extends MessageLiteOrBuilder {
    int getIndex();

    String getSessionId();

    ByteString getSessionIdBytes();

    int getStartTimestamp();
}
