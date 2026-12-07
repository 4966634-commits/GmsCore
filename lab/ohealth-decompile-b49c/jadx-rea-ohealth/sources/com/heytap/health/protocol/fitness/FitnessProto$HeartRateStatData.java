package com.heytap.health.protocol.fitness;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.fitness.FitnessProto$HeartRateStat;
import com.oplus.aiunit.vision.gv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class FitnessProto$HeartRateStatData extends GeneratedMessageLite<FitnessProto$HeartRateStatData, Builder> implements FitnessProto$HeartRateStatDataOrBuilder {
    public static final int DATA_FIELD_NUMBER = 1;
    private static final FitnessProto$HeartRateStatData DEFAULT_INSTANCE;
    private static volatile Parser<FitnessProto$HeartRateStatData> PARSER;
    private Internal.ProtobufList<FitnessProto$HeartRateStat> data_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProto$HeartRateStatData, Builder> implements FitnessProto$HeartRateStatDataOrBuilder {
        public Builder addAllData(Iterable<? extends FitnessProto$HeartRateStat> iterable) {
            copyOnWrite();
            ((FitnessProto$HeartRateStatData) this.instance).addAllData(iterable);
            return this;
        }

        public Builder addData(FitnessProto$HeartRateStat fitnessProto$HeartRateStat) {
            copyOnWrite();
            ((FitnessProto$HeartRateStatData) this.instance).addData(fitnessProto$HeartRateStat);
            return this;
        }

        public Builder clearData() {
            copyOnWrite();
            ((FitnessProto$HeartRateStatData) this.instance).clearData();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$HeartRateStatDataOrBuilder
        public FitnessProto$HeartRateStat getData(int i) {
            return ((FitnessProto$HeartRateStatData) this.instance).getData(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$HeartRateStatDataOrBuilder
        public int getDataCount() {
            return ((FitnessProto$HeartRateStatData) this.instance).getDataCount();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$HeartRateStatDataOrBuilder
        public List<FitnessProto$HeartRateStat> getDataList() {
            return Collections.unmodifiableList(((FitnessProto$HeartRateStatData) this.instance).getDataList());
        }

        public Builder removeData(int i) {
            copyOnWrite();
            ((FitnessProto$HeartRateStatData) this.instance).removeData(i);
            return this;
        }

        public Builder setData(int i, FitnessProto$HeartRateStat fitnessProto$HeartRateStat) {
            copyOnWrite();
            ((FitnessProto$HeartRateStatData) this.instance).setData(i, fitnessProto$HeartRateStat);
            return this;
        }

        private Builder() {
            super(FitnessProto$HeartRateStatData.DEFAULT_INSTANCE);
        }

        public Builder addData(int i, FitnessProto$HeartRateStat fitnessProto$HeartRateStat) {
            copyOnWrite();
            ((FitnessProto$HeartRateStatData) this.instance).addData(i, fitnessProto$HeartRateStat);
            return this;
        }

        public Builder setData(int i, FitnessProto$HeartRateStat.Builder builder) {
            copyOnWrite();
            ((FitnessProto$HeartRateStatData) this.instance).setData(i, builder.build());
            return this;
        }

        public Builder addData(FitnessProto$HeartRateStat.Builder builder) {
            copyOnWrite();
            ((FitnessProto$HeartRateStatData) this.instance).addData(builder.build());
            return this;
        }

        public Builder addData(int i, FitnessProto$HeartRateStat.Builder builder) {
            copyOnWrite();
            ((FitnessProto$HeartRateStatData) this.instance).addData(i, builder.build());
            return this;
        }
    }

    static {
        FitnessProto$HeartRateStatData fitnessProto$HeartRateStatData = new FitnessProto$HeartRateStatData();
        DEFAULT_INSTANCE = fitnessProto$HeartRateStatData;
        GeneratedMessageLite.registerDefaultInstance(FitnessProto$HeartRateStatData.class, fitnessProto$HeartRateStatData);
    }

    private FitnessProto$HeartRateStatData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllData(Iterable<? extends FitnessProto$HeartRateStat> iterable) {
        ensureDataIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.data_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(FitnessProto$HeartRateStat fitnessProto$HeartRateStat) {
        fitnessProto$HeartRateStat.getClass();
        ensureDataIsMutable();
        this.data_.add(fitnessProto$HeartRateStat);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearData() {
        this.data_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureDataIsMutable() {
        Internal.ProtobufList<FitnessProto$HeartRateStat> protobufList = this.data_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.data_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static FitnessProto$HeartRateStatData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProto$HeartRateStatData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$HeartRateStatData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$HeartRateStatData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProto$HeartRateStatData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProto$HeartRateStatData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeData(int i) {
        ensureDataIsMutable();
        this.data_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setData(int i, FitnessProto$HeartRateStat fitnessProto$HeartRateStat) {
        fitnessProto$HeartRateStat.getClass();
        ensureDataIsMutable();
        this.data_.set(i, fitnessProto$HeartRateStat);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = gv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProto$HeartRateStatData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"data_", FitnessProto$HeartRateStat.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProto$HeartRateStatData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProto$HeartRateStatData.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProto$HeartRateStatDataOrBuilder
    public FitnessProto$HeartRateStat getData(int i) {
        return this.data_.get(i);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$HeartRateStatDataOrBuilder
    public int getDataCount() {
        return this.data_.size();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$HeartRateStatDataOrBuilder
    public List<FitnessProto$HeartRateStat> getDataList() {
        return this.data_;
    }

    public FitnessProto$HeartRateStatOrBuilder getDataOrBuilder(int i) {
        return this.data_.get(i);
    }

    public List<? extends FitnessProto$HeartRateStatOrBuilder> getDataOrBuilderList() {
        return this.data_;
    }

    public static Builder newBuilder(FitnessProto$HeartRateStatData fitnessProto$HeartRateStatData) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProto$HeartRateStatData);
    }

    public static FitnessProto$HeartRateStatData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$HeartRateStatData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$HeartRateStatData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$HeartRateStatData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProto$HeartRateStatData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProto$HeartRateStatData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(int i, FitnessProto$HeartRateStat fitnessProto$HeartRateStat) {
        fitnessProto$HeartRateStat.getClass();
        ensureDataIsMutable();
        this.data_.add(i, fitnessProto$HeartRateStat);
    }

    public static FitnessProto$HeartRateStatData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$HeartRateStatData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProto$HeartRateStatData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProto$HeartRateStatData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProto$HeartRateStatData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$HeartRateStatData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProto$HeartRateStatData parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$HeartRateStatData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$HeartRateStatData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$HeartRateStatData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$HeartRateStatData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProto$HeartRateStatData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProto$HeartRateStatData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$HeartRateStatData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
