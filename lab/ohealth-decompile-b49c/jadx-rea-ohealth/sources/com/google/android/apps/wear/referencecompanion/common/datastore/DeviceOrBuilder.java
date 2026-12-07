package com.google.android.apps.wear.referencecompanion.common.datastore;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes.dex */
public interface DeviceOrBuilder extends MessageLiteOrBuilder {
    String getMacAddress();

    ByteString getMacAddressBytes();

    String getModelId();

    ByteString getModelIdBytes();
}
