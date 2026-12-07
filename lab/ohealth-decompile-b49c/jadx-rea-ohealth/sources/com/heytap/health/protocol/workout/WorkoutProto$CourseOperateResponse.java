package com.heytap.health.protocol.workout;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.workout.WorkoutProto$CourseSummary;
import com.oplus.aiunit.vision.uvp;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class WorkoutProto$CourseOperateResponse extends GeneratedMessageLite<WorkoutProto$CourseOperateResponse, Builder> implements WorkoutProto$CourseOperateResponseOrBuilder {
    private static final WorkoutProto$CourseOperateResponse DEFAULT_INSTANCE;
    private static volatile Parser<WorkoutProto$CourseOperateResponse> PARSER = null;
    public static final int PROTOCOL_VERSION_FIELD_NUMBER = 1;
    public static final int RESPONSE_FIELD_NUMBER = 3;
    public static final int SUMMARY_FIELD_NUMBER = 2;
    private int bitField0_;
    private int protocolVersion_;
    private int response_;
    private WorkoutProto$CourseSummary summary_;

    public static final class Builder extends GeneratedMessageLite.Builder<WorkoutProto$CourseOperateResponse, Builder> implements WorkoutProto$CourseOperateResponseOrBuilder {
        public Builder clearProtocolVersion() {
            copyOnWrite();
            ((WorkoutProto$CourseOperateResponse) this.instance).clearProtocolVersion();
            return this;
        }

        public Builder clearResponse() {
            copyOnWrite();
            ((WorkoutProto$CourseOperateResponse) this.instance).clearResponse();
            return this;
        }

        public Builder clearSummary() {
            copyOnWrite();
            ((WorkoutProto$CourseOperateResponse) this.instance).clearSummary();
            return this;
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseOperateResponseOrBuilder
        public int getProtocolVersion() {
            return ((WorkoutProto$CourseOperateResponse) this.instance).getProtocolVersion();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseOperateResponseOrBuilder
        public int getResponse() {
            return ((WorkoutProto$CourseOperateResponse) this.instance).getResponse();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseOperateResponseOrBuilder
        public WorkoutProto$CourseSummary getSummary() {
            return ((WorkoutProto$CourseOperateResponse) this.instance).getSummary();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseOperateResponseOrBuilder
        public boolean hasSummary() {
            return ((WorkoutProto$CourseOperateResponse) this.instance).hasSummary();
        }

        public Builder mergeSummary(WorkoutProto$CourseSummary workoutProto$CourseSummary) {
            copyOnWrite();
            ((WorkoutProto$CourseOperateResponse) this.instance).mergeSummary(workoutProto$CourseSummary);
            return this;
        }

        public Builder setProtocolVersion(int i) {
            copyOnWrite();
            ((WorkoutProto$CourseOperateResponse) this.instance).setProtocolVersion(i);
            return this;
        }

        public Builder setResponse(int i) {
            copyOnWrite();
            ((WorkoutProto$CourseOperateResponse) this.instance).setResponse(i);
            return this;
        }

        public Builder setSummary(WorkoutProto$CourseSummary workoutProto$CourseSummary) {
            copyOnWrite();
            ((WorkoutProto$CourseOperateResponse) this.instance).setSummary(workoutProto$CourseSummary);
            return this;
        }

        private Builder() {
            super(WorkoutProto$CourseOperateResponse.DEFAULT_INSTANCE);
        }

        public Builder setSummary(WorkoutProto$CourseSummary.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$CourseOperateResponse) this.instance).setSummary(builder.build());
            return this;
        }
    }

    static {
        WorkoutProto$CourseOperateResponse workoutProto$CourseOperateResponse = new WorkoutProto$CourseOperateResponse();
        DEFAULT_INSTANCE = workoutProto$CourseOperateResponse;
        GeneratedMessageLite.registerDefaultInstance(WorkoutProto$CourseOperateResponse.class, workoutProto$CourseOperateResponse);
    }

    private WorkoutProto$CourseOperateResponse() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearProtocolVersion() {
        this.protocolVersion_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResponse() {
        this.response_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSummary() {
        this.summary_ = null;
        this.bitField0_ &= -2;
    }

    public static WorkoutProto$CourseOperateResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeSummary(WorkoutProto$CourseSummary workoutProto$CourseSummary) {
        workoutProto$CourseSummary.getClass();
        WorkoutProto$CourseSummary workoutProto$CourseSummary2 = this.summary_;
        if (workoutProto$CourseSummary2 == null || workoutProto$CourseSummary2 == WorkoutProto$CourseSummary.getDefaultInstance()) {
            this.summary_ = workoutProto$CourseSummary;
        } else {
            this.summary_ = WorkoutProto$CourseSummary.newBuilder(this.summary_).mergeFrom((WorkoutProto$CourseSummary.Builder) workoutProto$CourseSummary).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WorkoutProto$CourseOperateResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$CourseOperateResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$CourseOperateResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseOperateResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WorkoutProto$CourseOperateResponse> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProtocolVersion(int i) {
        this.protocolVersion_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResponse(int i) {
        this.response_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSummary(WorkoutProto$CourseSummary workoutProto$CourseSummary) {
        workoutProto$CourseSummary.getClass();
        this.summary_ = workoutProto$CourseSummary;
        this.bitField0_ |= 1;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = uvp.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WorkoutProto$CourseOperateResponse();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\u000b", new Object[]{"bitField0_", "protocolVersion_", "summary_", "response_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WorkoutProto$CourseOperateResponse> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WorkoutProto$CourseOperateResponse.class) {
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

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseOperateResponseOrBuilder
    public int getProtocolVersion() {
        return this.protocolVersion_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseOperateResponseOrBuilder
    public int getResponse() {
        return this.response_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseOperateResponseOrBuilder
    public WorkoutProto$CourseSummary getSummary() {
        WorkoutProto$CourseSummary workoutProto$CourseSummary = this.summary_;
        return workoutProto$CourseSummary == null ? WorkoutProto$CourseSummary.getDefaultInstance() : workoutProto$CourseSummary;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseOperateResponseOrBuilder
    public boolean hasSummary() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(WorkoutProto$CourseOperateResponse workoutProto$CourseOperateResponse) {
        return DEFAULT_INSTANCE.createBuilder(workoutProto$CourseOperateResponse);
    }

    public static WorkoutProto$CourseOperateResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$CourseOperateResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$CourseOperateResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseOperateResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WorkoutProto$CourseOperateResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseOperateResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WorkoutProto$CourseOperateResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseOperateResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WorkoutProto$CourseOperateResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseOperateResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WorkoutProto$CourseOperateResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseOperateResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WorkoutProto$CourseOperateResponse parseFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$CourseOperateResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$CourseOperateResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$CourseOperateResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$CourseOperateResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WorkoutProto$CourseOperateResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WorkoutProto$CourseOperateResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$CourseOperateResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
