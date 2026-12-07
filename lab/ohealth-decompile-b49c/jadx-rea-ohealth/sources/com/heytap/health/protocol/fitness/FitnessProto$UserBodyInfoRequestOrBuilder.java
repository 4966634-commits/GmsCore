package com.heytap.health.protocol.fitness;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import com.heytap.health.protocol.userinfo.UserInfoProto$UserInfo;

/* loaded from: classes11.dex */
public interface FitnessProto$UserBodyInfoRequestOrBuilder extends MessageLiteOrBuilder {
    String getExtra();

    ByteString getExtraBytes();

    UserInfoProto$UserInfo getUserinfo();

    boolean hasUserinfo();
}
