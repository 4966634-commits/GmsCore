package com.heytap.wearable.watchnetnumber.proto;

import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.StringValue;

/* loaded from: classes7.dex */
public interface WNNProto$WNNNumberQueryResultOrBuilder extends MessageLiteOrBuilder {
    WNNProto$WNNNumberQueryResultCode getCode();

    int getCodeValue();

    StringValue getNumber();

    WNNProto$RecognitionNumber getValue();

    boolean hasNumber();

    boolean hasValue();
}
