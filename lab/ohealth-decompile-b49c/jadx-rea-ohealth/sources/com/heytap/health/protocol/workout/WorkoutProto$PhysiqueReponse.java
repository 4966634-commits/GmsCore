package com.heytap.health.protocol.workout;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.workout.WorkoutProto$ImproveType;
import com.heytap.health.protocol.workout.WorkoutProto$PhysiqueAll;
import com.heytap.health.protocol.workout.WorkoutProto$PhysiqueCourse;
import com.heytap.health.protocol.workout.WorkoutProto$PhysiqueSingle;
import com.oplus.aiunit.vision.uvp;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class WorkoutProto$PhysiqueReponse extends GeneratedMessageLite<WorkoutProto$PhysiqueReponse, Builder> implements WorkoutProto$PhysiqueReponseOrBuilder {
    public static final int ALLDATA_FIELD_NUMBER = 3;
    public static final int COURSES_FIELD_NUMBER = 4;
    private static final WorkoutProto$PhysiqueReponse DEFAULT_INSTANCE;
    public static final int IMPROVE_FIELD_NUMBER = 1;
    private static volatile Parser<WorkoutProto$PhysiqueReponse> PARSER = null;
    public static final int SINGLEDATA_FIELD_NUMBER = 2;
    private WorkoutProto$PhysiqueAll allData_;
    private int bitField0_;
    private WorkoutProto$ImproveType improve_;
    private Internal.ProtobufList<WorkoutProto$PhysiqueSingle> singleData_ = GeneratedMessageLite.emptyProtobufList();
    private Internal.ProtobufList<WorkoutProto$PhysiqueCourse> courses_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<WorkoutProto$PhysiqueReponse, Builder> implements WorkoutProto$PhysiqueReponseOrBuilder {
        public Builder addAllCourses(Iterable<? extends WorkoutProto$PhysiqueCourse> iterable) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueReponse) this.instance).addAllCourses(iterable);
            return this;
        }

        public Builder addAllSingleData(Iterable<? extends WorkoutProto$PhysiqueSingle> iterable) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueReponse) this.instance).addAllSingleData(iterable);
            return this;
        }

        public Builder addCourses(WorkoutProto$PhysiqueCourse workoutProto$PhysiqueCourse) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueReponse) this.instance).addCourses(workoutProto$PhysiqueCourse);
            return this;
        }

        public Builder addSingleData(WorkoutProto$PhysiqueSingle workoutProto$PhysiqueSingle) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueReponse) this.instance).addSingleData(workoutProto$PhysiqueSingle);
            return this;
        }

        public Builder clearAllData() {
            copyOnWrite();
            ((WorkoutProto$PhysiqueReponse) this.instance).clearAllData();
            return this;
        }

        public Builder clearCourses() {
            copyOnWrite();
            ((WorkoutProto$PhysiqueReponse) this.instance).clearCourses();
            return this;
        }

        public Builder clearImprove() {
            copyOnWrite();
            ((WorkoutProto$PhysiqueReponse) this.instance).clearImprove();
            return this;
        }

        public Builder clearSingleData() {
            copyOnWrite();
            ((WorkoutProto$PhysiqueReponse) this.instance).clearSingleData();
            return this;
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueReponseOrBuilder
        public WorkoutProto$PhysiqueAll getAllData() {
            return ((WorkoutProto$PhysiqueReponse) this.instance).getAllData();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueReponseOrBuilder
        public WorkoutProto$PhysiqueCourse getCourses(int i) {
            return ((WorkoutProto$PhysiqueReponse) this.instance).getCourses(i);
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueReponseOrBuilder
        public int getCoursesCount() {
            return ((WorkoutProto$PhysiqueReponse) this.instance).getCoursesCount();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueReponseOrBuilder
        public List<WorkoutProto$PhysiqueCourse> getCoursesList() {
            return Collections.unmodifiableList(((WorkoutProto$PhysiqueReponse) this.instance).getCoursesList());
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueReponseOrBuilder
        public WorkoutProto$ImproveType getImprove() {
            return ((WorkoutProto$PhysiqueReponse) this.instance).getImprove();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueReponseOrBuilder
        public WorkoutProto$PhysiqueSingle getSingleData(int i) {
            return ((WorkoutProto$PhysiqueReponse) this.instance).getSingleData(i);
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueReponseOrBuilder
        public int getSingleDataCount() {
            return ((WorkoutProto$PhysiqueReponse) this.instance).getSingleDataCount();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueReponseOrBuilder
        public List<WorkoutProto$PhysiqueSingle> getSingleDataList() {
            return Collections.unmodifiableList(((WorkoutProto$PhysiqueReponse) this.instance).getSingleDataList());
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueReponseOrBuilder
        public boolean hasAllData() {
            return ((WorkoutProto$PhysiqueReponse) this.instance).hasAllData();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueReponseOrBuilder
        public boolean hasImprove() {
            return ((WorkoutProto$PhysiqueReponse) this.instance).hasImprove();
        }

        public Builder mergeAllData(WorkoutProto$PhysiqueAll workoutProto$PhysiqueAll) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueReponse) this.instance).mergeAllData(workoutProto$PhysiqueAll);
            return this;
        }

        public Builder mergeImprove(WorkoutProto$ImproveType workoutProto$ImproveType) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueReponse) this.instance).mergeImprove(workoutProto$ImproveType);
            return this;
        }

        public Builder removeCourses(int i) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueReponse) this.instance).removeCourses(i);
            return this;
        }

        public Builder removeSingleData(int i) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueReponse) this.instance).removeSingleData(i);
            return this;
        }

        public Builder setAllData(WorkoutProto$PhysiqueAll workoutProto$PhysiqueAll) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueReponse) this.instance).setAllData(workoutProto$PhysiqueAll);
            return this;
        }

        public Builder setCourses(int i, WorkoutProto$PhysiqueCourse workoutProto$PhysiqueCourse) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueReponse) this.instance).setCourses(i, workoutProto$PhysiqueCourse);
            return this;
        }

        public Builder setImprove(WorkoutProto$ImproveType workoutProto$ImproveType) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueReponse) this.instance).setImprove(workoutProto$ImproveType);
            return this;
        }

        public Builder setSingleData(int i, WorkoutProto$PhysiqueSingle workoutProto$PhysiqueSingle) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueReponse) this.instance).setSingleData(i, workoutProto$PhysiqueSingle);
            return this;
        }

        private Builder() {
            super(WorkoutProto$PhysiqueReponse.DEFAULT_INSTANCE);
        }

        public Builder addCourses(int i, WorkoutProto$PhysiqueCourse workoutProto$PhysiqueCourse) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueReponse) this.instance).addCourses(i, workoutProto$PhysiqueCourse);
            return this;
        }

        public Builder addSingleData(int i, WorkoutProto$PhysiqueSingle workoutProto$PhysiqueSingle) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueReponse) this.instance).addSingleData(i, workoutProto$PhysiqueSingle);
            return this;
        }

        public Builder setAllData(WorkoutProto$PhysiqueAll.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueReponse) this.instance).setAllData(builder.build());
            return this;
        }

        public Builder setCourses(int i, WorkoutProto$PhysiqueCourse.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueReponse) this.instance).setCourses(i, builder.build());
            return this;
        }

        public Builder setImprove(WorkoutProto$ImproveType.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueReponse) this.instance).setImprove(builder.build());
            return this;
        }

        public Builder setSingleData(int i, WorkoutProto$PhysiqueSingle.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueReponse) this.instance).setSingleData(i, builder.build());
            return this;
        }

        public Builder addCourses(WorkoutProto$PhysiqueCourse.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueReponse) this.instance).addCourses(builder.build());
            return this;
        }

        public Builder addSingleData(WorkoutProto$PhysiqueSingle.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueReponse) this.instance).addSingleData(builder.build());
            return this;
        }

        public Builder addCourses(int i, WorkoutProto$PhysiqueCourse.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueReponse) this.instance).addCourses(i, builder.build());
            return this;
        }

        public Builder addSingleData(int i, WorkoutProto$PhysiqueSingle.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueReponse) this.instance).addSingleData(i, builder.build());
            return this;
        }
    }

    static {
        WorkoutProto$PhysiqueReponse workoutProto$PhysiqueReponse = new WorkoutProto$PhysiqueReponse();
        DEFAULT_INSTANCE = workoutProto$PhysiqueReponse;
        GeneratedMessageLite.registerDefaultInstance(WorkoutProto$PhysiqueReponse.class, workoutProto$PhysiqueReponse);
    }

    private WorkoutProto$PhysiqueReponse() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllCourses(Iterable<? extends WorkoutProto$PhysiqueCourse> iterable) {
        ensureCoursesIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.courses_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllSingleData(Iterable<? extends WorkoutProto$PhysiqueSingle> iterable) {
        ensureSingleDataIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.singleData_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addCourses(WorkoutProto$PhysiqueCourse workoutProto$PhysiqueCourse) {
        workoutProto$PhysiqueCourse.getClass();
        ensureCoursesIsMutable();
        this.courses_.add(workoutProto$PhysiqueCourse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addSingleData(WorkoutProto$PhysiqueSingle workoutProto$PhysiqueSingle) {
        workoutProto$PhysiqueSingle.getClass();
        ensureSingleDataIsMutable();
        this.singleData_.add(workoutProto$PhysiqueSingle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAllData() {
        this.allData_ = null;
        this.bitField0_ &= -3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCourses() {
        this.courses_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearImprove() {
        this.improve_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSingleData() {
        this.singleData_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureCoursesIsMutable() {
        Internal.ProtobufList<WorkoutProto$PhysiqueCourse> protobufList = this.courses_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.courses_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    private void ensureSingleDataIsMutable() {
        Internal.ProtobufList<WorkoutProto$PhysiqueSingle> protobufList = this.singleData_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.singleData_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static WorkoutProto$PhysiqueReponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeAllData(WorkoutProto$PhysiqueAll workoutProto$PhysiqueAll) {
        workoutProto$PhysiqueAll.getClass();
        WorkoutProto$PhysiqueAll workoutProto$PhysiqueAll2 = this.allData_;
        if (workoutProto$PhysiqueAll2 == null || workoutProto$PhysiqueAll2 == WorkoutProto$PhysiqueAll.getDefaultInstance()) {
            this.allData_ = workoutProto$PhysiqueAll;
        } else {
            this.allData_ = WorkoutProto$PhysiqueAll.newBuilder(this.allData_).mergeFrom((WorkoutProto$PhysiqueAll.Builder) workoutProto$PhysiqueAll).buildPartial();
        }
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeImprove(WorkoutProto$ImproveType workoutProto$ImproveType) {
        workoutProto$ImproveType.getClass();
        WorkoutProto$ImproveType workoutProto$ImproveType2 = this.improve_;
        if (workoutProto$ImproveType2 == null || workoutProto$ImproveType2 == WorkoutProto$ImproveType.getDefaultInstance()) {
            this.improve_ = workoutProto$ImproveType;
        } else {
            this.improve_ = WorkoutProto$ImproveType.newBuilder(this.improve_).mergeFrom((WorkoutProto$ImproveType.Builder) workoutProto$ImproveType).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WorkoutProto$PhysiqueReponse parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$PhysiqueReponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$PhysiqueReponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WorkoutProto$PhysiqueReponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WorkoutProto$PhysiqueReponse> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeCourses(int i) {
        ensureCoursesIsMutable();
        this.courses_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeSingleData(int i) {
        ensureSingleDataIsMutable();
        this.singleData_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAllData(WorkoutProto$PhysiqueAll workoutProto$PhysiqueAll) {
        workoutProto$PhysiqueAll.getClass();
        this.allData_ = workoutProto$PhysiqueAll;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCourses(int i, WorkoutProto$PhysiqueCourse workoutProto$PhysiqueCourse) {
        workoutProto$PhysiqueCourse.getClass();
        ensureCoursesIsMutable();
        this.courses_.set(i, workoutProto$PhysiqueCourse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setImprove(WorkoutProto$ImproveType workoutProto$ImproveType) {
        workoutProto$ImproveType.getClass();
        this.improve_ = workoutProto$ImproveType;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSingleData(int i, WorkoutProto$PhysiqueSingle workoutProto$PhysiqueSingle) {
        workoutProto$PhysiqueSingle.getClass();
        ensureSingleDataIsMutable();
        this.singleData_.set(i, workoutProto$PhysiqueSingle);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = uvp.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WorkoutProto$PhysiqueReponse();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002\u001b\u0003ဉ\u0001\u0004\u001b", new Object[]{"bitField0_", "improve_", "singleData_", WorkoutProto$PhysiqueSingle.class, "allData_", "courses_", WorkoutProto$PhysiqueCourse.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WorkoutProto$PhysiqueReponse> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WorkoutProto$PhysiqueReponse.class) {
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

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueReponseOrBuilder
    public WorkoutProto$PhysiqueAll getAllData() {
        WorkoutProto$PhysiqueAll workoutProto$PhysiqueAll = this.allData_;
        return workoutProto$PhysiqueAll == null ? WorkoutProto$PhysiqueAll.getDefaultInstance() : workoutProto$PhysiqueAll;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueReponseOrBuilder
    public WorkoutProto$PhysiqueCourse getCourses(int i) {
        return this.courses_.get(i);
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueReponseOrBuilder
    public int getCoursesCount() {
        return this.courses_.size();
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueReponseOrBuilder
    public List<WorkoutProto$PhysiqueCourse> getCoursesList() {
        return this.courses_;
    }

    public WorkoutProto$PhysiqueCourseOrBuilder getCoursesOrBuilder(int i) {
        return this.courses_.get(i);
    }

    public List<? extends WorkoutProto$PhysiqueCourseOrBuilder> getCoursesOrBuilderList() {
        return this.courses_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueReponseOrBuilder
    public WorkoutProto$ImproveType getImprove() {
        WorkoutProto$ImproveType workoutProto$ImproveType = this.improve_;
        return workoutProto$ImproveType == null ? WorkoutProto$ImproveType.getDefaultInstance() : workoutProto$ImproveType;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueReponseOrBuilder
    public WorkoutProto$PhysiqueSingle getSingleData(int i) {
        return this.singleData_.get(i);
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueReponseOrBuilder
    public int getSingleDataCount() {
        return this.singleData_.size();
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueReponseOrBuilder
    public List<WorkoutProto$PhysiqueSingle> getSingleDataList() {
        return this.singleData_;
    }

    public WorkoutProto$PhysiqueSingleOrBuilder getSingleDataOrBuilder(int i) {
        return this.singleData_.get(i);
    }

    public List<? extends WorkoutProto$PhysiqueSingleOrBuilder> getSingleDataOrBuilderList() {
        return this.singleData_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueReponseOrBuilder
    public boolean hasAllData() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueReponseOrBuilder
    public boolean hasImprove() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(WorkoutProto$PhysiqueReponse workoutProto$PhysiqueReponse) {
        return DEFAULT_INSTANCE.createBuilder(workoutProto$PhysiqueReponse);
    }

    public static WorkoutProto$PhysiqueReponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$PhysiqueReponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$PhysiqueReponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$PhysiqueReponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WorkoutProto$PhysiqueReponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WorkoutProto$PhysiqueReponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addCourses(int i, WorkoutProto$PhysiqueCourse workoutProto$PhysiqueCourse) {
        workoutProto$PhysiqueCourse.getClass();
        ensureCoursesIsMutable();
        this.courses_.add(i, workoutProto$PhysiqueCourse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addSingleData(int i, WorkoutProto$PhysiqueSingle workoutProto$PhysiqueSingle) {
        workoutProto$PhysiqueSingle.getClass();
        ensureSingleDataIsMutable();
        this.singleData_.add(i, workoutProto$PhysiqueSingle);
    }

    public static WorkoutProto$PhysiqueReponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$PhysiqueReponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WorkoutProto$PhysiqueReponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WorkoutProto$PhysiqueReponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WorkoutProto$PhysiqueReponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$PhysiqueReponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WorkoutProto$PhysiqueReponse parseFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$PhysiqueReponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$PhysiqueReponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$PhysiqueReponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$PhysiqueReponse parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WorkoutProto$PhysiqueReponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WorkoutProto$PhysiqueReponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$PhysiqueReponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
