package com.heytap.health.protocol.workout;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.workout.WorkoutProto$StrengthActionPrRecord;
import com.oplus.aiunit.vision.uvp;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class WorkoutProto$StrengthActionPrData extends GeneratedMessageLite<WorkoutProto$StrengthActionPrData, Builder> implements WorkoutProto$StrengthActionPrDataOrBuilder {
    private static final WorkoutProto$StrengthActionPrData DEFAULT_INSTANCE;
    private static volatile Parser<WorkoutProto$StrengthActionPrData> PARSER = null;
    public static final int RECORDS_FIELD_NUMBER = 1;
    private Internal.ProtobufList<WorkoutProto$StrengthActionPrRecord> records_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<WorkoutProto$StrengthActionPrData, Builder> implements WorkoutProto$StrengthActionPrDataOrBuilder {
        public Builder addAllRecords(Iterable<? extends WorkoutProto$StrengthActionPrRecord> iterable) {
            copyOnWrite();
            ((WorkoutProto$StrengthActionPrData) this.instance).addAllRecords(iterable);
            return this;
        }

        public Builder addRecords(WorkoutProto$StrengthActionPrRecord workoutProto$StrengthActionPrRecord) {
            copyOnWrite();
            ((WorkoutProto$StrengthActionPrData) this.instance).addRecords(workoutProto$StrengthActionPrRecord);
            return this;
        }

        public Builder clearRecords() {
            copyOnWrite();
            ((WorkoutProto$StrengthActionPrData) this.instance).clearRecords();
            return this;
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$StrengthActionPrDataOrBuilder
        public WorkoutProto$StrengthActionPrRecord getRecords(int i) {
            return ((WorkoutProto$StrengthActionPrData) this.instance).getRecords(i);
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$StrengthActionPrDataOrBuilder
        public int getRecordsCount() {
            return ((WorkoutProto$StrengthActionPrData) this.instance).getRecordsCount();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$StrengthActionPrDataOrBuilder
        public List<WorkoutProto$StrengthActionPrRecord> getRecordsList() {
            return Collections.unmodifiableList(((WorkoutProto$StrengthActionPrData) this.instance).getRecordsList());
        }

        public Builder removeRecords(int i) {
            copyOnWrite();
            ((WorkoutProto$StrengthActionPrData) this.instance).removeRecords(i);
            return this;
        }

        public Builder setRecords(int i, WorkoutProto$StrengthActionPrRecord workoutProto$StrengthActionPrRecord) {
            copyOnWrite();
            ((WorkoutProto$StrengthActionPrData) this.instance).setRecords(i, workoutProto$StrengthActionPrRecord);
            return this;
        }

        private Builder() {
            super(WorkoutProto$StrengthActionPrData.DEFAULT_INSTANCE);
        }

        public Builder addRecords(int i, WorkoutProto$StrengthActionPrRecord workoutProto$StrengthActionPrRecord) {
            copyOnWrite();
            ((WorkoutProto$StrengthActionPrData) this.instance).addRecords(i, workoutProto$StrengthActionPrRecord);
            return this;
        }

        public Builder setRecords(int i, WorkoutProto$StrengthActionPrRecord.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$StrengthActionPrData) this.instance).setRecords(i, builder.build());
            return this;
        }

        public Builder addRecords(WorkoutProto$StrengthActionPrRecord.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$StrengthActionPrData) this.instance).addRecords(builder.build());
            return this;
        }

        public Builder addRecords(int i, WorkoutProto$StrengthActionPrRecord.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$StrengthActionPrData) this.instance).addRecords(i, builder.build());
            return this;
        }
    }

    static {
        WorkoutProto$StrengthActionPrData workoutProto$StrengthActionPrData = new WorkoutProto$StrengthActionPrData();
        DEFAULT_INSTANCE = workoutProto$StrengthActionPrData;
        GeneratedMessageLite.registerDefaultInstance(WorkoutProto$StrengthActionPrData.class, workoutProto$StrengthActionPrData);
    }

    private WorkoutProto$StrengthActionPrData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllRecords(Iterable<? extends WorkoutProto$StrengthActionPrRecord> iterable) {
        ensureRecordsIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.records_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRecords(WorkoutProto$StrengthActionPrRecord workoutProto$StrengthActionPrRecord) {
        workoutProto$StrengthActionPrRecord.getClass();
        ensureRecordsIsMutable();
        this.records_.add(workoutProto$StrengthActionPrRecord);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRecords() {
        this.records_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureRecordsIsMutable() {
        Internal.ProtobufList<WorkoutProto$StrengthActionPrRecord> protobufList = this.records_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.records_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static WorkoutProto$StrengthActionPrData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WorkoutProto$StrengthActionPrData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$StrengthActionPrData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$StrengthActionPrData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WorkoutProto$StrengthActionPrData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WorkoutProto$StrengthActionPrData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeRecords(int i) {
        ensureRecordsIsMutable();
        this.records_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRecords(int i, WorkoutProto$StrengthActionPrRecord workoutProto$StrengthActionPrRecord) {
        workoutProto$StrengthActionPrRecord.getClass();
        ensureRecordsIsMutable();
        this.records_.set(i, workoutProto$StrengthActionPrRecord);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = uvp.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WorkoutProto$StrengthActionPrData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"records_", WorkoutProto$StrengthActionPrRecord.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WorkoutProto$StrengthActionPrData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WorkoutProto$StrengthActionPrData.class) {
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

    @Override // com.heytap.health.protocol.workout.WorkoutProto$StrengthActionPrDataOrBuilder
    public WorkoutProto$StrengthActionPrRecord getRecords(int i) {
        return this.records_.get(i);
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$StrengthActionPrDataOrBuilder
    public int getRecordsCount() {
        return this.records_.size();
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$StrengthActionPrDataOrBuilder
    public List<WorkoutProto$StrengthActionPrRecord> getRecordsList() {
        return this.records_;
    }

    public WorkoutProto$StrengthActionPrRecordOrBuilder getRecordsOrBuilder(int i) {
        return this.records_.get(i);
    }

    public List<? extends WorkoutProto$StrengthActionPrRecordOrBuilder> getRecordsOrBuilderList() {
        return this.records_;
    }

    public static Builder newBuilder(WorkoutProto$StrengthActionPrData workoutProto$StrengthActionPrData) {
        return DEFAULT_INSTANCE.createBuilder(workoutProto$StrengthActionPrData);
    }

    public static WorkoutProto$StrengthActionPrData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$StrengthActionPrData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$StrengthActionPrData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$StrengthActionPrData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WorkoutProto$StrengthActionPrData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WorkoutProto$StrengthActionPrData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRecords(int i, WorkoutProto$StrengthActionPrRecord workoutProto$StrengthActionPrRecord) {
        workoutProto$StrengthActionPrRecord.getClass();
        ensureRecordsIsMutable();
        this.records_.add(i, workoutProto$StrengthActionPrRecord);
    }

    public static WorkoutProto$StrengthActionPrData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$StrengthActionPrData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WorkoutProto$StrengthActionPrData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WorkoutProto$StrengthActionPrData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WorkoutProto$StrengthActionPrData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$StrengthActionPrData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WorkoutProto$StrengthActionPrData parseFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$StrengthActionPrData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$StrengthActionPrData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$StrengthActionPrData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$StrengthActionPrData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WorkoutProto$StrengthActionPrData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WorkoutProto$StrengthActionPrData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$StrengthActionPrData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
