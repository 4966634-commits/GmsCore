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
public final class GameAssistantProto$GameVibration extends GeneratedMessageLite<GameAssistantProto$GameVibration, Builder> implements GameAssistantProto$GameVibrationOrBuilder {
    private static final GameAssistantProto$GameVibration DEFAULT_INSTANCE;
    public static final int GAME_NAME_FIELD_NUMBER = 1;
    public static final int GAME_VIB_NAME_FIELD_NUMBER = 2;
    public static final int GAME_VIB_TYPE_FIELD_NUMBER = 3;
    private static volatile Parser<GameAssistantProto$GameVibration> PARSER;
    private String gameName_ = "";
    private String gameVibName_ = "";
    private int gameVibType_;

    public static final class Builder extends GeneratedMessageLite.Builder<GameAssistantProto$GameVibration, Builder> implements GameAssistantProto$GameVibrationOrBuilder {
        public Builder clearGameName() {
            copyOnWrite();
            ((GameAssistantProto$GameVibration) this.instance).clearGameName();
            return this;
        }

        public Builder clearGameVibName() {
            copyOnWrite();
            ((GameAssistantProto$GameVibration) this.instance).clearGameVibName();
            return this;
        }

        public Builder clearGameVibType() {
            copyOnWrite();
            ((GameAssistantProto$GameVibration) this.instance).clearGameVibType();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameVibrationOrBuilder
        public String getGameName() {
            return ((GameAssistantProto$GameVibration) this.instance).getGameName();
        }

        @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameVibrationOrBuilder
        public ByteString getGameNameBytes() {
            return ((GameAssistantProto$GameVibration) this.instance).getGameNameBytes();
        }

        @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameVibrationOrBuilder
        public String getGameVibName() {
            return ((GameAssistantProto$GameVibration) this.instance).getGameVibName();
        }

        @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameVibrationOrBuilder
        public ByteString getGameVibNameBytes() {
            return ((GameAssistantProto$GameVibration) this.instance).getGameVibNameBytes();
        }

        @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameVibrationOrBuilder
        public int getGameVibType() {
            return ((GameAssistantProto$GameVibration) this.instance).getGameVibType();
        }

        public Builder setGameName(String str) {
            copyOnWrite();
            ((GameAssistantProto$GameVibration) this.instance).setGameName(str);
            return this;
        }

        public Builder setGameNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((GameAssistantProto$GameVibration) this.instance).setGameNameBytes(byteString);
            return this;
        }

        public Builder setGameVibName(String str) {
            copyOnWrite();
            ((GameAssistantProto$GameVibration) this.instance).setGameVibName(str);
            return this;
        }

        public Builder setGameVibNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((GameAssistantProto$GameVibration) this.instance).setGameVibNameBytes(byteString);
            return this;
        }

        public Builder setGameVibType(int i) {
            copyOnWrite();
            ((GameAssistantProto$GameVibration) this.instance).setGameVibType(i);
            return this;
        }

        private Builder() {
            super(GameAssistantProto$GameVibration.DEFAULT_INSTANCE);
        }
    }

    static {
        GameAssistantProto$GameVibration gameAssistantProto$GameVibration = new GameAssistantProto$GameVibration();
        DEFAULT_INSTANCE = gameAssistantProto$GameVibration;
        GeneratedMessageLite.registerDefaultInstance(GameAssistantProto$GameVibration.class, gameAssistantProto$GameVibration);
    }

    private GameAssistantProto$GameVibration() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearGameName() {
        this.gameName_ = getDefaultInstance().getGameName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearGameVibName() {
        this.gameVibName_ = getDefaultInstance().getGameVibName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearGameVibType() {
        this.gameVibType_ = 0;
    }

    public static GameAssistantProto$GameVibration getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static GameAssistantProto$GameVibration parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (GameAssistantProto$GameVibration) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static GameAssistantProto$GameVibration parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (GameAssistantProto$GameVibration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<GameAssistantProto$GameVibration> parser() {
        return DEFAULT_INSTANCE.getParserForType();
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
    public void setGameVibName(String str) {
        str.getClass();
        this.gameVibName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGameVibNameBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.gameVibName_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGameVibType(int i) {
        this.gameVibType_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = tb8.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new GameAssistantProto$GameVibration();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u000b", new Object[]{"gameName_", "gameVibName_", "gameVibType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<GameAssistantProto$GameVibration> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (GameAssistantProto$GameVibration.class) {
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

    @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameVibrationOrBuilder
    public String getGameName() {
        return this.gameName_;
    }

    @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameVibrationOrBuilder
    public ByteString getGameNameBytes() {
        return ByteString.copyFromUtf8(this.gameName_);
    }

    @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameVibrationOrBuilder
    public String getGameVibName() {
        return this.gameVibName_;
    }

    @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameVibrationOrBuilder
    public ByteString getGameVibNameBytes() {
        return ByteString.copyFromUtf8(this.gameVibName_);
    }

    @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameVibrationOrBuilder
    public int getGameVibType() {
        return this.gameVibType_;
    }

    public static Builder newBuilder(GameAssistantProto$GameVibration gameAssistantProto$GameVibration) {
        return DEFAULT_INSTANCE.createBuilder(gameAssistantProto$GameVibration);
    }

    public static GameAssistantProto$GameVibration parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (GameAssistantProto$GameVibration) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static GameAssistantProto$GameVibration parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (GameAssistantProto$GameVibration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static GameAssistantProto$GameVibration parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (GameAssistantProto$GameVibration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static GameAssistantProto$GameVibration parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (GameAssistantProto$GameVibration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static GameAssistantProto$GameVibration parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (GameAssistantProto$GameVibration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static GameAssistantProto$GameVibration parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (GameAssistantProto$GameVibration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static GameAssistantProto$GameVibration parseFrom(InputStream inputStream) throws IOException {
        return (GameAssistantProto$GameVibration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static GameAssistantProto$GameVibration parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (GameAssistantProto$GameVibration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static GameAssistantProto$GameVibration parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (GameAssistantProto$GameVibration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static GameAssistantProto$GameVibration parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (GameAssistantProto$GameVibration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
