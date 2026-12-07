package com.heytap.health.protocol.fitness;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.fitness.FitnessProto$WeightRecord;
import com.oplus.aiunit.vision.gv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class FitnessProto$WeightData extends GeneratedMessageLite<FitnessProto$WeightData, Builder> implements FitnessProto$WeightDataOrBuilder {
    private static final FitnessProto$WeightData DEFAULT_INSTANCE;
    public static final int ERRORCODE_FIELD_NUMBER = 1;
    private static volatile Parser<FitnessProto$WeightData> PARSER = null;
    public static final int RECORD_FIELD_NUMBER = 2;
    private int errorCode_;
    private Internal.ProtobufList<FitnessProto$WeightRecord> record_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProto$WeightData, Builder> implements FitnessProto$WeightDataOrBuilder {
        public Builder addAllRecord(Iterable<? extends FitnessProto$WeightRecord> iterable) {
            copyOnWrite();
            ((FitnessProto$WeightData) this.instance).addAllRecord(iterable);
            return this;
        }

        public Builder addRecord(FitnessProto$WeightRecord fitnessProto$WeightRecord) {
            copyOnWrite();
            ((FitnessProto$WeightData) this.instance).addRecord(fitnessProto$WeightRecord);
            return this;
        }

        public Builder clearErrorCode() {
            copyOnWrite();
            ((FitnessProto$WeightData) this.instance).clearErrorCode();
            return this;
        }

        public Builder clearRecord() {
            copyOnWrite();
            ((FitnessProto$WeightData) this.instance).clearRecord();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$WeightDataOrBuilder
        public int getErrorCode() {
            return ((FitnessProto$WeightData) this.instance).getErrorCode();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$WeightDataOrBuilder
        public FitnessProto$WeightRecord getRecord(int i) {
            return ((FitnessProto$WeightData) this.instance).getRecord(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$WeightDataOrBuilder
        public int getRecordCount() {
            return ((FitnessProto$WeightData) this.instance).getRecordCount();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$WeightDataOrBuilder
        public List<FitnessProto$WeightRecord> getRecordList() {
            return Collections.unmodifiableList(((FitnessProto$WeightData) this.instance).getRecordList());
        }

        public Builder removeRecord(int i) {
            copyOnWrite();
            ((FitnessProto$WeightData) this.instance).removeRecord(i);
            return this;
        }

        public Builder setErrorCode(int i) {
            copyOnWrite();
            ((FitnessProto$WeightData) this.instance).setErrorCode(i);
            return this;
        }

        public Builder setRecord(int i, FitnessProto$WeightRecord fitnessProto$WeightRecord) {
            copyOnWrite();
            ((FitnessProto$WeightData) this.instance).setRecord(i, fitnessProto$WeightRecord);
            return this;
        }

        private Builder() {
            super(FitnessProto$WeightData.DEFAULT_INSTANCE);
        }

        public Builder addRecord(int i, FitnessProto$WeightRecord fitnessProto$WeightRecord) {
            copyOnWrite();
            ((FitnessProto$WeightData) this.instance).addRecord(i, fitnessProto$WeightRecord);
            return this;
        }

        public Builder setRecord(int i, FitnessProto$WeightRecord.Builder builder) {
            copyOnWrite();
            ((FitnessProto$WeightData) this.instance).setRecord(i, builder.build());
            return this;
        }

        public Builder addRecord(FitnessProto$WeightRecord.Builder builder) {
            copyOnWrite();
            ((FitnessProto$WeightData) this.instance).addRecord(builder.build());
            return this;
        }

        public Builder addRecord(int i, FitnessProto$WeightRecord.Builder builder) {
            copyOnWrite();
            ((FitnessProto$WeightData) this.instance).addRecord(i, builder.build());
            return this;
        }
    }

    static {
        FitnessProto$WeightData fitnessProto$WeightData = new FitnessProto$WeightData();
        DEFAULT_INSTANCE = fitnessProto$WeightData;
        GeneratedMessageLite.registerDefaultInstance(FitnessProto$WeightData.class, fitnessProto$WeightData);
    }

    private FitnessProto$WeightData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllRecord(Iterable<? extends FitnessProto$WeightRecord> iterable) {
        ensureRecordIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.record_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRecord(FitnessProto$WeightRecord fitnessProto$WeightRecord) {
        fitnessProto$WeightRecord.getClass();
        ensureRecordIsMutable();
        this.record_.add(fitnessProto$WeightRecord);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearErrorCode() {
        this.errorCode_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRecord() {
        this.record_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureRecordIsMutable() {
        Internal.ProtobufList<FitnessProto$WeightRecord> protobufList = this.record_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.record_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static FitnessProto$WeightData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProto$WeightData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$WeightData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$WeightData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProto$WeightData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProto$WeightData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeRecord(int i) {
        ensureRecordIsMutable();
        this.record_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setErrorCode(int i) {
        this.errorCode_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRecord(int i, FitnessProto$WeightRecord fitnessProto$WeightRecord) {
        fitnessProto$WeightRecord.getClass();
        ensureRecordIsMutable();
        this.record_.set(i, fitnessProto$WeightRecord);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = gv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProto$WeightData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"errorCode_", "record_", FitnessProto$WeightRecord.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProto$WeightData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProto$WeightData.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProto$WeightDataOrBuilder
    public int getErrorCode() {
        return this.errorCode_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$WeightDataOrBuilder
    public FitnessProto$WeightRecord getRecord(int i) {
        return this.record_.get(i);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$WeightDataOrBuilder
    public int getRecordCount() {
        return this.record_.size();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$WeightDataOrBuilder
    public List<FitnessProto$WeightRecord> getRecordList() {
        return this.record_;
    }

    public FitnessProto$WeightRecordOrBuilder getRecordOrBuilder(int i) {
        return this.record_.get(i);
    }

    public List<? extends FitnessProto$WeightRecordOrBuilder> getRecordOrBuilderList() {
        return this.record_;
    }

    public static Builder newBuilder(FitnessProto$WeightData fitnessProto$WeightData) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProto$WeightData);
    }

    public static FitnessProto$WeightData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$WeightData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$WeightData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$WeightData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProto$WeightData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProto$WeightData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRecord(int i, FitnessProto$WeightRecord fitnessProto$WeightRecord) {
        fitnessProto$WeightRecord.getClass();
        ensureRecordIsMutable();
        this.record_.add(i, fitnessProto$WeightRecord);
    }

    public static FitnessProto$WeightData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$WeightData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProto$WeightData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProto$WeightData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProto$WeightData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$WeightData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProto$WeightData parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$WeightData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$WeightData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$WeightData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$WeightData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProto$WeightData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProto$WeightData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$WeightData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
