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
public final class FitnessProto$StringRequest extends GeneratedMessageLite<FitnessProto$StringRequest, Builder> implements FitnessProto$StringRequestOrBuilder {
    private static final FitnessProto$StringRequest DEFAULT_INSTANCE;
    private static volatile Parser<FitnessProto$StringRequest> PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private String value_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProto$StringRequest, Builder> implements FitnessProto$StringRequestOrBuilder {
        public Builder clearValue() {
            copyOnWrite();
            ((FitnessProto$StringRequest) this.instance).clearValue();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$StringRequestOrBuilder
        public String getValue() {
            return ((FitnessProto$StringRequest) this.instance).getValue();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$StringRequestOrBuilder
        public ByteString getValueBytes() {
            return ((FitnessProto$StringRequest) this.instance).getValueBytes();
        }

        public Builder setValue(String str) {
            copyOnWrite();
            ((FitnessProto$StringRequest) this.instance).setValue(str);
            return this;
        }

        public Builder setValueBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FitnessProto$StringRequest) this.instance).setValueBytes(byteString);
            return this;
        }

        private Builder() {
            super(FitnessProto$StringRequest.DEFAULT_INSTANCE);
        }
    }

    static {
        FitnessProto$StringRequest fitnessProto$StringRequest = new FitnessProto$StringRequest();
        DEFAULT_INSTANCE = fitnessProto$StringRequest;
        GeneratedMessageLite.registerDefaultInstance(FitnessProto$StringRequest.class, fitnessProto$StringRequest);
    }

    private FitnessProto$StringRequest() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearValue() {
        this.value_ = getDefaultInstance().getValue();
    }

    public static FitnessProto$StringRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProto$StringRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$StringRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$StringRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProto$StringRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProto$StringRequest> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValue(String str) {
        str.getClass();
        this.value_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValueBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.value_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = gv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProto$StringRequest();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProto$StringRequest> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProto$StringRequest.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProto$StringRequestOrBuilder
    public String getValue() {
        return this.value_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$StringRequestOrBuilder
    public ByteString getValueBytes() {
        return ByteString.copyFromUtf8(this.value_);
    }

    public static Builder newBuilder(FitnessProto$StringRequest fitnessProto$StringRequest) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProto$StringRequest);
    }

    public static FitnessProto$StringRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$StringRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$StringRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$StringRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProto$StringRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProto$StringRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FitnessProto$StringRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$StringRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProto$StringRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProto$StringRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProto$StringRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$StringRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProto$StringRequest parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$StringRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$StringRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$StringRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$StringRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProto$StringRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProto$StringRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$StringRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
