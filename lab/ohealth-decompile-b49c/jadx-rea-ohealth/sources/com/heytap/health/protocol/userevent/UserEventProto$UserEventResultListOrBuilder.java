package com.heytap.health.protocol.userevent;

import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* loaded from: classes11.dex */
public interface UserEventProto$UserEventResultListOrBuilder extends MessageLiteOrBuilder {
    UserEventProto$UserEventResult getEvent(int i);

    int getEventCount();

    List<UserEventProto$UserEventResult> getEventList();
}
