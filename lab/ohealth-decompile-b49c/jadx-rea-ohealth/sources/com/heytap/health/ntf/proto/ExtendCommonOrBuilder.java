package com.heytap.health.ntf.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes10.dex */
public interface ExtendCommonOrBuilder extends MessageLiteOrBuilder {
    int getDeviceFlag();

    String getDeviceFrom();

    ByteString getDeviceFromBytes();

    String getDeviceMac();

    ByteString getDeviceMacBytes();

    boolean getHasRead();

    boolean getHasRemoteInput();

    boolean getMultipleLink();

    int getPlatform();

    String getStrFrom();

    ByteString getStrFromBytes();
}
