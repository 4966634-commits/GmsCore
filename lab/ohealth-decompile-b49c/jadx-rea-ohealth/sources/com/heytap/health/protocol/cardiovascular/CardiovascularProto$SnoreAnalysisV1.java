package com.heytap.health.protocol.cardiovascular;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.cardiovascular.CardiovascularProto$SnoreResultV1;
import com.oplus.aiunit.vision.oz2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class CardiovascularProto$SnoreAnalysisV1 extends GeneratedMessageLite<CardiovascularProto$SnoreAnalysisV1, Builder> implements CardiovascularProto$SnoreAnalysisV1OrBuilder {
    private static final CardiovascularProto$SnoreAnalysisV1 DEFAULT_INSTANCE;
    public static final int DETAILS_FIELD_NUMBER = 3;
    private static volatile Parser<CardiovascularProto$SnoreAnalysisV1> PARSER = null;
    public static final int TIMESTAMP_FIELD_NUMBER = 1;
    public static final int TOTALOSARESULT_FIELD_NUMBER = 2;
    private Internal.ProtobufList<CardiovascularProto$SnoreResultV1> details_ = GeneratedMessageLite.emptyProtobufList();
    private int timestamp_;
    private int totalOsaResult_;

    public static final class Builder extends GeneratedMessageLite.Builder<CardiovascularProto$SnoreAnalysisV1, Builder> implements CardiovascularProto$SnoreAnalysisV1OrBuilder {
        public Builder addAllDetails(Iterable<? extends CardiovascularProto$SnoreResultV1> iterable) {
            copyOnWrite();
            ((CardiovascularProto$SnoreAnalysisV1) this.instance).addAllDetails(iterable);
            return this;
        }

        public Builder addDetails(CardiovascularProto$SnoreResultV1 cardiovascularProto$SnoreResultV1) {
            copyOnWrite();
            ((CardiovascularProto$SnoreAnalysisV1) this.instance).addDetails(cardiovascularProto$SnoreResultV1);
            return this;
        }

        public Builder clearDetails() {
            copyOnWrite();
            ((CardiovascularProto$SnoreAnalysisV1) this.instance).clearDetails();
            return this;
        }

        public Builder clearTimestamp() {
            copyOnWrite();
            ((CardiovascularProto$SnoreAnalysisV1) this.instance).clearTimestamp();
            return this;
        }

        public Builder clearTotalOsaResult() {
            copyOnWrite();
            ((CardiovascularProto$SnoreAnalysisV1) this.instance).clearTotalOsaResult();
            return this;
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$SnoreAnalysisV1OrBuilder
        public CardiovascularProto$SnoreResultV1 getDetails(int i) {
            return ((CardiovascularProto$SnoreAnalysisV1) this.instance).getDetails(i);
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$SnoreAnalysisV1OrBuilder
        public int getDetailsCount() {
            return ((CardiovascularProto$SnoreAnalysisV1) this.instance).getDetailsCount();
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$SnoreAnalysisV1OrBuilder
        public List<CardiovascularProto$SnoreResultV1> getDetailsList() {
            return Collections.unmodifiableList(((CardiovascularProto$SnoreAnalysisV1) this.instance).getDetailsList());
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$SnoreAnalysisV1OrBuilder
        public int getTimestamp() {
            return ((CardiovascularProto$SnoreAnalysisV1) this.instance).getTimestamp();
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$SnoreAnalysisV1OrBuilder
        public int getTotalOsaResult() {
            return ((CardiovascularProto$SnoreAnalysisV1) this.instance).getTotalOsaResult();
        }

        public Builder removeDetails(int i) {
            copyOnWrite();
            ((CardiovascularProto$SnoreAnalysisV1) this.instance).removeDetails(i);
            return this;
        }

        public Builder setDetails(int i, CardiovascularProto$SnoreResultV1 cardiovascularProto$SnoreResultV1) {
            copyOnWrite();
            ((CardiovascularProto$SnoreAnalysisV1) this.instance).setDetails(i, cardiovascularProto$SnoreResultV1);
            return this;
        }

        public Builder setTimestamp(int i) {
            copyOnWrite();
            ((CardiovascularProto$SnoreAnalysisV1) this.instance).setTimestamp(i);
            return this;
        }

        public Builder setTotalOsaResult(int i) {
            copyOnWrite();
            ((CardiovascularProto$SnoreAnalysisV1) this.instance).setTotalOsaResult(i);
            return this;
        }

        private Builder() {
            super(CardiovascularProto$SnoreAnalysisV1.DEFAULT_INSTANCE);
        }

        public Builder addDetails(int i, CardiovascularProto$SnoreResultV1 cardiovascularProto$SnoreResultV1) {
            copyOnWrite();
            ((CardiovascularProto$SnoreAnalysisV1) this.instance).addDetails(i, cardiovascularProto$SnoreResultV1);
            return this;
        }

        public Builder setDetails(int i, CardiovascularProto$SnoreResultV1.Builder builder) {
            copyOnWrite();
            ((CardiovascularProto$SnoreAnalysisV1) this.instance).setDetails(i, builder.build());
            return this;
        }

        public Builder addDetails(CardiovascularProto$SnoreResultV1.Builder builder) {
            copyOnWrite();
            ((CardiovascularProto$SnoreAnalysisV1) this.instance).addDetails(builder.build());
            return this;
        }

        public Builder addDetails(int i, CardiovascularProto$SnoreResultV1.Builder builder) {
            copyOnWrite();
            ((CardiovascularProto$SnoreAnalysisV1) this.instance).addDetails(i, builder.build());
            return this;
        }
    }

    static {
        CardiovascularProto$SnoreAnalysisV1 cardiovascularProto$SnoreAnalysisV1 = new CardiovascularProto$SnoreAnalysisV1();
        DEFAULT_INSTANCE = cardiovascularProto$SnoreAnalysisV1;
        GeneratedMessageLite.registerDefaultInstance(CardiovascularProto$SnoreAnalysisV1.class, cardiovascularProto$SnoreAnalysisV1);
    }

    private CardiovascularProto$SnoreAnalysisV1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllDetails(Iterable<? extends CardiovascularProto$SnoreResultV1> iterable) {
        ensureDetailsIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.details_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addDetails(CardiovascularProto$SnoreResultV1 cardiovascularProto$SnoreResultV1) {
        cardiovascularProto$SnoreResultV1.getClass();
        ensureDetailsIsMutable();
        this.details_.add(cardiovascularProto$SnoreResultV1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDetails() {
        this.details_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTimestamp() {
        this.timestamp_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTotalOsaResult() {
        this.totalOsaResult_ = 0;
    }

    private void ensureDetailsIsMutable() {
        Internal.ProtobufList<CardiovascularProto$SnoreResultV1> protobufList = this.details_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.details_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static CardiovascularProto$SnoreAnalysisV1 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static CardiovascularProto$SnoreAnalysisV1 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (CardiovascularProto$SnoreAnalysisV1) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static CardiovascularProto$SnoreAnalysisV1 parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (CardiovascularProto$SnoreAnalysisV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<CardiovascularProto$SnoreAnalysisV1> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeDetails(int i) {
        ensureDetailsIsMutable();
        this.details_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDetails(int i, CardiovascularProto$SnoreResultV1 cardiovascularProto$SnoreResultV1) {
        cardiovascularProto$SnoreResultV1.getClass();
        ensureDetailsIsMutable();
        this.details_.set(i, cardiovascularProto$SnoreResultV1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTimestamp(int i) {
        this.timestamp_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTotalOsaResult(int i) {
        this.totalOsaResult_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = oz2.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new CardiovascularProto$SnoreAnalysisV1();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u000b\u0002\u000b\u0003\u001b", new Object[]{"timestamp_", "totalOsaResult_", "details_", CardiovascularProto$SnoreResultV1.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<CardiovascularProto$SnoreAnalysisV1> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (CardiovascularProto$SnoreAnalysisV1.class) {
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

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$SnoreAnalysisV1OrBuilder
    public CardiovascularProto$SnoreResultV1 getDetails(int i) {
        return this.details_.get(i);
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$SnoreAnalysisV1OrBuilder
    public int getDetailsCount() {
        return this.details_.size();
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$SnoreAnalysisV1OrBuilder
    public List<CardiovascularProto$SnoreResultV1> getDetailsList() {
        return this.details_;
    }

    public CardiovascularProto$SnoreResultV1OrBuilder getDetailsOrBuilder(int i) {
        return this.details_.get(i);
    }

    public List<? extends CardiovascularProto$SnoreResultV1OrBuilder> getDetailsOrBuilderList() {
        return this.details_;
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$SnoreAnalysisV1OrBuilder
    public int getTimestamp() {
        return this.timestamp_;
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$SnoreAnalysisV1OrBuilder
    public int getTotalOsaResult() {
        return this.totalOsaResult_;
    }

    public static Builder newBuilder(CardiovascularProto$SnoreAnalysisV1 cardiovascularProto$SnoreAnalysisV1) {
        return DEFAULT_INSTANCE.createBuilder(cardiovascularProto$SnoreAnalysisV1);
    }

    public static CardiovascularProto$SnoreAnalysisV1 parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CardiovascularProto$SnoreAnalysisV1) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static CardiovascularProto$SnoreAnalysisV1 parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CardiovascularProto$SnoreAnalysisV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static CardiovascularProto$SnoreAnalysisV1 parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (CardiovascularProto$SnoreAnalysisV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addDetails(int i, CardiovascularProto$SnoreResultV1 cardiovascularProto$SnoreResultV1) {
        cardiovascularProto$SnoreResultV1.getClass();
        ensureDetailsIsMutable();
        this.details_.add(i, cardiovascularProto$SnoreResultV1);
    }

    public static CardiovascularProto$SnoreAnalysisV1 parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CardiovascularProto$SnoreAnalysisV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static CardiovascularProto$SnoreAnalysisV1 parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (CardiovascularProto$SnoreAnalysisV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static CardiovascularProto$SnoreAnalysisV1 parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CardiovascularProto$SnoreAnalysisV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static CardiovascularProto$SnoreAnalysisV1 parseFrom(InputStream inputStream) throws IOException {
        return (CardiovascularProto$SnoreAnalysisV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static CardiovascularProto$SnoreAnalysisV1 parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CardiovascularProto$SnoreAnalysisV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static CardiovascularProto$SnoreAnalysisV1 parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (CardiovascularProto$SnoreAnalysisV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static CardiovascularProto$SnoreAnalysisV1 parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CardiovascularProto$SnoreAnalysisV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
