package com.heytap.health.ntf.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes10.dex */
public interface BigPictureStyleProtoOrBuilder extends MessageLiteOrBuilder {
    String getBigTitle();

    ByteString getBigTitleBytes();

    String getBody();

    ByteString getBodyBytes();

    BigPictureProto getPicture();

    String getSummary();

    ByteString getSummaryBytes();

    boolean hasPicture();
}
