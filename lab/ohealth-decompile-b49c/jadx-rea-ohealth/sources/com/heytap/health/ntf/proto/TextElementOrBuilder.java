package com.heytap.health.ntf.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes10.dex */
public interface TextElementOrBuilder extends MessageLiteOrBuilder {
    int getColor();

    long getCountDownTarget();

    String getLevel();

    ByteString getLevelBytes();

    boolean getStartText();

    int getStep();

    String getText();

    ByteString getTextBytes();
}
