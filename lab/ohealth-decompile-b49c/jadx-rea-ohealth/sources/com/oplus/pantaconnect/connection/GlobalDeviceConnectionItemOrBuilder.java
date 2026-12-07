package com.oplus.pantaconnect.connection;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;

/* loaded from: classes12.dex */
public interface GlobalDeviceConnectionItemOrBuilder extends MessageOrBuilder {
    String getAddress();

    ByteString getAddressBytes();

    int getChannelType();

    int getConnectType();

    String getIp();

    ByteString getIpBytes();

    String getSsid();

    ByteString getSsidBytes();

    int getVLinkType();
}
