package com.oplus.wearable.linkservice.transport.consult.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes12.dex */
public interface PingOrBuilder extends MessageLiteOrBuilder {
    long getEndTime();

    ByteString getPayload();

    long getResponseTime();

    long getSendTime();
}
