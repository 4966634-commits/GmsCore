package com.heytap.health.ntf.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* loaded from: classes10.dex */
public interface InboxStyleProtoOrBuilder extends MessageLiteOrBuilder {
    String getBigTitle();

    ByteString getBigTitleBytes();

    String getBody();

    ByteString getBodyBytes();

    String getTexts(int i);

    ByteString getTextsBytes(int i);

    int getTextsCount();

    List<String> getTextsList();
}
