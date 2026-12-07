package com.heytap.health.protocol.fitness;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.fitness.FitnessProto$WearRecord;
import com.oplus.aiunit.vision.gv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class FitnessProto$WearRecordData extends GeneratedMessageLite<FitnessProto$WearRecordData, Builder> implements FitnessProto$WearRecordDataOrBuilder {
    public static final int DATA_FIELD_NUMBER = 1;
    private static final FitnessProto$WearRecordData DEFAULT_INSTANCE;
    private static volatile Parser<FitnessProto$WearRecordData> PARSER;
    private Internal.ProtobufList<FitnessProto$WearRecord> data_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProto$WearRecordData, Builder> implements FitnessProto$WearRecordDataOrBuilder {
        public Builder addAllData(Iterable<? extends FitnessProto$WearRecord> iterable) {
            copyOnWrite();
            ((FitnessProto$WearRecordData) this.instance).addAllData(iterable);
            return this;
        }

        public Builder addData(FitnessProto$WearRecord fitnessProto$WearRecord) {
            copyOnWrite();
            ((FitnessProto$WearRecordData) this.instance).addData(fitnessProto$WearRecord);
            return this;
        }

        public Builder clearData() {
            copyOnWrite();
            ((FitnessProto$WearRecordData) this.instance).clearData();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$WearRecordDataOrBuilder
        public FitnessProto$WearRecord getData(int i) {
            return ((FitnessProto$WearRecordData) this.instance).getData(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$WearRecordDataOrBuilder
        public int getDataCount() {
            return ((FitnessProto$WearRecordData) this.instance).getDataCount();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$WearRecordDataOrBuilder
        public List<FitnessProto$WearRecord> getDataList() {
            return Collections.unmodifiableList(((FitnessProto$WearRecordData) this.instance).getDataList());
        }

        public Builder removeData(int i) {
            copyOnWrite();
            ((FitnessProto$WearRecordData) this.instance).removeData(i);
            return this;
        }

        public Builder setData(int i, FitnessProto$WearRecord fitnessProto$WearRecord) {
            copyOnWrite();
            ((FitnessProto$WearRecordData) this.instance).setData(i, fitnessProto$WearRecord);
            return this;
        }

        private Builder() {
            super(FitnessProto$WearRecordData.DEFAULT_INSTANCE);
        }

        public Builder addData(int i, FitnessProto$WearRecord fitnessProto$WearRecord) {
            copyOnWrite();
            ((FitnessProto$WearRecordData) this.instance).addData(i, fitnessProto$WearRecord);
            return this;
        }

        public Builder setData(int i, FitnessProto$WearRecord.Builder builder) {
            copyOnWrite();
            ((FitnessProto$WearRecordData) this.instance).setData(i, builder.build());
            return this;
        }

        public Builder addData(FitnessProto$WearRecord.Builder builder) {
            copyOnWrite();
            ((FitnessProto$WearRecordData) this.instance).addData(builder.build());
            return this;
        }

        public Builder addData(int i, FitnessProto$WearRecord.Builder builder) {
            copyOnWrite();
            ((FitnessProto$WearRecordData) this.instance).addData(i, builder.build());
            return this;
        }
    }

    static {
        FitnessProto$WearRecordData fitnessProto$WearRecordData = new FitnessProto$WearRecordData();
        DEFAULT_INSTANCE = fitnessProto$WearRecordData;
        GeneratedMessageLite.registerDefaultInstance(FitnessProto$WearRecordData.class, fitnessProto$WearRecordData);
    }

    private FitnessProto$WearRecordData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllData(Iterable<? extends FitnessProto$WearRecord> iterable) {
        ensureDataIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.data_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(FitnessProto$WearRecord fitnessProto$WearRecord) {
        fitnessProto$WearRecord.getClass();
        ensureDataIsMutable();
        this.data_.add(fitnessProto$WearRecord);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearData() {
        this.data_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureDataIsMutable() {
        Internal.ProtobufList<FitnessProto$WearRecord> protobufList = this.data_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.data_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static FitnessProto$WearRecordData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProto$WearRecordData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$WearRecordData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$WearRecordData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProto$WearRecordData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProto$WearRecordData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeData(int i) {
        ensureDataIsMutable();
        this.data_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setData(int i, FitnessProto$WearRecord fitnessProto$WearRecord) {
        fitnessProto$WearRecord.getClass();
        ensureDataIsMutable();
        this.data_.set(i, fitnessProto$WearRecord);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = gv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProto$WearRecordData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"data_", FitnessProto$WearRecord.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProto$WearRecordData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProto$WearRecordData.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProto$WearRecordDataOrBuilder
    public FitnessProto$WearRecord getData(int i) {
        return this.data_.get(i);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$WearRecordDataOrBuilder
    public int getDataCount() {
        return this.data_.size();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$WearRecordDataOrBuilder
    public List<FitnessProto$WearRecord> getDataList() {
        return this.data_;
    }

    public FitnessProto$WearRecordOrBuilder getDataOrBuilder(int i) {
        return this.data_.get(i);
    }

    public List<? extends FitnessProto$WearRecordOrBuilder> getDataOrBuilderList() {
        return this.data_;
    }

    public static Builder newBuilder(FitnessProto$WearRecordData fitnessProto$WearRecordData) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProto$WearRecordData);
    }

    public static FitnessProto$WearRecordData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$WearRecordData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$WearRecordData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$WearRecordData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProto$WearRecordData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProto$WearRecordData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(int i, FitnessProto$WearRecord fitnessProto$WearRecord) {
        fitnessProto$WearRecord.getClass();
        ensureDataIsMutable();
        this.data_.add(i, fitnessProto$WearRecord);
    }

    public static FitnessProto$WearRecordData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$WearRecordData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProto$WearRecordData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProto$WearRecordData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProto$WearRecordData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$WearRecordData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProto$WearRecordData parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$WearRecordData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$WearRecordData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$WearRecordData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$WearRecordData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProto$WearRecordData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProto$WearRecordData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$WearRecordData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
