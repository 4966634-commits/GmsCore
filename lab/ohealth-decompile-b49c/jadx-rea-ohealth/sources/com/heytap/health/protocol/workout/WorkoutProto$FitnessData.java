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
public final class WorkoutProto$FitnessData extends GeneratedMessageLite<WorkoutProto$FitnessData, Builder> implements WorkoutProto$FitnessDataOrBuilder {
    private static final WorkoutProto$FitnessData DEFAULT_INSTANCE;
    public static final int FITNESS_NOTIFY_CALORIE_FIELD_NUMBER = 2;
    public static final int FITNESS_NOTIFY_HEART_RATE_FIELD_NUMBER = 1;
    private static volatile Parser<WorkoutProto$FitnessData> PARSER;
    private int fitnessNotifyCalorie_;
    private int fitnessNotifyHeartRate_;

    public static final class Builder extends GeneratedMessageLite.Builder<WorkoutProto$FitnessData, Builder> implements WorkoutProto$FitnessDataOrBuilder {
        public Builder clearFitnessNotifyCalorie() {
            copyOnWrite();
            ((WorkoutProto$FitnessData) this.instance).clearFitnessNotifyCalorie();
            return this;
        }

        public Builder clearFitnessNotifyHeartRate() {
            copyOnWrite();
            ((WorkoutProto$FitnessData) this.instance).clearFitnessNotifyHeartRate();
            return this;
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$FitnessDataOrBuilder
        public int getFitnessNotifyCalorie() {
            return ((WorkoutProto$FitnessData) this.instance).getFitnessNotifyCalorie();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$FitnessDataOrBuilder
        public int getFitnessNotifyHeartRate() {
            return ((WorkoutProto$FitnessData) this.instance).getFitnessNotifyHeartRate();
        }

        public Builder setFitnessNotifyCalorie(int i) {
            copyOnWrite();
            ((WorkoutProto$FitnessData) this.instance).setFitnessNotifyCalorie(i);
            return this;
        }

        public Builder setFitnessNotifyHeartRate(int i) {
            copyOnWrite();
            ((WorkoutProto$FitnessData) this.instance).setFitnessNotifyHeartRate(i);
            return this;
        }

        private Builder() {
            super(WorkoutProto$FitnessData.DEFAULT_INSTANCE);
        }
    }

    static {
        WorkoutProto$FitnessData workoutProto$FitnessData = new WorkoutProto$FitnessData();
        DEFAULT_INSTANCE = workoutProto$FitnessData;
        GeneratedMessageLite.registerDefaultInstance(WorkoutProto$FitnessData.class, workoutProto$FitnessData);
    }

    private WorkoutProto$FitnessData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFitnessNotifyCalorie() {
        this.fitnessNotifyCalorie_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFitnessNotifyHeartRate() {
        this.fitnessNotifyHeartRate_ = 0;
    }

    public static WorkoutProto$FitnessData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WorkoutProto$FitnessData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$FitnessData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$FitnessData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WorkoutProto$FitnessData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WorkoutProto$FitnessData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFitnessNotifyCalorie(int i) {
        this.fitnessNotifyCalorie_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFitnessNotifyHeartRate(int i) {
        this.fitnessNotifyHeartRate_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = uvp.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WorkoutProto$FitnessData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u000b", new Object[]{"fitnessNotifyHeartRate_", "fitnessNotifyCalorie_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WorkoutProto$FitnessData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WorkoutProto$FitnessData.class) {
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

    @Override // com.heytap.health.protocol.workout.WorkoutProto$FitnessDataOrBuilder
    public int getFitnessNotifyCalorie() {
        return this.fitnessNotifyCalorie_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$FitnessDataOrBuilder
    public int getFitnessNotifyHeartRate() {
        return this.fitnessNotifyHeartRate_;
    }

    public static Builder newBuilder(WorkoutProto$FitnessData workoutProto$FitnessData) {
        return DEFAULT_INSTANCE.createBuilder(workoutProto$FitnessData);
    }

    public static WorkoutProto$FitnessData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$FitnessData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$FitnessData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$FitnessData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WorkoutProto$FitnessData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WorkoutProto$FitnessData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WorkoutProto$FitnessData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$FitnessData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WorkoutProto$FitnessData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WorkoutProto$FitnessData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WorkoutProto$FitnessData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$FitnessData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WorkoutProto$FitnessData parseFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$FitnessData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$FitnessData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$FitnessData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$FitnessData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WorkoutProto$FitnessData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WorkoutProto$FitnessData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$FitnessData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
