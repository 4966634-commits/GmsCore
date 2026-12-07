package com.heytap.health.ntf.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes10.dex */
public interface SimpleNotificationProtoOrBuilder extends MessageLiteOrBuilder {
    int getId();

    String getKey();

    ByteString getKeyBytes();

    String getPkgName();

    ByteString getPkgNameBytes();

    long getPostTime();

    String getTag();

    ByteString getTagBytes();
}
