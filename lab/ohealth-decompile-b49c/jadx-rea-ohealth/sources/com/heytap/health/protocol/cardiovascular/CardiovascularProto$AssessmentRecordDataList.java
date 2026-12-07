package com.heytap.health.protocol.cardiovascular;

import androidx.room.util.TableInfo;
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
public final class CardiovascularProto$AssessmentRecordDataList extends GeneratedMessageLite<CardiovascularProto$AssessmentRecordDataList, Builder> implements CardiovascularProto$AssessmentRecordDataListOrBuilder {
    public static final int DATA_FIELD_NUMBER = 2;
    private static final CardiovascularProto$AssessmentRecordDataList DEFAULT_INSTANCE;
    public static final int INDEX_FIELD_NUMBER = 1;
    private static volatile Parser<CardiovascularProto$AssessmentRecordDataList> PARSER;
    private Internal.ProtobufList<CardiovascularProto$AssessmentRecordData> data_ = GeneratedMessageLite.emptyProtobufList();
    private int index_;

    public static final class Builder extends GeneratedMessageLite.Builder<CardiovascularProto$AssessmentRecordDataList, Builder> implements CardiovascularProto$AssessmentRecordDataListOrBuilder {
        public Builder addAllData(Iterable<? extends CardiovascularProto$AssessmentRecordData> iterable) {
            copyOnWrite();
            ((CardiovascularProto$AssessmentRecordDataList) this.instance).addAllData(iterable);
            return this;
        }

        public Builder addData(CardiovascularProto$AssessmentRecordData cardiovascularProto$AssessmentRecordData) {
            copyOnWrite();
            ((CardiovascularProto$AssessmentRecordDataList) this.instance).addData(cardiovascularProto$AssessmentRecordData);
            return this;
        }

        public Builder clearData() {
            copyOnWrite();
            ((CardiovascularProto$AssessmentRecordDataList) this.instance).clearData();
            return this;
        }

