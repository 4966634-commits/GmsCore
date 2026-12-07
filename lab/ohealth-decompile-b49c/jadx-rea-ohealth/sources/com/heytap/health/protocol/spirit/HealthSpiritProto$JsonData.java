package com.heytap.health.protocol.spirit;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.g09;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class HealthSpiritProto$JsonData extends GeneratedMessageLite<HealthSpiritProto$JsonData, Builder> implements HealthSpiritProto$JsonDataOrBuilder {
    private static final HealthSpiritProto$JsonData DEFAULT_INSTANCE;
    public static final int JSONVALUE_FIELD_NUMBER = 1;
    private static volatile Parser<HealthSpiritProto$JsonData> PARSER;
    private String jsonValue_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<HealthSpiritProto$JsonData, Builder> implements HealthSpiritProto$JsonDataOrBuilder {
        public Builder clearJsonValue() {
            copyOnWrite();
            ((HealthSpiritProto$JsonData) this.instance).clearJsonValue();
            return this;
        }

        @Override // com.heytap.health.protocol.spirit.HealthSpiritProto$JsonDataOrBuilder
        public String getJsonValue() {
            return ((HealthSpiritProto$JsonData) this.instance).getJsonValue();
        }

        @Override // com.heytap.health.protocol.spirit.HealthSpiritProto$JsonDataOrBuilder
        public ByteString getJsonValueBytes() {
            return ((HealthSpiritProto$JsonData) this.instance).getJsonValueBytes();
        }

        public Builder setJsonValue(String str) {
            copyOnWrite();
            ((HealthSpiritProto$JsonData) this.instance).setJsonValue(str);
            return this;
        }

        public Builder setJsonValueBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((HealthSpiritProto$JsonData) this.instance).setJsonValueBytes(byteString);
            return this;
        }

        private Builder() {
            super(HealthSpiritProto$JsonData.DEFAULT_INSTANCE);
        }
    }

    static {
        HealthSpiritProto$JsonData healthSpiritProto$JsonData = new HealthSpiritProto$JsonData();
        DEFAULT_INSTANCE = healthSpiritProto$JsonData;
        GeneratedMessageLite.registerDefaultInstance(HealthSpiritProto$JsonData.class, healthSpiritProto$JsonData);
    }

    private HealthSpiritProto$JsonData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearJsonValue() {
        this.jsonValue_ = getDefaultInstance().getJsonValue();
    }

    public static HealthSpiritProto$JsonData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static HealthSpiritProto$JsonData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (HealthSpiritProto$JsonData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static HealthSpiritProto$JsonData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (HealthSpiritProto$JsonData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<HealthSpiritProto$JsonData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setJsonValue(String str) {
        str.getClass();
        this.jsonValue_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setJsonValueBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.jsonValue_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = g09.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new HealthSpiritProto$JsonData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"jsonValue_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<HealthSpiritProto$JsonData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (HealthSpiritProto$JsonData.class) {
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

    @Override // com.heytap.health.protocol.spirit.HealthSpiritProto$JsonDataOrBuilder
    public String getJsonValue() {
        return this.jsonValue_;
    }

    @Override // com.heytap.health.protocol.spirit.HealthSpiritProto$JsonDataOrBuilder
    public ByteString getJsonValueBytes() {
        return ByteString.copyFromUtf8(this.jsonValue_);
    }

    public static Builder newBuilder(HealthSpiritProto$JsonData healthSpiritProto$JsonData) {
        return DEFAULT_INSTANCE.createBuilder(healthSpiritProto$JsonData);
    }

    public static HealthSpiritProto$JsonData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (HealthSpiritProto$JsonData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static HealthSpiritProto$JsonData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (HealthSpiritProto$JsonData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static HealthSpiritProto$JsonData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (HealthSpiritProto$JsonData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static HealthSpiritProto$JsonData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (HealthSpiritProto$JsonData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static HealthSpiritProto$JsonData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (HealthSpiritProto$JsonData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static HealthSpiritProto$JsonData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (HealthSpiritProto$JsonData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static HealthSpiritProto$JsonData parseFrom(InputStream inputStream) throws IOException {
        return (HealthSpiritProto$JsonData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static HealthSpiritProto$JsonData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (HealthSpiritProto$JsonData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static HealthSpiritProto$JsonData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (HealthSpiritProto$JsonData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static HealthSpiritProto$JsonData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (HealthSpiritProto$JsonData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
