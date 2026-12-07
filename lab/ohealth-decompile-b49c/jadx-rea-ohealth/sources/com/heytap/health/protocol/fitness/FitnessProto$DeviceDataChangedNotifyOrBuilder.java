package com.heytap.health.protocol.fitness;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes11.dex */
public interface FitnessProto$DeviceDataChangedNotifyOrBuilder extends MessageLiteOrBuilder {
    int getDataChangeTime();

    int getDataType();

    String getExtra();

    ByteString getExtraBytes();
}
