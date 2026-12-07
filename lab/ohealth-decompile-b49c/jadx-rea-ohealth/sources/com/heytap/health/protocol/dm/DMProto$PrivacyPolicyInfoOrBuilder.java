package com.heytap.health.protocol.dm;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes11.dex */
public interface DMProto$PrivacyPolicyInfoOrBuilder extends MessageLiteOrBuilder {
    long getClickTime();

    String getSn();

    ByteString getSnBytes();

    String getVersion();

    ByteString getVersionBytes();
}
