package com.heytap.health.protocol.fitness;

import androidx.room.util.TableInfo;
import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.fitness.FitnessProto$HeartRateContent;
import com.oplus.aiunit.vision.gv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class FitnessProto$HeartRateNoticeData extends GeneratedMessageLite<FitnessProto$HeartRateNoticeData, Builder> implements FitnessProto$HeartRateNoticeDataOrBuilder {
    public static final int DATA_FIELD_NUMBER = 2;
    private static final FitnessProto$HeartRateNoticeData DEFAULT_INSTANCE;
    public static final int INDEX_FIELD_NUMBER = 1;
    private static volatile Parser<FitnessProto$HeartRateNoticeData> PARSER;
    private Internal.ProtobufList<FitnessProto$HeartRateContent> data_ = GeneratedMessageLite.emptyProtobufList();
    private int index_;

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProto$HeartRateNoticeData, Builder> implements FitnessProto$HeartRateNoticeDataOrBuilder {
        public Builder addAllData(Iterable<? extends FitnessProto$HeartRateContent> iterable) {
            copyOnWrite();
            ((FitnessProto$HeartRateNoticeData) this.instance).addAllData(iterable);
            return this;
        }

        public Builder addData(FitnessProto$HeartRateContent fitnessProto$HeartRateContent) {
            copyOnWrite();
            ((FitnessProto$HeartRateNoticeData) this.instance).addData(fitnessProto$HeartRateContent);
            return this;
        }

        public Builder clearData() {
            copyOnWrite();
            ((FitnessProto$HeartRateNoticeData) this.instance).clearData();
            return this;
        }

        public Builder clearIndex() {
            copyOnWrite();
            ((FitnessProto$HeartRateNoticeData) this.instance).clearIndex();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$HeartRateNoticeDataOrBuilder
        public FitnessProto$HeartRateContent getData(int i) {
            return ((FitnessProto$HeartRateNoticeData) this.instance).getData(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$HeartRateNoticeDataOrBuilder
        public int getDataCount() {
            return ((FitnessProto$HeartRateNoticeData) this.instance).getDataCount();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$HeartRateNoticeDataOrBuilder
        public List<FitnessProto$HeartRateContent> getDataList() {
            return Collections.unmodifiableList(((FitnessProto$HeartRateNoticeData) this.instance).getDataList());
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$HeartRateNoticeDataOrBuilder
        public int getIndex() {
            return ((FitnessProto$HeartRateNoticeData) this.instance).getIndex();
        }

        public Builder removeData(int i) {
            copyOnWrite();
            ((FitnessProto$HeartRateNoticeData) this.instance).removeData(i);
            return this;
        }

        public Builder setData(int i, FitnessProto$HeartRateContent fitnessProto$HeartRateContent) {
            copyOnWrite();
            ((FitnessProto$HeartRateNoticeData) this.instance).setData(i, fitnessProto$HeartRateContent);
            return this;
        }

        public Builder setIndex(int i) {
            copyOnWrite();
            ((FitnessProto$HeartRateNoticeData) this.instance).setIndex(i);
            return this;
        }

        private Builder() {
            super(FitnessProto$HeartRateNoticeData.DEFAULT_INSTANCE);
        }

        public Builder addData(int i, FitnessProto$HeartRateContent fitnessProto$HeartRateContent) {
            copyOnWrite();
            ((FitnessProto$HeartRateNoticeData) this.instance).addData(i, fitnessProto$HeartRateContent);
            return this;
        }

        public Builder setData(int i, FitnessProto$HeartRateContent.Builder builder) {
            copyOnWrite();
            ((FitnessProto$HeartRateNoticeData) this.instance).setData(i, builder.build());
            return this;
        }

        public Builder addData(FitnessProto$HeartRateContent.Builder builder) {
            copyOnWrite();
            ((FitnessProto$HeartRateNoticeData) this.instance).addData(builder.build());
            return this;
        }

        public Builder addData(int i, FitnessProto$HeartRateContent.Builder builder) {
            copyOnWrite();
            ((FitnessProto$HeartRateNoticeData) this.instance).addData(i, builder.build());
            return this;
        }
    }

    static {
        FitnessProto$HeartRateNoticeData fitnessProto$HeartRateNoticeData = new FitnessProto$HeartRateNoticeData();
        DEFAULT_INSTANCE = fitnessProto$HeartRateNoticeData;
        GeneratedMessageLite.registerDefaultInstance(FitnessProto$HeartRateNoticeData.class, fitnessProto$HeartRateNoticeData);
    }

    private FitnessProto$HeartRateNoticeData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllData(Iterable<? extends FitnessProto$HeartRateContent> iterable) {
        ensureDataIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.data_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(FitnessProto$HeartRateContent fitnessProto$HeartRateContent) {
        fitnessProto$HeartRateContent.getClass();
        ensureDataIsMutable();
        this.data_.add(fitnessProto$HeartRateContent);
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
        Internal.ProtobufList<FitnessProto$HeartRateContent> protobufList = this.data_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.data_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static FitnessProto$HeartRateNoticeData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProto$HeartRateNoticeData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$HeartRateNoticeData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$HeartRateNoticeData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProto$HeartRateNoticeData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProto$HeartRateNoticeData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeData(int i) {
        ensureDataIsMutable();
        this.data_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setData(int i, FitnessProto$HeartRateContent fitnessProto$HeartRateContent) {
        fitnessProto$HeartRateContent.getClass();
        ensureDataIsMutable();
        this.data_.set(i, fitnessProto$HeartRateContent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIndex(int i) {
        this.index_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = gv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProto$HeartRateNoticeData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u0004\u0002\u001b", new Object[]{TableInfo.Index.DEFAULT_PREFIX, "data_", FitnessProto$HeartRateContent.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProto$HeartRateNoticeData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProto$HeartRateNoticeData.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProto$HeartRateNoticeDataOrBuilder
    public FitnessProto$HeartRateContent getData(int i) {
        return this.data_.get(i);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$HeartRateNoticeDataOrBuilder
    public int getDataCount() {
        return this.data_.size();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$HeartRateNoticeDataOrBuilder
    public List<FitnessProto$HeartRateContent> getDataList() {
        return this.data_;
    }

    public FitnessProto$HeartRateContentOrBuilder getDataOrBuilder(int i) {
        return this.data_.get(i);
    }

    public List<? extends FitnessProto$HeartRateContentOrBuilder> getDataOrBuilderList() {
        return this.data_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$HeartRateNoticeDataOrBuilder
    public int getIndex() {
        return this.index_;
    }

    public static Builder newBuilder(FitnessProto$HeartRateNoticeData fitnessProto$HeartRateNoticeData) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProto$HeartRateNoticeData);
    }

    public static FitnessProto$HeartRateNoticeData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$HeartRateNoticeData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$HeartRateNoticeData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$HeartRateNoticeData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProto$HeartRateNoticeData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProto$HeartRateNoticeData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(int i, FitnessProto$HeartRateContent fitnessProto$HeartRateContent) {
        fitnessProto$HeartRateContent.getClass();
        ensureDataIsMutable();
        this.data_.add(i, fitnessProto$HeartRateContent);
    }

    public static FitnessProto$HeartRateNoticeData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$HeartRateNoticeData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProto$HeartRateNoticeData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProto$HeartRateNoticeData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProto$HeartRateNoticeData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$HeartRateNoticeData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProto$HeartRateNoticeData parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$HeartRateNoticeData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$HeartRateNoticeData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$HeartRateNoticeData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$HeartRateNoticeData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProto$HeartRateNoticeData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProto$HeartRateNoticeData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$HeartRateNoticeData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
