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
public final class WorkoutProto$CourseInfo extends GeneratedMessageLite<WorkoutProto$CourseInfo, Builder> implements WorkoutProto$CourseInfoOrBuilder {
    private static final WorkoutProto$CourseInfo DEFAULT_INSTANCE;
    private static volatile Parser<WorkoutProto$CourseInfo> PARSER = null;
    public static final int PLAN_ID_FIELD_NUMBER = 1;
    public static final int TRAINING_ID_FIELD_NUMBER = 2;
    private long planId_;
    private long trainingId_;

    public static final class Builder extends GeneratedMessageLite.Builder<WorkoutProto$CourseInfo, Builder> implements WorkoutProto$CourseInfoOrBuilder {
        public Builder clearPlanId() {
            copyOnWrite();
            ((WorkoutProto$CourseInfo) this.instance).clearPlanId();
            return this;
        }

        public Builder clearTrainingId() {
            copyOnWrite();
            ((WorkoutProto$CourseInfo) this.instance).clearTrainingId();
            return this;
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseInfoOrBuilder
        public long getPlanId() {
            return ((WorkoutProto$CourseInfo) this.instance).getPlanId();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseInfoOrBuilder
        public long getTrainingId() {
            return ((WorkoutProto$CourseInfo) this.instance).getTrainingId();
        }

        public Builder setPlanId(long j) {
            copyOnWrite();
            ((WorkoutProto$CourseInfo) this.instance).setPlanId(j);
            return this;
        }

        public Builder setTrainingId(long j) {
            copyOnWrite();
            ((WorkoutProto$CourseInfo) this.instance).setTrainingId(j);
            return this;
        }

        private Builder() {
            super(WorkoutProto$CourseInfo.DEFAULT_INSTANCE);
        }
    }

    static {
        WorkoutProto$CourseInfo workoutProto$CourseInfo = new WorkoutProto$CourseInfo();
        DEFAULT_INSTANCE = workoutProto$CourseInfo;
        GeneratedMessageLite.registerDefaultInstance(WorkoutProto$CourseInfo.class, workoutProto$CourseInfo);
    }

    private WorkoutProto$CourseInfo() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPlanId() {
        this.planId_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTrainingId() {
        this.trainingId_ = 0L;
    }

    public static WorkoutProto$CourseInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WorkoutProto$CourseInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$CourseInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$CourseInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WorkoutProto$CourseInfo> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlanId(long j) {
        this.planId_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTrainingId(long j) {
        this.trainingId_ = j;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = uvp.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WorkoutProto$CourseInfo();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0003\u0002\u0003", new Object[]{"planId_", "trainingId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WorkoutProto$CourseInfo> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WorkoutProto$CourseInfo.class) {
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

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseInfoOrBuilder
    public long getPlanId() {
        return this.planId_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseInfoOrBuilder
    public long getTrainingId() {
        return this.trainingId_;
    }

    public static Builder newBuilder(WorkoutProto$CourseInfo workoutProto$CourseInfo) {
        return DEFAULT_INSTANCE.createBuilder(workoutProto$CourseInfo);
    }

    public static WorkoutProto$CourseInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$CourseInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$CourseInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WorkoutProto$CourseInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WorkoutProto$CourseInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WorkoutProto$CourseInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WorkoutProto$CourseInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WorkoutProto$CourseInfo parseFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$CourseInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$CourseInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$CourseInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$CourseInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WorkoutProto$CourseInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WorkoutProto$CourseInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$CourseInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
