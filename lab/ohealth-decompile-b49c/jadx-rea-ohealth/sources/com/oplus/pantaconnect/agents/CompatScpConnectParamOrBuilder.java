package com.oplus.pantaconnect.agents;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;

/* loaded from: classes12.dex */
public interface CompatScpConnectParamOrBuilder extends MessageOrBuilder {
    String getAddress();

    ByteString getAddressBytes();

    ByteString getAgentAddress();

    ConnectType getConnectType();

    int getConnectTypeValue();

    int getDeviceType();

    int getPort();
}
