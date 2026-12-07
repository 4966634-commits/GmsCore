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
import com.heytap.health.protocol.fitness.FitnessProto$SleepStatisticsDetailData;
import com.oplus.aiunit.vision.gv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class FitnessProto$SleepStatisticsData extends GeneratedMessageLite<FitnessProto$SleepStatisticsData, Builder> implements FitnessProto$SleepStatisticsDataOrBuilder {
    public static final int DATA_FIELD_NUMBER = 2;
    private static final FitnessProto$SleepStatisticsData DEFAULT_INSTANCE;
    public static final int INDEX_FIELD_NUMBER = 1;
    private static volatile Parser<FitnessProto$SleepStatisticsData> PARSER;
    private Internal.ProtobufList<FitnessProto$SleepStatisticsDetailData> data_ = GeneratedMessageLite.emptyProtobufList();
    private int index_;

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProto$SleepStatisticsData, Builder> implements FitnessProto$SleepStatisticsDataOrBuilder {
        public Builder addAllData(Iterable<? extends FitnessProto$SleepStatisticsDetailData> iterable) {
            copyOnWrite();
            ((FitnessProto$SleepStatisticsData) this.instance).addAllData(iterable);
            return this;
        }

        public Builder addData(FitnessProto$SleepStatisticsDetailData fitnessProto$SleepStatisticsDetailData) {
            copyOnWrite();
            ((FitnessProto$SleepStatisticsData) this.instance).addData(fitnessProto$SleepStatisticsDetailData);
            return this;
        }

        public Builder clearData() {
            copyOnWrite();
            ((FitnessProto$SleepStatisticsData) this.instance).clearData();
            return this;
        }

        public Builder clearIndex() {
            copyOnWrite();
            ((FitnessProto$SleepStatisticsData) this.instance).clearIndex();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$SleepStatisticsDataOrBuilder
        public FitnessProto$SleepStatisticsDetailData getData(int i) {
            return ((FitnessProto$SleepStatisticsData) this.instance).getData(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$SleepStatisticsDataOrBuilder
        public int getDataCount() {
            return ((FitnessProto$SleepStatisticsData) this.instance).getDataCount();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$SleepStatisticsDataOrBuilder
        public List<FitnessProto$SleepStatisticsDetailData> getDataList() {
            return Collections.unmodifiableList(((FitnessProto$SleepStatisticsData) this.instance).getDataList());
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$SleepStatisticsDataOrBuilder
        public int getIndex() {
            return ((FitnessProto$SleepStatisticsData) this.instance).getIndex();
        }

        public Builder removeData(int i) {
            copyOnWrite();
            ((FitnessProto$SleepStatisticsData) this.instance).removeData(i);
            return this;
        }

        public Builder setData(int i, FitnessProto$SleepStatisticsDetailData fitnessProto$SleepStatisticsDetailData) {
            copyOnWrite();
            ((FitnessProto$SleepStatisticsData) this.instance).setData(i, fitnessProto$SleepStatisticsDetailData);
            return this;
        }

        public Builder setIndex(int i) {
            copyOnWrite();
            ((FitnessProto$SleepStatisticsData) this.instance).setIndex(i);
            return this;
        }

        private Builder() {
            super(FitnessProto$SleepStatisticsData.DEFAULT_INSTANCE);
        }

        public Builder addData(int i, FitnessProto$SleepStatisticsDetailData fitnessProto$SleepStatisticsDetailData) {
            copyOnWrite();
            ((FitnessProto$SleepStatisticsData) this.instance).addData(i, fitnessProto$SleepStatisticsDetailData);
            return this;
        }

        public Builder setData(int i, FitnessProto$SleepStatisticsDetailData.Builder builder) {
            copyOnWrite();
            ((FitnessProto$SleepStatisticsData) this.instance).setData(i, builder.build());
            return this;
        }

        public Builder addData(FitnessProto$SleepStatisticsDetailData.Builder builder) {
            copyOnWrite();
            ((FitnessProto$SleepStatisticsData) this.instance).addData(builder.build());
            return this;
        }

        public Builder addData(int i, FitnessProto$SleepStatisticsDetailData.Builder builder) {
            copyOnWrite();
            ((FitnessProto$SleepStatisticsData) this.instance).addData(i, builder.build());
            return this;
        }
    }

    static {
        FitnessProto$SleepStatisticsData fitnessProto$SleepStatisticsData = new FitnessProto$SleepStatisticsData();
        DEFAULT_INSTANCE = fitnessProto$SleepStatisticsData;
        GeneratedMessageLite.registerDefaultInstance(FitnessProto$SleepStatisticsData.class, fitnessProto$SleepStatisticsData);
    }

    private FitnessProto$SleepStatisticsData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllData(Iterable<? extends FitnessProto$SleepStatisticsDetailData> iterable) {
        ensureDataIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.data_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(FitnessProto$SleepStatisticsDetailData fitnessProto$SleepStatisticsDetailData) {
        fitnessProto$SleepStatisticsDetailData.getClass();
        ensureDataIsMutable();
        this.data_.add(fitnessProto$SleepStatisticsDetailData);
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
        Internal.ProtobufList<FitnessProto$SleepStatisticsDetailData> protobufList = this.data_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.data_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static FitnessProto$SleepStatisticsData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProto$SleepStatisticsData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$SleepStatisticsData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$SleepStatisticsData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProto$SleepStatisticsData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProto$SleepStatisticsData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeData(int i) {
        ensureDataIsMutable();
        this.data_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setData(int i, FitnessProto$SleepStatisticsDetailData fitnessProto$SleepStatisticsDetailData) {
        fitnessProto$SleepStatisticsDetailData.getClass();
        ensureDataIsMutable();
        this.data_.set(i, fitnessProto$SleepStatisticsDetailData);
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
                return new FitnessProto$SleepStatisticsData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{TableInfo.Index.DEFAULT_PREFIX, "data_", FitnessProto$SleepStatisticsDetailData.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProto$SleepStatisticsData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProto$SleepStatisticsData.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProto$SleepStatisticsDataOrBuilder
    public FitnessProto$SleepStatisticsDetailData getData(int i) {
        return this.data_.get(i);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$SleepStatisticsDataOrBuilder
    public int getDataCount() {
        return this.data_.size();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$SleepStatisticsDataOrBuilder
    public List<FitnessProto$SleepStatisticsDetailData> getDataList() {
        return this.data_;
    }

    public FitnessProto$SleepStatisticsDetailDataOrBuilder getDataOrBuilder(int i) {
        return this.data_.get(i);
    }

    public List<? extends FitnessProto$SleepStatisticsDetailDataOrBuilder> getDataOrBuilderList() {
        return this.data_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$SleepStatisticsDataOrBuilder
    public int getIndex() {
        return this.index_;
    }

    public static Builder newBuilder(FitnessProto$SleepStatisticsData fitnessProto$SleepStatisticsData) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProto$SleepStatisticsData);
    }

    public static FitnessProto$SleepStatisticsData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$SleepStatisticsData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$SleepStatisticsData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$SleepStatisticsData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProto$SleepStatisticsData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProto$SleepStatisticsData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(int i, FitnessProto$SleepStatisticsDetailData fitnessProto$SleepStatisticsDetailData) {
        fitnessProto$SleepStatisticsDetailData.getClass();
        ensureDataIsMutable();
        this.data_.add(i, fitnessProto$SleepStatisticsDetailData);
    }

    public static FitnessProto$SleepStatisticsData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$SleepStatisticsData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProto$SleepStatisticsData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProto$SleepStatisticsData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProto$SleepStatisticsData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$SleepStatisticsData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProto$SleepStatisticsData parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$SleepStatisticsData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$SleepStatisticsData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$SleepStatisticsData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$SleepStatisticsData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProto$SleepStatisticsData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProto$SleepStatisticsData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$SleepStatisticsData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
