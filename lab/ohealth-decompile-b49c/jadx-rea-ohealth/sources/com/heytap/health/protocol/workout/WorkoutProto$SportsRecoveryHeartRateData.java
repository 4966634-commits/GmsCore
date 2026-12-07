package com.heytap.health.protocol.workout;

import androidx.room.util.TableInfo;
import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.workout.WorkoutProto$RecoveryHeartRate;
import com.oplus.aiunit.vision.uvp;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class WorkoutProto$SportsRecoveryHeartRateData extends GeneratedMessageLite<WorkoutProto$SportsRecoveryHeartRateData, Builder> implements WorkoutProto$SportsRecoveryHeartRateDataOrBuilder {
    public static final int DATA_FIELD_NUMBER = 3;
    private static final WorkoutProto$SportsRecoveryHeartRateData DEFAULT_INSTANCE;
    public static final int INDEX_FIELD_NUMBER = 1;
    private static volatile Parser<WorkoutProto$SportsRecoveryHeartRateData> PARSER = null;
    public static final int START_TIME_FIELD_NUMBER = 2;
    private Internal.ProtobufList<WorkoutProto$RecoveryHeartRate> data_ = GeneratedMessageLite.emptyProtobufList();
    private int index_;
    private int startTime_;

    public static final class Builder extends GeneratedMessageLite.Builder<WorkoutProto$SportsRecoveryHeartRateData, Builder> implements WorkoutProto$SportsRecoveryHeartRateDataOrBuilder {
        public Builder addAllData(Iterable<? extends WorkoutProto$RecoveryHeartRate> iterable) {
            copyOnWrite();
            ((WorkoutProto$SportsRecoveryHeartRateData) this.instance).addAllData(iterable);
            return this;
        }

        public Builder addData(WorkoutProto$RecoveryHeartRate workoutProto$RecoveryHeartRate) {
            copyOnWrite();
            ((WorkoutProto$SportsRecoveryHeartRateData) this.instance).addData(workoutProto$RecoveryHeartRate);
            return this;
        }

        public Builder clearData() {
            copyOnWrite();
            ((WorkoutProto$SportsRecoveryHeartRateData) this.instance).clearData();
            return this;
        }

        public Builder clearIndex() {
            copyOnWrite();
            ((WorkoutProto$SportsRecoveryHeartRateData) this.instance).clearIndex();
            return this;
        }

        public Builder clearStartTime() {
            copyOnWrite();
            ((WorkoutProto$SportsRecoveryHeartRateData) this.instance).clearStartTime();
            return this;
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$SportsRecoveryHeartRateDataOrBuilder
        public WorkoutProto$RecoveryHeartRate getData(int i) {
            return ((WorkoutProto$SportsRecoveryHeartRateData) this.instance).getData(i);
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$SportsRecoveryHeartRateDataOrBuilder
        public int getDataCount() {
            return ((WorkoutProto$SportsRecoveryHeartRateData) this.instance).getDataCount();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$SportsRecoveryHeartRateDataOrBuilder
        public List<WorkoutProto$RecoveryHeartRate> getDataList() {
            return Collections.unmodifiableList(((WorkoutProto$SportsRecoveryHeartRateData) this.instance).getDataList());
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$SportsRecoveryHeartRateDataOrBuilder
        public int getIndex() {
            return ((WorkoutProto$SportsRecoveryHeartRateData) this.instance).getIndex();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$SportsRecoveryHeartRateDataOrBuilder
        public int getStartTime() {
            return ((WorkoutProto$SportsRecoveryHeartRateData) this.instance).getStartTime();
        }

        public Builder removeData(int i) {
            copyOnWrite();
            ((WorkoutProto$SportsRecoveryHeartRateData) this.instance).removeData(i);
            return this;
        }

        public Builder setData(int i, WorkoutProto$RecoveryHeartRate workoutProto$RecoveryHeartRate) {
            copyOnWrite();
            ((WorkoutProto$SportsRecoveryHeartRateData) this.instance).setData(i, workoutProto$RecoveryHeartRate);
            return this;
        }

        public Builder setIndex(int i) {
            copyOnWrite();
            ((WorkoutProto$SportsRecoveryHeartRateData) this.instance).setIndex(i);
            return this;
        }

        public Builder setStartTime(int i) {
            copyOnWrite();
            ((WorkoutProto$SportsRecoveryHeartRateData) this.instance).setStartTime(i);
            return this;
        }

        private Builder() {
            super(WorkoutProto$SportsRecoveryHeartRateData.DEFAULT_INSTANCE);
        }

        public Builder addData(int i, WorkoutProto$RecoveryHeartRate workoutProto$RecoveryHeartRate) {
            copyOnWrite();
            ((WorkoutProto$SportsRecoveryHeartRateData) this.instance).addData(i, workoutProto$RecoveryHeartRate);
            return this;
        }

        public Builder setData(int i, WorkoutProto$RecoveryHeartRate.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$SportsRecoveryHeartRateData) this.instance).setData(i, builder.build());
            return this;
        }

        public Builder addData(WorkoutProto$RecoveryHeartRate.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$SportsRecoveryHeartRateData) this.instance).addData(builder.build());
            return this;
        }

        public Builder addData(int i, WorkoutProto$RecoveryHeartRate.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$SportsRecoveryHeartRateData) this.instance).addData(i, builder.build());
            return this;
        }
    }

    static {
        WorkoutProto$SportsRecoveryHeartRateData workoutProto$SportsRecoveryHeartRateData = new WorkoutProto$SportsRecoveryHeartRateData();
        DEFAULT_INSTANCE = workoutProto$SportsRecoveryHeartRateData;
        GeneratedMessageLite.registerDefaultInstance(WorkoutProto$SportsRecoveryHeartRateData.class, workoutProto$SportsRecoveryHeartRateData);
    }

    private WorkoutProto$SportsRecoveryHeartRateData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllData(Iterable<? extends WorkoutProto$RecoveryHeartRate> iterable) {
        ensureDataIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.data_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(WorkoutProto$RecoveryHeartRate workoutProto$RecoveryHeartRate) {
        workoutProto$RecoveryHeartRate.getClass();
        ensureDataIsMutable();
        this.data_.add(workoutProto$RecoveryHeartRate);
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
    public void clearStartTime() {
        this.startTime_ = 0;
    }

    private void ensureDataIsMutable() {
        Internal.ProtobufList<WorkoutProto$RecoveryHeartRate> protobufList = this.data_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.data_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static WorkoutProto$SportsRecoveryHeartRateData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WorkoutProto$SportsRecoveryHeartRateData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$SportsRecoveryHeartRateData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$SportsRecoveryHeartRateData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WorkoutProto$SportsRecoveryHeartRateData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WorkoutProto$SportsRecoveryHeartRateData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeData(int i) {
        ensureDataIsMutable();
        this.data_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setData(int i, WorkoutProto$RecoveryHeartRate workoutProto$RecoveryHeartRate) {
        workoutProto$RecoveryHeartRate.getClass();
        ensureDataIsMutable();
        this.data_.set(i, workoutProto$RecoveryHeartRate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIndex(int i) {
        this.index_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStartTime(int i) {
        this.startTime_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = uvp.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WorkoutProto$SportsRecoveryHeartRateData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u000b\u0002\u000b\u0003\u001b", new Object[]{TableInfo.Index.DEFAULT_PREFIX, "startTime_", "data_", WorkoutProto$RecoveryHeartRate.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WorkoutProto$SportsRecoveryHeartRateData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WorkoutProto$SportsRecoveryHeartRateData.class) {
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

    @Override // com.heytap.health.protocol.workout.WorkoutProto$SportsRecoveryHeartRateDataOrBuilder
    public WorkoutProto$RecoveryHeartRate getData(int i) {
        return this.data_.get(i);
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$SportsRecoveryHeartRateDataOrBuilder
    public int getDataCount() {
        return this.data_.size();
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$SportsRecoveryHeartRateDataOrBuilder
    public List<WorkoutProto$RecoveryHeartRate> getDataList() {
        return this.data_;
    }

    public WorkoutProto$RecoveryHeartRateOrBuilder getDataOrBuilder(int i) {
        return this.data_.get(i);
    }

    public List<? extends WorkoutProto$RecoveryHeartRateOrBuilder> getDataOrBuilderList() {
        return this.data_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$SportsRecoveryHeartRateDataOrBuilder
    public int getIndex() {
        return this.index_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$SportsRecoveryHeartRateDataOrBuilder
    public int getStartTime() {
        return this.startTime_;
    }

    public static Builder newBuilder(WorkoutProto$SportsRecoveryHeartRateData workoutProto$SportsRecoveryHeartRateData) {
        return DEFAULT_INSTANCE.createBuilder(workoutProto$SportsRecoveryHeartRateData);
    }

    public static WorkoutProto$SportsRecoveryHeartRateData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$SportsRecoveryHeartRateData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$SportsRecoveryHeartRateData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$SportsRecoveryHeartRateData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WorkoutProto$SportsRecoveryHeartRateData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WorkoutProto$SportsRecoveryHeartRateData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(int i, WorkoutProto$RecoveryHeartRate workoutProto$RecoveryHeartRate) {
        workoutProto$RecoveryHeartRate.getClass();
        ensureDataIsMutable();
        this.data_.add(i, workoutProto$RecoveryHeartRate);
    }

    public static WorkoutProto$SportsRecoveryHeartRateData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$SportsRecoveryHeartRateData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WorkoutProto$SportsRecoveryHeartRateData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WorkoutProto$SportsRecoveryHeartRateData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WorkoutProto$SportsRecoveryHeartRateData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$SportsRecoveryHeartRateData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WorkoutProto$SportsRecoveryHeartRateData parseFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$SportsRecoveryHeartRateData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$SportsRecoveryHeartRateData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$SportsRecoveryHeartRateData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$SportsRecoveryHeartRateData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WorkoutProto$SportsRecoveryHeartRateData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WorkoutProto$SportsRecoveryHeartRateData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$SportsRecoveryHeartRateData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
