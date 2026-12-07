package com.heytap.health.protocol.fitness;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.fitness.FitnessProto$SportStatData;
import com.oplus.aiunit.vision.gv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class FitnessProto$SportStatList extends GeneratedMessageLite<FitnessProto$SportStatList, Builder> implements FitnessProto$SportStatListOrBuilder {
    public static final int DATA_FIELD_NUMBER = 1;
    private static final FitnessProto$SportStatList DEFAULT_INSTANCE;
    private static volatile Parser<FitnessProto$SportStatList> PARSER;
    private Internal.ProtobufList<FitnessProto$SportStatData> data_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProto$SportStatList, Builder> implements FitnessProto$SportStatListOrBuilder {
        public Builder addAllData(Iterable<? extends FitnessProto$SportStatData> iterable) {
            copyOnWrite();
            ((FitnessProto$SportStatList) this.instance).addAllData(iterable);
            return this;
        }

        public Builder addData(FitnessProto$SportStatData fitnessProto$SportStatData) {
            copyOnWrite();
            ((FitnessProto$SportStatList) this.instance).addData(fitnessProto$SportStatData);
            return this;
        }

        public Builder clearData() {
            copyOnWrite();
            ((FitnessProto$SportStatList) this.instance).clearData();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$SportStatListOrBuilder
        public FitnessProto$SportStatData getData(int i) {
            return ((FitnessProto$SportStatList) this.instance).getData(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$SportStatListOrBuilder
        public int getDataCount() {
            return ((FitnessProto$SportStatList) this.instance).getDataCount();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$SportStatListOrBuilder
        public List<FitnessProto$SportStatData> getDataList() {
            return Collections.unmodifiableList(((FitnessProto$SportStatList) this.instance).getDataList());
        }

        public Builder removeData(int i) {
            copyOnWrite();
            ((FitnessProto$SportStatList) this.instance).removeData(i);
            return this;
        }

        public Builder setData(int i, FitnessProto$SportStatData fitnessProto$SportStatData) {
            copyOnWrite();
            ((FitnessProto$SportStatList) this.instance).setData(i, fitnessProto$SportStatData);
            return this;
        }

        private Builder() {
            super(FitnessProto$SportStatList.DEFAULT_INSTANCE);
        }

        public Builder addData(int i, FitnessProto$SportStatData fitnessProto$SportStatData) {
            copyOnWrite();
            ((FitnessProto$SportStatList) this.instance).addData(i, fitnessProto$SportStatData);
            return this;
        }

        public Builder setData(int i, FitnessProto$SportStatData.Builder builder) {
            copyOnWrite();
            ((FitnessProto$SportStatList) this.instance).setData(i, builder.build());
            return this;
        }

        public Builder addData(FitnessProto$SportStatData.Builder builder) {
            copyOnWrite();
            ((FitnessProto$SportStatList) this.instance).addData(builder.build());
            return this;
        }

        public Builder addData(int i, FitnessProto$SportStatData.Builder builder) {
            copyOnWrite();
            ((FitnessProto$SportStatList) this.instance).addData(i, builder.build());
            return this;
        }
    }

    static {
        FitnessProto$SportStatList fitnessProto$SportStatList = new FitnessProto$SportStatList();
        DEFAULT_INSTANCE = fitnessProto$SportStatList;
        GeneratedMessageLite.registerDefaultInstance(FitnessProto$SportStatList.class, fitnessProto$SportStatList);
    }

    private FitnessProto$SportStatList() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllData(Iterable<? extends FitnessProto$SportStatData> iterable) {
        ensureDataIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.data_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(FitnessProto$SportStatData fitnessProto$SportStatData) {
        fitnessProto$SportStatData.getClass();
        ensureDataIsMutable();
        this.data_.add(fitnessProto$SportStatData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearData() {
        this.data_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureDataIsMutable() {
        Internal.ProtobufList<FitnessProto$SportStatData> protobufList = this.data_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.data_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static FitnessProto$SportStatList getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProto$SportStatList parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$SportStatList) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$SportStatList parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProto$SportStatList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProto$SportStatList> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeData(int i) {
        ensureDataIsMutable();
        this.data_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setData(int i, FitnessProto$SportStatData fitnessProto$SportStatData) {
        fitnessProto$SportStatData.getClass();
        ensureDataIsMutable();
        this.data_.set(i, fitnessProto$SportStatData);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = gv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProto$SportStatList();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"data_", FitnessProto$SportStatData.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProto$SportStatList> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProto$SportStatList.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProto$SportStatListOrBuilder
    public FitnessProto$SportStatData getData(int i) {
        return this.data_.get(i);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$SportStatListOrBuilder
    public int getDataCount() {
        return this.data_.size();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$SportStatListOrBuilder
    public List<FitnessProto$SportStatData> getDataList() {
        return this.data_;
    }

    public FitnessProto$SportStatDataOrBuilder getDataOrBuilder(int i) {
        return this.data_.get(i);
    }

    public List<? extends FitnessProto$SportStatDataOrBuilder> getDataOrBuilderList() {
        return this.data_;
    }

    public static Builder newBuilder(FitnessProto$SportStatList fitnessProto$SportStatList) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProto$SportStatList);
    }

    public static FitnessProto$SportStatList parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$SportStatList) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$SportStatList parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$SportStatList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProto$SportStatList parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProto$SportStatList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(int i, FitnessProto$SportStatData fitnessProto$SportStatData) {
        fitnessProto$SportStatData.getClass();
        ensureDataIsMutable();
        this.data_.add(i, fitnessProto$SportStatData);
    }

    public static FitnessProto$SportStatList parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$SportStatList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProto$SportStatList parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProto$SportStatList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProto$SportStatList parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$SportStatList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProto$SportStatList parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$SportStatList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$SportStatList parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$SportStatList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$SportStatList parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProto$SportStatList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProto$SportStatList parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$SportStatList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
