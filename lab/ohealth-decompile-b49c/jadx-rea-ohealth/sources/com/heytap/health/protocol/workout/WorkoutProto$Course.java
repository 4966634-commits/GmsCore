package com.heytap.health.protocol.workout;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.workout.WorkoutProto$CourseContent;
import com.heytap.health.protocol.workout.WorkoutProto$CourseSummary;
import com.oplus.aiunit.vision.uvp;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class WorkoutProto$Course extends GeneratedMessageLite<WorkoutProto$Course, Builder> implements WorkoutProto$CourseOrBuilder {
    public static final int ACTION_FIELD_NUMBER = 4;
    public static final int CONTENT_FIELD_NUMBER = 3;
    private static final WorkoutProto$Course DEFAULT_INSTANCE;
    private static volatile Parser<WorkoutProto$Course> PARSER = null;
    public static final int PROTOCOL_VERSION_FIELD_NUMBER = 1;
    public static final int SUMMARY_FIELD_NUMBER = 2;
    private int action_;
    private int bitField0_;
    private WorkoutProto$CourseContent content_;
    private int protocolVersion_;
    private WorkoutProto$CourseSummary summary_;

    public static final class Builder extends GeneratedMessageLite.Builder<WorkoutProto$Course, Builder> implements WorkoutProto$CourseOrBuilder {
        public Builder clearAction() {
            copyOnWrite();
            ((WorkoutProto$Course) this.instance).clearAction();
            return this;
        }

        public Builder clearContent() {
            copyOnWrite();
            ((WorkoutProto$Course) this.instance).clearContent();
            return this;
        }

        public Builder clearProtocolVersion() {
            copyOnWrite();
            ((WorkoutProto$Course) this.instance).clearProtocolVersion();
            return this;
        }

        public Builder clearSummary() {
            copyOnWrite();
            ((WorkoutProto$Course) this.instance).clearSummary();
            return this;
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseOrBuilder
        public WorkoutProto$CourseOperateAction getAction() {
            return ((WorkoutProto$Course) this.instance).getAction();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseOrBuilder
        public int getActionValue() {
            return ((WorkoutProto$Course) this.instance).getActionValue();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseOrBuilder
        public WorkoutProto$CourseContent getContent() {
            return ((WorkoutProto$Course) this.instance).getContent();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseOrBuilder
        public int getProtocolVersion() {
            return ((WorkoutProto$Course) this.instance).getProtocolVersion();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseOrBuilder
        public WorkoutProto$CourseSummary getSummary() {
            return ((WorkoutProto$Course) this.instance).getSummary();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseOrBuilder
        public boolean hasContent() {
            return ((WorkoutProto$Course) this.instance).hasContent();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseOrBuilder
        public boolean hasSummary() {
            return ((WorkoutProto$Course) this.instance).hasSummary();
        }

        public Builder mergeContent(WorkoutProto$CourseContent workoutProto$CourseContent) {
            copyOnWrite();
            ((WorkoutProto$Course) this.instance).mergeContent(workoutProto$CourseContent);
            return this;
        }

        public Builder mergeSummary(WorkoutProto$CourseSummary workoutProto$CourseSummary) {
            copyOnWrite();
            ((WorkoutProto$Course) this.instance).mergeSummary(workoutProto$CourseSummary);
            return this;
        }

        public Builder setAction(WorkoutProto$CourseOperateAction workoutProto$CourseOperateAction) {
            copyOnWrite();
            ((WorkoutProto$Course) this.instance).setAction(workoutProto$CourseOperateAction);
            return this;
        }

        public Builder setActionValue(int i) {
            copyOnWrite();
            ((WorkoutProto$Course) this.instance).setActionValue(i);
            return this;
        }

        public Builder setContent(WorkoutProto$CourseContent workoutProto$CourseContent) {
            copyOnWrite();
            ((WorkoutProto$Course) this.instance).setContent(workoutProto$CourseContent);
            return this;
        }

        public Builder setProtocolVersion(int i) {
            copyOnWrite();
            ((WorkoutProto$Course) this.instance).setProtocolVersion(i);
            return this;
        }

        public Builder setSummary(WorkoutProto$CourseSummary workoutProto$CourseSummary) {
            copyOnWrite();
            ((WorkoutProto$Course) this.instance).setSummary(workoutProto$CourseSummary);
            return this;
        }

        private Builder() {
            super(WorkoutProto$Course.DEFAULT_INSTANCE);
        }

        public Builder setContent(WorkoutProto$CourseContent.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$Course) this.instance).setContent(builder.build());
            return this;
        }

        public Builder setSummary(WorkoutProto$CourseSummary.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$Course) this.instance).setSummary(builder.build());
            return this;
        }
    }

    static {
        WorkoutProto$Course workoutProto$Course = new WorkoutProto$Course();
        DEFAULT_INSTANCE = workoutProto$Course;
        GeneratedMessageLite.registerDefaultInstance(WorkoutProto$Course.class, workoutProto$Course);
    }

    private WorkoutProto$Course() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAction() {
        this.action_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearContent() {
        this.content_ = null;
        this.bitField0_ &= -3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearProtocolVersion() {
        this.protocolVersion_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSummary() {
        this.summary_ = null;
        this.bitField0_ &= -2;
    }

    public static WorkoutProto$Course getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeContent(WorkoutProto$CourseContent workoutProto$CourseContent) {
        workoutProto$CourseContent.getClass();
        WorkoutProto$CourseContent workoutProto$CourseContent2 = this.content_;
        if (workoutProto$CourseContent2 == null || workoutProto$CourseContent2 == WorkoutProto$CourseContent.getDefaultInstance()) {
            this.content_ = workoutProto$CourseContent;
        } else {
            this.content_ = WorkoutProto$CourseContent.newBuilder(this.content_).mergeFrom((WorkoutProto$CourseContent.Builder) workoutProto$CourseContent).buildPartial();
        }
        this.bitField0_ |= 2;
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

    public static WorkoutProto$Course parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$Course) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$Course parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WorkoutProto$Course) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WorkoutProto$Course> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAction(WorkoutProto$CourseOperateAction workoutProto$CourseOperateAction) {
        this.action_ = workoutProto$CourseOperateAction.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setActionValue(int i) {
        this.action_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setContent(WorkoutProto$CourseContent workoutProto$CourseContent) {
        workoutProto$CourseContent.getClass();
        this.content_ = workoutProto$CourseContent;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProtocolVersion(int i) {
        this.protocolVersion_ = i;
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
                return new WorkoutProto$Course();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003ဉ\u0001\u0004\f", new Object[]{"bitField0_", "protocolVersion_", "summary_", "content_", "action_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WorkoutProto$Course> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WorkoutProto$Course.class) {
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

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseOrBuilder
    public WorkoutProto$CourseOperateAction getAction() {
        WorkoutProto$CourseOperateAction workoutProto$CourseOperateActionForNumber = WorkoutProto$CourseOperateAction.forNumber(this.action_);
        return workoutProto$CourseOperateActionForNumber == null ? WorkoutProto$CourseOperateAction.UNRECOGNIZED : workoutProto$CourseOperateActionForNumber;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseOrBuilder
    public int getActionValue() {
        return this.action_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseOrBuilder
    public WorkoutProto$CourseContent getContent() {
        WorkoutProto$CourseContent workoutProto$CourseContent = this.content_;
        return workoutProto$CourseContent == null ? WorkoutProto$CourseContent.getDefaultInstance() : workoutProto$CourseContent;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseOrBuilder
    public int getProtocolVersion() {
        return this.protocolVersion_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseOrBuilder
    public WorkoutProto$CourseSummary getSummary() {
        WorkoutProto$CourseSummary workoutProto$CourseSummary = this.summary_;
        return workoutProto$CourseSummary == null ? WorkoutProto$CourseSummary.getDefaultInstance() : workoutProto$CourseSummary;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseOrBuilder
    public boolean hasContent() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseOrBuilder
    public boolean hasSummary() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(WorkoutProto$Course workoutProto$Course) {
        return DEFAULT_INSTANCE.createBuilder(workoutProto$Course);
    }

    public static WorkoutProto$Course parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$Course) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$Course parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$Course) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WorkoutProto$Course parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WorkoutProto$Course) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WorkoutProto$Course parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$Course) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WorkoutProto$Course parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WorkoutProto$Course) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WorkoutProto$Course parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$Course) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WorkoutProto$Course parseFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$Course) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$Course parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$Course) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$Course parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WorkoutProto$Course) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WorkoutProto$Course parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$Course) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
