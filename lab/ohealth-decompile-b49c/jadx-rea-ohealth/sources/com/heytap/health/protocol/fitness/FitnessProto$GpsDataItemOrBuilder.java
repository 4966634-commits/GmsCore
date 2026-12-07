package com.heytap.health.protocol.fitness;

import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes11.dex */
public interface FitnessProto$GpsDataItemOrBuilder extends MessageLiteOrBuilder {
    double getLatitude();

    double getLongitude();

    int getSpeed();

    int getState();

    int getTimeStamp();
}
