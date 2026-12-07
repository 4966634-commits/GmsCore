package com.oplus.pantaconnect.discovery;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import com.oplus.pantaconnect.discovery.DiscoveryEvent;

/* loaded from: classes12.dex */
public interface DiscoveryEventOrBuilder extends MessageOrBuilder {
    ByteString getData();

    DiscoveryEvent.EventType getType();

    int getTypeValue();
}
