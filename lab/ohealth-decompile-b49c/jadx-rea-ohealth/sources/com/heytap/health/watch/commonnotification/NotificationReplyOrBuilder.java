package com.heytap.health.watch.commonnotification;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes2.dex */
public interface NotificationReplyOrBuilder extends MessageLiteOrBuilder {
    String getReplyText();

    ByteString getReplyTextBytes();

    String getStrKey();

    ByteString getStrKeyBytes();
}
