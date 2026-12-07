package com.heytap.health.ntf.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* loaded from: classes10.dex */
public interface ParsedNotificationActionProtoOrBuilder extends MessageLiteOrBuilder {
    boolean getAllowGeneratedReplies();

    RemoteInputProto getBackingRemoteInputs(int i);

    int getBackingRemoteInputsCount();

    List<RemoteInputProto> getBackingRemoteInputsList();

    boolean getHintDisplayActionInline();

    String getIntentId();

    ByteString getIntentIdBytes();

    boolean getIsWatchContentIntent();

    ParsedRemoteInputProto getRemoteInputs(int i);

    int getRemoteInputsCount();

    List<ParsedRemoteInputProto> getRemoteInputsList();

    String getReply();

    ByteString getReplyBytes();

    String getTitle();

    ByteString getTitleBytes();

    ParsedWatchIntentProto getWatchIntent();

    boolean hasWatchIntent();
}
