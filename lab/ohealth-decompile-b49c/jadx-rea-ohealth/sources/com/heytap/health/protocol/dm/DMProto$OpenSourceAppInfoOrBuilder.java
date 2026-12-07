package com.heytap.health.protocol.dm;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes11.dex */
public interface DMProto$OpenSourceAppInfoOrBuilder extends MessageLiteOrBuilder {
    String getName();

    ByteString getNameBytes();

    String getPackage();

    ByteString getPackageBytes();

    String getVersion();

    ByteString getVersionBytes();
}
