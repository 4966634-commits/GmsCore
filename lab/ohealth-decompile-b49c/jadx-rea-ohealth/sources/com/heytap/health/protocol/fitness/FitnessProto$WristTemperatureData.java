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
import com.heytap.health.protocol.fitness.FitnessProto$WristTemperatureRecord;
import com.oplus.aiunit.vision.gv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class FitnessProto$WristTemperatureData extends GeneratedMessageLite<FitnessProto$WristTemperatureData, Builder> implements FitnessProto$WristTemperatureDataOrBuilder {
    private static final FitnessProto$WristTemperatureData DEFAULT_INSTANCE;
    public static final int INDEX_FIELD_NUMBER = 1;
    private static volatile Parser<FitnessProto$WristTemperatureData> PARSER = null;
    public static final int RECORDS_FIELD_NUMBER = 3;
    public static final int START_TIME_FIELD_NUMBER = 2;
    private int index_;
    private Internal.ProtobufList<FitnessProto$WristTemperatureRecord> records_ = GeneratedMessageLite.emptyProtobufList();
    private int startTime_;

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProto$WristTemperatureData, Builder> implements FitnessProto$WristTemperatureDataOrBuilder {
        public Builder addAllRecords(Iterable<? extends FitnessProto$WristTemperatureRecord> iterable) {
            copyOnWrite();
            ((FitnessProto$WristTemperatureData) this.instance).addAllRecords(iterable);
            return this;
        }

        public Builder addRecords(FitnessProto$WristTemperatureRecord fitnessProto$WristTemperatureRecord) {
            copyOnWrite();
            ((FitnessProto$WristTemperatureData) this.instance).addRecords(fitnessProto$WristTemperatureRecord);
            return this;
        }

        public Builder clearIndex() {
            copyOnWrite();
            ((FitnessProto$WristTemperatureData) this.instance).clearIndex();
            return this;
        }

        public Builder clearRecords() {
            copyOnWrite();
            ((FitnessProto$WristTemperatureData) this.instance).clearRecords();
            return this;
        }

        public Builder clearStartTime() {
            copyOnWrite();
            ((FitnessProto$WristTemperatureData) this.instance).clearStartTime();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$WristTemperatureDataOrBuilder
        public int getIndex() {
            return ((FitnessProto$WristTemperatureData) this.instance).getIndex();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$WristTemperatureDataOrBuilder
        public FitnessProto$WristTemperatureRecord getRecords(int i) {
            return ((FitnessProto$WristTemperatureData) this.instance).getRecords(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$WristTemperatureDataOrBuilder
        public int getRecordsCount() {
            return ((FitnessProto$WristTemperatureData) this.instance).getRecordsCount();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$WristTemperatureDataOrBuilder
        public List<FitnessProto$WristTemperatureRecord> getRecordsList() {
            return Collections.unmodifiableList(((FitnessProto$WristTemperatureData) this.instance).getRecordsList());
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$WristTemperatureDataOrBuilder
        public int getStartTime() {
            return ((FitnessProto$WristTemperatureData) this.instance).getStartTime();
        }

        public Builder removeRecords(int i) {
            copyOnWrite();
            ((FitnessProto$WristTemperatureData) this.instance).removeRecords(i);
            return this;
        }

        public Builder setIndex(int i) {
            copyOnWrite();
            ((FitnessProto$WristTemperatureData) this.instance).setIndex(i);
            return this;
        }

        public Builder setRecords(int i, FitnessProto$WristTemperatureRecord fitnessProto$WristTemperatureRecord) {
            copyOnWrite();
            ((FitnessProto$WristTemperatureData) this.instance).setRecords(i, fitnessProto$WristTemperatureRecord);
            return this;
        }

        public Builder setStartTime(int i) {
            copyOnWrite();
            ((FitnessProto$WristTemperatureData) this.instance).setStartTime(i);
            return this;
        }

        private Builder() {
            super(FitnessProto$WristTemperatureData.DEFAULT_INSTANCE);
        }

        public Builder addRecords(int i, FitnessProto$WristTemperatureRecord fitnessProto$WristTemperatureRecord) {
            copyOnWrite();
            ((FitnessProto$WristTemperatureData) this.instance).addRecords(i, fitnessProto$WristTemperatureRecord);
            return this;
        }

        public Builder setRecords(int i, FitnessProto$WristTemperatureRecord.Builder builder) {
            copyOnWrite();
            ((FitnessProto$WristTemperatureData) this.instance).setRecords(i, builder.build());
            return this;
        }

        public Builder addRecords(FitnessProto$WristTemperatureRecord.Builder builder) {
            copyOnWrite();
            ((FitnessProto$WristTemperatureData) this.instance).addRecords(builder.build());
            return this;
        }

        public Builder addRecords(int i, FitnessProto$WristTemperatureRecord.Builder builder) {
            copyOnWrite();
            ((FitnessProto$WristTemperatureData) this.instance).addRecords(i, builder.build());
            return this;
        }
    }

    static {
        FitnessProto$WristTemperatureData fitnessProto$WristTemperatureData = new FitnessProto$WristTemperatureData();
        DEFAULT_INSTANCE = fitnessProto$WristTemperatureData;
        GeneratedMessageLite.registerDefaultInstance(FitnessProto$WristTemperatureData.class, fitnessProto$WristTemperatureData);
    }

    private FitnessProto$WristTemperatureData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllRecords(Iterable<? extends FitnessProto$WristTemperatureRecord> iterable) {
        ensureRecordsIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.records_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRecords(FitnessProto$WristTemperatureRecord fitnessProto$WristTemperatureRecord) {
        fitnessProto$WristTemperatureRecord.getClass();
        ensureRecordsIsMutable();
        this.records_.add(fitnessProto$WristTemperatureRecord);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIndex() {
        this.index_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRecords() {
        this.records_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStartTime() {
        this.startTime_ = 0;
    }

    private void ensureRecordsIsMutable() {
        Internal.ProtobufList<FitnessProto$WristTemperatureRecord> protobufList = this.records_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.records_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static FitnessProto$WristTemperatureData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProto$WristTemperatureData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$WristTemperatureData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$WristTemperatureData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProto$WristTemperatureData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProto$WristTemperatureData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeRecords(int i) {
        ensureRecordsIsMutable();
        this.records_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIndex(int i) {
        this.index_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRecords(int i, FitnessProto$WristTemperatureRecord fitnessProto$WristTemperatureRecord) {
        fitnessProto$WristTemperatureRecord.getClass();
        ensureRecordsIsMutable();
        this.records_.set(i, fitnessProto$WristTemperatureRecord);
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
                return new FitnessProto$WristTemperatureData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u000b\u0002\u000b\u0003\u001b", new Object[]{TableInfo.Index.DEFAULT_PREFIX, "startTime_", "records_", FitnessProto$WristTemperatureRecord.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProto$WristTemperatureData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProto$WristTemperatureData.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProto$WristTemperatureDataOrBuilder
    public int getIndex() {
        return this.index_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$WristTemperatureDataOrBuilder
    public FitnessProto$WristTemperatureRecord getRecords(int i) {
        return this.records_.get(i);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$WristTemperatureDataOrBuilder
    public int getRecordsCount() {
        return this.records_.size();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$WristTemperatureDataOrBuilder
    public List<FitnessProto$WristTemperatureRecord> getRecordsList() {
        return this.records_;
    }

    public FitnessProto$WristTemperatureRecordOrBuilder getRecordsOrBuilder(int i) {
        return this.records_.get(i);
    }

    public List<? extends FitnessProto$WristTemperatureRecordOrBuilder> getRecordsOrBuilderList() {
        return this.records_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$WristTemperatureDataOrBuilder
    public int getStartTime() {
        return this.startTime_;
    }

    public static Builder newBuilder(FitnessProto$WristTemperatureData fitnessProto$WristTemperatureData) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProto$WristTemperatureData);
    }

    public static FitnessProto$WristTemperatureData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$WristTemperatureData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$WristTemperatureData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$WristTemperatureData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProto$WristTemperatureData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProto$WristTemperatureData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRecords(int i, FitnessProto$WristTemperatureRecord fitnessProto$WristTemperatureRecord) {
        fitnessProto$WristTemperatureRecord.getClass();
        ensureRecordsIsMutable();
        this.records_.add(i, fitnessProto$WristTemperatureRecord);
    }

    public static FitnessProto$WristTemperatureData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$WristTemperatureData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProto$WristTemperatureData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProto$WristTemperatureData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProto$WristTemperatureData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$WristTemperatureData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProto$WristTemperatureData parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$WristTemperatureData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$WristTemperatureData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$WristTemperatureData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$WristTemperatureData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProto$WristTemperatureData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProto$WristTemperatureData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$WristTemperatureData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
