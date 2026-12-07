package com.heytap.health.ntf.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes10.dex */
public interface ExtendPushOrBuilder extends MessageLiteOrBuilder {
    String getMockPackageName();

    ByteString getMockPackageNameBytes();

    boolean getPush();

    long getShowAtTime();

    long getShowDuration();

    boolean getTransparent();

    int getTransparentAction();
}
