package com.heytap.health.ntf.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes10.dex */
public interface VerifyCodeStyleProtoOrBuilder extends MessageLiteOrBuilder {
    String getBody();

    ByteString getBodyBytes();

    String getUuidKey();

    ByteString getUuidKeyBytes();

    String getVerifyCode();

    ByteString getVerifyCodeBytes();

    ByteString getVerifyCodeEncode();
}
