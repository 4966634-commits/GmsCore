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
public final class FitnessProto$DeviceDataChangedResponse extends GeneratedMessageLite<FitnessProto$DeviceDataChangedResponse, Builder> implements FitnessProto$DeviceDataChangedResponseOrBuilder {
    private static final FitnessProto$DeviceDataChangedResponse DEFAULT_INSTANCE;
    public static final int ERRORCODE_FIELD_NUMBER = 1;
    public static final int EXTRA_FIELD_NUMBER = 2;
    private static volatile Parser<FitnessProto$DeviceDataChangedResponse> PARSER;
    private int errorCode_;
    private String extra_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProto$DeviceDataChangedResponse, Builder> implements FitnessProto$DeviceDataChangedResponseOrBuilder {
        public Builder clearErrorCode() {
            copyOnWrite();
            ((FitnessProto$DeviceDataChangedResponse) this.instance).clearErrorCode();
            return this;
        }

        public Builder clearExtra() {
            copyOnWrite();
            ((FitnessProto$DeviceDataChangedResponse) this.instance).clearExtra();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$DeviceDataChangedResponseOrBuilder
        public int getErrorCode() {
            return ((FitnessProto$DeviceDataChangedResponse) this.instance).getErrorCode();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$DeviceDataChangedResponseOrBuilder
        public String getExtra() {
            return ((FitnessProto$DeviceDataChangedResponse) this.instance).getExtra();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$DeviceDataChangedResponseOrBuilder
        public ByteString getExtraBytes() {
            return ((FitnessProto$DeviceDataChangedResponse) this.instance).getExtraBytes();
        }

        public Builder setErrorCode(int i) {
            copyOnWrite();
            ((FitnessProto$DeviceDataChangedResponse) this.instance).setErrorCode(i);
            return this;
        }

        public Builder setExtra(String str) {
            copyOnWrite();
            ((FitnessProto$DeviceDataChangedResponse) this.instance).setExtra(str);
            return this;
        }

        public Builder setExtraBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FitnessProto$DeviceDataChangedResponse) this.instance).setExtraBytes(byteString);
            return this;
        }

        private Builder() {
            super(FitnessProto$DeviceDataChangedResponse.DEFAULT_INSTANCE);
        }
    }

    static {
        FitnessProto$DeviceDataChangedResponse fitnessProto$DeviceDataChangedResponse = new FitnessProto$DeviceDataChangedResponse();
        DEFAULT_INSTANCE = fitnessProto$DeviceDataChangedResponse;
        GeneratedMessageLite.registerDefaultInstance(FitnessProto$DeviceDataChangedResponse.class, fitnessProto$DeviceDataChangedResponse);
    }

    private FitnessProto$DeviceDataChangedResponse() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearErrorCode() {
        this.errorCode_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearExtra() {
        this.extra_ = getDefaultInstance().getExtra();
    }

    public static FitnessProto$DeviceDataChangedResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProto$DeviceDataChangedResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$DeviceDataChangedResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$DeviceDataChangedResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProto$DeviceDataChangedResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProto$DeviceDataChangedResponse> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setErrorCode(int i) {
        this.errorCode_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setExtra(String str) {
        str.getClass();
        this.extra_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setExtraBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.extra_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = gv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProto$DeviceDataChangedResponse();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002Ȉ", new Object[]{"errorCode_", "extra_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProto$DeviceDataChangedResponse> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProto$DeviceDataChangedResponse.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProto$DeviceDataChangedResponseOrBuilder
    public int getErrorCode() {
        return this.errorCode_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$DeviceDataChangedResponseOrBuilder
    public String getExtra() {
        return this.extra_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$DeviceDataChangedResponseOrBuilder
    public ByteString getExtraBytes() {
        return ByteString.copyFromUtf8(this.extra_);
    }

    public static Builder newBuilder(FitnessProto$DeviceDataChangedResponse fitnessProto$DeviceDataChangedResponse) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProto$DeviceDataChangedResponse);
    }

    public static FitnessProto$DeviceDataChangedResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$DeviceDataChangedResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$DeviceDataChangedResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$DeviceDataChangedResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProto$DeviceDataChangedResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProto$DeviceDataChangedResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FitnessProto$DeviceDataChangedResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$DeviceDataChangedResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProto$DeviceDataChangedResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProto$DeviceDataChangedResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProto$DeviceDataChangedResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$DeviceDataChangedResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProto$DeviceDataChangedResponse parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$DeviceDataChangedResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$DeviceDataChangedResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$DeviceDataChangedResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$DeviceDataChangedResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProto$DeviceDataChangedResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProto$DeviceDataChangedResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$DeviceDataChangedResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