        public Builder clearIndex() {
            copyOnWrite();
            ((CardiovascularProto$AssessmentRecordDataList) this.instance).clearIndex();
            return this;
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$AssessmentRecordDataListOrBuilder
        public CardiovascularProto$AssessmentRecordData getData(int i) {
            return ((CardiovascularProto$AssessmentRecordDataList) this.instance).getData(i);
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$AssessmentRecordDataListOrBuilder
        public int getDataCount() {
            return ((CardiovascularProto$AssessmentRecordDataList) this.instance).getDataCount();
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$AssessmentRecordDataListOrBuilder
        public List<CardiovascularProto$AssessmentRecordData> getDataList() {
            return Collections.unmodifiableList(((CardiovascularProto$AssessmentRecordDataList) this.instance).getDataList());
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$AssessmentRecordDataListOrBuilder
        public int getIndex() {
            return ((CardiovascularProto$AssessmentRecordDataList) this.instance).getIndex();
        }

        public Builder removeData(int i) {
            copyOnWrite();
            ((CardiovascularProto$AssessmentRecordDataList) this.instance).removeData(i);
            return this;
        }

        public Builder setData(int i, CardiovascularProto$AssessmentRecordData cardiovascularProto$AssessmentRecordData) {
            copyOnWrite();
            ((CardiovascularProto$AssessmentRecordDataList) this.instance).setData(i, cardiovascularProto$AssessmentRecordData);
            return this;
        }

        public Builder setIndex(int i) {
            copyOnWrite();
            ((CardiovascularProto$AssessmentRecordDataList) this.instance).setIndex(i);
            return this;
        }

        private Builder() {
            super(CardiovascularProto$AssessmentRecordDataList.DEFAULT_INSTANCE);
        }

        public Builder addData(int i, CardiovascularProto$AssessmentRecordData cardiovascularProto$AssessmentRecordData) {
            copyOnWrite();
            ((CardiovascularProto$AssessmentRecordDataList) this.instance).addData(i, cardiovascularProto$AssessmentRecordData);
            return this;
        }

        public Builder setData(int i, CardiovascularProto$AssessmentRecordData.Builder builder) {
            copyOnWrite();
            ((CardiovascularProto$AssessmentRecordDataList) this.instance).setData(i, builder.build());
            return this;
        }

        public Builder addData(CardiovascularProto$AssessmentRecordData.Builder builder) {
            copyOnWrite();
            ((CardiovascularProto$AssessmentRecordDataList) this.instance).addData(builder.build());
            return this;
        }

        public Builder addData(int i, CardiovascularProto$AssessmentRecordData.Builder builder) {
            copyOnWrite();
            ((CardiovascularProto$AssessmentRecordDataList) this.instance).addData(i, builder.build());
            return this;
        }
    }

    static {
        CardiovascularProto$AssessmentRecordDataList cardiovascularProto$AssessmentRecordDataList = new CardiovascularProto$AssessmentRecordDataList();
        DEFAULT_INSTANCE = cardiovascularProto$AssessmentRecordDataList;
        GeneratedMessageLite.registerDefaultInstance(CardiovascularProto$AssessmentRecordDataList.class, cardiovascularProto$AssessmentRecordDataList);
    }

    private CardiovascularProto$AssessmentRecordDataList() {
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
    public void clearIndex() {
        this.index_ = 0;
    }

    private void ensureDataIsMutable() {
        Internal.ProtobufList<CardiovascularProto$AssessmentRecordData> protobufList = this.data_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.data_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static CardiovascularProto$AssessmentRecordDataList getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static CardiovascularProto$AssessmentRecordDataList parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (CardiovascularProto$AssessmentRecordDataList) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static CardiovascularProto$AssessmentRecordDataList parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (CardiovascularProto$AssessmentRecordDataList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<CardiovascularProto$AssessmentRecordDataList> parser() {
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
    public void setIndex(int i) {
        this.index_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = oz2.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new CardiovascularProto$AssessmentRecordDataList();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{TableInfo.Index.DEFAULT_PREFIX, "data_", CardiovascularProto$AssessmentRecordData.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<CardiovascularProto$AssessmentRecordDataList> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (CardiovascularProto$AssessmentRecordDataList.class) {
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

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$AssessmentRecordDataListOrBuilder
    public CardiovascularProto$AssessmentRecordData getData(int i) {
        return this.data_.get(i);
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$AssessmentRecordDataListOrBuilder
    public int getDataCount() {
        return this.data_.size();
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$AssessmentRecordDataListOrBuilder
    public List<CardiovascularProto$AssessmentRecordData> getDataList() {
        return this.data_;
    }

    public CardiovascularProto$AssessmentRecordDataOrBuilder getDataOrBuilder(int i) {
        return this.data_.get(i);
    }

    public List<? extends CardiovascularProto$AssessmentRecordDataOrBuilder> getDataOrBuilderList() {
        return this.data_;
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$AssessmentRecordDataListOrBuilder
    public int getIndex() {
        return this.index_;
    }

    public static Builder newBuilder(CardiovascularProto$AssessmentRecordDataList cardiovascularProto$AssessmentRecordDataList) {
        return DEFAULT_INSTANCE.createBuilder(cardiovascularProto$AssessmentRecordDataList);
    }

    public static CardiovascularProto$AssessmentRecordDataList parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CardiovascularProto$AssessmentRecordDataList) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static CardiovascularProto$AssessmentRecordDataList parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CardiovascularProto$AssessmentRecordDataList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static CardiovascularProto$AssessmentRecordDataList parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (CardiovascularProto$AssessmentRecordDataList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(int i, CardiovascularProto$AssessmentRecordData cardiovascularProto$AssessmentRecordData) {
        cardiovascularProto$AssessmentRecordData.getClass();
        ensureDataIsMutable();
        this.data_.add(i, cardiovascularProto$AssessmentRecordData);
    }

    public static CardiovascularProto$AssessmentRecordDataList parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CardiovascularProto$AssessmentRecordDataList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static CardiovascularProto$AssessmentRecordDataList parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (CardiovascularProto$AssessmentRecordDataList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static CardiovascularProto$AssessmentRecordDataList parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CardiovascularProto$AssessmentRecordDataList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static CardiovascularProto$AssessmentRecordDataList parseFrom(InputStream inputStream) throws IOException {
        return (CardiovascularProto$AssessmentRecordDataList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static CardiovascularProto$AssessmentRecordDataList parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CardiovascularProto$AssessmentRecordDataList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static CardiovascularProto$AssessmentRecordDataList parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (CardiovascularProto$AssessmentRecordDataList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static CardiovascularProto$AssessmentRecordDataList parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CardiovascularProto$AssessmentRecordDataList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
