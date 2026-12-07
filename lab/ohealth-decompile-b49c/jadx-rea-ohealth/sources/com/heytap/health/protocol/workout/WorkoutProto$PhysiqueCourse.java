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
public final class WorkoutProto$PhysiqueCourse extends GeneratedMessageLite<WorkoutProto$PhysiqueCourse, Builder> implements WorkoutProto$PhysiqueCourseOrBuilder {
    public static final int COURSEID_FIELD_NUMBER = 1;
    public static final int COURSENAME_FIELD_NUMBER = 2;
    private static final WorkoutProto$PhysiqueCourse DEFAULT_INSTANCE;
    public static final int GOALTYPE_FIELD_NUMBER = 4;
    public static final int GOALVALUE_FIELD_NUMBER = 5;
    private static volatile Parser<WorkoutProto$PhysiqueCourse> PARSER = null;
    public static final int SPORTTYPE_FIELD_NUMBER = 3;
    public static final int TRAINID_FIELD_NUMBER = 6;
    private int goalType_;
    private int goalValue_;
    private int sportType_;
    private String courseId_ = "";
    private String courseName_ = "";
    private String trainId_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<WorkoutProto$PhysiqueCourse, Builder> implements WorkoutProto$PhysiqueCourseOrBuilder {
        public Builder clearCourseId() {
            copyOnWrite();
            ((WorkoutProto$PhysiqueCourse) this.instance).clearCourseId();
            return this;
        }

        public Builder clearCourseName() {
            copyOnWrite();
            ((WorkoutProto$PhysiqueCourse) this.instance).clearCourseName();
            return this;
        }

        public Builder clearGoalType() {
            copyOnWrite();
            ((WorkoutProto$PhysiqueCourse) this.instance).clearGoalType();
            return this;
        }

        public Builder clearGoalValue() {
            copyOnWrite();
            ((WorkoutProto$PhysiqueCourse) this.instance).clearGoalValue();
            return this;
        }

        public Builder clearSportType() {
            copyOnWrite();
            ((WorkoutProto$PhysiqueCourse) this.instance).clearSportType();
            return this;
        }

        public Builder clearTrainId() {
            copyOnWrite();
            ((WorkoutProto$PhysiqueCourse) this.instance).clearTrainId();
            return this;
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueCourseOrBuilder
        public String getCourseId() {
            return ((WorkoutProto$PhysiqueCourse) this.instance).getCourseId();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueCourseOrBuilder
        public ByteString getCourseIdBytes() {
            return ((WorkoutProto$PhysiqueCourse) this.instance).getCourseIdBytes();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueCourseOrBuilder
        public String getCourseName() {
            return ((WorkoutProto$PhysiqueCourse) this.instance).getCourseName();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueCourseOrBuilder
        public ByteString getCourseNameBytes() {
            return ((WorkoutProto$PhysiqueCourse) this.instance).getCourseNameBytes();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueCourseOrBuilder
        public int getGoalType() {
            return ((WorkoutProto$PhysiqueCourse) this.instance).getGoalType();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueCourseOrBuilder
        public int getGoalValue() {
            return ((WorkoutProto$PhysiqueCourse) this.instance).getGoalValue();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueCourseOrBuilder
        public int getSportType() {
            return ((WorkoutProto$PhysiqueCourse) this.instance).getSportType();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueCourseOrBuilder
        public String getTrainId() {
            return ((WorkoutProto$PhysiqueCourse) this.instance).getTrainId();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueCourseOrBuilder
        public ByteString getTrainIdBytes() {
            return ((WorkoutProto$PhysiqueCourse) this.instance).getTrainIdBytes();
        }

        public Builder setCourseId(String str) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueCourse) this.instance).setCourseId(str);
            return this;
        }

        public Builder setCourseIdBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((WorkoutProto$PhysiqueCourse) this.instance).setCourseIdBytes(byteString);
            return this;
        }

        public Builder setCourseName(String str) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueCourse) this.instance).setCourseName(str);
            return this;
        }

        public Builder setCourseNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((WorkoutProto$PhysiqueCourse) this.instance).setCourseNameBytes(byteString);
            return this;
        }

        public Builder setGoalType(int i) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueCourse) this.instance).setGoalType(i);
            return this;
        }

        public Builder setGoalValue(int i) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueCourse) this.instance).setGoalValue(i);
            return this;
        }

        public Builder setSportType(int i) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueCourse) this.instance).setSportType(i);
            return this;
        }

        public Builder setTrainId(String str) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueCourse) this.instance).setTrainId(str);
            return this;
        }

        public Builder setTrainIdBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((WorkoutProto$PhysiqueCourse) this.instance).setTrainIdBytes(byteString);
            return this;
        }

        private Builder() {
            super(WorkoutProto$PhysiqueCourse.DEFAULT_INSTANCE);
        }
    }

    static {
        WorkoutProto$PhysiqueCourse workoutProto$PhysiqueCourse = new WorkoutProto$PhysiqueCourse();
        DEFAULT_INSTANCE = workoutProto$PhysiqueCourse;
        GeneratedMessageLite.registerDefaultInstance(WorkoutProto$PhysiqueCourse.class, workoutProto$PhysiqueCourse);
    }

    private WorkoutProto$PhysiqueCourse() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCourseId() {
        this.courseId_ = getDefaultInstance().getCourseId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCourseName() {
        this.courseName_ = getDefaultInstance().getCourseName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearGoalType() {
        this.goalType_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearGoalValue() {
        this.goalValue_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSportType() {
        this.sportType_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTrainId() {
        this.trainId_ = getDefaultInstance().getTrainId();
    }

    public static WorkoutProto$PhysiqueCourse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WorkoutProto$PhysiqueCourse parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$PhysiqueCourse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$PhysiqueCourse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WorkoutProto$PhysiqueCourse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WorkoutProto$PhysiqueCourse> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCourseId(String str) {
        str.getClass();
        this.courseId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCourseIdBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.courseId_ = byteString.toStringUtf8();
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
    public void setGoalType(int i) {
        this.goalType_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGoalValue(int i) {
        this.goalValue_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSportType(int i) {
        this.sportType_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTrainId(String str) {
        str.getClass();
        this.trainId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTrainIdBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.trainId_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = uvp.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WorkoutProto$PhysiqueCourse();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u000b\u0004\u000b\u0005\u000b\u0006Ȉ", new Object[]{"courseId_", "courseName_", "sportType_", "goalType_", "goalValue_", "trainId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WorkoutProto$PhysiqueCourse> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WorkoutProto$PhysiqueCourse.class) {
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

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueCourseOrBuilder
    public String getCourseId() {
        return this.courseId_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueCourseOrBuilder
    public ByteString getCourseIdBytes() {
        return ByteString.copyFromUtf8(this.courseId_);
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueCourseOrBuilder
    public String getCourseName() {
        return this.courseName_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueCourseOrBuilder
    public ByteString getCourseNameBytes() {
        return ByteString.copyFromUtf8(this.courseName_);
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueCourseOrBuilder
    public int getGoalType() {
        return this.goalType_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueCourseOrBuilder
    public int getGoalValue() {
        return this.goalValue_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueCourseOrBuilder
    public int getSportType() {
        return this.sportType_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueCourseOrBuilder
    public String getTrainId() {
        return this.trainId_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueCourseOrBuilder
    public ByteString getTrainIdBytes() {
        return ByteString.copyFromUtf8(this.trainId_);
    }

    public static Builder newBuilder(WorkoutProto$PhysiqueCourse workoutProto$PhysiqueCourse) {
        return DEFAULT_INSTANCE.createBuilder(workoutProto$PhysiqueCourse);
    }

    public static WorkoutProto$PhysiqueCourse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$PhysiqueCourse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$PhysiqueCourse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$PhysiqueCourse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WorkoutProto$PhysiqueCourse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WorkoutProto$PhysiqueCourse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WorkoutProto$PhysiqueCourse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$PhysiqueCourse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WorkoutProto$PhysiqueCourse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WorkoutProto$PhysiqueCourse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WorkoutProto$PhysiqueCourse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$PhysiqueCourse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WorkoutProto$PhysiqueCourse parseFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$PhysiqueCourse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$PhysiqueCourse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$PhysiqueCourse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$PhysiqueCourse parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WorkoutProto$PhysiqueCourse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WorkoutProto$PhysiqueCourse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$PhysiqueCourse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
