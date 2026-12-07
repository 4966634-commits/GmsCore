package com.heytap.health.protocol.fitness;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.fitness.FitnessProto$SleepCalibrateDataItem;
import com.oplus.aiunit.vision.gv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class FitnessProto$SleepCalibrateData extends GeneratedMessageLite<FitnessProto$SleepCalibrateData, Builder> implements FitnessProto$SleepCalibrateDataOrBuilder {
    public static final int DATA_FIELD_NUMBER = 1;
    private static final FitnessProto$SleepCalibrateData DEFAULT_INSTANCE;
    private static volatile Parser<FitnessProto$SleepCalibrateData> PARSER;
    private Internal.ProtobufList<FitnessProto$SleepCalibrateDataItem> data_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProto$SleepCalibrateData, Builder> implements FitnessProto$SleepCalibrateDataOrBuilder {
        public Builder addAllData(Iterable<? extends FitnessProto$SleepCalibrateDataItem> iterable) {
            copyOnWrite();
            ((FitnessProto$SleepCalibrateData) this.instance).addAllData(iterable);
            return this;
        }

        public Builder addData(FitnessProto$SleepCalibrateDataItem fitnessProto$SleepCalibrateDataItem) {
            copyOnWrite();
            ((FitnessProto$SleepCalibrateData) this.instance).addData(fitnessProto$SleepCalibrateDataItem);
            return this;
        }

        public Builder clearData() {
            copyOnWrite();
            ((FitnessProto$SleepCalibrateData) this.instance).clearData();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$SleepCalibrateDataOrBuilder
        public FitnessProto$SleepCalibrateDataItem getData(int i) {
            return ((FitnessProto$SleepCalibrateData) this.instance).getData(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$SleepCalibrateDataOrBuilder
        public int getDataCount() {
            return ((FitnessProto$SleepCalibrateData) this.instance).getDataCount();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$SleepCalibrateDataOrBuilder
        public List<FitnessProto$SleepCalibrateDataItem> getDataList() {
            return Collections.unmodifiableList(((FitnessProto$SleepCalibrateData) this.instance).getDataList());
        }

        public Builder removeData(int i) {
            copyOnWrite();
            ((FitnessProto$SleepCalibrateData) this.instance).removeData(i);
            return this;
        }

        public Builder setData(int i, FitnessProto$SleepCalibrateDataItem fitnessProto$SleepCalibrateDataItem) {
            copyOnWrite();
            ((FitnessProto$SleepCalibrateData) this.instance).setData(i, fitnessProto$SleepCalibrateDataItem);
            return this;
        }

        private Builder() {
            super(FitnessProto$SleepCalibrateData.DEFAULT_INSTANCE);
        }

        public Builder addData(int i, FitnessProto$SleepCalibrateDataItem fitnessProto$SleepCalibrateDataItem) {
            copyOnWrite();
            ((FitnessProto$SleepCalibrateData) this.instance).addData(i, fitnessProto$SleepCalibrateDataItem);
            return this;
        }

        public Builder setData(int i, FitnessProto$SleepCalibrateDataItem.Builder builder) {
            copyOnWrite();
            ((FitnessProto$SleepCalibrateData) this.instance).setData(i, builder.build());
            return this;
        }

        public Builder addData(FitnessProto$SleepCalibrateDataItem.Builder builder) {
            copyOnWrite();
            ((FitnessProto$SleepCalibrateData) this.instance).addData(builder.build());
            return this;
        }

        public Builder addData(int i, FitnessProto$SleepCalibrateDataItem.Builder builder) {
            copyOnWrite();
            ((FitnessProto$SleepCalibrateData) this.instance).addData(i, builder.build());
            return this;
        }
    }

    static {
        FitnessProto$SleepCalibrateData fitnessProto$SleepCalibrateData = new FitnessProto$SleepCalibrateData();
        DEFAULT_INSTANCE = fitnessProto$SleepCalibrateData;
        GeneratedMessageLite.registerDefaultInstance(FitnessProto$SleepCalibrateData.class, fitnessProto$SleepCalibrateData);
    }

    private FitnessProto$SleepCalibrateData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllData(Iterable<? extends FitnessProto$SleepCalibrateDataItem> iterable) {
        ensureDataIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.data_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(FitnessProto$SleepCalibrateDataItem fitnessProto$SleepCalibrateDataItem) {
        fitnessProto$SleepCalibrateDataItem.getClass();
        ensureDataIsMutable();
        this.data_.add(fitnessProto$SleepCalibrateDataItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearData() {
        this.data_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureDataIsMutable() {
        Internal.ProtobufList<FitnessProto$SleepCalibrateDataItem> protobufList = this.data_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.data_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static FitnessProto$SleepCalibrateData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProto$SleepCalibrateData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$SleepCalibrateData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$SleepCalibrateData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProto$SleepCalibrateData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProto$SleepCalibrateData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeData(int i) {
        ensureDataIsMutable();
        this.data_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setData(int i, FitnessProto$SleepCalibrateDataItem fitnessProto$SleepCalibrateDataItem) {
        fitnessProto$SleepCalibrateDataItem.getClass();
        ensureDataIsMutable();
        this.data_.set(i, fitnessProto$SleepCalibrateDataItem);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = gv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProto$SleepCalibrateData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"data_", FitnessProto$SleepCalibrateDataItem.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProto$SleepCalibrateData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProto$SleepCalibrateData.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProto$SleepCalibrateDataOrBuilder
    public FitnessProto$SleepCalibrateDataItem getData(int i) {
        return this.data_.get(i);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$SleepCalibrateDataOrBuilder
    public int getDataCount() {
        return this.data_.size();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$SleepCalibrateDataOrBuilder
    public List<FitnessProto$SleepCalibrateDataItem> getDataList() {
        return this.data_;
    }

    public FitnessProto$SleepCalibrateDataItemOrBuilder getDataOrBuilder(int i) {
        return this.data_.get(i);
    }

    public List<? extends FitnessProto$SleepCalibrateDataItemOrBuilder> getDataOrBuilderList() {
        return this.data_;
    }

    public static Builder newBuilder(FitnessProto$SleepCalibrateData fitnessProto$SleepCalibrateData) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProto$SleepCalibrateData);
    }

    public static FitnessProto$SleepCalibrateData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$SleepCalibrateData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$SleepCalibrateData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$SleepCalibrateData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProto$SleepCalibrateData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProto$SleepCalibrateData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(int i, FitnessProto$SleepCalibrateDataItem fitnessProto$SleepCalibrateDataItem) {
        fitnessProto$SleepCalibrateDataItem.getClass();
        ensureDataIsMutable();
        this.data_.add(i, fitnessProto$SleepCalibrateDataItem);
    }

    public static FitnessProto$SleepCalibrateData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$SleepCalibrateData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProto$SleepCalibrateData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProto$SleepCalibrateData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProto$SleepCalibrateData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$SleepCalibrateData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProto$SleepCalibrateData parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$SleepCalibrateData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$SleepCalibrateData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$SleepCalibrateData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$SleepCalibrateData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProto$SleepCalibrateData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProto$SleepCalibrateData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$SleepCalibrateData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
