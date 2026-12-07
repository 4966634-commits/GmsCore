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
public final class FitnessProto$ECGReportContent extends GeneratedMessageLite<FitnessProto$ECGReportContent, Builder> implements FitnessProto$ECGReportContentOrBuilder {
    private static final FitnessProto$ECGReportContent DEFAULT_INSTANCE;
    private static volatile Parser<FitnessProto$ECGReportContent> PARSER = null;
    public static final int REPORT_CONTENT_FIELD_NUMBER = 1;
    private String reportContent_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProto$ECGReportContent, Builder> implements FitnessProto$ECGReportContentOrBuilder {
        public Builder clearReportContent() {
            copyOnWrite();
            ((FitnessProto$ECGReportContent) this.instance).clearReportContent();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$ECGReportContentOrBuilder
        public String getReportContent() {
            return ((FitnessProto$ECGReportContent) this.instance).getReportContent();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$ECGReportContentOrBuilder
        public ByteString getReportContentBytes() {
            return ((FitnessProto$ECGReportContent) this.instance).getReportContentBytes();
        }

        public Builder setReportContent(String str) {
            copyOnWrite();
            ((FitnessProto$ECGReportContent) this.instance).setReportContent(str);
            return this;
        }

        public Builder setReportContentBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FitnessProto$ECGReportContent) this.instance).setReportContentBytes(byteString);
            return this;
        }

        private Builder() {
            super(FitnessProto$ECGReportContent.DEFAULT_INSTANCE);
        }
    }

    static {
        FitnessProto$ECGReportContent fitnessProto$ECGReportContent = new FitnessProto$ECGReportContent();
        DEFAULT_INSTANCE = fitnessProto$ECGReportContent;
        GeneratedMessageLite.registerDefaultInstance(FitnessProto$ECGReportContent.class, fitnessProto$ECGReportContent);
    }

    private FitnessProto$ECGReportContent() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReportContent() {
        this.reportContent_ = getDefaultInstance().getReportContent();
    }

    public static FitnessProto$ECGReportContent getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProto$ECGReportContent parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$ECGReportContent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$ECGReportContent parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProto$ECGReportContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProto$ECGReportContent> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReportContent(String str) {
        str.getClass();
        this.reportContent_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReportContentBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.reportContent_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = gv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProto$ECGReportContent();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"reportContent_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProto$ECGReportContent> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProto$ECGReportContent.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProto$ECGReportContentOrBuilder
    public String getReportContent() {
        return this.reportContent_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$ECGReportContentOrBuilder
    public ByteString getReportContentBytes() {
        return ByteString.copyFromUtf8(this.reportContent_);
    }

    public static Builder newBuilder(FitnessProto$ECGReportContent fitnessProto$ECGReportContent) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProto$ECGReportContent);
    }

    public static FitnessProto$ECGReportContent parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$ECGReportContent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$ECGReportContent parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$ECGReportContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProto$ECGReportContent parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProto$ECGReportContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FitnessProto$ECGReportContent parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$ECGReportContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProto$ECGReportContent parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProto$ECGReportContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProto$ECGReportContent parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$ECGReportContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProto$ECGReportContent parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$ECGReportContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$ECGReportContent parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$ECGReportContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$ECGReportContent parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProto$ECGReportContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProto$ECGReportContent parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$ECGReportContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
