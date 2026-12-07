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
public final class HealthSpiritProto$HealthSpiritData extends GeneratedMessageLite<HealthSpiritProto$HealthSpiritData, Builder> implements HealthSpiritProto$HealthSpiritDataOrBuilder {
    public static final int CODE_FIELD_NUMBER = 1;
    private static final HealthSpiritProto$HealthSpiritData DEFAULT_INSTANCE;
    public static final int JSON_FIELD_NUMBER = 2;
    private static volatile Parser<HealthSpiritProto$HealthSpiritData> PARSER;
    private int code_;
    private String json_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<HealthSpiritProto$HealthSpiritData, Builder> implements HealthSpiritProto$HealthSpiritDataOrBuilder {
        public Builder clearCode() {
            copyOnWrite();
            ((HealthSpiritProto$HealthSpiritData) this.instance).clearCode();
            return this;
        }

        public Builder clearJson() {
            copyOnWrite();
            ((HealthSpiritProto$HealthSpiritData) this.instance).clearJson();
            return this;
        }

        @Override // com.heytap.health.protocol.spirit.HealthSpiritProto$HealthSpiritDataOrBuilder
        public int getCode() {
            return ((HealthSpiritProto$HealthSpiritData) this.instance).getCode();
        }

        @Override // com.heytap.health.protocol.spirit.HealthSpiritProto$HealthSpiritDataOrBuilder
        public String getJson() {
            return ((HealthSpiritProto$HealthSpiritData) this.instance).getJson();
        }

        @Override // com.heytap.health.protocol.spirit.HealthSpiritProto$HealthSpiritDataOrBuilder
        public ByteString getJsonBytes() {
            return ((HealthSpiritProto$HealthSpiritData) this.instance).getJsonBytes();
        }

        public Builder setCode(int i) {
            copyOnWrite();
            ((HealthSpiritProto$HealthSpiritData) this.instance).setCode(i);
            return this;
        }

        public Builder setJson(String str) {
            copyOnWrite();
            ((HealthSpiritProto$HealthSpiritData) this.instance).setJson(str);
            return this;
        }

        public Builder setJsonBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((HealthSpiritProto$HealthSpiritData) this.instance).setJsonBytes(byteString);
            return this;
        }

        private Builder() {
            super(HealthSpiritProto$HealthSpiritData.DEFAULT_INSTANCE);
        }
    }

    static {
        HealthSpiritProto$HealthSpiritData healthSpiritProto$HealthSpiritData = new HealthSpiritProto$HealthSpiritData();
        DEFAULT_INSTANCE = healthSpiritProto$HealthSpiritData;
        GeneratedMessageLite.registerDefaultInstance(HealthSpiritProto$HealthSpiritData.class, healthSpiritProto$HealthSpiritData);
    }

    private HealthSpiritProto$HealthSpiritData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCode() {
        this.code_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearJson() {
        this.json_ = getDefaultInstance().getJson();
    }

    public static HealthSpiritProto$HealthSpiritData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static HealthSpiritProto$HealthSpiritData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (HealthSpiritProto$HealthSpiritData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static HealthSpiritProto$HealthSpiritData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (HealthSpiritProto$HealthSpiritData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<HealthSpiritProto$HealthSpiritData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCode(int i) {
        this.code_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setJson(String str) {
        str.getClass();
        this.json_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setJsonBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.json_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = g09.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new HealthSpiritProto$HealthSpiritData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0004\u0002Ȉ", new Object[]{"code_", "json_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<HealthSpiritProto$HealthSpiritData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (HealthSpiritProto$HealthSpiritData.class) {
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

    @Override // com.heytap.health.protocol.spirit.HealthSpiritProto$HealthSpiritDataOrBuilder
    public int getCode() {
        return this.code_;
    }

    @Override // com.heytap.health.protocol.spirit.HealthSpiritProto$HealthSpiritDataOrBuilder
    public String getJson() {
        return this.json_;
    }

    @Override // com.heytap.health.protocol.spirit.HealthSpiritProto$HealthSpiritDataOrBuilder
    public ByteString getJsonBytes() {
        return ByteString.copyFromUtf8(this.json_);
    }

    public static Builder newBuilder(HealthSpiritProto$HealthSpiritData healthSpiritProto$HealthSpiritData) {
        return DEFAULT_INSTANCE.createBuilder(healthSpiritProto$HealthSpiritData);
    }

    public static HealthSpiritProto$HealthSpiritData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (HealthSpiritProto$HealthSpiritData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static HealthSpiritProto$HealthSpiritData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (HealthSpiritProto$HealthSpiritData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static HealthSpiritProto$HealthSpiritData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (HealthSpiritProto$HealthSpiritData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static HealthSpiritProto$HealthSpiritData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (HealthSpiritProto$HealthSpiritData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static HealthSpiritProto$HealthSpiritData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (HealthSpiritProto$HealthSpiritData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static HealthSpiritProto$HealthSpiritData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (HealthSpiritProto$HealthSpiritData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static HealthSpiritProto$HealthSpiritData parseFrom(InputStream inputStream) throws IOException {
        return (HealthSpiritProto$HealthSpiritData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static HealthSpiritProto$HealthSpiritData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (HealthSpiritProto$HealthSpiritData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static HealthSpiritProto$HealthSpiritData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (HealthSpiritProto$HealthSpiritData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static HealthSpiritProto$HealthSpiritData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (HealthSpiritProto$HealthSpiritData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
