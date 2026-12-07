package com.heytap.health.ntf.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* loaded from: classes10.dex */
public interface MessagingStyleProtoOrBuilder extends MessageLiteOrBuilder {
    String getBody();

    ByteString getBodyBytes();

    String getDeviceUser();

    MsgPictureProto getDeviceUserAvatar();

    ByteString getDeviceUserBytes();

    String getDeviceUserKey();

    ByteString getDeviceUserKeyBytes();

    boolean getIsGroupConversation();

    ChatMessageProto getMessages(int i);

    int getMessagesCount();

    List<ChatMessageProto> getMessagesList();

    String getTitle();

    ByteString getTitleBytes();

    boolean hasDeviceUserAvatar();
}
