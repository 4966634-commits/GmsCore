package com.heytap.wearable.lpa.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes7.dex */
public interface LPASyncProto$LPAProfileOrBuilder extends MessageLiteOrBuilder {
    int getProfileActive();

    String getProfileAid();

    ByteString getProfileAidBytes();

    String getProfileIccid();

    ByteString getProfileIccidBytes();

    String getProfileImsi();

    ByteString getProfileImsiBytes();

    String getProfileName();

    ByteString getProfileNameBytes();

    String getProfileNickname();

    ByteString getProfileNicknameBytes();

    String getProviderName();

    ByteString getProviderNameBytes();
}
