package com.heytap.health.voiceassistant.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes10.dex */
public interface VAProto$BrnGreetingRequestOrBuilder extends MessageLiteOrBuilder {
    VAProto$BrnDeviceInfo getDeviceInfo();

    String getReqId();

    ByteString getReqIdBytes();

    boolean hasDeviceInfo();
}
