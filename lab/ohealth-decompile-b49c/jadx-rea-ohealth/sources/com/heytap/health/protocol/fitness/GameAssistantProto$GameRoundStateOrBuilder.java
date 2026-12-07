package com.heytap.health.protocol.fitness;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes11.dex */
public interface GameAssistantProto$GameRoundStateOrBuilder extends MessageLiteOrBuilder {
    int getGameId();

    String getGameName();

    ByteString getGameNameBytes();

    int getGameRoundNum();

    int getGameRoundState();

    int getTimestamp();
}
