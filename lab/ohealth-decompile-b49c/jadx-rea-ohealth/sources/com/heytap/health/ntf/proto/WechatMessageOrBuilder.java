package com.heytap.health.ntf.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes10.dex */
public interface WechatMessageOrBuilder extends MessageLiteOrBuilder {
    boolean getCanSlideOut();

    String getContent();

    ByteString getContentBytes();

    Extend getExt();

    String getPackageName();

    ByteString getPackageNameBytes();

    String getTitle();

    ByteString getTitleBytes();

    int getVibrateDuration();

    boolean hasExt();
}
