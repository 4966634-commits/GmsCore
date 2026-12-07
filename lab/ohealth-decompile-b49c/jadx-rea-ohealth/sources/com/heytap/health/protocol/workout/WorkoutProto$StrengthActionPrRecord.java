package com.heytap.health.protocol.workout;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.uvp;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class WorkoutProto$StrengthActionPrRecord extends GeneratedMessageLite<WorkoutProto$StrengthActionPrRecord, Builder> implements WorkoutProto$StrengthActionPrRecordOrBuilder {
    public static final int ACTION_ID_FIELD_NUMBER = 1;
    public static final int BEST_DURATION_SEC_FIELD_NUMBER = 5;
    public static final int BEST_REPS_FIELD_NUMBER = 3;
    public static final int BEST_WEIGHT_KG_X100_FIELD_NUMBER = 4;
    private static final WorkoutProto$StrengthActionPrRecord DEFAULT_INSTANCE;
    public static final int HAS_TRAINED_ONCE_FIELD_NUMBER = 2;
    private static volatile Parser<WorkoutProto$StrengthActionPrRecord> PARSER;
    private int actionId_;
    private int bestDurationSec_;
    private int bestReps_;
    private int bestWeightKgX100_;
    private int hasTrainedOnce_;

    public static final class Builder extends GeneratedMessageLite.Builder<WorkoutProto$StrengthActionPrRecord, Builder> implements WorkoutProto$StrengthActionPrRecordOrBuilder {
        public Builder clearActionId() {
            copyOnWrite();
            ((WorkoutProto$StrengthActionPrRecord) this.instance).clearActionId();
            return this;
        }

        public Builder clearBestDurationSec() {
            copyOnWrite();
            ((WorkoutProto$StrengthActionPrRecord) this.instance).clearBestDurationSec();
            return this;
        }

        public Builder clearBestReps() {
            copyOnWrite();
            ((WorkoutProto$StrengthActionPrRecord) this.instance).clearBestReps();
            return this;
        }

        public Builder clearBestWeightKgX100() {
            copyOnWrite();
            ((WorkoutProto$StrengthActionPrRecord) this.instance).clearBestWeightKgX100();
            return this;
        }

        public Builder clearHasTrainedOnce() {
            copyOnWrite();
            ((WorkoutProto$StrengthActionPrRecord) this.instance).clearHasTrainedOnce();
            return this;
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$StrengthActionPrRecordOrBuilder
        public int getActionId() {
            return ((WorkoutProto$StrengthActionPrRecord) this.instance).getActionId();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$StrengthActionPrRecordOrBuilder
        public int getBestDurationSec() {
            return ((WorkoutProto$StrengthActionPrRecord) this.instance).getBestDurationSec();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$StrengthActionPrRecordOrBuilder
        public int getBestReps() {
            return ((WorkoutProto$StrengthActionPrRecord) this.instance).getBestReps();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$StrengthActionPrRecordOrBuilder
        public int getBestWeightKgX100() {
            return ((WorkoutProto$StrengthActionPrRecord) this.instance).getBestWeightKgX100();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$StrengthActionPrRecordOrBuilder
        public int getHasTrainedOnce() {
            return ((WorkoutProto$StrengthActionPrRecord) this.instance).getHasTrainedOnce();
        }

        public Builder setActionId(int i) {
            copyOnWrite();
            ((WorkoutProto$StrengthActionPrRecord) this.instance).setActionId(i);
            return this;
        }

        public Builder setBestDurationSec(int i) {
            copyOnWrite();
            ((WorkoutProto$StrengthActionPrRecord) this.instance).setBestDurationSec(i);
            return this;
        }

        public Builder setBestReps(int i) {
            copyOnWrite();
            ((WorkoutProto$StrengthActionPrRecord) this.instance).setBestReps(i);
            return this;
        }

        public Builder setBestWeightKgX100(int i) {
            copyOnWrite();
            ((WorkoutProto$StrengthActionPrRecord) this.instance).setBestWeightKgX100(i);
            return this;
        }

        public Builder setHasTrainedOnce(int i) {
            copyOnWrite();
            ((WorkoutProto$StrengthActionPrRecord) this.instance).setHasTrainedOnce(i);
            return this;
        }

        private Builder() {
            super(WorkoutProto$StrengthActionPrRecord.DEFAULT_INSTANCE);
        }
    }

    static {
        WorkoutProto$StrengthActionPrRecord workoutProto$StrengthActionPrRecord = new WorkoutProto$StrengthActionPrRecord();
        DEFAULT_INSTANCE = workoutProto$StrengthActionPrRecord;
        GeneratedMessageLite.registerDefaultInstance(WorkoutProto$StrengthActionPrRecord.class, workoutProto$StrengthActionPrRecord);
    }

    private WorkoutProto$StrengthActionPrRecord() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearActionId() {
        this.actionId_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBestDurationSec() {
        this.bestDurationSec_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBestReps() {
        this.bestReps_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBestWeightKgX100() {
        this.bestWeightKgX100_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHasTrainedOnce() {
        this.hasTrainedOnce_ = 0;
    }

    public static WorkoutProto$StrengthActionPrRecord getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WorkoutProto$StrengthActionPrRecord parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$StrengthActionPrRecord) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$StrengthActionPrRecord parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WorkoutProto$StrengthActionPrRecord) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WorkoutProto$StrengthActionPrRecord> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setActionId(int i) {
        this.actionId_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBestDurationSec(int i) {
        this.bestDurationSec_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBestReps(int i) {
        this.bestReps_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBestWeightKgX100(int i) {
        this.bestWeightKgX100_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHasTrainedOnce(int i) {
        this.hasTrainedOnce_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = uvp.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WorkoutProto$StrengthActionPrRecord();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001\u000b\u0002\u000b\u0003\u000b\u0004\u000b\u0005\u000b", new Object[]{"actionId_", "hasTrainedOnce_", "bestReps_", "bestWeightKgX100_", "bestDurationSec_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WorkoutProto$StrengthActionPrRecord> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WorkoutProto$StrengthActionPrRecord.class) {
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

    @Override // com.heytap.health.protocol.workout.WorkoutProto$StrengthActionPrRecordOrBuilder
    public int getActionId() {
        return this.actionId_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$StrengthActionPrRecordOrBuilder
    public int getBestDurationSec() {
        return this.bestDurationSec_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$StrengthActionPrRecordOrBuilder
    public int getBestReps() {
        return this.bestReps_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$StrengthActionPrRecordOrBuilder
    public int getBestWeightKgX100() {
        return this.bestWeightKgX100_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$StrengthActionPrRecordOrBuilder
    public int getHasTrainedOnce() {
        return this.hasTrainedOnce_;
    }

    public static Builder newBuilder(WorkoutProto$StrengthActionPrRecord workoutProto$StrengthActionPrRecord) {
        return DEFAULT_INSTANCE.createBuilder(workoutProto$StrengthActionPrRecord);
    }

    public static WorkoutProto$StrengthActionPrRecord parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$StrengthActionPrRecord) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$StrengthActionPrRecord parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$StrengthActionPrRecord) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WorkoutProto$StrengthActionPrRecord parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WorkoutProto$StrengthActionPrRecord) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WorkoutProto$StrengthActionPrRecord parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$StrengthActionPrRecord) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WorkoutProto$StrengthActionPrRecord parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WorkoutProto$StrengthActionPrRecord) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WorkoutProto$StrengthActionPrRecord parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$StrengthActionPrRecord) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WorkoutProto$StrengthActionPrRecord parseFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$StrengthActionPrRecord) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$StrengthActionPrRecord parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$StrengthActionPrRecord) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$StrengthActionPrRecord parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WorkoutProto$StrengthActionPrRecord) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WorkoutProto$StrengthActionPrRecord parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$StrengthActionPrRecord) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
