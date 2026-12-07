package com.heytap.wearable.watch;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes7.dex */
public interface ClockMessageProto$AlarmMessageOrBuilder extends MessageLiteOrBuilder {
    int getAlarmId();

    int getAlarmLaterEnable();

    String getAlarmName();

    ByteString getAlarmNameBytes();

    int getAlarmStatus();

    long getAlarmTime();
}
