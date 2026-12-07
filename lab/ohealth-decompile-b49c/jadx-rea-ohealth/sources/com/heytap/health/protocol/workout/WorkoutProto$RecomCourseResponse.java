package com.heytap.health.protocol.workout;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.workout.WorkoutProto$CourseDetail;
import com.oplus.aiunit.vision.uvp;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class WorkoutProto$RecomCourseResponse extends GeneratedMessageLite<WorkoutProto$RecomCourseResponse, Builder> implements WorkoutProto$RecomCourseResponseOrBuilder {
    private static final WorkoutProto$RecomCourseResponse DEFAULT_INSTANCE;
    public static final int LIST_FIELD_NUMBER = 1;
    private static volatile Parser<WorkoutProto$RecomCourseResponse> PARSER;
    private Internal.ProtobufList<WorkoutProto$CourseDetail> list_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<WorkoutProto$RecomCourseResponse, Builder> implements WorkoutProto$RecomCourseResponseOrBuilder {
        public Builder addAllList(Iterable<? extends WorkoutProto$CourseDetail> iterable) {
            copyOnWrite();
            ((WorkoutProto$RecomCourseResponse) this.instance).addAllList(iterable);
            return this;
        }

        public Builder addList(WorkoutProto$CourseDetail workoutProto$CourseDetail) {
            copyOnWrite();
            ((WorkoutProto$RecomCourseResponse) this.instance).addList(workoutProto$CourseDetail);
            return this;
        }

        public Builder clearList() {
            copyOnWrite();
            ((WorkoutProto$RecomCourseResponse) this.instance).clearList();
            return this;
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$RecomCourseResponseOrBuilder
        public WorkoutProto$CourseDetail getList(int i) {
            return ((WorkoutProto$RecomCourseResponse) this.instance).getList(i);
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$RecomCourseResponseOrBuilder
        public int getListCount() {
            return ((WorkoutProto$RecomCourseResponse) this.instance).getListCount();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$RecomCourseResponseOrBuilder
        public List<WorkoutProto$CourseDetail> getListList() {
            return Collections.unmodifiableList(((WorkoutProto$RecomCourseResponse) this.instance).getListList());
        }

        public Builder removeList(int i) {
            copyOnWrite();
            ((WorkoutProto$RecomCourseResponse) this.instance).removeList(i);
            return this;
        }

        public Builder setList(int i, WorkoutProto$CourseDetail workoutProto$CourseDetail) {
            copyOnWrite();
            ((WorkoutProto$RecomCourseResponse) this.instance).setList(i, workoutProto$CourseDetail);
            return this;
        }

        private Builder() {
            super(WorkoutProto$RecomCourseResponse.DEFAULT_INSTANCE);
        }

        public Builder addList(int i, WorkoutProto$CourseDetail workoutProto$CourseDetail) {
            copyOnWrite();
            ((WorkoutProto$RecomCourseResponse) this.instance).addList(i, workoutProto$CourseDetail);
            return this;
        }

        public Builder setList(int i, WorkoutProto$CourseDetail.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$RecomCourseResponse) this.instance).setList(i, builder.build());
            return this;
        }

        public Builder addList(WorkoutProto$CourseDetail.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$RecomCourseResponse) this.instance).addList(builder.build());
            return this;
        }

        public Builder addList(int i, WorkoutProto$CourseDetail.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$RecomCourseResponse) this.instance).addList(i, builder.build());
            return this;
        }
    }

    static {
        WorkoutProto$RecomCourseResponse workoutProto$RecomCourseResponse = new WorkoutProto$RecomCourseResponse();
        DEFAULT_INSTANCE = workoutProto$RecomCourseResponse;
        GeneratedMessageLite.registerDefaultInstance(WorkoutProto$RecomCourseResponse.class, workoutProto$RecomCourseResponse);
    }

    private WorkoutProto$RecomCourseResponse() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllList(Iterable<? extends WorkoutProto$CourseDetail> iterable) {
        ensureListIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.list_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addList(WorkoutProto$CourseDetail workoutProto$CourseDetail) {
        workoutProto$CourseDetail.getClass();
        ensureListIsMutable();
        this.list_.add(workoutProto$CourseDetail);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearList() {
        this.list_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureListIsMutable() {
        Internal.ProtobufList<WorkoutProto$CourseDetail> protobufList = this.list_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.list_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static WorkoutProto$RecomCourseResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WorkoutProto$RecomCourseResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$RecomCourseResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$RecomCourseResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WorkoutProto$RecomCourseResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WorkoutProto$RecomCourseResponse> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeList(int i) {
        ensureListIsMutable();
        this.list_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setList(int i, WorkoutProto$CourseDetail workoutProto$CourseDetail) {
        workoutProto$CourseDetail.getClass();
        ensureListIsMutable();
        this.list_.set(i, workoutProto$CourseDetail);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = uvp.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WorkoutProto$RecomCourseResponse();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"list_", WorkoutProto$CourseDetail.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WorkoutProto$RecomCourseResponse> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WorkoutProto$RecomCourseResponse.class) {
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

    @Override // com.heytap.health.protocol.workout.WorkoutProto$RecomCourseResponseOrBuilder
    public WorkoutProto$CourseDetail getList(int i) {
        return this.list_.get(i);
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$RecomCourseResponseOrBuilder
    public int getListCount() {
        return this.list_.size();
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$RecomCourseResponseOrBuilder
    public List<WorkoutProto$CourseDetail> getListList() {
        return this.list_;
    }

    public WorkoutProto$CourseDetailOrBuilder getListOrBuilder(int i) {
        return this.list_.get(i);
    }

    public List<? extends WorkoutProto$CourseDetailOrBuilder> getListOrBuilderList() {
        return this.list_;
    }

    public static Builder newBuilder(WorkoutProto$RecomCourseResponse workoutProto$RecomCourseResponse) {
        return DEFAULT_INSTANCE.createBuilder(workoutProto$RecomCourseResponse);
    }

    public static WorkoutProto$RecomCourseResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$RecomCourseResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$RecomCourseResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$RecomCourseResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WorkoutProto$RecomCourseResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WorkoutProto$RecomCourseResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addList(int i, WorkoutProto$CourseDetail workoutProto$CourseDetail) {
        workoutProto$CourseDetail.getClass();
        ensureListIsMutable();
        this.list_.add(i, workoutProto$CourseDetail);
    }

    public static WorkoutProto$RecomCourseResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$RecomCourseResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WorkoutProto$RecomCourseResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WorkoutProto$RecomCourseResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WorkoutProto$RecomCourseResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$RecomCourseResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WorkoutProto$RecomCourseResponse parseFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$RecomCourseResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$RecomCourseResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$RecomCourseResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$RecomCourseResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WorkoutProto$RecomCourseResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WorkoutProto$RecomCourseResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$RecomCourseResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
