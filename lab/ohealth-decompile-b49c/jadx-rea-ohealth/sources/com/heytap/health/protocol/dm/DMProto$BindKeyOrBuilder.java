package com.heytap.health.protocol.dm;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes11.dex */
public interface DMProto$BindKeyOrBuilder extends MessageLiteOrBuilder {
    String getBindKey();

    ByteString getBindKeyBytes();

    String getSecretBindKey();

    ByteString getSecretBindKeyBytes();
}
