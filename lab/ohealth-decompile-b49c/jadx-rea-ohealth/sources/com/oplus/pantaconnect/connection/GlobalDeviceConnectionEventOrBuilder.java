package com.oplus.pantaconnect.connection;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import com.oplus.pantaconnect.connection.GlobalDeviceConnectionEvent;

/* loaded from: classes12.dex */
public interface GlobalDeviceConnectionEventOrBuilder extends MessageOrBuilder {
    ByteString getDisplayDevice();

    ByteString getExtra();

    ByteString getResult();

    GlobalDeviceConnectionEvent.EventType getType();

    int getTypeValue();
}
