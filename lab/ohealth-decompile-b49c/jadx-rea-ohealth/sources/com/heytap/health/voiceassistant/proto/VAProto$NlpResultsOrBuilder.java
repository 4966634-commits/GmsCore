package com.heytap.health.voiceassistant.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes10.dex */
public interface VAProto$NlpResultsOrBuilder extends MessageLiteOrBuilder {
    String getIntent();

    ByteString getIntentBytes();

    int getMsgId();

    String getResults();

    ByteString getResultsBytes();

    String getSkill();

    ByteString getSkillBytes();
}
