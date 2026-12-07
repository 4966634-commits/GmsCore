package com.heytap.health.voiceassistant.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes10.dex */
public interface VAProto$BrnSkillDetailResultOrBuilder extends MessageLiteOrBuilder {
    int getCode();

    String getReqId();

    ByteString getReqIdBytes();

    VAProto$BrnSkillDetail getSkillDetail();

    boolean hasSkillDetail();
}
