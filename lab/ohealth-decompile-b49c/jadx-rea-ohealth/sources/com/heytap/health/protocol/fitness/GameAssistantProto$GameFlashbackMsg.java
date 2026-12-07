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
public final class GameAssistantProto$GameFlashbackMsg extends GeneratedMessageLite<GameAssistantProto$GameFlashbackMsg, Builder> implements GameAssistantProto$GameFlashbackMsgOrBuilder {
    public static final int BYTEICON_FIELD_NUMBER = 4;
    private static final GameAssistantProto$GameFlashbackMsg DEFAULT_INSTANCE;
    public static final int GAMEID_FIELD_NUMBER = 1;
    private static volatile Parser<GameAssistantProto$GameFlashbackMsg> PARSER = null;
    public static final int STATUS_FIELD_NUMBER = 5;
    public static final int STRCONTENT_FIELD_NUMBER = 3;
    public static final int STRTITLE_FIELD_NUMBER = 2;
    private int gameId_;
    private int status_;
    private String strTitle_ = "";
    private String strContent_ = "";
    private ByteString byteIcon_ = ByteString.EMPTY;

    public static final class Builder extends GeneratedMessageLite.Builder<GameAssistantProto$GameFlashbackMsg, Builder> implements GameAssistantProto$GameFlashbackMsgOrBuilder {
        public Builder clearByteIcon() {
            copyOnWrite();
            ((GameAssistantProto$GameFlashbackMsg) this.instance).clearByteIcon();
            return this;
        }

        public Builder clearGameId() {
            copyOnWrite();
            ((GameAssistantProto$GameFlashbackMsg) this.instance).clearGameId();
            return this;
        }

        public Builder clearStatus() {
            copyOnWrite();
            ((GameAssistantProto$GameFlashbackMsg) this.instance).clearStatus();
            return this;
        }

        public Builder clearStrContent() {
            copyOnWrite();
            ((GameAssistantProto$GameFlashbackMsg) this.instance).clearStrContent();
            return this;
        }

        public Builder clearStrTitle() {
            copyOnWrite();
            ((GameAssistantProto$GameFlashbackMsg) this.instance).clearStrTitle();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameFlashbackMsgOrBuilder
        public ByteString getByteIcon() {
            return ((GameAssistantProto$GameFlashbackMsg) this.instance).getByteIcon();
        }

        @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameFlashbackMsgOrBuilder
        public int getGameId() {
            return ((GameAssistantProto$GameFlashbackMsg) this.instance).getGameId();
        }

        @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameFlashbackMsgOrBuilder
        public int getStatus() {
            return ((GameAssistantProto$GameFlashbackMsg) this.instance).getStatus();
        }

        @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameFlashbackMsgOrBuilder
        public String getStrContent() {
            return ((GameAssistantProto$GameFlashbackMsg) this.instance).getStrContent();
        }

        @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameFlashbackMsgOrBuilder
        public ByteString getStrContentBytes() {
            return ((GameAssistantProto$GameFlashbackMsg) this.instance).getStrContentBytes();
        }

        @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameFlashbackMsgOrBuilder
        public String getStrTitle() {
            return ((GameAssistantProto$GameFlashbackMsg) this.instance).getStrTitle();
        }

        @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameFlashbackMsgOrBuilder
        public ByteString getStrTitleBytes() {
            return ((GameAssistantProto$GameFlashbackMsg) this.instance).getStrTitleBytes();
        }

        public Builder setByteIcon(ByteString byteString) {
            copyOnWrite();
            ((GameAssistantProto$GameFlashbackMsg) this.instance).setByteIcon(byteString);
            return this;
        }

        public Builder setGameId(int i) {
            copyOnWrite();
            ((GameAssistantProto$GameFlashbackMsg) this.instance).setGameId(i);
            return this;
        }

        public Builder setStatus(int i) {
            copyOnWrite();
            ((GameAssistantProto$GameFlashbackMsg) this.instance).setStatus(i);
            return this;
        }

        public Builder setStrContent(String str) {
            copyOnWrite();
            ((GameAssistantProto$GameFlashbackMsg) this.instance).setStrContent(str);
            return this;
        }

        public Builder setStrContentBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((GameAssistantProto$GameFlashbackMsg) this.instance).setStrContentBytes(byteString);
            return this;
        }

        public Builder setStrTitle(String str) {
            copyOnWrite();
            ((GameAssistantProto$GameFlashbackMsg) this.instance).setStrTitle(str);
            return this;
        }

