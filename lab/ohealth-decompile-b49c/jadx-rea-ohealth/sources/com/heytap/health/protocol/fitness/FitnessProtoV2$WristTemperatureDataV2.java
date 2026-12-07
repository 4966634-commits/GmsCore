package com.heytap.health.protocol.fitness;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.fitness.FitnessProto$WristTemperatureRecord;
import com.oplus.aiunit.vision.iv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class FitnessProtoV2$WristTemperatureDataV2 extends GeneratedMessageLite<FitnessProtoV2$WristTemperatureDataV2, Builder> implements FitnessProtoV2$WristTemperatureDataV2OrBuilder {
    private static final FitnessProtoV2$WristTemperatureDataV2 DEFAULT_INSTANCE;
    public static final int END_TIME_FIELD_NUMBER = 3;
    public static final int HASMORE_FIELD_NUMBER = 1;
    private static volatile Parser<FitnessProtoV2$WristTemperatureDataV2> PARSER = null;
    public static final int RECORDS_FIELD_NUMBER = 4;
    public static final int START_TIME_FIELD_NUMBER = 2;
    private int endTime_;
    private boolean hasMore_;
    private Internal.ProtobufList<FitnessProto$WristTemperatureRecord> records_ = GeneratedMessageLite.emptyProtobufList();
    private int startTime_;

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProtoV2$WristTemperatureDataV2, Builder> implements FitnessProtoV2$WristTemperatureDataV2OrBuilder {
        public Builder addAllRecords(Iterable<? extends FitnessProto$WristTemperatureRecord> iterable) {
            copyOnWrite();
            ((FitnessProtoV2$WristTemperatureDataV2) this.instance).addAllRecords(iterable);
            return this;
        }

        public Builder addRecords(FitnessProto$WristTemperatureRecord fitnessProto$WristTemperatureRecord) {
            copyOnWrite();
            ((FitnessProtoV2$WristTemperatureDataV2) this.instance).addRecords(fitnessProto$WristTemperatureRecord);
            return this;
        }

        public Builder clearEndTime() {
            copyOnWrite();
            ((FitnessProtoV2$WristTemperatureDataV2) this.instance).clearEndTime();
            return this;
        }

        public Builder clearHasMore() {
            copyOnWrite();
            ((FitnessProtoV2$WristTemperatureDataV2) this.instance).clearHasMore();
            return this;
        }

        public Builder clearRecords() {
            copyOnWrite();
            ((FitnessProtoV2$WristTemperatureDataV2) this.instance).clearRecords();
            return this;
        }

        public Builder clearStartTime() {
            copyOnWrite();
            ((FitnessProtoV2$WristTemperatureDataV2) this.instance).clearStartTime();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$WristTemperatureDataV2OrBuilder
        public int getEndTime() {
            return ((FitnessProtoV2$WristTemperatureDataV2) this.instance).getEndTime();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$WristTemperatureDataV2OrBuilder
        public boolean getHasMore() {
            return ((FitnessProtoV2$WristTemperatureDataV2) this.instance).getHasMore();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$WristTemperatureDataV2OrBuilder
        public FitnessProto$WristTemperatureRecord getRecords(int i) {
            return ((FitnessProtoV2$WristTemperatureDataV2) this.instance).getRecords(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$WristTemperatureDataV2OrBuilder
        public int getRecordsCount() {
            return ((FitnessProtoV2$WristTemperatureDataV2) this.instance).getRecordsCount();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$WristTemperatureDataV2OrBuilder
        public List<FitnessProto$WristTemperatureRecord> getRecordsList() {
            return Collections.unmodifiableList(((FitnessProtoV2$WristTemperatureDataV2) this.instance).getRecordsList());
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$WristTemperatureDataV2OrBuilder
        public int getStartTime() {
            return ((FitnessProtoV2$WristTemperatureDataV2) this.instance).getStartTime();
        }

        public Builder removeRecords(int i) {
            copyOnWrite();
            ((FitnessProtoV2$WristTemperatureDataV2) this.instance).removeRecords(i);
            return this;
        }

        public Builder setEndTime(int i) {
            copyOnWrite();
            ((FitnessProtoV2$WristTemperatureDataV2) this.instance).setEndTime(i);
            return this;
        }

        public Builder setHasMore(boolean z) {
            copyOnWrite();
            ((FitnessProtoV2$WristTemperatureDataV2) this.instance).setHasMore(z);
            return this;
        }

        public Builder setRecords(int i, FitnessProto$WristTemperatureRecord fitnessProto$WristTemperatureRecord) {
            copyOnWrite();
            ((FitnessProtoV2$WristTemperatureDataV2) this.instance).setRecords(i, fitnessProto$WristTemperatureRecord);
            return this;
        }

        public Builder setStartTime(int i) {
            copyOnWrite();
            ((FitnessProtoV2$WristTemperatureDataV2) this.instance).setStartTime(i);
            return this;
        }

        private Builder() {
            super(FitnessProtoV2$WristTemperatureDataV2.DEFAULT_INSTANCE);
        }

        public Builder addRecords(int i, FitnessProto$WristTemperatureRecord fitnessProto$WristTemperatureRecord) {
            copyOnWrite();
            ((FitnessProtoV2$WristTemperatureDataV2) this.instance).addRecords(i, fitnessProto$WristTemperatureRecord);
            return this;
        }

        public Builder setRecords(int i, FitnessProto$WristTemperatureRecord.Builder builder) {
            copyOnWrite();
            ((FitnessProtoV2$WristTemperatureDataV2) this.instance).setRecords(i, builder.build());
            return this;
        }

        public Builder addRecords(FitnessProto$WristTemperatureRecord.Builder builder) {
            copyOnWrite();
            ((FitnessProtoV2$WristTemperatureDataV2) this.instance).addRecords(builder.build());
            return this;
        }

        public Builder addRecords(int i, FitnessProto$WristTemperatureRecord.Builder builder) {
            copyOnWrite();
            ((FitnessProtoV2$WristTemperatureDataV2) this.instance).addRecords(i, builder.build());
            return this;
        }
    }

    static {
        FitnessProtoV2$WristTemperatureDataV2 fitnessProtoV2$WristTemperatureDataV2 = new FitnessProtoV2$WristTemperatureDataV2();
        DEFAULT_INSTANCE = fitnessProtoV2$WristTemperatureDataV2;
        GeneratedMessageLite.registerDefaultInstance(FitnessProtoV2$WristTemperatureDataV2.class, fitnessProtoV2$WristTemperatureDataV2);
    }

    private FitnessProtoV2$WristTemperatureDataV2() {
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
    public void clearEndTime() {
        this.endTime_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHasMore() {
        this.hasMore_ = false;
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

    public static FitnessProtoV2$WristTemperatureDataV2 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProtoV2$WristTemperatureDataV2 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProtoV2$WristTemperatureDataV2) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProtoV2$WristTemperatureDataV2 parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$WristTemperatureDataV2) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProtoV2$WristTemperatureDataV2> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeRecords(int i) {
        ensureRecordsIsMutable();
        this.records_.remove(i);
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
        int i = iv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProtoV2$WristTemperatureDataV2();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u0007\u0002\u000b\u0003\u000b\u0004\u001b", new Object[]{"hasMore_", "startTime_", "endTime_", "records_", FitnessProto$WristTemperatureRecord.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProtoV2$WristTemperatureDataV2> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProtoV2$WristTemperatureDataV2.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$WristTemperatureDataV2OrBuilder
    public int getEndTime() {
        return this.endTime_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$WristTemperatureDataV2OrBuilder
    public boolean getHasMore() {
        return this.hasMore_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$WristTemperatureDataV2OrBuilder
    public FitnessProto$WristTemperatureRecord getRecords(int i) {
        return this.records_.get(i);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$WristTemperatureDataV2OrBuilder
    public int getRecordsCount() {
        return this.records_.size();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$WristTemperatureDataV2OrBuilder
    public List<FitnessProto$WristTemperatureRecord> getRecordsList() {
        return this.records_;
    }

    public FitnessProto$WristTemperatureRecordOrBuilder getRecordsOrBuilder(int i) {
        return this.records_.get(i);
    }

    public List<? extends FitnessProto$WristTemperatureRecordOrBuilder> getRecordsOrBuilderList() {
        return this.records_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$WristTemperatureDataV2OrBuilder
    public int getStartTime() {
        return this.startTime_;
    }

    public static Builder newBuilder(FitnessProtoV2$WristTemperatureDataV2 fitnessProtoV2$WristTemperatureDataV2) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProtoV2$WristTemperatureDataV2);
    }

    public static FitnessProtoV2$WristTemperatureDataV2 parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProtoV2$WristTemperatureDataV2) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProtoV2$WristTemperatureDataV2 parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$WristTemperatureDataV2) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProtoV2$WristTemperatureDataV2 parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$WristTemperatureDataV2) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRecords(int i, FitnessProto$WristTemperatureRecord fitnessProto$WristTemperatureRecord) {
        fitnessProto$WristTemperatureRecord.getClass();
        ensureRecordsIsMutable();
        this.records_.add(i, fitnessProto$WristTemperatureRecord);
    }

    public static FitnessProtoV2$WristTemperatureDataV2 parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$WristTemperatureDataV2) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProtoV2$WristTemperatureDataV2 parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$WristTemperatureDataV2) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProtoV2$WristTemperatureDataV2 parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$WristTemperatureDataV2) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProtoV2$WristTemperatureDataV2 parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProtoV2$WristTemperatureDataV2) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProtoV2$WristTemperatureDataV2 parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProtoV2$WristTemperatureDataV2) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProtoV2$WristTemperatureDataV2 parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProtoV2$WristTemperatureDataV2) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProtoV2$WristTemperatureDataV2 parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProtoV2$WristTemperatureDataV2) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
