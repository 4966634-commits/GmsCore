package com.oplus.pantaconnect.connection;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;

/* loaded from: classes12.dex */
public interface GetModelIdResUriParamsOrBuilder extends MessageOrBuilder {
    int getDeviceType();

    String getModelId();

    ByteString getModelIdBytes();

    String getPackageName();

    ByteString getPackageNameBytes();
}
