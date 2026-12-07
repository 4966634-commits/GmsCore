package com.heytap.health.voiceassistant.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* loaded from: classes10.dex */
public interface VAProto$BrnSkillDetailOrBuilder extends MessageLiteOrBuilder {
    String getDesc();

    ByteString getDescBytes();

    String getFunctionInfo();

    ByteString getFunctionInfoBytes();

    String getName();

    ByteString getNameBytes();

    int getSkillId();

    VAProto$BrnSkillTip getTips(int i);

    int getTipsCount();

    List<VAProto$BrnSkillTip> getTipsList();
}
