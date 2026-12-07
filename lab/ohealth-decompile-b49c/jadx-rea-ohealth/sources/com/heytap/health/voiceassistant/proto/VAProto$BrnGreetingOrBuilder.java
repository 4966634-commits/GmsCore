package com.heytap.health.voiceassistant.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes10.dex */
public interface VAProto$BrnGreetingOrBuilder extends MessageLiteOrBuilder {
    String getEndTime();

    ByteString getEndTimeBytes();

    String getGreeting();

    ByteString getGreetingBytes();

    String getStartTime();

    ByteString getStartTimeBytes();

    int getType();
}
