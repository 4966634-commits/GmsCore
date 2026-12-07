package com.heytap.wearable.watchnetnumber.proto;

import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.StringValue;

/* loaded from: classes7.dex */
public interface WNNProto$MarkerDataOrBuilder extends MessageLiteOrBuilder {
    StringValue getClassify();

    int getCounter();

    boolean getIsCustomMark();

    boolean getIsNoMark();

    boolean getIsUploaded();

    int getRiskLevel();

    int getTagType();

    boolean hasClassify();
}
