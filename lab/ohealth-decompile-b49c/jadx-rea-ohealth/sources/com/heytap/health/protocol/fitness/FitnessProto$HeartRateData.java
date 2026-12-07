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
import com.heytap.health.protocol.fitness.FitnessProto$HeartRateItem;
import com.oplus.aiunit.vision.gv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class FitnessProto$HeartRateData extends GeneratedMessageLite<FitnessProto$HeartRateData, Builder> implements FitnessProto$HeartRateDataOrBuilder {
    public static final int DATA_FIELD_NUMBER = 3;
    private static final FitnessProto$HeartRateData DEFAULT_INSTANCE;
    public static final int INDEX_FIELD_NUMBER = 1;
    public static final int INTERVAL_FIELD_NUMBER = 4;
    private static volatile Parser<FitnessProto$HeartRateData> PARSER = null;
    public static final int START_TIME_FIELD_NUMBER = 2;
    private Internal.ProtobufList<FitnessProto$HeartRateItem> data_ = GeneratedMessageLite.emptyProtobufList();
    private int index_;
    private int interval_;
    private int startTime_;

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProto$HeartRateData, Builder> implements FitnessProto$HeartRateDataOrBuilder {
        public Builder addAllData(Iterable<? extends FitnessProto$HeartRateItem> iterable) {
            copyOnWrite();
            ((FitnessProto$HeartRateData) this.instance).addAllData(iterable);
            return this;
        }

        public Builder addData(FitnessProto$HeartRateItem fitnessProto$HeartRateItem) {
            copyOnWrite();
            ((FitnessProto$HeartRateData) this.instance).addData(fitnessProto$HeartRateItem);
            return this;
        }

        public Builder clearData() {
            copyOnWrite();
            ((FitnessProto$HeartRateData) this.instance).clearData();
            return this;
        }

        public Builder clearIndex() {
            copyOnWrite();
            ((FitnessProto$HeartRateData) this.instance).clearIndex();
            return this;
        }

        public Builder clearInterval() {
            copyOnWrite();
            ((FitnessProto$HeartRateData) this.instance).clearInterval();
            return this;
        }

        public Builder clearStartTime() {
            copyOnWrite();
            ((FitnessProto$HeartRateData) this.instance).clearStartTime();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$HeartRateDataOrBuilder
        public FitnessProto$HeartRateItem getData(int i) {
            return ((FitnessProto$HeartRateData) this.instance).getData(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$HeartRateDataOrBuilder
        public int getDataCount() {
            return ((FitnessProto$HeartRateData) this.instance).getDataCount();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$HeartRateDataOrBuilder
        public List<FitnessProto$HeartRateItem> getDataList() {
            return Collections.unmodifiableList(((FitnessProto$HeartRateData) this.instance).getDataList());
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$HeartRateDataOrBuilder
        public int getIndex() {
            return ((FitnessProto$HeartRateData) this.instance).getIndex();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$HeartRateDataOrBuilder
        public int getInterval() {
            return ((FitnessProto$HeartRateData) this.instance).getInterval();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$HeartRateDataOrBuilder
        public int getStartTime() {
            return ((FitnessProto$HeartRateData) this.instance).getStartTime();
        }

        public Builder removeData(int i) {
            copyOnWrite();
            ((FitnessProto$HeartRateData) this.instance).removeData(i);
            return this;
        }

        public Builder setData(int i, FitnessProto$HeartRateItem fitnessProto$HeartRateItem) {
            copyOnWrite();
            ((FitnessProto$HeartRateData) this.instance).setData(i, fitnessProto$HeartRateItem);
            return this;
        }

        public Builder setIndex(int i) {
            copyOnWrite();
            ((FitnessProto$HeartRateData) this.instance).setIndex(i);
            return this;
        }

        public Builder setInterval(int i) {
            copyOnWrite();
            ((FitnessProto$HeartRateData) this.instance).setInterval(i);
            return this;
        }

        public Builder setStartTime(int i) {
            copyOnWrite();
            ((FitnessProto$HeartRateData) this.instance).setStartTime(i);
            return this;
        }

        private Builder() {
            super(FitnessProto$HeartRateData.DEFAULT_INSTANCE);
        }

        public Builder addData(int i, FitnessProto$HeartRateItem fitnessProto$HeartRateItem) {
            copyOnWrite();
            ((FitnessProto$HeartRateData) this.instance).addData(i, fitnessProto$HeartRateItem);
            return this;
        }

        public Builder setData(int i, FitnessProto$HeartRateItem.Builder builder) {
            copyOnWrite();
            ((FitnessProto$HeartRateData) this.instance).setData(i, builder.build());
            return this;
        }

        public Builder addData(FitnessProto$HeartRateItem.Builder builder) {
            copyOnWrite();
            ((FitnessProto$HeartRateData) this.instance).addData(builder.build());
            return this;
        }

        public Builder addData(int i, FitnessProto$HeartRateItem.Builder builder) {
            copyOnWrite();
            ((FitnessProto$HeartRateData) this.instance).addData(i, builder.build());
            return this;
        }
    }

    static {
        FitnessProto$HeartRateData fitnessProto$HeartRateData = new FitnessProto$HeartRateData();
        DEFAULT_INSTANCE = fitnessProto$HeartRateData;
        GeneratedMessageLite.registerDefaultInstance(FitnessProto$HeartRateData.class, fitnessProto$HeartRateData);
    }

    private FitnessProto$HeartRateData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllData(Iterable<? extends FitnessProto$HeartRateItem> iterable) {
        ensureDataIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.data_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(FitnessProto$HeartRateItem fitnessProto$HeartRateItem) {
        fitnessProto$HeartRateItem.getClass();
        ensureDataIsMutable();
        this.data_.add(fitnessProto$HeartRateItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearData() {
        this.data_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIndex() {
        this.index_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearInterval() {
        this.interval_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStartTime() {
        this.startTime_ = 0;
    }

    private void ensureDataIsMutable() {
        Internal.ProtobufList<FitnessProto$HeartRateItem> protobufList = this.data_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.data_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static FitnessProto$HeartRateData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProto$HeartRateData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$HeartRateData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$HeartRateData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProto$HeartRateData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProto$HeartRateData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeData(int i) {
        ensureDataIsMutable();
        this.data_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setData(int i, FitnessProto$HeartRateItem fitnessProto$HeartRateItem) {
        fitnessProto$HeartRateItem.getClass();
        ensureDataIsMutable();
        this.data_.set(i, fitnessProto$HeartRateItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIndex(int i) {
        this.index_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setInterval(int i) {
        this.interval_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStartTime(int i) {
        this.startTime_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = gv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProto$HeartRateData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u000b\u0002\u000b\u0003\u001b\u0004\u000b", new Object[]{TableInfo.Index.DEFAULT_PREFIX, "startTime_", "data_", FitnessProto$HeartRateItem.class, "interval_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProto$HeartRateData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProto$HeartRateData.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProto$HeartRateDataOrBuilder
    public FitnessProto$HeartRateItem getData(int i) {
        return this.data_.get(i);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$HeartRateDataOrBuilder
    public int getDataCount() {
        return this.data_.size();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$HeartRateDataOrBuilder
    public List<FitnessProto$HeartRateItem> getDataList() {
        return this.data_;
    }

    public FitnessProto$HeartRateItemOrBuilder getDataOrBuilder(int i) {
        return this.data_.get(i);
    }

    public List<? extends FitnessProto$HeartRateItemOrBuilder> getDataOrBuilderList() {
        return this.data_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$HeartRateDataOrBuilder
    public int getIndex() {
        return this.index_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$HeartRateDataOrBuilder
    public int getInterval() {
        return this.interval_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$HeartRateDataOrBuilder
    public int getStartTime() {
        return this.startTime_;
    }

    public static Builder newBuilder(FitnessProto$HeartRateData fitnessProto$HeartRateData) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProto$HeartRateData);
    }

    public static FitnessProto$HeartRateData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$HeartRateData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$HeartRateData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$HeartRateData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProto$HeartRateData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProto$HeartRateData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(int i, FitnessProto$HeartRateItem fitnessProto$HeartRateItem) {
        fitnessProto$HeartRateItem.getClass();
        ensureDataIsMutable();
        this.data_.add(i, fitnessProto$HeartRateItem);
    }

    public static FitnessProto$HeartRateData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$HeartRateData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProto$HeartRateData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProto$HeartRateData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProto$HeartRateData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$HeartRateData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProto$HeartRateData parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$HeartRateData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$HeartRateData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$HeartRateData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$HeartRateData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProto$HeartRateData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProto$HeartRateData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$HeartRateData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
