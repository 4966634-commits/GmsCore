package com.heytap.health.protocol.cardiovascular;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.cardiovascular.CardiovascularProto$MultipleSignsAnalysisV1;
import com.oplus.aiunit.vision.oz2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class CardiovascularProto$TempCrossAnalysisV1 extends GeneratedMessageLite<CardiovascularProto$TempCrossAnalysisV1, Builder> implements CardiovascularProto$TempCrossAnalysisV1OrBuilder {
    public static final int ANALYSISRESULT_FIELD_NUMBER = 2;
    private static final CardiovascularProto$TempCrossAnalysisV1 DEFAULT_INSTANCE;
    private static volatile Parser<CardiovascularProto$TempCrossAnalysisV1> PARSER = null;
    public static final int STATE_FIELD_NUMBER = 1;
    private CardiovascularProto$MultipleSignsAnalysisV1 analysisResult_;
    private int bitField0_;
    private int state_;

    public static final class Builder extends GeneratedMessageLite.Builder<CardiovascularProto$TempCrossAnalysisV1, Builder> implements CardiovascularProto$TempCrossAnalysisV1OrBuilder {
        public Builder clearAnalysisResult() {
            copyOnWrite();
            ((CardiovascularProto$TempCrossAnalysisV1) this.instance).clearAnalysisResult();
            return this;
        }

        public Builder clearState() {
            copyOnWrite();
            ((CardiovascularProto$TempCrossAnalysisV1) this.instance).clearState();
            return this;
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$TempCrossAnalysisV1OrBuilder
        public CardiovascularProto$MultipleSignsAnalysisV1 getAnalysisResult() {
            return ((CardiovascularProto$TempCrossAnalysisV1) this.instance).getAnalysisResult();
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$TempCrossAnalysisV1OrBuilder
        public int getState() {
            return ((CardiovascularProto$TempCrossAnalysisV1) this.instance).getState();
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$TempCrossAnalysisV1OrBuilder
        public boolean hasAnalysisResult() {
            return ((CardiovascularProto$TempCrossAnalysisV1) this.instance).hasAnalysisResult();
        }

        public Builder mergeAnalysisResult(CardiovascularProto$MultipleSignsAnalysisV1 cardiovascularProto$MultipleSignsAnalysisV1) {
            copyOnWrite();
            ((CardiovascularProto$TempCrossAnalysisV1) this.instance).mergeAnalysisResult(cardiovascularProto$MultipleSignsAnalysisV1);
            return this;
        }

        public Builder setAnalysisResult(CardiovascularProto$MultipleSignsAnalysisV1 cardiovascularProto$MultipleSignsAnalysisV1) {
            copyOnWrite();
            ((CardiovascularProto$TempCrossAnalysisV1) this.instance).setAnalysisResult(cardiovascularProto$MultipleSignsAnalysisV1);
            return this;
        }

        public Builder setState(int i) {
            copyOnWrite();
            ((CardiovascularProto$TempCrossAnalysisV1) this.instance).setState(i);
            return this;
        }

        private Builder() {
            super(CardiovascularProto$TempCrossAnalysisV1.DEFAULT_INSTANCE);
        }

        public Builder setAnalysisResult(CardiovascularProto$MultipleSignsAnalysisV1.Builder builder) {
            copyOnWrite();
            ((CardiovascularProto$TempCrossAnalysisV1) this.instance).setAnalysisResult(builder.build());
            return this;
        }
    }

    static {
        CardiovascularProto$TempCrossAnalysisV1 cardiovascularProto$TempCrossAnalysisV1 = new CardiovascularProto$TempCrossAnalysisV1();
        DEFAULT_INSTANCE = cardiovascularProto$TempCrossAnalysisV1;
        GeneratedMessageLite.registerDefaultInstance(CardiovascularProto$TempCrossAnalysisV1.class, cardiovascularProto$TempCrossAnalysisV1);
    }

    private CardiovascularProto$TempCrossAnalysisV1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAnalysisResult() {
        this.analysisResult_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearState() {
        this.state_ = 0;
    }

    public static CardiovascularProto$TempCrossAnalysisV1 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeAnalysisResult(CardiovascularProto$MultipleSignsAnalysisV1 cardiovascularProto$MultipleSignsAnalysisV1) {
        cardiovascularProto$MultipleSignsAnalysisV1.getClass();
        CardiovascularProto$MultipleSignsAnalysisV1 cardiovascularProto$MultipleSignsAnalysisV12 = this.analysisResult_;
        if (cardiovascularProto$MultipleSignsAnalysisV12 == null || cardiovascularProto$MultipleSignsAnalysisV12 == CardiovascularProto$MultipleSignsAnalysisV1.getDefaultInstance()) {
            this.analysisResult_ = cardiovascularProto$MultipleSignsAnalysisV1;
        } else {
            this.analysisResult_ = CardiovascularProto$MultipleSignsAnalysisV1.newBuilder(this.analysisResult_).mergeFrom((CardiovascularProto$MultipleSignsAnalysisV1.Builder) cardiovascularProto$MultipleSignsAnalysisV1).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static CardiovascularProto$TempCrossAnalysisV1 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (CardiovascularProto$TempCrossAnalysisV1) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static CardiovascularProto$TempCrossAnalysisV1 parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (CardiovascularProto$TempCrossAnalysisV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<CardiovascularProto$TempCrossAnalysisV1> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAnalysisResult(CardiovascularProto$MultipleSignsAnalysisV1 cardiovascularProto$MultipleSignsAnalysisV1) {
        cardiovascularProto$MultipleSignsAnalysisV1.getClass();
        this.analysisResult_ = cardiovascularProto$MultipleSignsAnalysisV1;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setState(int i) {
        this.state_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = oz2.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new CardiovascularProto$TempCrossAnalysisV1();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0004\u0002ဉ\u0000", new Object[]{"bitField0_", "state_", "analysisResult_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<CardiovascularProto$TempCrossAnalysisV1> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (CardiovascularProto$TempCrossAnalysisV1.class) {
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

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$TempCrossAnalysisV1OrBuilder
    public CardiovascularProto$MultipleSignsAnalysisV1 getAnalysisResult() {
        CardiovascularProto$MultipleSignsAnalysisV1 cardiovascularProto$MultipleSignsAnalysisV1 = this.analysisResult_;
        return cardiovascularProto$MultipleSignsAnalysisV1 == null ? CardiovascularProto$MultipleSignsAnalysisV1.getDefaultInstance() : cardiovascularProto$MultipleSignsAnalysisV1;
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$TempCrossAnalysisV1OrBuilder
    public int getState() {
        return this.state_;
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$TempCrossAnalysisV1OrBuilder
    public boolean hasAnalysisResult() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(CardiovascularProto$TempCrossAnalysisV1 cardiovascularProto$TempCrossAnalysisV1) {
        return DEFAULT_INSTANCE.createBuilder(cardiovascularProto$TempCrossAnalysisV1);
    }

    public static CardiovascularProto$TempCrossAnalysisV1 parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CardiovascularProto$TempCrossAnalysisV1) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static CardiovascularProto$TempCrossAnalysisV1 parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CardiovascularProto$TempCrossAnalysisV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static CardiovascularProto$TempCrossAnalysisV1 parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (CardiovascularProto$TempCrossAnalysisV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static CardiovascularProto$TempCrossAnalysisV1 parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CardiovascularProto$TempCrossAnalysisV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static CardiovascularProto$TempCrossAnalysisV1 parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (CardiovascularProto$TempCrossAnalysisV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static CardiovascularProto$TempCrossAnalysisV1 parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CardiovascularProto$TempCrossAnalysisV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static CardiovascularProto$TempCrossAnalysisV1 parseFrom(InputStream inputStream) throws IOException {
        return (CardiovascularProto$TempCrossAnalysisV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static CardiovascularProto$TempCrossAnalysisV1 parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CardiovascularProto$TempCrossAnalysisV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static CardiovascularProto$TempCrossAnalysisV1 parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (CardiovascularProto$TempCrossAnalysisV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static CardiovascularProto$TempCrossAnalysisV1 parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CardiovascularProto$TempCrossAnalysisV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
