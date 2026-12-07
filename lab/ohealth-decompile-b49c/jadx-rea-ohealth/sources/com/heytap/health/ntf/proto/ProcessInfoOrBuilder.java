package com.heytap.health.ntf.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* loaded from: classes10.dex */
public interface ProcessInfoOrBuilder extends MessageLiteOrBuilder {
    int getAllSteps();

    int getBgColor();

    int getCurrentStep();

    int getForeColor();

    String getImageKey();

    ByteString getImageKeyBytes();

    String getNodeName(int i);

    ByteString getNodeNameBytes(int i);

    int getNodeNameCount();

    List<String> getNodeNameList();

    int getPercent();
}
