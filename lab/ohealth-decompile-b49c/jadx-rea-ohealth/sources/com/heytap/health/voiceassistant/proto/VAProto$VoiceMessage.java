package com.heytap.health.voiceassistant.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.nao;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public final class VAProto$VoiceMessage extends GeneratedMessageLite<VAProto$VoiceMessage, Builder> implements VAProto$VoiceMessageOrBuilder {
    private static final VAProto$VoiceMessage DEFAULT_INSTANCE;
    public static final int MSG_ID_FIELD_NUMBER = 1;
    private static volatile Parser<VAProto$VoiceMessage> PARSER = null;
    public static final int PAYLOAD_FIELD_NUMBER = 2;
    private int msgId_;
    private ByteString payload_ = ByteString.EMPTY;

    public static final class Builder extends GeneratedMessageLite.Builder<VAProto$VoiceMessage, Builder> implements VAProto$VoiceMessageOrBuilder {
        public Builder clearMsgId() {
            copyOnWrite();
            ((VAProto$VoiceMessage) this.instance).clearMsgId();
            return this;
        }

        public Builder clearPayload() {
            copyOnWrite();
            ((VAProto$VoiceMessage) this.instance).clearPayload();
            return this;
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$VoiceMessageOrBuilder
        public int getMsgId() {
            return ((VAProto$VoiceMessage) this.instance).getMsgId();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$VoiceMessageOrBuilder
        public ByteString getPayload() {
            return ((VAProto$VoiceMessage) this.instance).getPayload();
        }

        public Builder setMsgId(int i) {
            copyOnWrite();
            ((VAProto$VoiceMessage) this.instance).setMsgId(i);
            return this;
        }

        public Builder setPayload(ByteString byteString) {
            copyOnWrite();
            ((VAProto$VoiceMessage) this.instance).setPayload(byteString);
            return this;
        }

        private Builder() {
            super(VAProto$VoiceMessage.DEFAULT_INSTANCE);
        }
    }

    static {
        VAProto$VoiceMessage vAProto$VoiceMessage = new VAProto$VoiceMessage();
        DEFAULT_INSTANCE = vAProto$VoiceMessage;
        GeneratedMessageLite.registerDefaultInstance(VAProto$VoiceMessage.class, vAProto$VoiceMessage);
    }

    private VAProto$VoiceMessage() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMsgId() {
        this.msgId_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPayload() {
        this.payload_ = getDefaultInstance().getPayload();
    }

    public static VAProto$VoiceMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static VAProto$VoiceMessage parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (VAProto$VoiceMessage) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static VAProto$VoiceMessage parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (VAProto$VoiceMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<VAProto$VoiceMessage> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMsgId(int i) {
        this.msgId_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPayload(ByteString byteString) {
        byteString.getClass();
        this.payload_ = byteString;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = nao.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new VAProto$VoiceMessage();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0004\u0002\n", new Object[]{"msgId_", "payload_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<VAProto$VoiceMessage> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (VAProto$VoiceMessage.class) {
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

    @Override // com.heytap.health.voiceassistant.proto.VAProto$VoiceMessageOrBuilder
    public int getMsgId() {
        return this.msgId_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$VoiceMessageOrBuilder
    public ByteString getPayload() {
        return this.payload_;
    }

    public static Builder newBuilder(VAProto$VoiceMessage vAProto$VoiceMessage) {
        return DEFAULT_INSTANCE.createBuilder(vAProto$VoiceMessage);
    }

    public static VAProto$VoiceMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$VoiceMessage) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static VAProto$VoiceMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$VoiceMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static VAProto$VoiceMessage parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (VAProto$VoiceMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static VAProto$VoiceMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$VoiceMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static VAProto$VoiceMessage parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (VAProto$VoiceMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static VAProto$VoiceMessage parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$VoiceMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static VAProto$VoiceMessage parseFrom(InputStream inputStream) throws IOException {
        return (VAProto$VoiceMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static VAProto$VoiceMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$VoiceMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static VAProto$VoiceMessage parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (VAProto$VoiceMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static VAProto$VoiceMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$VoiceMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
