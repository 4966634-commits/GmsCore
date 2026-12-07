package com.oplus.pantaconnect.connection;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;

/* loaded from: classes12.dex */
public interface PhyLinkUpdateEventOrBuilder extends MessageOrBuilder {
    int getLinkFreq();

    int getLinkState();

    int getLinkType();

    String getNetDevice();

    ByteString getNetDeviceBytes();
}
