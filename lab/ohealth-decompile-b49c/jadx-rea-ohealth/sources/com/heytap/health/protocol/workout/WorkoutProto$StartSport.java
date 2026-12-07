package com.heytap.health.protocol.workout;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.workout.WorkoutProto$CourseInfo;
import com.heytap.health.protocol.workout.WorkoutProto$sportStrength;
import com.oplus.aiunit.vision.uvp;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class WorkoutProto$StartSport extends GeneratedMessageLite<WorkoutProto$StartSport, Builder> implements WorkoutProto$StartSportOrBuilder {
    public static final int COURSE_FIELD_NUMBER = 6;
    private static final WorkoutProto$StartSport DEFAULT_INSTANCE;
    public static final int GOALTYPE_FIELD_NUMBER = 3;
    public static final int GOALVALUE_FIELD_NUMBER = 4;
    public static final int IS_FATMAX_FIELD_NUMBER = 8;
    private static volatile Parser<WorkoutProto$StartSport> PARSER = null;
    public static final int SPORTTYPE_FIELD_NUMBER = 2;
    public static final int STRENGTHCOURSEID_FIELD_NUMBER = 7;
    public static final int STRENGTH_FIELD_NUMBER = 5;
    public static final int TIME_FIELD_NUMBER = 1;
    private int bitField0_;
    private WorkoutProto$CourseInfo course_;
    private int goalType_;
    private int goalValue_;
    private int isFatmax_;
    private int sportType_;
    private long strengthCourseId_;
    private WorkoutProto$sportStrength strength_;
    private int time_;

    public static final class Builder extends GeneratedMessageLite.Builder<WorkoutProto$StartSport, Builder> implements WorkoutProto$StartSportOrBuilder {
        public Builder clearCourse() {
            copyOnWrite();
            ((WorkoutProto$StartSport) this.instance).clearCourse();
            return this;
        }

        public Builder clearGoalType() {
            copyOnWrite();
            ((WorkoutProto$StartSport) this.instance).clearGoalType();
            return this;
        }

        public Builder clearGoalValue() {
            copyOnWrite();
            ((WorkoutProto$StartSport) this.instance).clearGoalValue();
            return this;
        }

        public Builder clearIsFatmax() {
            copyOnWrite();
            ((WorkoutProto$StartSport) this.instance).clearIsFatmax();
            return this;
        }

        public Builder clearSportType() {
            copyOnWrite();
            ((WorkoutProto$StartSport) this.instance).clearSportType();
            return this;
        }

        public Builder clearStrength() {
            copyOnWrite();
            ((WorkoutProto$StartSport) this.instance).clearStrength();
            return this;
        }

        public Builder clearStrengthCourseId() {
            copyOnWrite();
            ((WorkoutProto$StartSport) this.instance).clearStrengthCourseId();
            return this;
        }

        public Builder clearTime() {
            copyOnWrite();
            ((WorkoutProto$StartSport) this.instance).clearTime();
            return this;
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$StartSportOrBuilder
        public WorkoutProto$CourseInfo getCourse() {
            return ((WorkoutProto$StartSport) this.instance).getCourse();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$StartSportOrBuilder
        public int getGoalType() {
            return ((WorkoutProto$StartSport) this.instance).getGoalType();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$StartSportOrBuilder
        public int getGoalValue() {
            return ((WorkoutProto$StartSport) this.instance).getGoalValue();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$StartSportOrBuilder
        public WorkoutProto$PHONE_FATMAX getIsFatmax() {
            return ((WorkoutProto$StartSport) this.instance).getIsFatmax();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$StartSportOrBuilder
        public int getIsFatmaxValue() {
            return ((WorkoutProto$StartSport) this.instance).getIsFatmaxValue();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$StartSportOrBuilder
        public int getSportType() {
            return ((WorkoutProto$StartSport) this.instance).getSportType();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$StartSportOrBuilder
        public WorkoutProto$sportStrength getStrength() {
            return ((WorkoutProto$StartSport) this.instance).getStrength();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$StartSportOrBuilder
        public long getStrengthCourseId() {
            return ((WorkoutProto$StartSport) this.instance).getStrengthCourseId();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$StartSportOrBuilder
        public int getTime() {
            return ((WorkoutProto$StartSport) this.instance).getTime();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$StartSportOrBuilder
        public boolean hasCourse() {
            return ((WorkoutProto$StartSport) this.instance).hasCourse();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$StartSportOrBuilder
        public boolean hasIsFatmax() {
            return ((WorkoutProto$StartSport) this.instance).hasIsFatmax();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$StartSportOrBuilder
        public boolean hasStrength() {
            return ((WorkoutProto$StartSport) this.instance).hasStrength();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$StartSportOrBuilder
        public boolean hasStrengthCourseId() {
            return ((WorkoutProto$StartSport) this.instance).hasStrengthCourseId();
        }

        public Builder mergeCourse(WorkoutProto$CourseInfo workoutProto$CourseInfo) {
            copyOnWrite();
            ((WorkoutProto$StartSport) this.instance).mergeCourse(workoutProto$CourseInfo);
            return this;
        }

        public Builder mergeStrength(WorkoutProto$sportStrength workoutProto$sportStrength) {
            copyOnWrite();
            ((WorkoutProto$StartSport) this.instance).mergeStrength(workoutProto$sportStrength);
            return this;
        }

        public Builder setCourse(WorkoutProto$CourseInfo workoutProto$CourseInfo) {
            copyOnWrite();
            ((WorkoutProto$StartSport) this.instance).setCourse(workoutProto$CourseInfo);
            return this;
        }

        public Builder setGoalType(int i) {
            copyOnWrite();
            ((WorkoutProto$StartSport) this.instance).setGoalType(i);
            return this;
        }

        public Builder setGoalValue(int i) {
            copyOnWrite();
            ((WorkoutProto$StartSport) this.instance).setGoalValue(i);
            return this;
        }

        public Builder setIsFatmax(WorkoutProto$PHONE_FATMAX workoutProto$PHONE_FATMAX) {
            copyOnWrite();
            ((WorkoutProto$StartSport) this.instance).setIsFatmax(workoutProto$PHONE_FATMAX);
            return this;
        }

        public Builder setIsFatmaxValue(int i) {
            copyOnWrite();
            ((WorkoutProto$StartSport) this.instance).setIsFatmaxValue(i);
            return this;
        }

        public Builder setSportType(int i) {
            copyOnWrite();
            ((WorkoutProto$StartSport) this.instance).setSportType(i);
            return this;
        }

        public Builder setStrength(WorkoutProto$sportStrength workoutProto$sportStrength) {
            copyOnWrite();
            ((WorkoutProto$StartSport) this.instance).setStrength(workoutProto$sportStrength);
            return this;
        }

        public Builder setStrengthCourseId(long j) {
            copyOnWrite();
            ((WorkoutProto$StartSport) this.instance).setStrengthCourseId(j);
            return this;
        }

        public Builder setTime(int i) {
            copyOnWrite();
            ((WorkoutProto$StartSport) this.instance).setTime(i);
            return this;
        }

        private Builder() {
            super(WorkoutProto$StartSport.DEFAULT_INSTANCE);
        }

        public Builder setCourse(WorkoutProto$CourseInfo.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$StartSport) this.instance).setCourse(builder.build());
            return this;
        }

        public Builder setStrength(WorkoutProto$sportStrength.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$StartSport) this.instance).setStrength(builder.build());
            return this;
        }
    }

    static {
        WorkoutProto$StartSport workoutProto$StartSport = new WorkoutProto$StartSport();
        DEFAULT_INSTANCE = workoutProto$StartSport;
        GeneratedMessageLite.registerDefaultInstance(WorkoutProto$StartSport.class, workoutProto$StartSport);
    }

    private WorkoutProto$StartSport() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCourse() {
        this.course_ = null;
        this.bitField0_ &= -3;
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
    public void clearIsFatmax() {
        this.bitField0_ &= -9;
        this.isFatmax_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSportType() {
        this.sportType_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStrength() {
        this.strength_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStrengthCourseId() {
        this.bitField0_ &= -5;
        this.strengthCourseId_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTime() {
        this.time_ = 0;
    }

    public static WorkoutProto$StartSport getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeCourse(WorkoutProto$CourseInfo workoutProto$CourseInfo) {
        workoutProto$CourseInfo.getClass();
        WorkoutProto$CourseInfo workoutProto$CourseInfo2 = this.course_;
        if (workoutProto$CourseInfo2 == null || workoutProto$CourseInfo2 == WorkoutProto$CourseInfo.getDefaultInstance()) {
            this.course_ = workoutProto$CourseInfo;
        } else {
            this.course_ = WorkoutProto$CourseInfo.newBuilder(this.course_).mergeFrom((WorkoutProto$CourseInfo.Builder) workoutProto$CourseInfo).buildPartial();
        }
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeStrength(WorkoutProto$sportStrength workoutProto$sportStrength) {
        workoutProto$sportStrength.getClass();
        WorkoutProto$sportStrength workoutProto$sportStrength2 = this.strength_;
        if (workoutProto$sportStrength2 == null || workoutProto$sportStrength2 == WorkoutProto$sportStrength.getDefaultInstance()) {
            this.strength_ = workoutProto$sportStrength;
        } else {
            this.strength_ = WorkoutProto$sportStrength.newBuilder(this.strength_).mergeFrom((WorkoutProto$sportStrength.Builder) workoutProto$sportStrength).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WorkoutProto$StartSport parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$StartSport) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$StartSport parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WorkoutProto$StartSport) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WorkoutProto$StartSport> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCourse(WorkoutProto$CourseInfo workoutProto$CourseInfo) {
        workoutProto$CourseInfo.getClass();
        this.course_ = workoutProto$CourseInfo;
        this.bitField0_ |= 2;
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
    public void setIsFatmax(WorkoutProto$PHONE_FATMAX workoutProto$PHONE_FATMAX) {
        this.isFatmax_ = workoutProto$PHONE_FATMAX.getNumber();
        this.bitField0_ |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIsFatmaxValue(int i) {
        this.bitField0_ |= 8;
        this.isFatmax_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSportType(int i) {
        this.sportType_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStrength(WorkoutProto$sportStrength workoutProto$sportStrength) {
        workoutProto$sportStrength.getClass();
        this.strength_ = workoutProto$sportStrength;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStrengthCourseId(long j) {
        this.bitField0_ |= 4;
        this.strengthCourseId_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTime(int i) {
        this.time_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = uvp.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WorkoutProto$StartSport();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001\u000b\u0002\u000b\u0003\u000b\u0004\u000b\u0005ဉ\u0000\u0006ဉ\u0001\u0007ဃ\u0002\bဌ\u0003", new Object[]{"bitField0_", "time_", "sportType_", "goalType_", "goalValue_", "strength_", "course_", "strengthCourseId_", "isFatmax_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WorkoutProto$StartSport> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WorkoutProto$StartSport.class) {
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

    @Override // com.heytap.health.protocol.workout.WorkoutProto$StartSportOrBuilder
    public WorkoutProto$CourseInfo getCourse() {
        WorkoutProto$CourseInfo workoutProto$CourseInfo = this.course_;
        return workoutProto$CourseInfo == null ? WorkoutProto$CourseInfo.getDefaultInstance() : workoutProto$CourseInfo;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$StartSportOrBuilder
    public int getGoalType() {
        return this.goalType_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$StartSportOrBuilder
    public int getGoalValue() {
        return this.goalValue_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$StartSportOrBuilder
    public WorkoutProto$PHONE_FATMAX getIsFatmax() {
        WorkoutProto$PHONE_FATMAX workoutProto$PHONE_FATMAXForNumber = WorkoutProto$PHONE_FATMAX.forNumber(this.isFatmax_);
        return workoutProto$PHONE_FATMAXForNumber == null ? WorkoutProto$PHONE_FATMAX.UNRECOGNIZED : workoutProto$PHONE_FATMAXForNumber;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$StartSportOrBuilder
    public int getIsFatmaxValue() {
        return this.isFatmax_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$StartSportOrBuilder
    public int getSportType() {
        return this.sportType_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$StartSportOrBuilder
    public WorkoutProto$sportStrength getStrength() {
        WorkoutProto$sportStrength workoutProto$sportStrength = this.strength_;
        return workoutProto$sportStrength == null ? WorkoutProto$sportStrength.getDefaultInstance() : workoutProto$sportStrength;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$StartSportOrBuilder
    public long getStrengthCourseId() {
        return this.strengthCourseId_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$StartSportOrBuilder
    public int getTime() {
        return this.time_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$StartSportOrBuilder
    public boolean hasCourse() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$StartSportOrBuilder
    public boolean hasIsFatmax() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$StartSportOrBuilder
    public boolean hasStrength() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$StartSportOrBuilder
    public boolean hasStrengthCourseId() {
        return (this.bitField0_ & 4) != 0;
    }

    public static Builder newBuilder(WorkoutProto$StartSport workoutProto$StartSport) {
        return DEFAULT_INSTANCE.createBuilder(workoutProto$StartSport);
    }

    public static WorkoutProto$StartSport parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$StartSport) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$StartSport parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$StartSport) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WorkoutProto$StartSport parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WorkoutProto$StartSport) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WorkoutProto$StartSport parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$StartSport) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WorkoutProto$StartSport parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WorkoutProto$StartSport) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WorkoutProto$StartSport parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$StartSport) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WorkoutProto$StartSport parseFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$StartSport) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$StartSport parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$StartSport) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$StartSport parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WorkoutProto$StartSport) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WorkoutProto$StartSport parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$StartSport) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
