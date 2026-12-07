package com.heytap.health.protocol.workout;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.workout.WorkoutProto$WeightInfo;
import com.oplus.aiunit.vision.uvp;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class WorkoutProto$CourseAction extends GeneratedMessageLite<WorkoutProto$CourseAction, Builder> implements WorkoutProto$CourseActionOrBuilder {
    public static final int ACTION_ID_FIELD_NUMBER = 1;
    private static final WorkoutProto$CourseAction DEFAULT_INSTANCE;
    public static final int DURATION_SECONDS_FIELD_NUMBER = 2;
    private static volatile Parser<WorkoutProto$CourseAction> PARSER = null;
    public static final int REPETITION_COUNT_FIELD_NUMBER = 3;
    public static final int REST_DUR_FIELD_NUMBER = 5;
    public static final int WEIGHT_INFO_FIELD_NUMBER = 4;
    private int actionId_;
    private int bitField0_;
    private int quantityCase_ = 0;
    private Object quantity_;
    private int restDur_;
    private WorkoutProto$WeightInfo weightInfo_;

    public static final class Builder extends GeneratedMessageLite.Builder<WorkoutProto$CourseAction, Builder> implements WorkoutProto$CourseActionOrBuilder {
        public Builder clearActionId() {
            copyOnWrite();
            ((WorkoutProto$CourseAction) this.instance).clearActionId();
            return this;
        }

        public Builder clearDurationSeconds() {
            copyOnWrite();
            ((WorkoutProto$CourseAction) this.instance).clearDurationSeconds();
            return this;
        }

        public Builder clearQuantity() {
            copyOnWrite();
            ((WorkoutProto$CourseAction) this.instance).clearQuantity();
            return this;
        }

        public Builder clearRepetitionCount() {
            copyOnWrite();
            ((WorkoutProto$CourseAction) this.instance).clearRepetitionCount();
            return this;
        }

        public Builder clearRestDur() {
            copyOnWrite();
            ((WorkoutProto$CourseAction) this.instance).clearRestDur();
            return this;
        }

        public Builder clearWeightInfo() {
            copyOnWrite();
            ((WorkoutProto$CourseAction) this.instance).clearWeightInfo();
            return this;
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseActionOrBuilder
        public int getActionId() {
            return ((WorkoutProto$CourseAction) this.instance).getActionId();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseActionOrBuilder
        public int getDurationSeconds() {
            return ((WorkoutProto$CourseAction) this.instance).getDurationSeconds();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseActionOrBuilder
        public QuantityCase getQuantityCase() {
            return ((WorkoutProto$CourseAction) this.instance).getQuantityCase();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseActionOrBuilder
        public int getRepetitionCount() {
            return ((WorkoutProto$CourseAction) this.instance).getRepetitionCount();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseActionOrBuilder
        public int getRestDur() {
            return ((WorkoutProto$CourseAction) this.instance).getRestDur();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseActionOrBuilder
        public WorkoutProto$WeightInfo getWeightInfo() {
            return ((WorkoutProto$CourseAction) this.instance).getWeightInfo();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseActionOrBuilder
        public boolean hasDurationSeconds() {
            return ((WorkoutProto$CourseAction) this.instance).hasDurationSeconds();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseActionOrBuilder
        public boolean hasRepetitionCount() {
            return ((WorkoutProto$CourseAction) this.instance).hasRepetitionCount();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseActionOrBuilder
        public boolean hasWeightInfo() {
            return ((WorkoutProto$CourseAction) this.instance).hasWeightInfo();
        }

        public Builder mergeWeightInfo(WorkoutProto$WeightInfo workoutProto$WeightInfo) {
            copyOnWrite();
            ((WorkoutProto$CourseAction) this.instance).mergeWeightInfo(workoutProto$WeightInfo);
            return this;
        }

        public Builder setActionId(int i) {
            copyOnWrite();
            ((WorkoutProto$CourseAction) this.instance).setActionId(i);
            return this;
        }

        public Builder setDurationSeconds(int i) {
            copyOnWrite();
            ((WorkoutProto$CourseAction) this.instance).setDurationSeconds(i);
            return this;
        }

        public Builder setRepetitionCount(int i) {
            copyOnWrite();
            ((WorkoutProto$CourseAction) this.instance).setRepetitionCount(i);
            return this;
        }

        public Builder setRestDur(int i) {
            copyOnWrite();
            ((WorkoutProto$CourseAction) this.instance).setRestDur(i);
            return this;
        }

        public Builder setWeightInfo(WorkoutProto$WeightInfo workoutProto$WeightInfo) {
            copyOnWrite();
            ((WorkoutProto$CourseAction) this.instance).setWeightInfo(workoutProto$WeightInfo);
            return this;
        }

        private Builder() {
            super(WorkoutProto$CourseAction.DEFAULT_INSTANCE);
        }

        public Builder setWeightInfo(WorkoutProto$WeightInfo.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$CourseAction) this.instance).setWeightInfo(builder.build());
            return this;
        }
    }

    public enum QuantityCase {
        DURATION_SECONDS(2),
        REPETITION_COUNT(3),
        QUANTITY_NOT_SET(0);

        private final int value;

        QuantityCase(int i) {
            this.value = i;
        }

        public static QuantityCase forNumber(int i) {
            if (i == 0) {
                return QUANTITY_NOT_SET;
            }
            if (i == 2) {
                return DURATION_SECONDS;
            }
            if (i != 3) {
                return null;
            }
            return REPETITION_COUNT;
        }

        public int getNumber() {
            return this.value;
        }

        @Deprecated
        public static QuantityCase valueOf(int i) {
            return forNumber(i);
        }
    }

    static {
        WorkoutProto$CourseAction workoutProto$CourseAction = new WorkoutProto$CourseAction();
        DEFAULT_INSTANCE = workoutProto$CourseAction;
        GeneratedMessageLite.registerDefaultInstance(WorkoutProto$CourseAction.class, workoutProto$CourseAction);
    }

    private WorkoutProto$CourseAction() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearActionId() {
        this.actionId_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDurationSeconds() {
        if (this.quantityCase_ == 2) {
            this.quantityCase_ = 0;
            this.quantity_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearQuantity() {
        this.quantityCase_ = 0;
        this.quantity_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRepetitionCount() {
        if (this.quantityCase_ == 3) {
            this.quantityCase_ = 0;
            this.quantity_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRestDur() {
        this.restDur_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearWeightInfo() {
        this.weightInfo_ = null;
        this.bitField0_ &= -2;
    }

    public static WorkoutProto$CourseAction getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeWeightInfo(WorkoutProto$WeightInfo workoutProto$WeightInfo) {
        workoutProto$WeightInfo.getClass();
        WorkoutProto$WeightInfo workoutProto$WeightInfo2 = this.weightInfo_;
        if (workoutProto$WeightInfo2 == null || workoutProto$WeightInfo2 == WorkoutProto$WeightInfo.getDefaultInstance()) {
            this.weightInfo_ = workoutProto$WeightInfo;
        } else {
            this.weightInfo_ = WorkoutProto$WeightInfo.newBuilder(this.weightInfo_).mergeFrom((WorkoutProto$WeightInfo.Builder) workoutProto$WeightInfo).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WorkoutProto$CourseAction parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$CourseAction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$CourseAction parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WorkoutProto$CourseAction> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setActionId(int i) {
        this.actionId_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDurationSeconds(int i) {
        this.quantityCase_ = 2;
        this.quantity_ = Integer.valueOf(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRepetitionCount(int i) {
        this.quantityCase_ = 3;
        this.quantity_ = Integer.valueOf(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRestDur(int i) {
        this.restDur_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWeightInfo(WorkoutProto$WeightInfo workoutProto$WeightInfo) {
        workoutProto$WeightInfo.getClass();
        this.weightInfo_ = workoutProto$WeightInfo;
        this.bitField0_ |= 1;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = uvp.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WorkoutProto$CourseAction();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001\u000b\u0002>\u0000\u0003>\u0000\u0004ဉ\u0000\u0005\u000b", new Object[]{"quantity_", "quantityCase_", "bitField0_", "actionId_", "weightInfo_", "restDur_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WorkoutProto$CourseAction> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WorkoutProto$CourseAction.class) {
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

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseActionOrBuilder
    public int getActionId() {
        return this.actionId_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseActionOrBuilder
    public int getDurationSeconds() {
        if (this.quantityCase_ == 2) {
            return ((Integer) this.quantity_).intValue();
        }
        return 0;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseActionOrBuilder
    public QuantityCase getQuantityCase() {
        return QuantityCase.forNumber(this.quantityCase_);
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseActionOrBuilder
    public int getRepetitionCount() {
        if (this.quantityCase_ == 3) {
            return ((Integer) this.quantity_).intValue();
        }
        return 0;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseActionOrBuilder
    public int getRestDur() {
        return this.restDur_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseActionOrBuilder
    public WorkoutProto$WeightInfo getWeightInfo() {
        WorkoutProto$WeightInfo workoutProto$WeightInfo = this.weightInfo_;
        return workoutProto$WeightInfo == null ? WorkoutProto$WeightInfo.getDefaultInstance() : workoutProto$WeightInfo;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseActionOrBuilder
    public boolean hasDurationSeconds() {
        return this.quantityCase_ == 2;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseActionOrBuilder
    public boolean hasRepetitionCount() {
        return this.quantityCase_ == 3;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseActionOrBuilder
    public boolean hasWeightInfo() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(WorkoutProto$CourseAction workoutProto$CourseAction) {
        return DEFAULT_INSTANCE.createBuilder(workoutProto$CourseAction);
    }

    public static WorkoutProto$CourseAction parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$CourseAction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$CourseAction parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WorkoutProto$CourseAction parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WorkoutProto$CourseAction parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WorkoutProto$CourseAction parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WorkoutProto$CourseAction parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WorkoutProto$CourseAction parseFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$CourseAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$CourseAction parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$CourseAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$CourseAction parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WorkoutProto$CourseAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WorkoutProto$CourseAction parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$CourseAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
