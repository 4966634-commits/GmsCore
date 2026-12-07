package com.heytap.health.protocol.fitness;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.tb8;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class GameAssistantProto$GameRoundState extends GeneratedMessageLite<GameAssistantProto$GameRoundState, Builder> implements GameAssistantProto$GameRoundStateOrBuilder {
    private static final GameAssistantProto$GameRoundState DEFAULT_INSTANCE;
    public static final int GAME_ID_FIELD_NUMBER = 1;
    public static final int GAME_NAME_FIELD_NUMBER = 2;
    public static final int GAME_ROUND_NUM_FIELD_NUMBER = 5;
    public static final int GAME_ROUND_STATE_FIELD_NUMBER = 3;
    private static volatile Parser<GameAssistantProto$GameRoundState> PARSER = null;
    public static final int TIMESTAMP_FIELD_NUMBER = 4;
    private int gameId_;
    private String gameName_ = "";
    private int gameRoundNum_;
    private int gameRoundState_;
    private int timestamp_;

    public static final class Builder extends GeneratedMessageLite.Builder<GameAssistantProto$GameRoundState, Builder> implements GameAssistantProto$GameRoundStateOrBuilder {
        public Builder clearGameId() {
            copyOnWrite();
            ((GameAssistantProto$GameRoundState) this.instance).clearGameId();
            return this;
        }

        public Builder clearGameName() {
            copyOnWrite();
            ((GameAssistantProto$GameRoundState) this.instance).clearGameName();
            return this;
        }

        public Builder clearGameRoundNum() {
            copyOnWrite();
            ((GameAssistantProto$GameRoundState) this.instance).clearGameRoundNum();
            return this;
        }

        public Builder clearGameRoundState() {
            copyOnWrite();
            ((GameAssistantProto$GameRoundState) this.instance).clearGameRoundState();
            return this;
        }

        public Builder clearTimestamp() {
            copyOnWrite();
            ((GameAssistantProto$GameRoundState) this.instance).clearTimestamp();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameRoundStateOrBuilder
        public int getGameId() {
            return ((GameAssistantProto$GameRoundState) this.instance).getGameId();
        }

        @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameRoundStateOrBuilder
        public String getGameName() {
            return ((GameAssistantProto$GameRoundState) this.instance).getGameName();
        }

        @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameRoundStateOrBuilder
        public ByteString getGameNameBytes() {
            return ((GameAssistantProto$GameRoundState) this.instance).getGameNameBytes();
        }

        @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameRoundStateOrBuilder
        public int getGameRoundNum() {
            return ((GameAssistantProto$GameRoundState) this.instance).getGameRoundNum();
        }

        @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameRoundStateOrBuilder
        public int getGameRoundState() {
            return ((GameAssistantProto$GameRoundState) this.instance).getGameRoundState();
        }

        @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameRoundStateOrBuilder
        public int getTimestamp() {
            return ((GameAssistantProto$GameRoundState) this.instance).getTimestamp();
        }

        public Builder setGameId(int i) {
            copyOnWrite();
            ((GameAssistantProto$GameRoundState) this.instance).setGameId(i);
            return this;
        }

        public Builder setGameName(String str) {
            copyOnWrite();
            ((GameAssistantProto$GameRoundState) this.instance).setGameName(str);
            return this;
        }

        public Builder setGameNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((GameAssistantProto$GameRoundState) this.instance).setGameNameBytes(byteString);
            return this;
        }

        public Builder setGameRoundNum(int i) {
            copyOnWrite();
            ((GameAssistantProto$GameRoundState) this.instance).setGameRoundNum(i);
            return this;
        }

        public Builder setGameRoundState(int i) {
            copyOnWrite();
            ((GameAssistantProto$GameRoundState) this.instance).setGameRoundState(i);
            return this;
        }

        public Builder setTimestamp(int i) {
            copyOnWrite();
            ((GameAssistantProto$GameRoundState) this.instance).setTimestamp(i);
            return this;
        }

        private Builder() {
            super(GameAssistantProto$GameRoundState.DEFAULT_INSTANCE);
        }
    }

    static {
        GameAssistantProto$GameRoundState gameAssistantProto$GameRoundState = new GameAssistantProto$GameRoundState();
        DEFAULT_INSTANCE = gameAssistantProto$GameRoundState;
        GeneratedMessageLite.registerDefaultInstance(GameAssistantProto$GameRoundState.class, gameAssistantProto$GameRoundState);
    }

    private GameAssistantProto$GameRoundState() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearGameId() {
        this.gameId_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearGameName() {
        this.gameName_ = getDefaultInstance().getGameName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearGameRoundNum() {
        this.gameRoundNum_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearGameRoundState() {
        this.gameRoundState_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTimestamp() {
        this.timestamp_ = 0;
    }

    public static GameAssistantProto$GameRoundState getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static GameAssistantProto$GameRoundState parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (GameAssistantProto$GameRoundState) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static GameAssistantProto$GameRoundState parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (GameAssistantProto$GameRoundState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<GameAssistantProto$GameRoundState> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGameId(int i) {
        this.gameId_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGameName(String str) {
        str.getClass();
        this.gameName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGameNameBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.gameName_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGameRoundNum(int i) {
        this.gameRoundNum_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGameRoundState(int i) {
        this.gameRoundState_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTimestamp(int i) {
        this.timestamp_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = tb8.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new GameAssistantProto$GameRoundState();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001\u0004\u0002Ȉ\u0003\u000b\u0004\u000b\u0005\u000b", new Object[]{"gameId_", "gameName_", "gameRoundState_", "timestamp_", "gameRoundNum_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<GameAssistantProto$GameRoundState> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (GameAssistantProto$GameRoundState.class) {
                    try {
                        defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                            PARSER = defaultInstanceBasedParser;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return defaultInstanceBasedParser;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameRoundStateOrBuilder
    public int getGameId() {
        return this.gameId_;
    }

    @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameRoundStateOrBuilder
    public String getGameName() {
        return this.gameName_;
    }

    @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameRoundStateOrBuilder
    public ByteString getGameNameBytes() {
        return ByteString.copyFromUtf8(this.gameName_);
    }

    @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameRoundStateOrBuilder
    public int getGameRoundNum() {
        return this.gameRoundNum_;
    }

    @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameRoundStateOrBuilder
    public int getGameRoundState() {
        return this.gameRoundState_;
    }

    @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameRoundStateOrBuilder
    public int getTimestamp() {
        return this.timestamp_;
    }

    public static Builder newBuilder(GameAssistantProto$GameRoundState gameAssistantProto$GameRoundState) {
        return DEFAULT_INSTANCE.createBuilder(gameAssistantProto$GameRoundState);
    }

    public static GameAssistantProto$GameRoundState parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (GameAssistantProto$GameRoundState) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static GameAssistantProto$GameRoundState parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (GameAssistantProto$GameRoundState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static GameAssistantProto$GameRoundState parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (GameAssistantProto$GameRoundState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static GameAssistantProto$GameRoundState parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (GameAssistantProto$GameRoundState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static GameAssistantProto$GameRoundState parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (GameAssistantProto$GameRoundState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static GameAssistantProto$GameRoundState parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (GameAssistantProto$GameRoundState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static GameAssistantProto$GameRoundState parseFrom(InputStream inputStream) throws IOException {
        return (GameAssistantProto$GameRoundState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static GameAssistantProto$GameRoundState parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (GameAssistantProto$GameRoundState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static GameAssistantProto$GameRoundState parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (GameAssistantProto$GameRoundState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static GameAssistantProto$GameRoundState parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (GameAssistantProto$GameRoundState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
