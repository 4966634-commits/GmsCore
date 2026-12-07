package com.heytap.health.protocol.fitness;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.fitness.FitnessProto$SleepStatisticsDetailData;
import com.oplus.aiunit.vision.iv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class FitnessProtoV2$SleepStatisticsDataV2 extends GeneratedMessageLite<FitnessProtoV2$SleepStatisticsDataV2, Builder> implements FitnessProtoV2$SleepStatisticsDataV2OrBuilder {
    public static final int DATA_FIELD_NUMBER = 4;
    private static final FitnessProtoV2$SleepStatisticsDataV2 DEFAULT_INSTANCE;
    public static final int END_TIME_FIELD_NUMBER = 3;
    public static final int HASMORE_FIELD_NUMBER = 1;
    private static volatile Parser<FitnessProtoV2$SleepStatisticsDataV2> PARSER = null;
    public static final int START_TIME_FIELD_NUMBER = 2;
    private Internal.ProtobufList<FitnessProto$SleepStatisticsDetailData> data_ = GeneratedMessageLite.emptyProtobufList();
    private int endTime_;
    private boolean hasMore_;
    private int startTime_;

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProtoV2$SleepStatisticsDataV2, Builder> implements FitnessProtoV2$SleepStatisticsDataV2OrBuilder {
        public Builder addAllData(Iterable<? extends FitnessProto$SleepStatisticsDetailData> iterable) {
            copyOnWrite();
            ((FitnessProtoV2$SleepStatisticsDataV2) this.instance).addAllData(iterable);
            return this;
        }

        public Builder addData(FitnessProto$SleepStatisticsDetailData fitnessProto$SleepStatisticsDetailData) {
            copyOnWrite();
            ((FitnessProtoV2$SleepStatisticsDataV2) this.instance).addData(fitnessProto$SleepStatisticsDetailData);
            return this;
        }

        public Builder clearData() {
            copyOnWrite();
            ((FitnessProtoV2$SleepStatisticsDataV2) this.instance).clearData();
            return this;
        }

        public Builder clearEndTime() {
            copyOnWrite();
            ((FitnessProtoV2$SleepStatisticsDataV2) this.instance).clearEndTime();
            return this;
        }

        public Builder clearHasMore() {
            copyOnWrite();
            ((FitnessProtoV2$SleepStatisticsDataV2) this.instance).clearHasMore();
            return this;
        }

        public Builder clearStartTime() {
            copyOnWrite();
            ((FitnessProtoV2$SleepStatisticsDataV2) this.instance).clearStartTime();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SleepStatisticsDataV2OrBuilder
        public FitnessProto$SleepStatisticsDetailData getData(int i) {
            return ((FitnessProtoV2$SleepStatisticsDataV2) this.instance).getData(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SleepStatisticsDataV2OrBuilder
        public int getDataCount() {
            return ((FitnessProtoV2$SleepStatisticsDataV2) this.instance).getDataCount();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SleepStatisticsDataV2OrBuilder
        public List<FitnessProto$SleepStatisticsDetailData> getDataList() {
            return Collections.unmodifiableList(((FitnessProtoV2$SleepStatisticsDataV2) this.instance).getDataList());
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SleepStatisticsDataV2OrBuilder
        public int getEndTime() {
            return ((FitnessProtoV2$SleepStatisticsDataV2) this.instance).getEndTime();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SleepStatisticsDataV2OrBuilder
        public boolean getHasMore() {
            return ((FitnessProtoV2$SleepStatisticsDataV2) this.instance).getHasMore();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SleepStatisticsDataV2OrBuilder
        public int getStartTime() {
            return ((FitnessProtoV2$SleepStatisticsDataV2) this.instance).getStartTime();
        }

        public Builder removeData(int i) {
            copyOnWrite();
            ((FitnessProtoV2$SleepStatisticsDataV2) this.instance).removeData(i);
            return this;
        }

        public Builder setData(int i, FitnessProto$SleepStatisticsDetailData fitnessProto$SleepStatisticsDetailData) {
            copyOnWrite();
            ((FitnessProtoV2$SleepStatisticsDataV2) this.instance).setData(i, fitnessProto$SleepStatisticsDetailData);
            return this;
        }

        public Builder setEndTime(int i) {
            copyOnWrite();
            ((FitnessProtoV2$SleepStatisticsDataV2) this.instance).setEndTime(i);
            return this;
        }

        public Builder setHasMore(boolean z) {
            copyOnWrite();
            ((FitnessProtoV2$SleepStatisticsDataV2) this.instance).setHasMore(z);
            return this;
        }

        public Builder setStartTime(int i) {
            copyOnWrite();
            ((FitnessProtoV2$SleepStatisticsDataV2) this.instance).setStartTime(i);
            return this;
        }

        private Builder() {
            super(FitnessProtoV2$SleepStatisticsDataV2.DEFAULT_INSTANCE);
        }

        public Builder addData(int i, FitnessProto$SleepStatisticsDetailData fitnessProto$SleepStatisticsDetailData) {
            copyOnWrite();
            ((FitnessProtoV2$SleepStatisticsDataV2) this.instance).addData(i, fitnessProto$SleepStatisticsDetailData);
            return this;
        }

        public Builder setData(int i, FitnessProto$SleepStatisticsDetailData.Builder builder) {
            copyOnWrite();
            ((FitnessProtoV2$SleepStatisticsDataV2) this.instance).setData(i, builder.build());
            return this;
        }

        public Builder addData(FitnessProto$SleepStatisticsDetailData.Builder builder) {
            copyOnWrite();
            ((FitnessProtoV2$SleepStatisticsDataV2) this.instance).addData(builder.build());
            return this;
        }

        public Builder addData(int i, FitnessProto$SleepStatisticsDetailData.Builder builder) {
            copyOnWrite();
            ((FitnessProtoV2$SleepStatisticsDataV2) this.instance).addData(i, builder.build());
            return this;
        }
    }

    static {
        FitnessProtoV2$SleepStatisticsDataV2 fitnessProtoV2$SleepStatisticsDataV2 = new FitnessProtoV2$SleepStatisticsDataV2();
        DEFAULT_INSTANCE = fitnessProtoV2$SleepStatisticsDataV2;
        GeneratedMessageLite.registerDefaultInstance(FitnessProtoV2$SleepStatisticsDataV2.class, fitnessProtoV2$SleepStatisticsDataV2);
    }

    private FitnessProtoV2$SleepStatisticsDataV2() {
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
        Internal.ProtobufList<FitnessProto$SleepStatisticsDetailData> protobufList = this.data_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.data_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static FitnessProtoV2$SleepStatisticsDataV2 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProtoV2$SleepStatisticsDataV2 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProtoV2$SleepStatisticsDataV2) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProtoV2$SleepStatisticsDataV2 parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$SleepStatisticsDataV2) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProtoV2$SleepStatisticsDataV2> parser() {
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
        int i = iv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProtoV2$SleepStatisticsDataV2();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u0007\u0002\u000b\u0003\u000b\u0004\u001b", new Object[]{"hasMore_", "startTime_", "endTime_", "data_", FitnessProto$SleepStatisticsDetailData.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProtoV2$SleepStatisticsDataV2> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProtoV2$SleepStatisticsDataV2.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SleepStatisticsDataV2OrBuilder
    public FitnessProto$SleepStatisticsDetailData getData(int i) {
        return this.data_.get(i);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SleepStatisticsDataV2OrBuilder
    public int getDataCount() {
        return this.data_.size();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SleepStatisticsDataV2OrBuilder
    public List<FitnessProto$SleepStatisticsDetailData> getDataList() {
        return this.data_;
    }

    public FitnessProto$SleepStatisticsDetailDataOrBuilder getDataOrBuilder(int i) {
        return this.data_.get(i);
    }

    public List<? extends FitnessProto$SleepStatisticsDetailDataOrBuilder> getDataOrBuilderList() {
        return this.data_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SleepStatisticsDataV2OrBuilder
    public int getEndTime() {
        return this.endTime_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SleepStatisticsDataV2OrBuilder
    public boolean getHasMore() {
        return this.hasMore_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SleepStatisticsDataV2OrBuilder
    public int getStartTime() {
        return this.startTime_;
    }

    public static Builder newBuilder(FitnessProtoV2$SleepStatisticsDataV2 fitnessProtoV2$SleepStatisticsDataV2) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProtoV2$SleepStatisticsDataV2);
    }

    public static FitnessProtoV2$SleepStatisticsDataV2 parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProtoV2$SleepStatisticsDataV2) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProtoV2$SleepStatisticsDataV2 parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$SleepStatisticsDataV2) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProtoV2$SleepStatisticsDataV2 parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$SleepStatisticsDataV2) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(int i, FitnessProto$SleepStatisticsDetailData fitnessProto$SleepStatisticsDetailData) {
        fitnessProto$SleepStatisticsDetailData.getClass();
        ensureDataIsMutable();
        this.data_.add(i, fitnessProto$SleepStatisticsDetailData);
    }

    public static FitnessProtoV2$SleepStatisticsDataV2 parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$SleepStatisticsDataV2) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProtoV2$SleepStatisticsDataV2 parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$SleepStatisticsDataV2) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProtoV2$SleepStatisticsDataV2 parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$SleepStatisticsDataV2) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProtoV2$SleepStatisticsDataV2 parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProtoV2$SleepStatisticsDataV2) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProtoV2$SleepStatisticsDataV2 parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProtoV2$SleepStatisticsDataV2) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProtoV2$SleepStatisticsDataV2 parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProtoV2$SleepStatisticsDataV2) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProtoV2$SleepStatisticsDataV2 parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProtoV2$SleepStatisticsDataV2) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
