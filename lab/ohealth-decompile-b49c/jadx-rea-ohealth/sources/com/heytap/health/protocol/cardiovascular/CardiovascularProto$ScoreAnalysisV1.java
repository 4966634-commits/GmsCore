package com.heytap.health.protocol.cardiovascular;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.cardiovascular.CardiovascularProto$ScoreResultV1;
import com.oplus.aiunit.vision.oz2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class CardiovascularProto$ScoreAnalysisV1 extends GeneratedMessageLite<CardiovascularProto$ScoreAnalysisV1, Builder> implements CardiovascularProto$ScoreAnalysisV1OrBuilder {
    public static final int CURAVGSCORE_FIELD_NUMBER = 3;
    private static final CardiovascularProto$ScoreAnalysisV1 DEFAULT_INSTANCE;
    public static final int DETAILS_FIELD_NUMBER = 4;
    public static final int LASTAVGSCORE_FIELD_NUMBER = 2;
    private static volatile Parser<CardiovascularProto$ScoreAnalysisV1> PARSER = null;
    public static final int TIMESTAMP_FIELD_NUMBER = 1;
    private int curAvgScore_;
    private Internal.ProtobufList<CardiovascularProto$ScoreResultV1> details_ = GeneratedMessageLite.emptyProtobufList();
    private int lastAvgScore_;
    private int timestamp_;

    public static final class Builder extends GeneratedMessageLite.Builder<CardiovascularProto$ScoreAnalysisV1, Builder> implements CardiovascularProto$ScoreAnalysisV1OrBuilder {
        public Builder addAllDetails(Iterable<? extends CardiovascularProto$ScoreResultV1> iterable) {
            copyOnWrite();
            ((CardiovascularProto$ScoreAnalysisV1) this.instance).addAllDetails(iterable);
            return this;
        }

        public Builder addDetails(CardiovascularProto$ScoreResultV1 cardiovascularProto$ScoreResultV1) {
            copyOnWrite();
            ((CardiovascularProto$ScoreAnalysisV1) this.instance).addDetails(cardiovascularProto$ScoreResultV1);
            return this;
        }

        public Builder clearCurAvgScore() {
            copyOnWrite();
            ((CardiovascularProto$ScoreAnalysisV1) this.instance).clearCurAvgScore();
            return this;
        }

        public Builder clearDetails() {
            copyOnWrite();
            ((CardiovascularProto$ScoreAnalysisV1) this.instance).clearDetails();
            return this;
        }

        public Builder clearLastAvgScore() {
            copyOnWrite();
            ((CardiovascularProto$ScoreAnalysisV1) this.instance).clearLastAvgScore();
            return this;
        }

        public Builder clearTimestamp() {
            copyOnWrite();
            ((CardiovascularProto$ScoreAnalysisV1) this.instance).clearTimestamp();
            return this;
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$ScoreAnalysisV1OrBuilder
        public int getCurAvgScore() {
            return ((CardiovascularProto$ScoreAnalysisV1) this.instance).getCurAvgScore();
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$ScoreAnalysisV1OrBuilder
        public CardiovascularProto$ScoreResultV1 getDetails(int i) {
            return ((CardiovascularProto$ScoreAnalysisV1) this.instance).getDetails(i);
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$ScoreAnalysisV1OrBuilder
        public int getDetailsCount() {
            return ((CardiovascularProto$ScoreAnalysisV1) this.instance).getDetailsCount();
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$ScoreAnalysisV1OrBuilder
        public List<CardiovascularProto$ScoreResultV1> getDetailsList() {
            return Collections.unmodifiableList(((CardiovascularProto$ScoreAnalysisV1) this.instance).getDetailsList());
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$ScoreAnalysisV1OrBuilder
        public int getLastAvgScore() {
            return ((CardiovascularProto$ScoreAnalysisV1) this.instance).getLastAvgScore();
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$ScoreAnalysisV1OrBuilder
        public int getTimestamp() {
            return ((CardiovascularProto$ScoreAnalysisV1) this.instance).getTimestamp();
        }

        public Builder removeDetails(int i) {
            copyOnWrite();
            ((CardiovascularProto$ScoreAnalysisV1) this.instance).removeDetails(i);
            return this;
        }

        public Builder setCurAvgScore(int i) {
            copyOnWrite();
            ((CardiovascularProto$ScoreAnalysisV1) this.instance).setCurAvgScore(i);
            return this;
        }

        public Builder setDetails(int i, CardiovascularProto$ScoreResultV1 cardiovascularProto$ScoreResultV1) {
            copyOnWrite();
            ((CardiovascularProto$ScoreAnalysisV1) this.instance).setDetails(i, cardiovascularProto$ScoreResultV1);
            return this;
        }

        public Builder setLastAvgScore(int i) {
            copyOnWrite();
            ((CardiovascularProto$ScoreAnalysisV1) this.instance).setLastAvgScore(i);
            return this;
        }

        public Builder setTimestamp(int i) {
            copyOnWrite();
            ((CardiovascularProto$ScoreAnalysisV1) this.instance).setTimestamp(i);
            return this;
        }

        private Builder() {
            super(CardiovascularProto$ScoreAnalysisV1.DEFAULT_INSTANCE);
        }

        public Builder addDetails(int i, CardiovascularProto$ScoreResultV1 cardiovascularProto$ScoreResultV1) {
            copyOnWrite();
            ((CardiovascularProto$ScoreAnalysisV1) this.instance).addDetails(i, cardiovascularProto$ScoreResultV1);
            return this;
        }

        public Builder setDetails(int i, CardiovascularProto$ScoreResultV1.Builder builder) {
            copyOnWrite();
            ((CardiovascularProto$ScoreAnalysisV1) this.instance).setDetails(i, builder.build());
            return this;
        }

        public Builder addDetails(CardiovascularProto$ScoreResultV1.Builder builder) {
            copyOnWrite();
            ((CardiovascularProto$ScoreAnalysisV1) this.instance).addDetails(builder.build());
            return this;
        }

        public Builder addDetails(int i, CardiovascularProto$ScoreResultV1.Builder builder) {
            copyOnWrite();
            ((CardiovascularProto$ScoreAnalysisV1) this.instance).addDetails(i, builder.build());
            return this;
        }
    }

    static {
        CardiovascularProto$ScoreAnalysisV1 cardiovascularProto$ScoreAnalysisV1 = new CardiovascularProto$ScoreAnalysisV1();
        DEFAULT_INSTANCE = cardiovascularProto$ScoreAnalysisV1;
        GeneratedMessageLite.registerDefaultInstance(CardiovascularProto$ScoreAnalysisV1.class, cardiovascularProto$ScoreAnalysisV1);
    }

    private CardiovascularProto$ScoreAnalysisV1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllDetails(Iterable<? extends CardiovascularProto$ScoreResultV1> iterable) {
        ensureDetailsIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.details_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addDetails(CardiovascularProto$ScoreResultV1 cardiovascularProto$ScoreResultV1) {
        cardiovascularProto$ScoreResultV1.getClass();
        ensureDetailsIsMutable();
        this.details_.add(cardiovascularProto$ScoreResultV1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCurAvgScore() {
        this.curAvgScore_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDetails() {
        this.details_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLastAvgScore() {
        this.lastAvgScore_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTimestamp() {
        this.timestamp_ = 0;
    }

    private void ensureDetailsIsMutable() {
        Internal.ProtobufList<CardiovascularProto$ScoreResultV1> protobufList = this.details_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.details_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static CardiovascularProto$ScoreAnalysisV1 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static CardiovascularProto$ScoreAnalysisV1 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (CardiovascularProto$ScoreAnalysisV1) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static CardiovascularProto$ScoreAnalysisV1 parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (CardiovascularProto$ScoreAnalysisV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<CardiovascularProto$ScoreAnalysisV1> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeDetails(int i) {
        ensureDetailsIsMutable();
        this.details_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCurAvgScore(int i) {
        this.curAvgScore_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDetails(int i, CardiovascularProto$ScoreResultV1 cardiovascularProto$ScoreResultV1) {
        cardiovascularProto$ScoreResultV1.getClass();
        ensureDetailsIsMutable();
        this.details_.set(i, cardiovascularProto$ScoreResultV1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLastAvgScore(int i) {
        this.lastAvgScore_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTimestamp(int i) {
        this.timestamp_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = oz2.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new CardiovascularProto$ScoreAnalysisV1();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u000b\u0002\u000b\u0003\u000b\u0004\u001b", new Object[]{"timestamp_", "lastAvgScore_", "curAvgScore_", "details_", CardiovascularProto$ScoreResultV1.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<CardiovascularProto$ScoreAnalysisV1> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (CardiovascularProto$ScoreAnalysisV1.class) {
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

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$ScoreAnalysisV1OrBuilder
    public int getCurAvgScore() {
        return this.curAvgScore_;
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$ScoreAnalysisV1OrBuilder
    public CardiovascularProto$ScoreResultV1 getDetails(int i) {
        return this.details_.get(i);
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$ScoreAnalysisV1OrBuilder
    public int getDetailsCount() {
        return this.details_.size();
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$ScoreAnalysisV1OrBuilder
    public List<CardiovascularProto$ScoreResultV1> getDetailsList() {
        return this.details_;
    }

    public CardiovascularProto$ScoreResultV1OrBuilder getDetailsOrBuilder(int i) {
        return this.details_.get(i);
    }

    public List<? extends CardiovascularProto$ScoreResultV1OrBuilder> getDetailsOrBuilderList() {
        return this.details_;
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$ScoreAnalysisV1OrBuilder
    public int getLastAvgScore() {
        return this.lastAvgScore_;
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$ScoreAnalysisV1OrBuilder
    public int getTimestamp() {
        return this.timestamp_;
    }

    public static Builder newBuilder(CardiovascularProto$ScoreAnalysisV1 cardiovascularProto$ScoreAnalysisV1) {
        return DEFAULT_INSTANCE.createBuilder(cardiovascularProto$ScoreAnalysisV1);
    }

    public static CardiovascularProto$ScoreAnalysisV1 parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CardiovascularProto$ScoreAnalysisV1) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static CardiovascularProto$ScoreAnalysisV1 parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CardiovascularProto$ScoreAnalysisV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static CardiovascularProto$ScoreAnalysisV1 parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (CardiovascularProto$ScoreAnalysisV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addDetails(int i, CardiovascularProto$ScoreResultV1 cardiovascularProto$ScoreResultV1) {
        cardiovascularProto$ScoreResultV1.getClass();
        ensureDetailsIsMutable();
        this.details_.add(i, cardiovascularProto$ScoreResultV1);
    }

    public static CardiovascularProto$ScoreAnalysisV1 parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CardiovascularProto$ScoreAnalysisV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static CardiovascularProto$ScoreAnalysisV1 parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (CardiovascularProto$ScoreAnalysisV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static CardiovascularProto$ScoreAnalysisV1 parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CardiovascularProto$ScoreAnalysisV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static CardiovascularProto$ScoreAnalysisV1 parseFrom(InputStream inputStream) throws IOException {
        return (CardiovascularProto$ScoreAnalysisV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static CardiovascularProto$ScoreAnalysisV1 parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CardiovascularProto$ScoreAnalysisV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static CardiovascularProto$ScoreAnalysisV1 parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (CardiovascularProto$ScoreAnalysisV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static CardiovascularProto$ScoreAnalysisV1 parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CardiovascularProto$ScoreAnalysisV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
