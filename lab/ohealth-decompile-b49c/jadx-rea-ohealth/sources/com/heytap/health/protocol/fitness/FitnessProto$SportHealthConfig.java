package com.heytap.health.protocol.fitness;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.gv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class FitnessProto$SportHealthConfig extends GeneratedMessageLite<FitnessProto$SportHealthConfig, Builder> implements FitnessProto$SportHealthConfigOrBuilder {
    private static final FitnessProto$SportHealthConfig DEFAULT_INSTANCE;
    public static final int JSONCONFIG_FIELD_NUMBER = 1;
    private static volatile Parser<FitnessProto$SportHealthConfig> PARSER;
    private String jsonConfig_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProto$SportHealthConfig, Builder> implements FitnessProto$SportHealthConfigOrBuilder {
        public Builder clearJsonConfig() {
            copyOnWrite();
            ((FitnessProto$SportHealthConfig) this.instance).clearJsonConfig();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$SportHealthConfigOrBuilder
        public String getJsonConfig() {
            return ((FitnessProto$SportHealthConfig) this.instance).getJsonConfig();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$SportHealthConfigOrBuilder
        public ByteString getJsonConfigBytes() {
            return ((FitnessProto$SportHealthConfig) this.instance).getJsonConfigBytes();
        }

        public Builder setJsonConfig(String str) {
            copyOnWrite();
            ((FitnessProto$SportHealthConfig) this.instance).setJsonConfig(str);
            return this;
        }

        public Builder setJsonConfigBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FitnessProto$SportHealthConfig) this.instance).setJsonConfigBytes(byteString);
            return this;
        }

        private Builder() {
            super(FitnessProto$SportHealthConfig.DEFAULT_INSTANCE);
        }
    }

    static {
        FitnessProto$SportHealthConfig fitnessProto$SportHealthConfig = new FitnessProto$SportHealthConfig();
        DEFAULT_INSTANCE = fitnessProto$SportHealthConfig;
        GeneratedMessageLite.registerDefaultInstance(FitnessProto$SportHealthConfig.class, fitnessProto$SportHealthConfig);
    }

    private FitnessProto$SportHealthConfig() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearJsonConfig() {
        this.jsonConfig_ = getDefaultInstance().getJsonConfig();
    }

    public static FitnessProto$SportHealthConfig getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProto$SportHealthConfig parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$SportHealthConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$SportHealthConfig parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProto$SportHealthConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProto$SportHealthConfig> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setJsonConfig(String str) {
        str.getClass();
        this.jsonConfig_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setJsonConfigBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.jsonConfig_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = gv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProto$SportHealthConfig();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"jsonConfig_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProto$SportHealthConfig> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProto$SportHealthConfig.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProto$SportHealthConfigOrBuilder
    public String getJsonConfig() {
        return this.jsonConfig_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$SportHealthConfigOrBuilder
    public ByteString getJsonConfigBytes() {
        return ByteString.copyFromUtf8(this.jsonConfig_);
    }

    public static Builder newBuilder(FitnessProto$SportHealthConfig fitnessProto$SportHealthConfig) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProto$SportHealthConfig);
    }

    public static FitnessProto$SportHealthConfig parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$SportHealthConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$SportHealthConfig parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$SportHealthConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProto$SportHealthConfig parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProto$SportHealthConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FitnessProto$SportHealthConfig parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$SportHealthConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProto$SportHealthConfig parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProto$SportHealthConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProto$SportHealthConfig parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$SportHealthConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProto$SportHealthConfig parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$SportHealthConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$SportHealthConfig parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$SportHealthConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$SportHealthConfig parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProto$SportHealthConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProto$SportHealthConfig parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$SportHealthConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
