package com.heytap.health.protocol.fitness;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes11.dex */
public interface FitnessProto$EcgActiveStateOrBuilder extends MessageLiteOrBuilder {
    long getActiveTime();

    String getArea();

    ByteString getAreaBytes();

    int getCompatVersion();

    boolean getIsAreaInWhitelist();

    int getRegistrationState();

    int getType();

    int getValue();
}
