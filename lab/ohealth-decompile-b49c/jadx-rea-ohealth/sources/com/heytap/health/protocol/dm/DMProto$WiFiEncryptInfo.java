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
public final class DMProto$WiFiEncryptInfo extends GeneratedMessageLite<DMProto$WiFiEncryptInfo, Builder> implements DMProto$WiFiEncryptInfoOrBuilder {
    private static final DMProto$WiFiEncryptInfo DEFAULT_INSTANCE;
    public static final int KEY_FIELD_NUMBER = 1;
    private static volatile Parser<DMProto$WiFiEncryptInfo> PARSER;
    private String key_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<DMProto$WiFiEncryptInfo, Builder> implements DMProto$WiFiEncryptInfoOrBuilder {
        public Builder clearKey() {
            copyOnWrite();
            ((DMProto$WiFiEncryptInfo) this.instance).clearKey();
            return this;
        }

        @Override // com.heytap.health.protocol.dm.DMProto$WiFiEncryptInfoOrBuilder
        public String getKey() {
            return ((DMProto$WiFiEncryptInfo) this.instance).getKey();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$WiFiEncryptInfoOrBuilder
        public ByteString getKeyBytes() {
            return ((DMProto$WiFiEncryptInfo) this.instance).getKeyBytes();
        }

        public Builder setKey(String str) {
            copyOnWrite();
            ((DMProto$WiFiEncryptInfo) this.instance).setKey(str);
            return this;
        }

        public Builder setKeyBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DMProto$WiFiEncryptInfo) this.instance).setKeyBytes(byteString);
            return this;
        }

        private Builder() {
            super(DMProto$WiFiEncryptInfo.DEFAULT_INSTANCE);
        }
    }

    static {
        DMProto$WiFiEncryptInfo dMProto$WiFiEncryptInfo = new DMProto$WiFiEncryptInfo();
        DEFAULT_INSTANCE = dMProto$WiFiEncryptInfo;
        GeneratedMessageLite.registerDefaultInstance(DMProto$WiFiEncryptInfo.class, dMProto$WiFiEncryptInfo);
    }

    private DMProto$WiFiEncryptInfo() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearKey() {
        this.key_ = getDefaultInstance().getKey();
    }

    public static DMProto$WiFiEncryptInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static DMProto$WiFiEncryptInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DMProto$WiFiEncryptInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$WiFiEncryptInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DMProto$WiFiEncryptInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<DMProto$WiFiEncryptInfo> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setKey(String str) {
        str.getClass();
        this.key_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setKeyBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.key_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = hq4.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new DMProto$WiFiEncryptInfo();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"key_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DMProto$WiFiEncryptInfo> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DMProto$WiFiEncryptInfo.class) {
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

    @Override // com.heytap.health.protocol.dm.DMProto$WiFiEncryptInfoOrBuilder
    public String getKey() {
        return this.key_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$WiFiEncryptInfoOrBuilder
    public ByteString getKeyBytes() {
        return ByteString.copyFromUtf8(this.key_);
    }

    public static Builder newBuilder(DMProto$WiFiEncryptInfo dMProto$WiFiEncryptInfo) {
        return DEFAULT_INSTANCE.createBuilder(dMProto$WiFiEncryptInfo);
    }

    public static DMProto$WiFiEncryptInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$WiFiEncryptInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$WiFiEncryptInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$WiFiEncryptInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DMProto$WiFiEncryptInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DMProto$WiFiEncryptInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static DMProto$WiFiEncryptInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$WiFiEncryptInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DMProto$WiFiEncryptInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DMProto$WiFiEncryptInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DMProto$WiFiEncryptInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$WiFiEncryptInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DMProto$WiFiEncryptInfo parseFrom(InputStream inputStream) throws IOException {
        return (DMProto$WiFiEncryptInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$WiFiEncryptInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$WiFiEncryptInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$WiFiEncryptInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DMProto$WiFiEncryptInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DMProto$WiFiEncryptInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$WiFiEncryptInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
