package com.heytap.health.voiceassistant.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* loaded from: classes10.dex */
public interface VAProto$BrnGreetingResultOrBuilder extends MessageLiteOrBuilder {
    int getCode();

    VAProto$BrnGreeting getGreetingList(int i);

    int getGreetingListCount();

    List<VAProto$BrnGreeting> getGreetingListList();

    String getReqId();

    ByteString getReqIdBytes();
}
