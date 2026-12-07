package com.heytap.wearable.watchnetnumber.proto;

import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.StringValue;

/* loaded from: classes7.dex */
public interface WNNProto$RecognitionNumberOrBuilder extends MessageLiteOrBuilder {
    StringValue getAddress();

    StringValue getLogo();

    WNNProto$MarkerData getMarkerData();

    StringValue getName();

    boolean hasAddress();

    boolean hasLogo();

    boolean hasMarkerData();

    boolean hasName();
}
