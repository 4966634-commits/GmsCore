package com.heytap.health.protocol.dm;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes11.dex */
public interface DMProto$NotifyDisconnectResponseOrBuilder extends MessageLiteOrBuilder {
    String getMsg();

    ByteString getMsgBytes();

    int getState();
}
