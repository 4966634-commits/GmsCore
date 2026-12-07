package com.heytap.health.protocol.fitness;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes11.dex */
public interface FitnessProto$EcgActiveStateReplyOrBuilder extends MessageLiteOrBuilder {
    long getActiveTime();

    String getArea();

    ByteString getAreaBytes();

    boolean getIsAreaInWhitelist();

    int getRegistrationState();

    int getType();

    int getValue();
}
