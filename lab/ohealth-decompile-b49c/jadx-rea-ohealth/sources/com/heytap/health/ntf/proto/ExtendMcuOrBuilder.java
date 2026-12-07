package com.heytap.health.ntf.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes10.dex */
public interface ExtendMcuOrBuilder extends MessageLiteOrBuilder {
    long getAppData();

    boolean getHasRtosUserDate();

    int getRtosUserDate();

    String getWechatCodeFormat();

    ByteString getWechatCodeFormatBytes();

    String getWechatPicPath();

    ByteString getWechatPicPathBytes();

    ByteString getWechatPicture();

    int getWechatType();

    String getWinName();

    ByteString getWinNameBytes();
}
