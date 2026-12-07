package com.heytap.health.protocol.menstrualcycle;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.evb;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class MenstrualCycle$ClearCyclePeriodDataResponse extends GeneratedMessageLite<MenstrualCycle$ClearCyclePeriodDataResponse, Builder> implements MenstrualCycle$ClearCyclePeriodDataResponseOrBuilder {
    public static final int CODE_FIELD_NUMBER = 1;
    private static final MenstrualCycle$ClearCyclePeriodDataResponse DEFAULT_INSTANCE;
    private static volatile Parser<MenstrualCycle$ClearCyclePeriodDataResponse> PARSER;
    private int code_;

    public static final class Builder extends GeneratedMessageLite.Builder<MenstrualCycle$ClearCyclePeriodDataResponse, Builder> implements MenstrualCycle$ClearCyclePeriodDataResponseOrBuilder {
        public Builder clearCode() {
            copyOnWrite();
            ((MenstrualCycle$ClearCyclePeriodDataResponse) this.instance).clearCode();
            return this;
        }

        @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$ClearCyclePeriodDataResponseOrBuilder
        public int getCode() {
            return ((MenstrualCycle$ClearCyclePeriodDataResponse) this.instance).getCode();
        }

        public Builder setCode(int i) {
            copyOnWrite();
            ((MenstrualCycle$ClearCyclePeriodDataResponse) this.instance).setCode(i);
            return this;
        }

        private Builder() {
            super(MenstrualCycle$ClearCyclePeriodDataResponse.DEFAULT_INSTANCE);
        }
    }

    static {
        MenstrualCycle$ClearCyclePeriodDataResponse menstrualCycle$ClearCyclePeriodDataResponse = new MenstrualCycle$ClearCyclePeriodDataResponse();
        DEFAULT_INSTANCE = menstrualCycle$ClearCyclePeriodDataResponse;
        GeneratedMessageLite.registerDefaultInstance(MenstrualCycle$ClearCyclePeriodDataResponse.class, menstrualCycle$ClearCyclePeriodDataResponse);
    }

    private MenstrualCycle$ClearCyclePeriodDataResponse() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCode() {
        this.code_ = 0;
    }

    public static MenstrualCycle$ClearCyclePeriodDataResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static MenstrualCycle$ClearCyclePeriodDataResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (MenstrualCycle$ClearCyclePeriodDataResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MenstrualCycle$ClearCyclePeriodDataResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (MenstrualCycle$ClearCyclePeriodDataResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<MenstrualCycle$ClearCyclePeriodDataResponse> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCode(int i) {
        this.code_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = evb.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new MenstrualCycle$ClearCyclePeriodDataResponse();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0004", new Object[]{"code_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<MenstrualCycle$ClearCyclePeriodDataResponse> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (MenstrualCycle$ClearCyclePeriodDataResponse.class) {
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

    @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$ClearCyclePeriodDataResponseOrBuilder
    public int getCode() {
        return this.code_;
    }

    public static Builder newBuilder(MenstrualCycle$ClearCyclePeriodDataResponse menstrualCycle$ClearCyclePeriodDataResponse) {
        return DEFAULT_INSTANCE.createBuilder(menstrualCycle$ClearCyclePeriodDataResponse);
    }

    public static MenstrualCycle$ClearCyclePeriodDataResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (MenstrualCycle$ClearCyclePeriodDataResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static MenstrualCycle$ClearCyclePeriodDataResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MenstrualCycle$ClearCyclePeriodDataResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static MenstrualCycle$ClearCyclePeriodDataResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (MenstrualCycle$ClearCyclePeriodDataResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static MenstrualCycle$ClearCyclePeriodDataResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MenstrualCycle$ClearCyclePeriodDataResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static MenstrualCycle$ClearCyclePeriodDataResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (MenstrualCycle$ClearCyclePeriodDataResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MenstrualCycle$ClearCyclePeriodDataResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MenstrualCycle$ClearCyclePeriodDataResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static MenstrualCycle$ClearCyclePeriodDataResponse parseFrom(InputStream inputStream) throws IOException {
        return (MenstrualCycle$ClearCyclePeriodDataResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MenstrualCycle$ClearCyclePeriodDataResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (MenstrualCycle$ClearCyclePeriodDataResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static MenstrualCycle$ClearCyclePeriodDataResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (MenstrualCycle$ClearCyclePeriodDataResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static MenstrualCycle$ClearCyclePeriodDataResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (MenstrualCycle$ClearCyclePeriodDataResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