        public Builder setStrTitleBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((GameAssistantProto$GameFlashbackMsg) this.instance).setStrTitleBytes(byteString);
            return this;
        }

        private Builder() {
            super(GameAssistantProto$GameFlashbackMsg.DEFAULT_INSTANCE);
        }
    }

    static {
        GameAssistantProto$GameFlashbackMsg gameAssistantProto$GameFlashbackMsg = new GameAssistantProto$GameFlashbackMsg();
        DEFAULT_INSTANCE = gameAssistantProto$GameFlashbackMsg;
        GeneratedMessageLite.registerDefaultInstance(GameAssistantProto$GameFlashbackMsg.class, gameAssistantProto$GameFlashbackMsg);
    }

    private GameAssistantProto$GameFlashbackMsg() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearByteIcon() {
        this.byteIcon_ = getDefaultInstance().getByteIcon();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearGameId() {
        this.gameId_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStatus() {
        this.status_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStrContent() {
        this.strContent_ = getDefaultInstance().getStrContent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStrTitle() {
        this.strTitle_ = getDefaultInstance().getStrTitle();
    }

    public static GameAssistantProto$GameFlashbackMsg getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static GameAssistantProto$GameFlashbackMsg parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (GameAssistantProto$GameFlashbackMsg) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static GameAssistantProto$GameFlashbackMsg parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (GameAssistantProto$GameFlashbackMsg) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<GameAssistantProto$GameFlashbackMsg> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setByteIcon(ByteString byteString) {
        byteString.getClass();
        this.byteIcon_ = byteString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGameId(int i) {
        this.gameId_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStatus(int i) {
        this.status_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStrContent(String str) {
        str.getClass();
        this.strContent_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStrContentBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.strContent_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStrTitle(String str) {
        str.getClass();
        this.strTitle_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStrTitleBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.strTitle_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = tb8.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new GameAssistantProto$GameFlashbackMsg();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001\u0004\u0002Ȉ\u0003Ȉ\u0004\n\u0005\u0004", new Object[]{"gameId_", "strTitle_", "strContent_", "byteIcon_", "status_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<GameAssistantProto$GameFlashbackMsg> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (GameAssistantProto$GameFlashbackMsg.class) {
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

    @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameFlashbackMsgOrBuilder
    public ByteString getByteIcon() {
        return this.byteIcon_;
    }

    @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameFlashbackMsgOrBuilder
    public int getGameId() {
        return this.gameId_;
    }

    @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameFlashbackMsgOrBuilder
    public int getStatus() {
        return this.status_;
    }

    @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameFlashbackMsgOrBuilder
    public String getStrContent() {
        return this.strContent_;
    }

    @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameFlashbackMsgOrBuilder
    public ByteString getStrContentBytes() {
        return ByteString.copyFromUtf8(this.strContent_);
    }

    @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameFlashbackMsgOrBuilder
    public String getStrTitle() {
        return this.strTitle_;
    }

    @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameFlashbackMsgOrBuilder
    public ByteString getStrTitleBytes() {
        return ByteString.copyFromUtf8(this.strTitle_);
    }

    public static Builder newBuilder(GameAssistantProto$GameFlashbackMsg gameAssistantProto$GameFlashbackMsg) {
        return DEFAULT_INSTANCE.createBuilder(gameAssistantProto$GameFlashbackMsg);
    }

    public static GameAssistantProto$GameFlashbackMsg parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (GameAssistantProto$GameFlashbackMsg) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static GameAssistantProto$GameFlashbackMsg parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (GameAssistantProto$GameFlashbackMsg) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static GameAssistantProto$GameFlashbackMsg parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (GameAssistantProto$GameFlashbackMsg) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static GameAssistantProto$GameFlashbackMsg parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (GameAssistantProto$GameFlashbackMsg) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static GameAssistantProto$GameFlashbackMsg parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (GameAssistantProto$GameFlashbackMsg) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static GameAssistantProto$GameFlashbackMsg parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (GameAssistantProto$GameFlashbackMsg) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static GameAssistantProto$GameFlashbackMsg parseFrom(InputStream inputStream) throws IOException {
        return (GameAssistantProto$GameFlashbackMsg) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static GameAssistantProto$GameFlashbackMsg parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (GameAssistantProto$GameFlashbackMsg) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static GameAssistantProto$GameFlashbackMsg parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (GameAssistantProto$GameFlashbackMsg) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static GameAssistantProto$GameFlashbackMsg parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (GameAssistantProto$GameFlashbackMsg) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
