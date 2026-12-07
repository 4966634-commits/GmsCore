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
public final class WorkoutProto$FitnessReport extends GeneratedMessageLite<WorkoutProto$FitnessReport, Builder> implements WorkoutProto$FitnessReportOrBuilder {
    private static final WorkoutProto$FitnessReport DEFAULT_INSTANCE;
    public static final int FITNESS_REPORT_CALORIE_FIELD_NUMBER = 2;
    public static final int FITNESS_REPORT_HEART_RATE_FIELD_NUMBER = 1;
    private static volatile Parser<WorkoutProto$FitnessReport> PARSER;
    private int fitnessReportCalorie_;
    private int fitnessReportHeartRate_;

    public static final class Builder extends GeneratedMessageLite.Builder<WorkoutProto$FitnessReport, Builder> implements WorkoutProto$FitnessReportOrBuilder {
        public Builder clearFitnessReportCalorie() {
            copyOnWrite();
            ((WorkoutProto$FitnessReport) this.instance).clearFitnessReportCalorie();
            return this;
        }

        public Builder clearFitnessReportHeartRate() {
            copyOnWrite();
            ((WorkoutProto$FitnessReport) this.instance).clearFitnessReportHeartRate();
            return this;
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$FitnessReportOrBuilder
        public int getFitnessReportCalorie() {
            return ((WorkoutProto$FitnessReport) this.instance).getFitnessReportCalorie();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$FitnessReportOrBuilder
        public int getFitnessReportHeartRate() {
            return ((WorkoutProto$FitnessReport) this.instance).getFitnessReportHeartRate();
        }

        public Builder setFitnessReportCalorie(int i) {
            copyOnWrite();
            ((WorkoutProto$FitnessReport) this.instance).setFitnessReportCalorie(i);
            return this;
        }

        public Builder setFitnessReportHeartRate(int i) {
            copyOnWrite();
            ((WorkoutProto$FitnessReport) this.instance).setFitnessReportHeartRate(i);
            return this;
        }

        private Builder() {
            super(WorkoutProto$FitnessReport.DEFAULT_INSTANCE);
        }
    }

    static {
        WorkoutProto$FitnessReport workoutProto$FitnessReport = new WorkoutProto$FitnessReport();
        DEFAULT_INSTANCE = workoutProto$FitnessReport;
        GeneratedMessageLite.registerDefaultInstance(WorkoutProto$FitnessReport.class, workoutProto$FitnessReport);
    }

    private WorkoutProto$FitnessReport() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFitnessReportCalorie() {
        this.fitnessReportCalorie_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFitnessReportHeartRate() {
        this.fitnessReportHeartRate_ = 0;
    }

    public static WorkoutProto$FitnessReport getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WorkoutProto$FitnessReport parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$FitnessReport) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$FitnessReport parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WorkoutProto$FitnessReport) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WorkoutProto$FitnessReport> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFitnessReportCalorie(int i) {
        this.fitnessReportCalorie_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFitnessReportHeartRate(int i) {
        this.fitnessReportHeartRate_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = uvp.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WorkoutProto$FitnessReport();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u000b", new Object[]{"fitnessReportHeartRate_", "fitnessReportCalorie_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WorkoutProto$FitnessReport> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WorkoutProto$FitnessReport.class) {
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

    @Override // com.heytap.health.protocol.workout.WorkoutProto$FitnessReportOrBuilder
    public int getFitnessReportCalorie() {
        return this.fitnessReportCalorie_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$FitnessReportOrBuilder
    public int getFitnessReportHeartRate() {
        return this.fitnessReportHeartRate_;
    }

    public static Builder newBuilder(WorkoutProto$FitnessReport workoutProto$FitnessReport) {
        return DEFAULT_INSTANCE.createBuilder(workoutProto$FitnessReport);
    }

    public static WorkoutProto$FitnessReport parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$FitnessReport) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$FitnessReport parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$FitnessReport) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WorkoutProto$FitnessReport parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WorkoutProto$FitnessReport) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WorkoutProto$FitnessReport parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$FitnessReport) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WorkoutProto$FitnessReport parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WorkoutProto$FitnessReport) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WorkoutProto$FitnessReport parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$FitnessReport) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WorkoutProto$FitnessReport parseFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$FitnessReport) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$FitnessReport parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$FitnessReport) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$FitnessReport parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WorkoutProto$FitnessReport) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WorkoutProto$FitnessReport parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$FitnessReport) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
