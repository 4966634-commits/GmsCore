package com.oplus.pantaconnect.agents;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;

/* loaded from: classes12.dex */
public interface InternalRawConnectionOrBuilder extends MessageOrBuilder {
    ConnectType getConnectType();

    int getConnectTypeValue();

    long getConnectionId();

    String getDeviceAddress();

    ByteString getDeviceAddressBytes();
}
