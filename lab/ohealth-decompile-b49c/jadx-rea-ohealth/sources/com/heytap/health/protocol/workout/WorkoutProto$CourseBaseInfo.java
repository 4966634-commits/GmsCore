package com.heytap.health.protocol.workout;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.uvp;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public final class WorkoutProto$CourseBaseInfo extends GeneratedMessageLite<WorkoutProto$CourseBaseInfo, Builder> implements WorkoutProto$CourseBaseInfoOrBuilder {
    public static final int ACTION_COUNT_FIELD_NUMBER = 6;
    public static final int ACTION_TYPE_FIELD_NUMBER = 4;
    public static final int COURSE_OTHER_TAG_FIELD_NUMBER = 5;
    public static final int COURSE_TIME_FIELD_NUMBER = 1;
    private static final WorkoutProto$CourseBaseInfo DEFAULT_INSTANCE;
    public static final int MAX_STRENGTH_KG_FIELD_NUMBER = 2;
    private static volatile Parser<WorkoutProto$CourseBaseInfo> PARSER = null;
    public static final int PLAN_ID_FIELD_NUMBER = 9;
    public static final int PRIMARY_MUSCLES_FIELD_NUMBER = 7;
    public static final int SECONDARY_MUSCLES_FIELD_NUMBER = 8;
    public static final int STRENGTH_LEVEL_FIELD_NUMBER = 3;
    public static final int TRAINING_ID_FIELD_NUMBER = 10;
    private static final Internal.ListAdapter.Converter<Integer, WorkoutProto$MuscleId> primaryMuscles_converter_ = new a();
    private static final Internal.ListAdapter.Converter<Integer, WorkoutProto$MuscleId> secondaryMuscles_converter_ = new b();
    private int actionCount_;
    private int actionType_;
    private int bitField0_;
    private int courseTime_;
    private int maxStrengthKg_;
    private long planId_;
    private int primaryMusclesMemoizedSerializedSize;
    private int secondaryMusclesMemoizedSerializedSize;
    private int strengthLevel_;
    private long trainingId_;
    private String courseOtherTag_ = "";
    private Internal.IntList primaryMuscles_ = GeneratedMessageLite.emptyIntList();
    private Internal.IntList secondaryMuscles_ = GeneratedMessageLite.emptyIntList();

    public static final class Builder extends GeneratedMessageLite.Builder<WorkoutProto$CourseBaseInfo, Builder> implements WorkoutProto$CourseBaseInfoOrBuilder {
        public Builder addAllPrimaryMuscles(Iterable<? extends WorkoutProto$MuscleId> iterable) {
            copyOnWrite();
            ((WorkoutProto$CourseBaseInfo) this.instance).addAllPrimaryMuscles(iterable);
            return this;
        }

        public Builder addAllPrimaryMusclesValue(Iterable<Integer> iterable) {
            copyOnWrite();
            ((WorkoutProto$CourseBaseInfo) this.instance).addAllPrimaryMusclesValue(iterable);
            return this;
        }

        public Builder addAllSecondaryMuscles(Iterable<? extends WorkoutProto$MuscleId> iterable) {
            copyOnWrite();
            ((WorkoutProto$CourseBaseInfo) this.instance).addAllSecondaryMuscles(iterable);
            return this;
        }

        public Builder addAllSecondaryMusclesValue(Iterable<Integer> iterable) {
            copyOnWrite();
            ((WorkoutProto$CourseBaseInfo) this.instance).addAllSecondaryMusclesValue(iterable);
            return this;
        }

        public Builder addPrimaryMuscles(WorkoutProto$MuscleId workoutProto$MuscleId) {
            copyOnWrite();
            ((WorkoutProto$CourseBaseInfo) this.instance).addPrimaryMuscles(workoutProto$MuscleId);
            return this;
        }

        public Builder addPrimaryMusclesValue(int i) {
            copyOnWrite();
            ((WorkoutProto$CourseBaseInfo) this.instance).addPrimaryMusclesValue(i);
            return this;
        }

        public Builder addSecondaryMuscles(WorkoutProto$MuscleId workoutProto$MuscleId) {
            copyOnWrite();
            ((WorkoutProto$CourseBaseInfo) this.instance).addSecondaryMuscles(workoutProto$MuscleId);
            return this;
        }

        public Builder addSecondaryMusclesValue(int i) {
            copyOnWrite();
            ((WorkoutProto$CourseBaseInfo) this.instance).addSecondaryMusclesValue(i);
            return this;
        }

        public Builder clearActionCount() {
            copyOnWrite();
            ((WorkoutProto$CourseBaseInfo) this.instance).clearActionCount();
            return this;
        }

        public Builder clearActionType() {
            copyOnWrite();
            ((WorkoutProto$CourseBaseInfo) this.instance).clearActionType();
            return this;
        }

        public Builder clearCourseOtherTag() {
            copyOnWrite();
            ((WorkoutProto$CourseBaseInfo) this.instance).clearCourseOtherTag();
            return this;
        }

        public Builder clearCourseTime() {
            copyOnWrite();
            ((WorkoutProto$CourseBaseInfo) this.instance).clearCourseTime();
            return this;
        }

        public Builder clearMaxStrengthKg() {
            copyOnWrite();
            ((WorkoutProto$CourseBaseInfo) this.instance).clearMaxStrengthKg();
            return this;
        }

        public Builder clearPlanId() {
            copyOnWrite();
            ((WorkoutProto$CourseBaseInfo) this.instance).clearPlanId();
            return this;
        }

        public Builder clearPrimaryMuscles() {
            copyOnWrite();
            ((WorkoutProto$CourseBaseInfo) this.instance).clearPrimaryMuscles();
            return this;
        }

        public Builder clearSecondaryMuscles() {
            copyOnWrite();
            ((WorkoutProto$CourseBaseInfo) this.instance).clearSecondaryMuscles();
            return this;
        }

        public Builder clearStrengthLevel() {
            copyOnWrite();
            ((WorkoutProto$CourseBaseInfo) this.instance).clearStrengthLevel();
            return this;
        }

        public Builder clearTrainingId() {
            copyOnWrite();
            ((WorkoutProto$CourseBaseInfo) this.instance).clearTrainingId();
            return this;
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
        public int getActionCount() {
            return ((WorkoutProto$CourseBaseInfo) this.instance).getActionCount();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
        public int getActionType() {
            return ((WorkoutProto$CourseBaseInfo) this.instance).getActionType();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
        public String getCourseOtherTag() {
            return ((WorkoutProto$CourseBaseInfo) this.instance).getCourseOtherTag();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
        public ByteString getCourseOtherTagBytes() {
            return ((WorkoutProto$CourseBaseInfo) this.instance).getCourseOtherTagBytes();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
        public int getCourseTime() {
            return ((WorkoutProto$CourseBaseInfo) this.instance).getCourseTime();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
        public int getMaxStrengthKg() {
            return ((WorkoutProto$CourseBaseInfo) this.instance).getMaxStrengthKg();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
        public long getPlanId() {
            return ((WorkoutProto$CourseBaseInfo) this.instance).getPlanId();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
        public WorkoutProto$MuscleId getPrimaryMuscles(int i) {
            return ((WorkoutProto$CourseBaseInfo) this.instance).getPrimaryMuscles(i);
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
        public int getPrimaryMusclesCount() {
            return ((WorkoutProto$CourseBaseInfo) this.instance).getPrimaryMusclesCount();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
        public List<WorkoutProto$MuscleId> getPrimaryMusclesList() {
            return ((WorkoutProto$CourseBaseInfo) this.instance).getPrimaryMusclesList();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
        public int getPrimaryMusclesValue(int i) {
            return ((WorkoutProto$CourseBaseInfo) this.instance).getPrimaryMusclesValue(i);
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
        public List<Integer> getPrimaryMusclesValueList() {
            return Collections.unmodifiableList(((WorkoutProto$CourseBaseInfo) this.instance).getPrimaryMusclesValueList());
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
        public WorkoutProto$MuscleId getSecondaryMuscles(int i) {
            return ((WorkoutProto$CourseBaseInfo) this.instance).getSecondaryMuscles(i);
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
        public int getSecondaryMusclesCount() {
            return ((WorkoutProto$CourseBaseInfo) this.instance).getSecondaryMusclesCount();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
        public List<WorkoutProto$MuscleId> getSecondaryMusclesList() {
            return ((WorkoutProto$CourseBaseInfo) this.instance).getSecondaryMusclesList();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
        public int getSecondaryMusclesValue(int i) {
            return ((WorkoutProto$CourseBaseInfo) this.instance).getSecondaryMusclesValue(i);
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
        public List<Integer> getSecondaryMusclesValueList() {
            return Collections.unmodifiableList(((WorkoutProto$CourseBaseInfo) this.instance).getSecondaryMusclesValueList());
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
        public int getStrengthLevel() {
            return ((WorkoutProto$CourseBaseInfo) this.instance).getStrengthLevel();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
        public long getTrainingId() {
            return ((WorkoutProto$CourseBaseInfo) this.instance).getTrainingId();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
        public boolean hasPlanId() {
            return ((WorkoutProto$CourseBaseInfo) this.instance).hasPlanId();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
        public boolean hasTrainingId() {
            return ((WorkoutProto$CourseBaseInfo) this.instance).hasTrainingId();
        }

        public Builder setActionCount(int i) {
            copyOnWrite();
            ((WorkoutProto$CourseBaseInfo) this.instance).setActionCount(i);
            return this;
        }

        public Builder setActionType(int i) {
            copyOnWrite();
            ((WorkoutProto$CourseBaseInfo) this.instance).setActionType(i);
            return this;
        }

        public Builder setCourseOtherTag(String str) {
            copyOnWrite();
            ((WorkoutProto$CourseBaseInfo) this.instance).setCourseOtherTag(str);
            return this;
        }

        public Builder setCourseOtherTagBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((WorkoutProto$CourseBaseInfo) this.instance).setCourseOtherTagBytes(byteString);
            return this;
        }

        public Builder setCourseTime(int i) {
            copyOnWrite();
            ((WorkoutProto$CourseBaseInfo) this.instance).setCourseTime(i);
            return this;
        }

        public Builder setMaxStrengthKg(int i) {
            copyOnWrite();
            ((WorkoutProto$CourseBaseInfo) this.instance).setMaxStrengthKg(i);
            return this;
        }

        public Builder setPlanId(long j) {
            copyOnWrite();
            ((WorkoutProto$CourseBaseInfo) this.instance).setPlanId(j);
            return this;
        }

        public Builder setPrimaryMuscles(int i, WorkoutProto$MuscleId workoutProto$MuscleId) {
            copyOnWrite();
            ((WorkoutProto$CourseBaseInfo) this.instance).setPrimaryMuscles(i, workoutProto$MuscleId);
            return this;
        }

        public Builder setPrimaryMusclesValue(int i, int i2) {
            copyOnWrite();
            ((WorkoutProto$CourseBaseInfo) this.instance).setPrimaryMusclesValue(i, i2);
            return this;
        }

        public Builder setSecondaryMuscles(int i, WorkoutProto$MuscleId workoutProto$MuscleId) {
            copyOnWrite();
            ((WorkoutProto$CourseBaseInfo) this.instance).setSecondaryMuscles(i, workoutProto$MuscleId);
            return this;
        }

        public Builder setSecondaryMusclesValue(int i, int i2) {
            copyOnWrite();
            ((WorkoutProto$CourseBaseInfo) this.instance).setSecondaryMusclesValue(i, i2);
            return this;
        }

        public Builder setStrengthLevel(int i) {
            copyOnWrite();
            ((WorkoutProto$CourseBaseInfo) this.instance).setStrengthLevel(i);
            return this;
        }

        public Builder setTrainingId(long j) {
            copyOnWrite();
            ((WorkoutProto$CourseBaseInfo) this.instance).setTrainingId(j);
            return this;
        }

        private Builder() {
            super(WorkoutProto$CourseBaseInfo.DEFAULT_INSTANCE);
        }
    }

    public class a implements Internal.ListAdapter.Converter<Integer, WorkoutProto$MuscleId> {
        @Override // com.google.protobuf.Internal.ListAdapter.Converter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WorkoutProto$MuscleId convert(Integer num) {
            WorkoutProto$MuscleId workoutProto$MuscleIdForNumber = WorkoutProto$MuscleId.forNumber(num.intValue());
            return workoutProto$MuscleIdForNumber == null ? WorkoutProto$MuscleId.UNRECOGNIZED : workoutProto$MuscleIdForNumber;
        }
    }

    public class b implements Internal.ListAdapter.Converter<Integer, WorkoutProto$MuscleId> {
        @Override // com.google.protobuf.Internal.ListAdapter.Converter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WorkoutProto$MuscleId convert(Integer num) {
            WorkoutProto$MuscleId workoutProto$MuscleIdForNumber = WorkoutProto$MuscleId.forNumber(num.intValue());
            return workoutProto$MuscleIdForNumber == null ? WorkoutProto$MuscleId.UNRECOGNIZED : workoutProto$MuscleIdForNumber;
        }
    }

    static {
        WorkoutProto$CourseBaseInfo workoutProto$CourseBaseInfo = new WorkoutProto$CourseBaseInfo();
        DEFAULT_INSTANCE = workoutProto$CourseBaseInfo;
        GeneratedMessageLite.registerDefaultInstance(WorkoutProto$CourseBaseInfo.class, workoutProto$CourseBaseInfo);
    }

    private WorkoutProto$CourseBaseInfo() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllPrimaryMuscles(Iterable<? extends WorkoutProto$MuscleId> iterable) {
        ensurePrimaryMusclesIsMutable();
        Iterator<? extends WorkoutProto$MuscleId> it = iterable.iterator();
        while (it.hasNext()) {
            this.primaryMuscles_.addInt(it.next().getNumber());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllPrimaryMusclesValue(Iterable<Integer> iterable) {
        ensurePrimaryMusclesIsMutable();
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            this.primaryMuscles_.addInt(it.next().intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllSecondaryMuscles(Iterable<? extends WorkoutProto$MuscleId> iterable) {
        ensureSecondaryMusclesIsMutable();
        Iterator<? extends WorkoutProto$MuscleId> it = iterable.iterator();
        while (it.hasNext()) {
            this.secondaryMuscles_.addInt(it.next().getNumber());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllSecondaryMusclesValue(Iterable<Integer> iterable) {
        ensureSecondaryMusclesIsMutable();
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            this.secondaryMuscles_.addInt(it.next().intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addPrimaryMuscles(WorkoutProto$MuscleId workoutProto$MuscleId) {
        workoutProto$MuscleId.getClass();
        ensurePrimaryMusclesIsMutable();
        this.primaryMuscles_.addInt(workoutProto$MuscleId.getNumber());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addPrimaryMusclesValue(int i) {
        ensurePrimaryMusclesIsMutable();
        this.primaryMuscles_.addInt(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addSecondaryMuscles(WorkoutProto$MuscleId workoutProto$MuscleId) {
        workoutProto$MuscleId.getClass();
        ensureSecondaryMusclesIsMutable();
        this.secondaryMuscles_.addInt(workoutProto$MuscleId.getNumber());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addSecondaryMusclesValue(int i) {
        ensureSecondaryMusclesIsMutable();
        this.secondaryMuscles_.addInt(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearActionCount() {
        this.actionCount_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearActionType() {
        this.actionType_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCourseOtherTag() {
        this.courseOtherTag_ = getDefaultInstance().getCourseOtherTag();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCourseTime() {
        this.courseTime_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMaxStrengthKg() {
        this.maxStrengthKg_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPlanId() {
        this.bitField0_ &= -2;
        this.planId_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPrimaryMuscles() {
        this.primaryMuscles_ = GeneratedMessageLite.emptyIntList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSecondaryMuscles() {
        this.secondaryMuscles_ = GeneratedMessageLite.emptyIntList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStrengthLevel() {
        this.strengthLevel_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTrainingId() {
        this.bitField0_ &= -3;
        this.trainingId_ = 0L;
    }

    private void ensurePrimaryMusclesIsMutable() {
        Internal.IntList intList = this.primaryMuscles_;
        if (intList.isModifiable()) {
            return;
        }
        this.primaryMuscles_ = GeneratedMessageLite.mutableCopy(intList);
    }

    private void ensureSecondaryMusclesIsMutable() {
        Internal.IntList intList = this.secondaryMuscles_;
        if (intList.isModifiable()) {
            return;
        }
        this.secondaryMuscles_ = GeneratedMessageLite.mutableCopy(intList);
    }

    public static WorkoutProto$CourseBaseInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WorkoutProto$CourseBaseInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$CourseBaseInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$CourseBaseInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseBaseInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WorkoutProto$CourseBaseInfo> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setActionCount(int i) {
        this.actionCount_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setActionType(int i) {
        this.actionType_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCourseOtherTag(String str) {
        str.getClass();
        this.courseOtherTag_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCourseOtherTagBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.courseOtherTag_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCourseTime(int i) {
        this.courseTime_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMaxStrengthKg(int i) {
        this.maxStrengthKg_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlanId(long j) {
        this.bitField0_ |= 1;
        this.planId_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPrimaryMuscles(int i, WorkoutProto$MuscleId workoutProto$MuscleId) {
        workoutProto$MuscleId.getClass();
        ensurePrimaryMusclesIsMutable();
        this.primaryMuscles_.setInt(i, workoutProto$MuscleId.getNumber());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPrimaryMusclesValue(int i, int i2) {
        ensurePrimaryMusclesIsMutable();
        this.primaryMuscles_.setInt(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSecondaryMuscles(int i, WorkoutProto$MuscleId workoutProto$MuscleId) {
        workoutProto$MuscleId.getClass();
        ensureSecondaryMusclesIsMutable();
        this.secondaryMuscles_.setInt(i, workoutProto$MuscleId.getNumber());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSecondaryMusclesValue(int i, int i2) {
        ensureSecondaryMusclesIsMutable();
        this.secondaryMuscles_.setInt(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStrengthLevel(int i) {
        this.strengthLevel_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTrainingId(long j) {
        this.bitField0_ |= 2;
        this.trainingId_ = j;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = uvp.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WorkoutProto$CourseBaseInfo();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\n\u0000\u0001\u0001\n\n\u0000\u0002\u0000\u0001\u000b\u0002\u000b\u0003\u000b\u0004\u000b\u0005Ȉ\u0006\u000b\u0007,\b,\tဂ\u0000\nဂ\u0001", new Object[]{"bitField0_", "courseTime_", "maxStrengthKg_", "strengthLevel_", "actionType_", "courseOtherTag_", "actionCount_", "primaryMuscles_", "secondaryMuscles_", "planId_", "trainingId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WorkoutProto$CourseBaseInfo> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WorkoutProto$CourseBaseInfo.class) {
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

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
    public int getActionCount() {
        return this.actionCount_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
    public int getActionType() {
        return this.actionType_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
    public String getCourseOtherTag() {
        return this.courseOtherTag_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
    public ByteString getCourseOtherTagBytes() {
        return ByteString.copyFromUtf8(this.courseOtherTag_);
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
    public int getCourseTime() {
        return this.courseTime_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
    public int getMaxStrengthKg() {
        return this.maxStrengthKg_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
    public long getPlanId() {
        return this.planId_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
    public WorkoutProto$MuscleId getPrimaryMuscles(int i) {
        WorkoutProto$MuscleId workoutProto$MuscleIdForNumber = WorkoutProto$MuscleId.forNumber(this.primaryMuscles_.getInt(i));
        return workoutProto$MuscleIdForNumber == null ? WorkoutProto$MuscleId.UNRECOGNIZED : workoutProto$MuscleIdForNumber;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
    public int getPrimaryMusclesCount() {
        return this.primaryMuscles_.size();
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
    public List<WorkoutProto$MuscleId> getPrimaryMusclesList() {
        return new Internal.ListAdapter(this.primaryMuscles_, primaryMuscles_converter_);
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
    public int getPrimaryMusclesValue(int i) {
        return this.primaryMuscles_.getInt(i);
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
    public List<Integer> getPrimaryMusclesValueList() {
        return this.primaryMuscles_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
    public WorkoutProto$MuscleId getSecondaryMuscles(int i) {
        WorkoutProto$MuscleId workoutProto$MuscleIdForNumber = WorkoutProto$MuscleId.forNumber(this.secondaryMuscles_.getInt(i));
        return workoutProto$MuscleIdForNumber == null ? WorkoutProto$MuscleId.UNRECOGNIZED : workoutProto$MuscleIdForNumber;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
    public int getSecondaryMusclesCount() {
        return this.secondaryMuscles_.size();
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
    public List<WorkoutProto$MuscleId> getSecondaryMusclesList() {
        return new Internal.ListAdapter(this.secondaryMuscles_, secondaryMuscles_converter_);
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
    public int getSecondaryMusclesValue(int i) {
        return this.secondaryMuscles_.getInt(i);
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
    public List<Integer> getSecondaryMusclesValueList() {
        return this.secondaryMuscles_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
    public int getStrengthLevel() {
        return this.strengthLevel_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
    public long getTrainingId() {
        return this.trainingId_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
    public boolean hasPlanId() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseBaseInfoOrBuilder
    public boolean hasTrainingId() {
        return (this.bitField0_ & 2) != 0;
    }

    public static Builder newBuilder(WorkoutProto$CourseBaseInfo workoutProto$CourseBaseInfo) {
        return DEFAULT_INSTANCE.createBuilder(workoutProto$CourseBaseInfo);
    }

    public static WorkoutProto$CourseBaseInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$CourseBaseInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$CourseBaseInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseBaseInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WorkoutProto$CourseBaseInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseBaseInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WorkoutProto$CourseBaseInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseBaseInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WorkoutProto$CourseBaseInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseBaseInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WorkoutProto$CourseBaseInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseBaseInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WorkoutProto$CourseBaseInfo parseFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$CourseBaseInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$CourseBaseInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$CourseBaseInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$CourseBaseInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WorkoutProto$CourseBaseInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WorkoutProto$CourseBaseInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$CourseBaseInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
