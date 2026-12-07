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
public final class GameAssistantProto$GameState extends GeneratedMessageLite<GameAssistantProto$GameState, Builder> implements GameAssistantProto$GameStateOrBuilder {
    private static final GameAssistantProto$GameState DEFAULT_INSTANCE;
    public static final int GAME_ID_FIELD_NUMBER = 1;
    public static final int GAME_NAME_FIELD_NUMBER = 2;
    public static final int GAME_STATE_FIELD_NUMBER = 3;
    public static final int ICON_FIELD_NUMBER = 5;
    private static volatile Parser<GameAssistantProto$GameState> PARSER = null;
    public static final int TIMESTAMP_FIELD_NUMBER = 4;
    private int gameId_;
    private int gameState_;
    private int timestamp_;
    private String gameName_ = "";
    private ByteString icon_ = ByteString.EMPTY;

    public static final class Builder extends GeneratedMessageLite.Builder<GameAssistantProto$GameState, Builder> implements GameAssistantProto$GameStateOrBuilder {
        public Builder clearGameId() {
            copyOnWrite();
            ((GameAssistantProto$GameState) this.instance).clearGameId();
            return this;
        }

        public Builder clearGameName() {
            copyOnWrite();
            ((GameAssistantProto$GameState) this.instance).clearGameName();
            return this;
        }

        public Builder clearGameState() {
            copyOnWrite();
            ((GameAssistantProto$GameState) this.instance).clearGameState();
            return this;
        }

        public Builder clearIcon() {
            copyOnWrite();
            ((GameAssistantProto$GameState) this.instance).clearIcon();
            return this;
        }

        public Builder clearTimestamp() {
            copyOnWrite();
            ((GameAssistantProto$GameState) this.instance).clearTimestamp();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameStateOrBuilder
        public int getGameId() {
            return ((GameAssistantProto$GameState) this.instance).getGameId();
        }

        @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameStateOrBuilder
        public String getGameName() {
            return ((GameAssistantProto$GameState) this.instance).getGameName();
        }

        @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameStateOrBuilder
        public ByteString getGameNameBytes() {
            return ((GameAssistantProto$GameState) this.instance).getGameNameBytes();
        }

        @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameStateOrBuilder
        public int getGameState() {
            return ((GameAssistantProto$GameState) this.instance).getGameState();
        }

        @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameStateOrBuilder
        public ByteString getIcon() {
            return ((GameAssistantProto$GameState) this.instance).getIcon();
        }

        @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameStateOrBuilder
        public int getTimestamp() {
            return ((GameAssistantProto$GameState) this.instance).getTimestamp();
        }

        public Builder setGameId(int i) {
            copyOnWrite();
            ((GameAssistantProto$GameState) this.instance).setGameId(i);
            return this;
        }

        public Builder setGameName(String str) {
            copyOnWrite();
            ((GameAssistantProto$GameState) this.instance).setGameName(str);
            return this;
        }

        public Builder setGameNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((GameAssistantProto$GameState) this.instance).setGameNameBytes(byteString);
            return this;
        }

        public Builder setGameState(int i) {
            copyOnWrite();
            ((GameAssistantProto$GameState) this.instance).setGameState(i);
            return this;
        }

        public Builder setIcon(ByteString byteString) {
            copyOnWrite();
            ((GameAssistantProto$GameState) this.instance).setIcon(byteString);
            return this;
        }

        public Builder setTimestamp(int i) {
            copyOnWrite();
            ((GameAssistantProto$GameState) this.instance).setTimestamp(i);
            return this;
        }

        private Builder() {
            super(GameAssistantProto$GameState.DEFAULT_INSTANCE);
        }
    }

    static {
        GameAssistantProto$GameState gameAssistantProto$GameState = new GameAssistantProto$GameState();
        DEFAULT_INSTANCE = gameAssistantProto$GameState;
        GeneratedMessageLite.registerDefaultInstance(GameAssistantProto$GameState.class, gameAssistantProto$GameState);
    }

    private GameAssistantProto$GameState() {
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
    public void clearGameState() {
        this.gameState_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIcon() {
        this.icon_ = getDefaultInstance().getIcon();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTimestamp() {
        this.timestamp_ = 0;
    }

    public static GameAssistantProto$GameState getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static GameAssistantProto$GameState parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (GameAssistantProto$GameState) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static GameAssistantProto$GameState parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (GameAssistantProto$GameState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<GameAssistantProto$GameState> parser() {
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
    public void setGameState(int i) {
        this.gameState_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIcon(ByteString byteString) {
        byteString.getClass();
        this.icon_ = byteString;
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
                return new GameAssistantProto$GameState();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001\u0004\u0002Ȉ\u0003\u000b\u0004\u000b\u0005\n", new Object[]{"gameId_", "gameName_", "gameState_", "timestamp_", "icon_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<GameAssistantProto$GameState> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (GameAssistantProto$GameState.class) {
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

    @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameStateOrBuilder
    public int getGameId() {
        return this.gameId_;
    }

    @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameStateOrBuilder
    public String getGameName() {
        return this.gameName_;
    }

    @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameStateOrBuilder
    public ByteString getGameNameBytes() {
        return ByteString.copyFromUtf8(this.gameName_);
    }

    @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameStateOrBuilder
    public int getGameState() {
        return this.gameState_;
    }

    @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameStateOrBuilder
    public ByteString getIcon() {
        return this.icon_;
    }

    @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameStateOrBuilder
    public int getTimestamp() {
        return this.timestamp_;
    }

    public static Builder newBuilder(GameAssistantProto$GameState gameAssistantProto$GameState) {
        return DEFAULT_INSTANCE.createBuilder(gameAssistantProto$GameState);
    }

    public static GameAssistantProto$GameState parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (GameAssistantProto$GameState) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static GameAssistantProto$GameState parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (GameAssistantProto$GameState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static GameAssistantProto$GameState parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (GameAssistantProto$GameState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static GameAssistantProto$GameState parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (GameAssistantProto$GameState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static GameAssistantProto$GameState parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (GameAssistantProto$GameState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static GameAssistantProto$GameState parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (GameAssistantProto$GameState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static GameAssistantProto$GameState parseFrom(InputStream inputStream) throws IOException {
        return (GameAssistantProto$GameState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static GameAssistantProto$GameState parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (GameAssistantProto$GameState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static GameAssistantProto$GameState parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (GameAssistantProto$GameState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static GameAssistantProto$GameState parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (GameAssistantProto$GameState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
