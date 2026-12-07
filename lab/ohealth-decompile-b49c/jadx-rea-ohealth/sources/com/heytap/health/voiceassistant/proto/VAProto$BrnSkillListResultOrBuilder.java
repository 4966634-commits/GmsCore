package com.heytap.health.voiceassistant.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* loaded from: classes10.dex */
public interface VAProto$BrnSkillListResultOrBuilder extends MessageLiteOrBuilder {
    int getCode();

    String getReqId();

    ByteString getReqIdBytes();

    VAProto$BrnSkillEntry getSkillList(int i);

    int getSkillListCount();

    List<VAProto$BrnSkillEntry> getSkillListList();
}
