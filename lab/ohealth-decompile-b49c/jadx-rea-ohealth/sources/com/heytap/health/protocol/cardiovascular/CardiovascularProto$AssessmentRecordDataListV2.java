package com.heytap.health.protocol.cardiovascular;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.cardiovascular.CardiovascularProto$AssessmentRecordData;
import com.oplus.aiunit.vision.oz2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class CardiovascularProto$AssessmentRecordDataListV2 extends GeneratedMessageLite<CardiovascularProto$AssessmentRecordDataListV2, Builder> implements CardiovascularProto$AssessmentRecordDataListV2OrBuilder {
    public static final int DATA_FIELD_NUMBER = 4;
    private static final CardiovascularProto$AssessmentRecordDataListV2 DEFAULT_INSTANCE;
    public static final int END_TIME_FIELD_NUMBER = 3;
    public static final int HASMORE_FIELD_NUMBER = 1;
    private static volatile Parser<CardiovascularProto$AssessmentRecordDataListV2> PARSER = null;
    public static final int START_TIME_FIELD_NUMBER = 2;
    private Internal.ProtobufList<CardiovascularProto$AssessmentRecordData> data_ = GeneratedMessageLite.emptyProtobufList();
    private int endTime_;
    private boolean hasMore_;
    private int startTime_;

    public static final class Builder extends GeneratedMessageLite.Builder<CardiovascularProto$AssessmentRecordDataListV2, Builder> implements CardiovascularProto$AssessmentRecordDataListV2OrBuilder {
        public Builder addAllData(Iterable<? extends CardiovascularProto$AssessmentRecordData> iterable) {
            copyOnWrite();
            ((CardiovascularProto$AssessmentRecordDataListV2) this.instance).addAllData(iterable);
            return this;
        }

        public Builder addData(CardiovascularProto$AssessmentRecordData cardiovascularProto$AssessmentRecordData) {
            copyOnWrite();
            ((CardiovascularProto$AssessmentRecordDataListV2) this.instance).addData(cardiovascularProto$AssessmentRecordData);
            return this;
        }

        public Builder clearData() {
            copyOnWrite();
            ((CardiovascularProto$AssessmentRecordDataListV2) this.instance).clearData();
            return this;
        }

        public Builder clearEndTime() {
            copyOnWrite();
            ((CardiovascularProto$AssessmentRecordDataListV2) this.instance).clearEndTime();
            return this;
        }

        public Builder clearHasMore() {
            copyOnWrite();
            ((CardiovascularProto$AssessmentRecordDataListV2) this.instance).clearHasMore();
            return this;
        }

        public Builder clearStartTime() {
            copyOnWrite();
            ((CardiovascularProto$AssessmentRecordDataListV2) this.instance).clearStartTime();
            return this;
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$AssessmentRecordDataListV2OrBuilder
        public CardiovascularProto$AssessmentRecordData getData(int i) {
            return ((CardiovascularProto$AssessmentRecordDataListV2) this.instance).getData(i);
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$AssessmentRecordDataListV2OrBuilder
        public int getDataCount() {
            return ((CardiovascularProto$AssessmentRecordDataListV2) this.instance).getDataCount();
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$AssessmentRecordDataListV2OrBuilder
        public List<CardiovascularProto$AssessmentRecordData> getDataList() {
            return Collections.unmodifiableList(((CardiovascularProto$AssessmentRecordDataListV2) this.instance).getDataList());
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$AssessmentRecordDataListV2OrBuilder
        public int getEndTime() {
            return ((CardiovascularProto$AssessmentRecordDataListV2) this.instance).getEndTime();
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$AssessmentRecordDataListV2OrBuilder
        public boolean getHasMore() {
            return ((CardiovascularProto$AssessmentRecordDataListV2) this.instance).getHasMore();
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$AssessmentRecordDataListV2OrBuilder
        public int getStartTime() {
            return ((CardiovascularProto$AssessmentRecordDataListV2) this.instance).getStartTime();
        }

        public Builder removeData(int i) {
            copyOnWrite();
            ((CardiovascularProto$AssessmentRecordDataListV2) this.instance).removeData(i);
            return this;
        }

        public Builder setData(int i, CardiovascularProto$AssessmentRecordData cardiovascularProto$AssessmentRecordData) {
            copyOnWrite();
            ((CardiovascularProto$AssessmentRecordDataListV2) this.instance).setData(i, cardiovascularProto$AssessmentRecordData);
            return this;
        }

        public Builder setEndTime(int i) {
            copyOnWrite();
            ((CardiovascularProto$AssessmentRecordDataListV2) this.instance).setEndTime(i);
            return this;
        }

        public Builder setHasMore(boolean z) {
            copyOnWrite();
            ((CardiovascularProto$AssessmentRecordDataListV2) this.instance).setHasMore(z);
            return this;
        }

        public Builder setStartTime(int i) {
            copyOnWrite();
            ((CardiovascularProto$AssessmentRecordDataListV2) this.instance).setStartTime(i);
            return this;
        }

        private Builder() {
            super(CardiovascularProto$AssessmentRecordDataListV2.DEFAULT_INSTANCE);
        }

        public Builder addData(int i, CardiovascularProto$AssessmentRecordData cardiovascularProto$AssessmentRecordData) {
            copyOnWrite();
            ((CardiovascularProto$AssessmentRecordDataListV2) this.instance).addData(i, cardiovascularProto$AssessmentRecordData);
            return this;
        }

        public Builder setData(int i, CardiovascularProto$AssessmentRecordData.Builder builder) {
            copyOnWrite();
            ((CardiovascularProto$AssessmentRecordDataListV2) this.instance).setData(i, builder.build());
            return this;
        }

        public Builder addData(CardiovascularProto$AssessmentRecordData.Builder builder) {
            copyOnWrite();
            ((CardiovascularProto$AssessmentRecordDataListV2) this.instance).addData(builder.build());
            return this;
        }

        public Builder addData(int i, CardiovascularProto$AssessmentRecordData.Builder builder) {
            copyOnWrite();
            ((CardiovascularProto$AssessmentRecordDataListV2) this.instance).addData(i, builder.build());
            return this;
        }
    }

    static {
        CardiovascularProto$AssessmentRecordDataListV2 cardiovascularProto$AssessmentRecordDataListV2 = new CardiovascularProto$AssessmentRecordDataListV2();
        DEFAULT_INSTANCE = cardiovascularProto$AssessmentRecordDataListV2;
        GeneratedMessageLite.registerDefaultInstance(CardiovascularProto$AssessmentRecordDataListV2.class, cardiovascularProto$AssessmentRecordDataListV2);
    }

    private CardiovascularProto$AssessmentRecordDataListV2() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllData(Iterable<? extends CardiovascularProto$AssessmentRecordData> iterable) {
        ensureDataIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.data_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(CardiovascularProto$AssessmentRecordData cardiovascularProto$AssessmentRecordData) {
        cardiovascularProto$AssessmentRecordData.getClass();
        ensureDataIsMutable();
        this.data_.add(cardiovascularProto$AssessmentRecordData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearData() {
        this.data_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEndTime() {
        this.endTime_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHasMore() {
        this.hasMore_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStartTime() {
        this.startTime_ = 0;
    }

    private void ensureDataIsMutable() {
        Internal.ProtobufList<CardiovascularProto$AssessmentRecordData> protobufList = this.data_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.data_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static CardiovascularProto$AssessmentRecordDataListV2 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static CardiovascularProto$AssessmentRecordDataListV2 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (CardiovascularProto$AssessmentRecordDataListV2) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static CardiovascularProto$AssessmentRecordDataListV2 parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (CardiovascularProto$AssessmentRecordDataListV2) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<CardiovascularProto$AssessmentRecordDataListV2> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeData(int i) {
        ensureDataIsMutable();
        this.data_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setData(int i, CardiovascularProto$AssessmentRecordData cardiovascularProto$AssessmentRecordData) {
        cardiovascularProto$AssessmentRecordData.getClass();
        ensureDataIsMutable();
        this.data_.set(i, cardiovascularProto$AssessmentRecordData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEndTime(int i) {
        this.endTime_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHasMore(boolean z) {
        this.hasMore_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStartTime(int i) {
        this.startTime_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = oz2.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new CardiovascularProto$AssessmentRecordDataListV2();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u0007\u0002\u000b\u0003\u000b\u0004\u001b", new Object[]{"hasMore_", "startTime_", "endTime_", "data_", CardiovascularProto$AssessmentRecordData.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<CardiovascularProto$AssessmentRecordDataListV2> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (CardiovascularProto$AssessmentRecordDataListV2.class) {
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

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$AssessmentRecordDataListV2OrBuilder
    public CardiovascularProto$AssessmentRecordData getData(int i) {
        return this.data_.get(i);
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$AssessmentRecordDataListV2OrBuilder
    public int getDataCount() {
        return this.data_.size();
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$AssessmentRecordDataListV2OrBuilder
    public List<CardiovascularProto$AssessmentRecordData> getDataList() {
        return this.data_;
    }

    public CardiovascularProto$AssessmentRecordDataOrBuilder getDataOrBuilder(int i) {
        return this.data_.get(i);
    }

    public List<? extends CardiovascularProto$AssessmentRecordDataOrBuilder> getDataOrBuilderList() {
        return this.data_;
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$AssessmentRecordDataListV2OrBuilder
    public int getEndTime() {
        return this.endTime_;
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$AssessmentRecordDataListV2OrBuilder
    public boolean getHasMore() {
        return this.hasMore_;
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$AssessmentRecordDataListV2OrBuilder
    public int getStartTime() {
        return this.startTime_;
    }

    public static Builder newBuilder(CardiovascularProto$AssessmentRecordDataListV2 cardiovascularProto$AssessmentRecordDataListV2) {
        return DEFAULT_INSTANCE.createBuilder(cardiovascularProto$AssessmentRecordDataListV2);
    }

    public static CardiovascularProto$AssessmentRecordDataListV2 parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CardiovascularProto$AssessmentRecordDataListV2) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static CardiovascularProto$AssessmentRecordDataListV2 parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CardiovascularProto$AssessmentRecordDataListV2) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static CardiovascularProto$AssessmentRecordDataListV2 parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (CardiovascularProto$AssessmentRecordDataListV2) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(int i, CardiovascularProto$AssessmentRecordData cardiovascularProto$AssessmentRecordData) {
        cardiovascularProto$AssessmentRecordData.getClass();
        ensureDataIsMutable();
        this.data_.add(i, cardiovascularProto$AssessmentRecordData);
    }

    public static CardiovascularProto$AssessmentRecordDataListV2 parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CardiovascularProto$AssessmentRecordDataListV2) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static CardiovascularProto$AssessmentRecordDataListV2 parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (CardiovascularProto$AssessmentRecordDataListV2) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static CardiovascularProto$AssessmentRecordDataListV2 parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CardiovascularProto$AssessmentRecordDataListV2) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static CardiovascularProto$AssessmentRecordDataListV2 parseFrom(InputStream inputStream) throws IOException {
        return (CardiovascularProto$AssessmentRecordDataListV2) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static CardiovascularProto$AssessmentRecordDataListV2 parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CardiovascularProto$AssessmentRecordDataListV2) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static CardiovascularProto$AssessmentRecordDataListV2 parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (CardiovascularProto$AssessmentRecordDataListV2) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static CardiovascularProto$AssessmentRecordDataListV2 parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CardiovascularProto$AssessmentRecordDataListV2) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
