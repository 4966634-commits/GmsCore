package com.heytap.health.protocol.workout;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.workout.WorkoutProto$CourseSummary;
import com.oplus.aiunit.vision.uvp;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class WorkoutProto$SyncCourseList extends GeneratedMessageLite<WorkoutProto$SyncCourseList, Builder> implements WorkoutProto$SyncCourseListOrBuilder {
    public static final int ACTION_FIELD_NUMBER = 3;
    public static final int COURSE_SUMMARIES_FIELD_NUMBER = 2;
    private static final WorkoutProto$SyncCourseList DEFAULT_INSTANCE;
    public static final int MAIN_SOURCE_FIELD_NUMBER = 4;
    private static volatile Parser<WorkoutProto$SyncCourseList> PARSER = null;
    public static final int PROTOCOL_VERSION_FIELD_NUMBER = 1;
    public static final int RESULT_CODE_FIELD_NUMBER = 5;
    private int action_;
    private int bitField0_;
    private Internal.ProtobufList<WorkoutProto$CourseSummary> courseSummaries_ = GeneratedMessageLite.emptyProtobufList();
    private int mainSource_;
    private int protocolVersion_;
    private int resultCode_;

    public static final class Builder extends GeneratedMessageLite.Builder<WorkoutProto$SyncCourseList, Builder> implements WorkoutProto$SyncCourseListOrBuilder {
        public Builder addAllCourseSummaries(Iterable<? extends WorkoutProto$CourseSummary> iterable) {
            copyOnWrite();
            ((WorkoutProto$SyncCourseList) this.instance).addAllCourseSummaries(iterable);
            return this;
        }

        public Builder addCourseSummaries(WorkoutProto$CourseSummary workoutProto$CourseSummary) {
            copyOnWrite();
            ((WorkoutProto$SyncCourseList) this.instance).addCourseSummaries(workoutProto$CourseSummary);
            return this;
        }

        public Builder clearAction() {
            copyOnWrite();
            ((WorkoutProto$SyncCourseList) this.instance).clearAction();
            return this;
        }

        public Builder clearCourseSummaries() {
            copyOnWrite();
            ((WorkoutProto$SyncCourseList) this.instance).clearCourseSummaries();
            return this;
        }

        public Builder clearMainSource() {
            copyOnWrite();
            ((WorkoutProto$SyncCourseList) this.instance).clearMainSource();
            return this;
        }

        public Builder clearProtocolVersion() {
            copyOnWrite();
            ((WorkoutProto$SyncCourseList) this.instance).clearProtocolVersion();
            return this;
        }

        public Builder clearResultCode() {
            copyOnWrite();
            ((WorkoutProto$SyncCourseList) this.instance).clearResultCode();
            return this;
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$SyncCourseListOrBuilder
        public WorkoutProto$SyncAction getAction() {
            return ((WorkoutProto$SyncCourseList) this.instance).getAction();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$SyncCourseListOrBuilder
        public int getActionValue() {
            return ((WorkoutProto$SyncCourseList) this.instance).getActionValue();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$SyncCourseListOrBuilder
        public WorkoutProto$CourseSummary getCourseSummaries(int i) {
            return ((WorkoutProto$SyncCourseList) this.instance).getCourseSummaries(i);
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$SyncCourseListOrBuilder
        public int getCourseSummariesCount() {
            return ((WorkoutProto$SyncCourseList) this.instance).getCourseSummariesCount();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$SyncCourseListOrBuilder
        public List<WorkoutProto$CourseSummary> getCourseSummariesList() {
            return Collections.unmodifiableList(((WorkoutProto$SyncCourseList) this.instance).getCourseSummariesList());
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$SyncCourseListOrBuilder
        public WorkoutProto$CourseSource getMainSource() {
            return ((WorkoutProto$SyncCourseList) this.instance).getMainSource();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$SyncCourseListOrBuilder
        public int getMainSourceValue() {
            return ((WorkoutProto$SyncCourseList) this.instance).getMainSourceValue();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$SyncCourseListOrBuilder
        public int getProtocolVersion() {
            return ((WorkoutProto$SyncCourseList) this.instance).getProtocolVersion();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$SyncCourseListOrBuilder
        public int getResultCode() {
            return ((WorkoutProto$SyncCourseList) this.instance).getResultCode();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$SyncCourseListOrBuilder
        public boolean hasResultCode() {
            return ((WorkoutProto$SyncCourseList) this.instance).hasResultCode();
        }

        public Builder removeCourseSummaries(int i) {
            copyOnWrite();
            ((WorkoutProto$SyncCourseList) this.instance).removeCourseSummaries(i);
            return this;
        }

        public Builder setAction(WorkoutProto$SyncAction workoutProto$SyncAction) {
            copyOnWrite();
            ((WorkoutProto$SyncCourseList) this.instance).setAction(workoutProto$SyncAction);
            return this;
        }

        public Builder setActionValue(int i) {
            copyOnWrite();
            ((WorkoutProto$SyncCourseList) this.instance).setActionValue(i);
            return this;
        }

        public Builder setCourseSummaries(int i, WorkoutProto$CourseSummary workoutProto$CourseSummary) {
            copyOnWrite();
            ((WorkoutProto$SyncCourseList) this.instance).setCourseSummaries(i, workoutProto$CourseSummary);
            return this;
        }

        public Builder setMainSource(WorkoutProto$CourseSource workoutProto$CourseSource) {
            copyOnWrite();
            ((WorkoutProto$SyncCourseList) this.instance).setMainSource(workoutProto$CourseSource);
            return this;
        }

        public Builder setMainSourceValue(int i) {
            copyOnWrite();
            ((WorkoutProto$SyncCourseList) this.instance).setMainSourceValue(i);
            return this;
        }

        public Builder setProtocolVersion(int i) {
            copyOnWrite();
            ((WorkoutProto$SyncCourseList) this.instance).setProtocolVersion(i);
            return this;
        }

        public Builder setResultCode(int i) {
            copyOnWrite();
            ((WorkoutProto$SyncCourseList) this.instance).setResultCode(i);
            return this;
        }

        private Builder() {
            super(WorkoutProto$SyncCourseList.DEFAULT_INSTANCE);
        }

        public Builder addCourseSummaries(int i, WorkoutProto$CourseSummary workoutProto$CourseSummary) {
            copyOnWrite();
            ((WorkoutProto$SyncCourseList) this.instance).addCourseSummaries(i, workoutProto$CourseSummary);
            return this;
        }

        public Builder setCourseSummaries(int i, WorkoutProto$CourseSummary.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$SyncCourseList) this.instance).setCourseSummaries(i, builder.build());
            return this;
        }

        public Builder addCourseSummaries(WorkoutProto$CourseSummary.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$SyncCourseList) this.instance).addCourseSummaries(builder.build());
            return this;
        }

        public Builder addCourseSummaries(int i, WorkoutProto$CourseSummary.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$SyncCourseList) this.instance).addCourseSummaries(i, builder.build());
            return this;
        }
    }

    static {
        WorkoutProto$SyncCourseList workoutProto$SyncCourseList = new WorkoutProto$SyncCourseList();
        DEFAULT_INSTANCE = workoutProto$SyncCourseList;
        GeneratedMessageLite.registerDefaultInstance(WorkoutProto$SyncCourseList.class, workoutProto$SyncCourseList);
    }

    private WorkoutProto$SyncCourseList() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllCourseSummaries(Iterable<? extends WorkoutProto$CourseSummary> iterable) {
        ensureCourseSummariesIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.courseSummaries_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addCourseSummaries(WorkoutProto$CourseSummary workoutProto$CourseSummary) {
        workoutProto$CourseSummary.getClass();
        ensureCourseSummariesIsMutable();
        this.courseSummaries_.add(workoutProto$CourseSummary);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAction() {
        this.action_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCourseSummaries() {
        this.courseSummaries_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMainSource() {
        this.mainSource_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearProtocolVersion() {
        this.protocolVersion_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResultCode() {
        this.bitField0_ &= -2;
        this.resultCode_ = 0;
    }

    private void ensureCourseSummariesIsMutable() {
        Internal.ProtobufList<WorkoutProto$CourseSummary> protobufList = this.courseSummaries_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.courseSummaries_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static WorkoutProto$SyncCourseList getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WorkoutProto$SyncCourseList parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$SyncCourseList) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$SyncCourseList parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WorkoutProto$SyncCourseList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WorkoutProto$SyncCourseList> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeCourseSummaries(int i) {
        ensureCourseSummariesIsMutable();
        this.courseSummaries_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAction(WorkoutProto$SyncAction workoutProto$SyncAction) {
        this.action_ = workoutProto$SyncAction.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setActionValue(int i) {
        this.action_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCourseSummaries(int i, WorkoutProto$CourseSummary workoutProto$CourseSummary) {
        workoutProto$CourseSummary.getClass();
        ensureCourseSummariesIsMutable();
        this.courseSummaries_.set(i, workoutProto$CourseSummary);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMainSource(WorkoutProto$CourseSource workoutProto$CourseSource) {
        this.mainSource_ = workoutProto$CourseSource.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMainSourceValue(int i) {
        this.mainSource_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProtocolVersion(int i) {
        this.protocolVersion_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResultCode(int i) {
        this.bitField0_ |= 1;
        this.resultCode_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = uvp.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WorkoutProto$SyncCourseList();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u000b\u0002\u001b\u0003\f\u0004\f\u0005ဋ\u0000", new Object[]{"bitField0_", "protocolVersion_", "courseSummaries_", WorkoutProto$CourseSummary.class, "action_", "mainSource_", "resultCode_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WorkoutProto$SyncCourseList> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WorkoutProto$SyncCourseList.class) {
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

    @Override // com.heytap.health.protocol.workout.WorkoutProto$SyncCourseListOrBuilder
    public WorkoutProto$SyncAction getAction() {
        WorkoutProto$SyncAction workoutProto$SyncActionForNumber = WorkoutProto$SyncAction.forNumber(this.action_);
        return workoutProto$SyncActionForNumber == null ? WorkoutProto$SyncAction.UNRECOGNIZED : workoutProto$SyncActionForNumber;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$SyncCourseListOrBuilder
    public int getActionValue() {
        return this.action_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$SyncCourseListOrBuilder
    public WorkoutProto$CourseSummary getCourseSummaries(int i) {
        return this.courseSummaries_.get(i);
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$SyncCourseListOrBuilder
    public int getCourseSummariesCount() {
        return this.courseSummaries_.size();
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$SyncCourseListOrBuilder
    public List<WorkoutProto$CourseSummary> getCourseSummariesList() {
        return this.courseSummaries_;
    }

    public WorkoutProto$CourseSummaryOrBuilder getCourseSummariesOrBuilder(int i) {
        return this.courseSummaries_.get(i);
    }

    public List<? extends WorkoutProto$CourseSummaryOrBuilder> getCourseSummariesOrBuilderList() {
        return this.courseSummaries_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$SyncCourseListOrBuilder
    public WorkoutProto$CourseSource getMainSource() {
        WorkoutProto$CourseSource workoutProto$CourseSourceForNumber = WorkoutProto$CourseSource.forNumber(this.mainSource_);
        return workoutProto$CourseSourceForNumber == null ? WorkoutProto$CourseSource.UNRECOGNIZED : workoutProto$CourseSourceForNumber;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$SyncCourseListOrBuilder
    public int getMainSourceValue() {
        return this.mainSource_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$SyncCourseListOrBuilder
    public int getProtocolVersion() {
        return this.protocolVersion_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$SyncCourseListOrBuilder
    public int getResultCode() {
        return this.resultCode_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$SyncCourseListOrBuilder
    public boolean hasResultCode() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(WorkoutProto$SyncCourseList workoutProto$SyncCourseList) {
        return DEFAULT_INSTANCE.createBuilder(workoutProto$SyncCourseList);
    }

    public static WorkoutProto$SyncCourseList parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$SyncCourseList) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$SyncCourseList parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$SyncCourseList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WorkoutProto$SyncCourseList parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WorkoutProto$SyncCourseList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addCourseSummaries(int i, WorkoutProto$CourseSummary workoutProto$CourseSummary) {
        workoutProto$CourseSummary.getClass();
        ensureCourseSummariesIsMutable();
        this.courseSummaries_.add(i, workoutProto$CourseSummary);
    }

    public static WorkoutProto$SyncCourseList parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$SyncCourseList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WorkoutProto$SyncCourseList parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WorkoutProto$SyncCourseList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WorkoutProto$SyncCourseList parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$SyncCourseList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WorkoutProto$SyncCourseList parseFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$SyncCourseList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$SyncCourseList parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$SyncCourseList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$SyncCourseList parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WorkoutProto$SyncCourseList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WorkoutProto$SyncCourseList parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$SyncCourseList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
