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
public final class WorkoutProto$FitnessInfo extends GeneratedMessageLite<WorkoutProto$FitnessInfo, Builder> implements WorkoutProto$FitnessInfoOrBuilder {
    private static final WorkoutProto$FitnessInfo DEFAULT_INSTANCE;
    public static final int FITNESS_COURSE_CALORIE_FIELD_NUMBER = 8;
    public static final int FITNESS_COURSE_CHAPTER_FIELD_NUMBER = 3;
    public static final int FITNESS_COURSE_DURATION_FIELD_NUMBER = 5;
    public static final int FITNESS_COURSE_OPERABLE_FIELD_NUMBER = 2;
    public static final int FITNESS_COURSE_PROGRESS_FIELD_NUMBER = 6;
    public static final int FITNESS_COURSE_STATE_FIELD_NUMBER = 1;
    public static final int FITNESS_COURSE_TIMESTAMP_FIELD_NUMBER = 10;
    public static final int FITNESS_COURSE_TIMES_FIELD_NUMBER = 7;
    public static final int FITNESS_COURSE_TITLE_FIELD_NUMBER = 4;
    public static final int FITNESS_COURSE_TRAIN_TIME_FIELD_NUMBER = 9;
    private static volatile Parser<WorkoutProto$FitnessInfo> PARSER;
    private int fitnessCourseCalorie_;
    private int fitnessCourseDuration_;
    private int fitnessCourseOperable_;
    private int fitnessCourseProgress_;
    private int fitnessCourseState_;
    private int fitnessCourseTimes_;
    private int fitnessCourseTimestamp_;
    private int fitnessCourseTrainTime_;
    private String fitnessCourseChapter_ = "";
    private String fitnessCourseTitle_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<WorkoutProto$FitnessInfo, Builder> implements WorkoutProto$FitnessInfoOrBuilder {
        public Builder clearFitnessCourseCalorie() {
            copyOnWrite();
            ((WorkoutProto$FitnessInfo) this.instance).clearFitnessCourseCalorie();
            return this;
        }

        public Builder clearFitnessCourseChapter() {
            copyOnWrite();
            ((WorkoutProto$FitnessInfo) this.instance).clearFitnessCourseChapter();
            return this;
        }

        public Builder clearFitnessCourseDuration() {
            copyOnWrite();
            ((WorkoutProto$FitnessInfo) this.instance).clearFitnessCourseDuration();
            return this;
        }

        public Builder clearFitnessCourseOperable() {
            copyOnWrite();
            ((WorkoutProto$FitnessInfo) this.instance).clearFitnessCourseOperable();
            return this;
        }

        public Builder clearFitnessCourseProgress() {
            copyOnWrite();
            ((WorkoutProto$FitnessInfo) this.instance).clearFitnessCourseProgress();
            return this;
        }

        public Builder clearFitnessCourseState() {
            copyOnWrite();
            ((WorkoutProto$FitnessInfo) this.instance).clearFitnessCourseState();
            return this;
        }

        public Builder clearFitnessCourseTimes() {
            copyOnWrite();
            ((WorkoutProto$FitnessInfo) this.instance).clearFitnessCourseTimes();
            return this;
        }

        public Builder clearFitnessCourseTimestamp() {
            copyOnWrite();
            ((WorkoutProto$FitnessInfo) this.instance).clearFitnessCourseTimestamp();
            return this;
        }

        public Builder clearFitnessCourseTitle() {
            copyOnWrite();
            ((WorkoutProto$FitnessInfo) this.instance).clearFitnessCourseTitle();
            return this;
        }

        public Builder clearFitnessCourseTrainTime() {
            copyOnWrite();
            ((WorkoutProto$FitnessInfo) this.instance).clearFitnessCourseTrainTime();
            return this;
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$FitnessInfoOrBuilder
        public int getFitnessCourseCalorie() {
            return ((WorkoutProto$FitnessInfo) this.instance).getFitnessCourseCalorie();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$FitnessInfoOrBuilder
        public String getFitnessCourseChapter() {
            return ((WorkoutProto$FitnessInfo) this.instance).getFitnessCourseChapter();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$FitnessInfoOrBuilder
        public ByteString getFitnessCourseChapterBytes() {
            return ((WorkoutProto$FitnessInfo) this.instance).getFitnessCourseChapterBytes();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$FitnessInfoOrBuilder
        public int getFitnessCourseDuration() {
            return ((WorkoutProto$FitnessInfo) this.instance).getFitnessCourseDuration();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$FitnessInfoOrBuilder
        public int getFitnessCourseOperable() {
            return ((WorkoutProto$FitnessInfo) this.instance).getFitnessCourseOperable();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$FitnessInfoOrBuilder
        public int getFitnessCourseProgress() {
            return ((WorkoutProto$FitnessInfo) this.instance).getFitnessCourseProgress();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$FitnessInfoOrBuilder
        public int getFitnessCourseState() {
            return ((WorkoutProto$FitnessInfo) this.instance).getFitnessCourseState();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$FitnessInfoOrBuilder
        public int getFitnessCourseTimes() {
            return ((WorkoutProto$FitnessInfo) this.instance).getFitnessCourseTimes();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$FitnessInfoOrBuilder
        public int getFitnessCourseTimestamp() {
            return ((WorkoutProto$FitnessInfo) this.instance).getFitnessCourseTimestamp();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$FitnessInfoOrBuilder
        public String getFitnessCourseTitle() {
            return ((WorkoutProto$FitnessInfo) this.instance).getFitnessCourseTitle();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$FitnessInfoOrBuilder
        public ByteString getFitnessCourseTitleBytes() {
            return ((WorkoutProto$FitnessInfo) this.instance).getFitnessCourseTitleBytes();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$FitnessInfoOrBuilder
        public int getFitnessCourseTrainTime() {
            return ((WorkoutProto$FitnessInfo) this.instance).getFitnessCourseTrainTime();
        }

        public Builder setFitnessCourseCalorie(int i) {
            copyOnWrite();
            ((WorkoutProto$FitnessInfo) this.instance).setFitnessCourseCalorie(i);
            return this;
        }

        public Builder setFitnessCourseChapter(String str) {
            copyOnWrite();
            ((WorkoutProto$FitnessInfo) this.instance).setFitnessCourseChapter(str);
            return this;
        }

        public Builder setFitnessCourseChapterBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((WorkoutProto$FitnessInfo) this.instance).setFitnessCourseChapterBytes(byteString);
            return this;
        }

        public Builder setFitnessCourseDuration(int i) {
            copyOnWrite();
            ((WorkoutProto$FitnessInfo) this.instance).setFitnessCourseDuration(i);
            return this;
        }

        public Builder setFitnessCourseOperable(int i) {
            copyOnWrite();
            ((WorkoutProto$FitnessInfo) this.instance).setFitnessCourseOperable(i);
            return this;
        }

        public Builder setFitnessCourseProgress(int i) {
            copyOnWrite();
            ((WorkoutProto$FitnessInfo) this.instance).setFitnessCourseProgress(i);
            return this;
        }

        public Builder setFitnessCourseState(int i) {
            copyOnWrite();
            ((WorkoutProto$FitnessInfo) this.instance).setFitnessCourseState(i);
            return this;
        }

        public Builder setFitnessCourseTimes(int i) {
            copyOnWrite();
            ((WorkoutProto$FitnessInfo) this.instance).setFitnessCourseTimes(i);
            return this;
        }

        public Builder setFitnessCourseTimestamp(int i) {
            copyOnWrite();
            ((WorkoutProto$FitnessInfo) this.instance).setFitnessCourseTimestamp(i);
            return this;
        }

        public Builder setFitnessCourseTitle(String str) {
            copyOnWrite();
            ((WorkoutProto$FitnessInfo) this.instance).setFitnessCourseTitle(str);
            return this;
        }

        public Builder setFitnessCourseTitleBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((WorkoutProto$FitnessInfo) this.instance).setFitnessCourseTitleBytes(byteString);
            return this;
        }

        public Builder setFitnessCourseTrainTime(int i) {
            copyOnWrite();
            ((WorkoutProto$FitnessInfo) this.instance).setFitnessCourseTrainTime(i);
            return this;
        }

        private Builder() {
            super(WorkoutProto$FitnessInfo.DEFAULT_INSTANCE);
        }
    }

    static {
        WorkoutProto$FitnessInfo workoutProto$FitnessInfo = new WorkoutProto$FitnessInfo();
        DEFAULT_INSTANCE = workoutProto$FitnessInfo;
        GeneratedMessageLite.registerDefaultInstance(WorkoutProto$FitnessInfo.class, workoutProto$FitnessInfo);
    }

    private WorkoutProto$FitnessInfo() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFitnessCourseCalorie() {
        this.fitnessCourseCalorie_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFitnessCourseChapter() {
        this.fitnessCourseChapter_ = getDefaultInstance().getFitnessCourseChapter();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFitnessCourseDuration() {
        this.fitnessCourseDuration_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFitnessCourseOperable() {
        this.fitnessCourseOperable_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFitnessCourseProgress() {
        this.fitnessCourseProgress_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFitnessCourseState() {
        this.fitnessCourseState_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFitnessCourseTimes() {
        this.fitnessCourseTimes_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFitnessCourseTimestamp() {
        this.fitnessCourseTimestamp_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFitnessCourseTitle() {
        this.fitnessCourseTitle_ = getDefaultInstance().getFitnessCourseTitle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFitnessCourseTrainTime() {
        this.fitnessCourseTrainTime_ = 0;
    }

    public static WorkoutProto$FitnessInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WorkoutProto$FitnessInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$FitnessInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$FitnessInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WorkoutProto$FitnessInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WorkoutProto$FitnessInfo> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFitnessCourseCalorie(int i) {
        this.fitnessCourseCalorie_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFitnessCourseChapter(String str) {
        str.getClass();
        this.fitnessCourseChapter_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFitnessCourseChapterBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.fitnessCourseChapter_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFitnessCourseDuration(int i) {
        this.fitnessCourseDuration_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFitnessCourseOperable(int i) {
        this.fitnessCourseOperable_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFitnessCourseProgress(int i) {
        this.fitnessCourseProgress_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFitnessCourseState(int i) {
        this.fitnessCourseState_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFitnessCourseTimes(int i) {
        this.fitnessCourseTimes_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFitnessCourseTimestamp(int i) {
        this.fitnessCourseTimestamp_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFitnessCourseTitle(String str) {
        str.getClass();
        this.fitnessCourseTitle_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFitnessCourseTitleBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.fitnessCourseTitle_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFitnessCourseTrainTime(int i) {
        this.fitnessCourseTrainTime_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = uvp.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WorkoutProto$FitnessInfo();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\n\u0000\u0000\u0001\n\n\u0000\u0000\u0000\u0001\u000b\u0002\u000b\u0003Ȉ\u0004Ȉ\u0005\u000b\u0006\u000b\u0007\u000b\b\u000b\t\u000b\n\u000b", new Object[]{"fitnessCourseState_", "fitnessCourseOperable_", "fitnessCourseChapter_", "fitnessCourseTitle_", "fitnessCourseDuration_", "fitnessCourseProgress_", "fitnessCourseTimes_", "fitnessCourseCalorie_", "fitnessCourseTrainTime_", "fitnessCourseTimestamp_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WorkoutProto$FitnessInfo> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WorkoutProto$FitnessInfo.class) {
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

    @Override // com.heytap.health.protocol.workout.WorkoutProto$FitnessInfoOrBuilder
    public int getFitnessCourseCalorie() {
        return this.fitnessCourseCalorie_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$FitnessInfoOrBuilder
    public String getFitnessCourseChapter() {
        return this.fitnessCourseChapter_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$FitnessInfoOrBuilder
    public ByteString getFitnessCourseChapterBytes() {
        return ByteString.copyFromUtf8(this.fitnessCourseChapter_);
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$FitnessInfoOrBuilder
    public int getFitnessCourseDuration() {
        return this.fitnessCourseDuration_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$FitnessInfoOrBuilder
    public int getFitnessCourseOperable() {
        return this.fitnessCourseOperable_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$FitnessInfoOrBuilder
    public int getFitnessCourseProgress() {
        return this.fitnessCourseProgress_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$FitnessInfoOrBuilder
    public int getFitnessCourseState() {
        return this.fitnessCourseState_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$FitnessInfoOrBuilder
    public int getFitnessCourseTimes() {
        return this.fitnessCourseTimes_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$FitnessInfoOrBuilder
    public int getFitnessCourseTimestamp() {
        return this.fitnessCourseTimestamp_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$FitnessInfoOrBuilder
    public String getFitnessCourseTitle() {
        return this.fitnessCourseTitle_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$FitnessInfoOrBuilder
    public ByteString getFitnessCourseTitleBytes() {
        return ByteString.copyFromUtf8(this.fitnessCourseTitle_);
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$FitnessInfoOrBuilder
    public int getFitnessCourseTrainTime() {
        return this.fitnessCourseTrainTime_;
    }

    public static Builder newBuilder(WorkoutProto$FitnessInfo workoutProto$FitnessInfo) {
        return DEFAULT_INSTANCE.createBuilder(workoutProto$FitnessInfo);
    }

    public static WorkoutProto$FitnessInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$FitnessInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$FitnessInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$FitnessInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WorkoutProto$FitnessInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WorkoutProto$FitnessInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WorkoutProto$FitnessInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$FitnessInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WorkoutProto$FitnessInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WorkoutProto$FitnessInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WorkoutProto$FitnessInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$FitnessInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WorkoutProto$FitnessInfo parseFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$FitnessInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$FitnessInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$FitnessInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$FitnessInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WorkoutProto$FitnessInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WorkoutProto$FitnessInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$FitnessInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
