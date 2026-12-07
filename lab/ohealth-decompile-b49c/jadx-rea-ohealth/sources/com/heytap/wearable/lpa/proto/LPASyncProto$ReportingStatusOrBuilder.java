package com.heytap.wearable.lpa.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes7.dex */
public interface LPASyncProto$ReportingStatusOrBuilder extends MessageLiteOrBuilder {
    String getActiveIccid();

    ByteString getActiveIccidBytes();

    int getStatus();
}
