package com.heytap.health.voiceassistant.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* loaded from: classes10.dex */
public interface VAProto$BrnRecommendsResultOrBuilder extends MessageLiteOrBuilder {
    int getCode();

    String getRecommendList(int i);

    ByteString getRecommendListBytes(int i);

    int getRecommendListCount();

    List<String> getRecommendListList();

    String getReqId();

    ByteString getReqIdBytes();
}
