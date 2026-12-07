package com.heytap.health.ntf.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes10.dex */
public interface MsgPictureProtoOrBuilder extends MessageLiteOrBuilder {
    ByteString getData();

    int getHeight();

    int getIndex();

    String getPicKey();

    ByteString getPicKeyBytes();

    String getPicType();

    ByteString getPicTypeBytes();

    int getWidth();
}
