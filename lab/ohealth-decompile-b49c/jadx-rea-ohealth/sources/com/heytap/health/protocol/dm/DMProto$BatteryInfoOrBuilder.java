package com.heytap.health.protocol.dm;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes11.dex */
public interface DMProto$BatteryInfoOrBuilder extends MessageLiteOrBuilder {
    int getBatteryPercent();

    String getDeviceMac();

    ByteString getDeviceMacBytes();

    int getIsCharging();
}
