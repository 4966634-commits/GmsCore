package com.heytap.health.protocol.workout;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.workout.WorkoutProto$CourseActionGroup;
import com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfo;
import com.oplus.aiunit.vision.uvp;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class WorkoutProto$CourseContent extends GeneratedMessageLite<WorkoutProto$CourseContent, Builder> implements WorkoutProto$CourseContentOrBuilder {
    public static final int BASE_INFO_FIELD_NUMBER = 1;
    private static final WorkoutProto$CourseContent DEFAULT_INSTANCE;
    public static final int GROUPS_FIELD_NUMBER = 2;
    private static volatile Parser<WorkoutProto$CourseContent> PARSER;
    private WorkoutProto$CourseBaseInfo baseInfo_;
    private int bitField0_;
    private Internal.ProtobufList<WorkoutProto$CourseActionGroup> groups_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<WorkoutProto$CourseContent, Builder> implements WorkoutProto$CourseContentOrBuilder {
        public Builder addAllGroups(Iterable<? extends WorkoutProto$CourseActionGroup> iterable) {
            copyOnWrite();
            ((WorkoutProto$CourseContent) this.instance).addAllGroups(iterable);
            return this;
        }

        public Builder addGroups(WorkoutProto$CourseActionGroup workoutProto$CourseActionGroup) {
            copyOnWrite();
            ((WorkoutProto$CourseContent) this.instance).addGroups(workoutProto$CourseActionGroup);
            return this;
        }

        public Builder clearBaseInfo() {
            copyOnWrite();
            ((WorkoutProto$CourseContent) this.instance).clearBaseInfo();
            return this;
        }

        public Builder clearGroups() {
            copyOnWrite();
            ((WorkoutProto$CourseContent) this.instance).clearGroups();
            return this;
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseContentOrBuilder
        public WorkoutProto$CourseBaseInfo getBaseInfo() {
            return ((WorkoutProto$CourseContent) this.instance).getBaseInfo();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseContentOrBuilder
        public WorkoutProto$CourseActionGroup getGroups(int i) {
            return ((WorkoutProto$CourseContent) this.instance).getGroups(i);
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseContentOrBuilder
        public int getGroupsCount() {
            return ((WorkoutProto$CourseContent) this.instance).getGroupsCount();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseContentOrBuilder
        public List<WorkoutProto$CourseActionGroup> getGroupsList() {
            return Collections.unmodifiableList(((WorkoutProto$CourseContent) this.instance).getGroupsList());
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseContentOrBuilder
        public boolean hasBaseInfo() {
            return ((WorkoutProto$CourseContent) this.instance).hasBaseInfo();
        }

        public Builder mergeBaseInfo(WorkoutProto$CourseBaseInfo workoutProto$CourseBaseInfo) {
            copyOnWrite();
            ((WorkoutProto$CourseContent) this.instance).mergeBaseInfo(workoutProto$CourseBaseInfo);
            return this;
        }

        public Builder removeGroups(int i) {
            copyOnWrite();
            ((WorkoutProto$CourseContent) this.instance).removeGroups(i);
            return this;
        }

        public Builder setBaseInfo(WorkoutProto$CourseBaseInfo workoutProto$CourseBaseInfo) {
            copyOnWrite();
            ((WorkoutProto$CourseContent) this.instance).setBaseInfo(workoutProto$CourseBaseInfo);
            return this;
        }

        public Builder setGroups(int i, WorkoutProto$CourseActionGroup workoutProto$CourseActionGroup) {
            copyOnWrite();
            ((WorkoutProto$CourseContent) this.instance).setGroups(i, workoutProto$CourseActionGroup);
            return this;
        }

        private Builder() {
            super(WorkoutProto$CourseContent.DEFAULT_INSTANCE);
        }

        public Builder addGroups(int i, WorkoutProto$CourseActionGroup workoutProto$CourseActionGroup) {
            copyOnWrite();
            ((WorkoutProto$CourseContent) this.instance).addGroups(i, workoutProto$CourseActionGroup);
            return this;
        }

        public Builder setBaseInfo(WorkoutProto$CourseBaseInfo.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$CourseContent) this.instance).setBaseInfo(builder.build());
            return this;
        }

        public Builder setGroups(int i, WorkoutProto$CourseActionGroup.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$CourseContent) this.instance).setGroups(i, builder.build());
            return this;
        }

        public Builder addGroups(WorkoutProto$CourseActionGroup.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$CourseContent) this.instance).addGroups(builder.build());
            return this;
        }

        public Builder addGroups(int i, WorkoutProto$CourseActionGroup.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$CourseContent) this.instance).addGroups(i, builder.build());
            return this;
        }
    }

    static {
        WorkoutProto$CourseContent workoutProto$CourseContent = new WorkoutProto$CourseContent();
        DEFAULT_INSTANCE = workoutProto$CourseContent;
        GeneratedMessageLite.registerDefaultInstance(WorkoutProto$CourseContent.class, workoutProto$CourseContent);
    }

    private WorkoutProto$CourseContent() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllGroups(Iterable<? extends WorkoutProto$CourseActionGroup> iterable) {
        ensureGroupsIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.groups_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addGroups(WorkoutProto$CourseActionGroup workoutProto$CourseActionGroup) {
        workoutProto$CourseActionGroup.getClass();
        ensureGroupsIsMutable();
        this.groups_.add(workoutProto$CourseActionGroup);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBaseInfo() {
        this.baseInfo_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearGroups() {
        this.groups_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureGroupsIsMutable() {
        Internal.ProtobufList<WorkoutProto$CourseActionGroup> protobufList = this.groups_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.groups_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static WorkoutProto$CourseContent getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeBaseInfo(WorkoutProto$CourseBaseInfo workoutProto$CourseBaseInfo) {
        workoutProto$CourseBaseInfo.getClass();
        WorkoutProto$CourseBaseInfo workoutProto$CourseBaseInfo2 = this.baseInfo_;
        if (workoutProto$CourseBaseInfo2 == null || workoutProto$CourseBaseInfo2 == WorkoutProto$CourseBaseInfo.getDefaultInstance()) {
            this.baseInfo_ = workoutProto$CourseBaseInfo;
        } else {
            this.baseInfo_ = WorkoutProto$CourseBaseInfo.newBuilder(this.baseInfo_).mergeFrom((WorkoutProto$CourseBaseInfo.Builder) workoutProto$CourseBaseInfo).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WorkoutProto$CourseContent parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$CourseContent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$CourseContent parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WorkoutProto$CourseContent> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeGroups(int i) {
        ensureGroupsIsMutable();
        this.groups_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBaseInfo(WorkoutProto$CourseBaseInfo workoutProto$CourseBaseInfo) {
        workoutProto$CourseBaseInfo.getClass();
        this.baseInfo_ = workoutProto$CourseBaseInfo;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGroups(int i, WorkoutProto$CourseActionGroup workoutProto$CourseActionGroup) {
        workoutProto$CourseActionGroup.getClass();
        ensureGroupsIsMutable();
        this.groups_.set(i, workoutProto$CourseActionGroup);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = uvp.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WorkoutProto$CourseContent();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001b", new Object[]{"bitField0_", "baseInfo_", "groups_", WorkoutProto$CourseActionGroup.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WorkoutProto$CourseContent> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WorkoutProto$CourseContent.class) {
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

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseContentOrBuilder
    public WorkoutProto$CourseBaseInfo getBaseInfo() {
        WorkoutProto$CourseBaseInfo workoutProto$CourseBaseInfo = this.baseInfo_;
        return workoutProto$CourseBaseInfo == null ? WorkoutProto$CourseBaseInfo.getDefaultInstance() : workoutProto$CourseBaseInfo;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseContentOrBuilder
    public WorkoutProto$CourseActionGroup getGroups(int i) {
        return this.groups_.get(i);
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseContentOrBuilder
    public int getGroupsCount() {
        return this.groups_.size();
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseContentOrBuilder
    public List<WorkoutProto$CourseActionGroup> getGroupsList() {
        return this.groups_;
    }

    public WorkoutProto$CourseActionGroupOrBuilder getGroupsOrBuilder(int i) {
        return this.groups_.get(i);
    }

    public List<? extends WorkoutProto$CourseActionGroupOrBuilder> getGroupsOrBuilderList() {
        return this.groups_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseContentOrBuilder
    public boolean hasBaseInfo() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(WorkoutProto$CourseContent workoutProto$CourseContent) {
        return DEFAULT_INSTANCE.createBuilder(workoutProto$CourseContent);
    }

    public static WorkoutProto$CourseContent parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$CourseContent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$CourseContent parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WorkoutProto$CourseContent parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addGroups(int i, WorkoutProto$CourseActionGroup workoutProto$CourseActionGroup) {
        workoutProto$CourseActionGroup.getClass();
        ensureGroupsIsMutable();
        this.groups_.add(i, workoutProto$CourseActionGroup);
    }

    public static WorkoutProto$CourseContent parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WorkoutProto$CourseContent parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WorkoutProto$CourseContent parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WorkoutProto$CourseContent parseFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$CourseContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$CourseContent parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$CourseContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$CourseContent parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WorkoutProto$CourseContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WorkoutProto$CourseContent parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$CourseContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
