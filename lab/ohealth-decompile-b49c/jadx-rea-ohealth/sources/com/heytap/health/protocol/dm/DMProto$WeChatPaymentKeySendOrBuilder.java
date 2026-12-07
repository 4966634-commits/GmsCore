package com.heytap.health.protocol.dm;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes11.dex */
public interface DMProto$WeChatPaymentKeySendOrBuilder extends MessageLiteOrBuilder {
    String getPrivateKey();

    ByteString getPrivateKeyBytes();

    String getPublicKey();

    ByteString getPublicKeyBytes();
}
