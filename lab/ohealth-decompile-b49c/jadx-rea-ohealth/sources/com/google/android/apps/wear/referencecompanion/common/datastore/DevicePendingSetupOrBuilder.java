package com.google.android.apps.wear.referencecompanion.common.datastore;

import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes.dex */
public interface DevicePendingSetupOrBuilder extends MessageLiteOrBuilder {
    long getDetectionTimeEpochMillis();

    Device getDevice();

    int getNumSetupAttempts();

    boolean hasDevice();
}
