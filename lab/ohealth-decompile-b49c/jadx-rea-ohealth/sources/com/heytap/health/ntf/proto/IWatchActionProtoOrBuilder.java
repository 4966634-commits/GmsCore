package com.heytap.health.ntf.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes10.dex */
public interface IWatchActionProtoOrBuilder extends MessageLiteOrBuilder {
    boolean getAllowGeneratedReplies();

    boolean getHintDisplayActionInline();

    String getIntentId();

    ByteString getIntentIdBytes();

    boolean getIsWatchContentIntent();

    ParsedRemoteInputProto getRemoteInputs();

    String getReply();

    ByteString getReplyBytes();

    String getTitle();

    ByteString getTitleBytes();

    boolean hasRemoteInputs();
}
