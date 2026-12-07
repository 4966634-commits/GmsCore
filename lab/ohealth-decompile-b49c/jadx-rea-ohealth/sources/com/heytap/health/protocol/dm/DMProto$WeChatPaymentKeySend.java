package com.heytap.health.protocol.dm;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.hq4;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class DMProto$WeChatPaymentKeySend extends GeneratedMessageLite<DMProto$WeChatPaymentKeySend, Builder> implements DMProto$WeChatPaymentKeySendOrBuilder {
    private static final DMProto$WeChatPaymentKeySend DEFAULT_INSTANCE;
    private static volatile Parser<DMProto$WeChatPaymentKeySend> PARSER = null;
    public static final int PRIVATE_KEY_FIELD_NUMBER = 1;
    public static final int PUBLIC_KEY_FIELD_NUMBER = 2;
    private String privateKey_ = "";
    private String publicKey_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<DMProto$WeChatPaymentKeySend, Builder> implements DMProto$WeChatPaymentKeySendOrBuilder {
        public Builder clearPrivateKey() {
            copyOnWrite();
            ((DMProto$WeChatPaymentKeySend) this.instance).clearPrivateKey();
            return this;
        }

        public Builder clearPublicKey() {
            copyOnWrite();
            ((DMProto$WeChatPaymentKeySend) this.instance).clearPublicKey();
            return this;
        }

        @Override // com.heytap.health.protocol.dm.DMProto$WeChatPaymentKeySendOrBuilder
        public String getPrivateKey() {
            return ((DMProto$WeChatPaymentKeySend) this.instance).getPrivateKey();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$WeChatPaymentKeySendOrBuilder
        public ByteString getPrivateKeyBytes() {
            return ((DMProto$WeChatPaymentKeySend) this.instance).getPrivateKeyBytes();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$WeChatPaymentKeySendOrBuilder
        public String getPublicKey() {
            return ((DMProto$WeChatPaymentKeySend) this.instance).getPublicKey();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$WeChatPaymentKeySendOrBuilder
        public ByteString getPublicKeyBytes() {
            return ((DMProto$WeChatPaymentKeySend) this.instance).getPublicKeyBytes();
        }

        public Builder setPrivateKey(String str) {
            copyOnWrite();
            ((DMProto$WeChatPaymentKeySend) this.instance).setPrivateKey(str);
            return this;
        }

        public Builder setPrivateKeyBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DMProto$WeChatPaymentKeySend) this.instance).setPrivateKeyBytes(byteString);
            return this;
        }

        public Builder setPublicKey(String str) {
            copyOnWrite();
            ((DMProto$WeChatPaymentKeySend) this.instance).setPublicKey(str);
            return this;
        }

        public Builder setPublicKeyBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DMProto$WeChatPaymentKeySend) this.instance).setPublicKeyBytes(byteString);
            return this;
        }

        private Builder() {
            super(DMProto$WeChatPaymentKeySend.DEFAULT_INSTANCE);
        }
    }

    static {
        DMProto$WeChatPaymentKeySend dMProto$WeChatPaymentKeySend = new DMProto$WeChatPaymentKeySend();
        DEFAULT_INSTANCE = dMProto$WeChatPaymentKeySend;
        GeneratedMessageLite.registerDefaultInstance(DMProto$WeChatPaymentKeySend.class, dMProto$WeChatPaymentKeySend);
    }

    private DMProto$WeChatPaymentKeySend() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPrivateKey() {
        this.privateKey_ = getDefaultInstance().getPrivateKey();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPublicKey() {
        this.publicKey_ = getDefaultInstance().getPublicKey();
    }

    public static DMProto$WeChatPaymentKeySend getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static DMProto$WeChatPaymentKeySend parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DMProto$WeChatPaymentKeySend) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$WeChatPaymentKeySend parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DMProto$WeChatPaymentKeySend) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<DMProto$WeChatPaymentKeySend> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPrivateKey(String str) {
        str.getClass();
        this.privateKey_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPrivateKeyBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.privateKey_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPublicKey(String str) {
        str.getClass();
        this.publicKey_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPublicKeyBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.publicKey_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = hq4.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new DMProto$WeChatPaymentKeySend();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"privateKey_", "publicKey_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DMProto$WeChatPaymentKeySend> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DMProto$WeChatPaymentKeySend.class) {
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

    @Override // com.heytap.health.protocol.dm.DMProto$WeChatPaymentKeySendOrBuilder
    public String getPrivateKey() {
        return this.privateKey_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$WeChatPaymentKeySendOrBuilder
    public ByteString getPrivateKeyBytes() {
        return ByteString.copyFromUtf8(this.privateKey_);
    }

    @Override // com.heytap.health.protocol.dm.DMProto$WeChatPaymentKeySendOrBuilder
    public String getPublicKey() {
        return this.publicKey_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$WeChatPaymentKeySendOrBuilder
    public ByteString getPublicKeyBytes() {
        return ByteString.copyFromUtf8(this.publicKey_);
    }

    public static Builder newBuilder(DMProto$WeChatPaymentKeySend dMProto$WeChatPaymentKeySend) {
        return DEFAULT_INSTANCE.createBuilder(dMProto$WeChatPaymentKeySend);
    }

    public static DMProto$WeChatPaymentKeySend parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$WeChatPaymentKeySend) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$WeChatPaymentKeySend parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$WeChatPaymentKeySend) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DMProto$WeChatPaymentKeySend parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DMProto$WeChatPaymentKeySend) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static DMProto$WeChatPaymentKeySend parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$WeChatPaymentKeySend) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DMProto$WeChatPaymentKeySend parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DMProto$WeChatPaymentKeySend) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DMProto$WeChatPaymentKeySend parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$WeChatPaymentKeySend) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DMProto$WeChatPaymentKeySend parseFrom(InputStream inputStream) throws IOException {
        return (DMProto$WeChatPaymentKeySend) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$WeChatPaymentKeySend parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$WeChatPaymentKeySend) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$WeChatPaymentKeySend parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DMProto$WeChatPaymentKeySend) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DMProto$WeChatPaymentKeySend parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$WeChatPaymentKeySend) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
