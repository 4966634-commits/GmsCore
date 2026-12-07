package com.oplus.pantaconnect.agents;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;

/* loaded from: classes12.dex */
public interface RawConnectParamsOrBuilder extends MessageOrBuilder {
    String getAddress();

    ByteString getAddressBytes();

    ConnectType getConnectType();

    int getConnectTypeValue();

    int getDeviceType();

    int getPort();

    long getTimeout();
}
