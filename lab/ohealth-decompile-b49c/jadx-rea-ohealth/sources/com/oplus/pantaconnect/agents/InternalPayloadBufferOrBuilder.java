package com.oplus.pantaconnect.agents;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import com.oplus.pantaconnect.agents.InternalPayloadBuffer;

/* loaded from: classes12.dex */
public interface InternalPayloadBufferOrBuilder extends MessageOrBuilder {
    InternalAgentClient getClient();

    InternalAgentClientOrBuilder getClientOrBuilder();

    ByteString getData();

    int getId();

    InternalPayloadBuffer.TransferStatus getStatus();

    int getStatusValue();

    long getTotalLength();

    long getTransferredLength();

    InternalPayloadType getType();

    int getTypeValue();

    boolean hasClient();
}
