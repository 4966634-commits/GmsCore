package com.heytap.health.protocol.workout;

import com.google.protobuf.AbstractMessageLite;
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
public final class WorkoutProto$CourseSummary extends GeneratedMessageLite<WorkoutProto$CourseSummary, Builder> implements WorkoutProto$CourseSummaryOrBuilder {
    public static final int COURSE_NAME_FIELD_NUMBER = 3;
    private static final WorkoutProto$CourseSummary DEFAULT_INSTANCE;
    private static volatile Parser<WorkoutProto$CourseSummary> PARSER = null;
    public static final int SOURCE_FIELD_NUMBER = 4;
    public static final int UPDATED_AT_FIELD_NUMBER = 2;
    public static final int UUID_FIELD_NUMBER = 1;
    private String courseName_ = "";
    private int source_;
    private int updatedAt_;
    private long uuid_;

    public static final class Builder extends GeneratedMessageLite.Builder<WorkoutProto$CourseSummary, Builder> implements WorkoutProto$CourseSummaryOrBuilder {
        public Builder clearCourseName() {
            copyOnWrite();
            ((WorkoutProto$CourseSummary) this.instance).clearCourseName();
            return this;
        }

        public Builder clearSource() {
            copyOnWrite();
            ((WorkoutProto$CourseSummary) this.instance).clearSource();
            return this;
        }

        public Builder clearUpdatedAt() {
            copyOnWrite();
            ((WorkoutProto$CourseSummary) this.instance).clearUpdatedAt();
            return this;
        }

        public Builder clearUuid() {
            copyOnWrite();
            ((WorkoutProto$CourseSummary) this.instance).clearUuid();
            return this;
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseSummaryOrBuilder
        public String getCourseName() {
            return ((WorkoutProto$CourseSummary) this.instance).getCourseName();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseSummaryOrBuilder
        public ByteString getCourseNameBytes() {
            return ((WorkoutProto$CourseSummary) this.instance).getCourseNameBytes();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseSummaryOrBuilder
        public WorkoutProto$CourseSource getSource() {
            return ((WorkoutProto$CourseSummary) this.instance).getSource();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseSummaryOrBuilder
        public int getSourceValue() {
            return ((WorkoutProto$CourseSummary) this.instance).getSourceValue();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseSummaryOrBuilder
        public int getUpdatedAt() {
            return ((WorkoutProto$CourseSummary) this.instance).getUpdatedAt();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseSummaryOrBuilder
        public long getUuid() {
            return ((WorkoutProto$CourseSummary) this.instance).getUuid();
        }

        public Builder setCourseName(String str) {
            copyOnWrite();
            ((WorkoutProto$CourseSummary) this.instance).setCourseName(str);
            return this;
        }

        public Builder setCourseNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((WorkoutProto$CourseSummary) this.instance).setCourseNameBytes(byteString);
            return this;
        }

        public Builder setSource(WorkoutProto$CourseSource workoutProto$CourseSource) {
            copyOnWrite();
            ((WorkoutProto$CourseSummary) this.instance).setSource(workoutProto$CourseSource);
            return this;
        }

        public Builder setSourceValue(int i) {
            copyOnWrite();
            ((WorkoutProto$CourseSummary) this.instance).setSourceValue(i);
            return this;
        }

        public Builder setUpdatedAt(int i) {
            copyOnWrite();
            ((WorkoutProto$CourseSummary) this.instance).setUpdatedAt(i);
            return this;
        }

        public Builder setUuid(long j) {
            copyOnWrite();
            ((WorkoutProto$CourseSummary) this.instance).setUuid(j);
            return this;
        }

        private Builder() {
            super(WorkoutProto$CourseSummary.DEFAULT_INSTANCE);
        }
    }

    static {
        WorkoutProto$CourseSummary workoutProto$CourseSummary = new WorkoutProto$CourseSummary();
        DEFAULT_INSTANCE = workoutProto$CourseSummary;
        GeneratedMessageLite.registerDefaultInstance(WorkoutProto$CourseSummary.class, workoutProto$CourseSummary);
    }

    private WorkoutProto$CourseSummary() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCourseName() {
        this.courseName_ = getDefaultInstance().getCourseName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSource() {
        this.source_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUpdatedAt() {
        this.updatedAt_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUuid() {
        this.uuid_ = 0L;
    }

    public static WorkoutProto$CourseSummary getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WorkoutProto$CourseSummary parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$CourseSummary) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$CourseSummary parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseSummary) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WorkoutProto$CourseSummary> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCourseName(String str) {
        str.getClass();
        this.courseName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCourseNameBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.courseName_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSource(WorkoutProto$CourseSource workoutProto$CourseSource) {
        this.source_ = workoutProto$CourseSource.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSourceValue(int i) {
        this.source_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUpdatedAt(int i) {
        this.updatedAt_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUuid(long j) {
        this.uuid_ = j;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = uvp.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WorkoutProto$CourseSummary();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0002\u0002\u000b\u0003Ȉ\u0004\f", new Object[]{"uuid_", "updatedAt_", "courseName_", "source_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WorkoutProto$CourseSummary> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WorkoutProto$CourseSummary.class) {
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

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseSummaryOrBuilder
    public String getCourseName() {
        return this.courseName_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseSummaryOrBuilder
    public ByteString getCourseNameBytes() {
        return ByteString.copyFromUtf8(this.courseName_);
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseSummaryOrBuilder
    public WorkoutProto$CourseSource getSource() {
        WorkoutProto$CourseSource workoutProto$CourseSourceForNumber = WorkoutProto$CourseSource.forNumber(this.source_);
        return workoutProto$CourseSourceForNumber == null ? WorkoutProto$CourseSource.UNRECOGNIZED : workoutProto$CourseSourceForNumber;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseSummaryOrBuilder
    public int getSourceValue() {
        return this.source_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseSummaryOrBuilder
    public int getUpdatedAt() {
        return this.updatedAt_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseSummaryOrBuilder
    public long getUuid() {
        return this.uuid_;
    }

    public static Builder newBuilder(WorkoutProto$CourseSummary workoutProto$CourseSummary) {
        return DEFAULT_INSTANCE.createBuilder(workoutProto$CourseSummary);
    }

    public static WorkoutProto$CourseSummary parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$CourseSummary) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$CourseSummary parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseSummary) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WorkoutProto$CourseSummary parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseSummary) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WorkoutProto$CourseSummary parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseSummary) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WorkoutProto$CourseSummary parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseSummary) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WorkoutProto$CourseSummary parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseSummary) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WorkoutProto$CourseSummary parseFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$CourseSummary) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$CourseSummary parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$CourseSummary) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$CourseSummary parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WorkoutProto$CourseSummary) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WorkoutProto$CourseSummary parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$CourseSummary) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
