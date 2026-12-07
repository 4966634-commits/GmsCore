package com.heytap.health.ntf.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* loaded from: classes10.dex */
public interface ActionReplyProtoOrBuilder extends MessageLiteOrBuilder {
    String getIntentId();

    ByteString getIntentIdBytes();

    WatchReplyProto getReply(int i);

    int getReplyCount();

    List<WatchReplyProto> getReplyList();
}
