package com.oplus.pantaconnect.connection;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;

/* loaded from: classes12.dex */
public interface GetConnectionListParamsOrBuilder extends MessageOrBuilder {
    int getConnectorType();

    String getDeviceId();

    ByteString getDeviceIdBytes();
}
