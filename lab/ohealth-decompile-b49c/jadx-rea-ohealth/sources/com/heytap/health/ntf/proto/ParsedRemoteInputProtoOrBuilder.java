package com.heytap.health.ntf.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* loaded from: classes10.dex */
public interface ParsedRemoteInputProtoOrBuilder extends MessageLiteOrBuilder {
    boolean getAllowFreeFormInput();

    String getChoices(int i);

    ByteString getChoicesBytes(int i);

    int getChoicesCount();

    List<String> getChoicesList();

    String getLabel();

    ByteString getLabelBytes();

    String getResultKey();

    ByteString getResultKeyBytes();
}
