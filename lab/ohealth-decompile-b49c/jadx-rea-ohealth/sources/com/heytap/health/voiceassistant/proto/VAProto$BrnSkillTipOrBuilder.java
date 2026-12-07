package com.heytap.health.voiceassistant.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* loaded from: classes10.dex */
public interface VAProto$BrnSkillTipOrBuilder extends MessageLiteOrBuilder {
    int getId();

    String getName();

    ByteString getNameBytes();

    String getTipsInfo(int i);

    ByteString getTipsInfoBytes(int i);

    int getTipsInfoCount();

    List<String> getTipsInfoList();
}
