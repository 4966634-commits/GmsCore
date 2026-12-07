package com.heytap.health.protocol.fitness;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.iv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class FitnessProtoV2$StrengthCourseData extends GeneratedMessageLite<FitnessProtoV2$StrengthCourseData, Builder> implements FitnessProtoV2$StrengthCourseDataOrBuilder {
    public static final int COUNTTYPE_FIELD_NUMBER = 3;
    public static final int COUNTVALUE_FIELD_NUMBER = 4;
    private static final FitnessProtoV2$StrengthCourseData DEFAULT_INSTANCE;
    public static final int DURATION_FIELD_NUMBER = 7;
    public static final int EXERCISETYPE_FIELD_NUMBER = 2;
    public static final int GROUPID_FIELD_NUMBER = 9;
    public static final int INNERSERIAL_FIELD_NUMBER = 10;
    private static volatile Parser<FitnessProtoV2$StrengthCourseData> PARSER = null;
    public static final int RESTDURATION_FIELD_NUMBER = 8;
    public static final int SEQID_FIELD_NUMBER = 1;
    public static final int WEIGHTTYPE_FIELD_NUMBER = 5;
    public static final int WEIGHT_FIELD_NUMBER = 6;
    private int seqIdMemoizedSerializedSize = -1;
    private int exerciseTypeMemoizedSerializedSize = -1;
    private int countTypeMemoizedSerializedSize = -1;
    private int countValueMemoizedSerializedSize = -1;
    private int weightTypeMemoizedSerializedSize = -1;
    private int weightMemoizedSerializedSize = -1;
    private int durationMemoizedSerializedSize = -1;
    private int restDurationMemoizedSerializedSize = -1;
    private int groupIdMemoizedSerializedSize = -1;
    private int innerSerialMemoizedSerializedSize = -1;
    private Internal.IntList seqId_ = GeneratedMessageLite.emptyIntList();
    private Internal.IntList exerciseType_ = GeneratedMessageLite.emptyIntList();
    private Internal.IntList countType_ = GeneratedMessageLite.emptyIntList();
    private Internal.IntList countValue_ = GeneratedMessageLite.emptyIntList();
    private Internal.IntList weightType_ = GeneratedMessageLite.emptyIntList();
    private Internal.IntList weight_ = GeneratedMessageLite.emptyIntList();
    private Internal.IntList duration_ = GeneratedMessageLite.emptyIntList();
    private Internal.IntList restDuration_ = GeneratedMessageLite.emptyIntList();
    private Internal.IntList groupId_ = GeneratedMessageLite.emptyIntList();
    private Internal.IntList innerSerial_ = GeneratedMessageLite.emptyIntList();

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProtoV2$StrengthCourseData, Builder> implements FitnessProtoV2$StrengthCourseDataOrBuilder {
        public Builder addAllCountType(Iterable<? extends Integer> iterable) {
            copyOnWrite();
            ((FitnessProtoV2$StrengthCourseData) this.instance).addAllCountType(iterable);
            return this;
        }

        public Builder addAllCountValue(Iterable<? extends Integer> iterable) {
            copyOnWrite();
            ((FitnessProtoV2$StrengthCourseData) this.instance).addAllCountValue(iterable);
            return this;
        }

        public Builder addAllDuration(Iterable<? extends Integer> iterable) {
            copyOnWrite();
            ((FitnessProtoV2$StrengthCourseData) this.instance).addAllDuration(iterable);
            return this;
        }

        public Builder addAllExerciseType(Iterable<? extends Integer> iterable) {
            copyOnWrite();
            ((FitnessProtoV2$StrengthCourseData) this.instance).addAllExerciseType(iterable);
            return this;
        }

        public Builder addAllGroupId(Iterable<? extends Integer> iterable) {
            copyOnWrite();
            ((FitnessProtoV2$StrengthCourseData) this.instance).addAllGroupId(iterable);
            return this;
        }

        public Builder addAllInnerSerial(Iterable<? extends Integer> iterable) {
            copyOnWrite();
            ((FitnessProtoV2$StrengthCourseData) this.instance).addAllInnerSerial(iterable);
            return this;
        }

        public Builder addAllRestDuration(Iterable<? extends Integer> iterable) {
            copyOnWrite();
            ((FitnessProtoV2$StrengthCourseData) this.instance).addAllRestDuration(iterable);
            return this;
        }

        public Builder addAllSeqId(Iterable<? extends Integer> iterable) {
            copyOnWrite();
            ((FitnessProtoV2$StrengthCourseData) this.instance).addAllSeqId(iterable);
            return this;
        }

        public Builder addAllWeight(Iterable<? extends Integer> iterable) {
            copyOnWrite();
            ((FitnessProtoV2$StrengthCourseData) this.instance).addAllWeight(iterable);
            return this;
        }

        public Builder addAllWeightType(Iterable<? extends Integer> iterable) {
            copyOnWrite();
            ((FitnessProtoV2$StrengthCourseData) this.instance).addAllWeightType(iterable);
            return this;
        }

        public Builder addCountType(int i) {
            copyOnWrite();
            ((FitnessProtoV2$StrengthCourseData) this.instance).addCountType(i);
            return this;
        }

        public Builder addCountValue(int i) {
            copyOnWrite();
            ((FitnessProtoV2$StrengthCourseData) this.instance).addCountValue(i);
            return this;
        }

        public Builder addDuration(int i) {
            copyOnWrite();
            ((FitnessProtoV2$StrengthCourseData) this.instance).addDuration(i);
            return this;
        }

        public Builder addExerciseType(int i) {
            copyOnWrite();
            ((FitnessProtoV2$StrengthCourseData) this.instance).addExerciseType(i);
            return this;
        }

        public Builder addGroupId(int i) {
            copyOnWrite();
            ((FitnessProtoV2$StrengthCourseData) this.instance).addGroupId(i);
            return this;
        }

        public Builder addInnerSerial(int i) {
            copyOnWrite();
            ((FitnessProtoV2$StrengthCourseData) this.instance).addInnerSerial(i);
            return this;
        }

        public Builder addRestDuration(int i) {
            copyOnWrite();
            ((FitnessProtoV2$StrengthCourseData) this.instance).addRestDuration(i);
            return this;
        }

        public Builder addSeqId(int i) {
            copyOnWrite();
            ((FitnessProtoV2$StrengthCourseData) this.instance).addSeqId(i);
            return this;
        }

        public Builder addWeight(int i) {
            copyOnWrite();
            ((FitnessProtoV2$StrengthCourseData) this.instance).addWeight(i);
            return this;
        }

        public Builder addWeightType(int i) {
            copyOnWrite();
            ((FitnessProtoV2$StrengthCourseData) this.instance).addWeightType(i);
            return this;
        }

        public Builder clearCountType() {
            copyOnWrite();
            ((FitnessProtoV2$StrengthCourseData) this.instance).clearCountType();
            return this;
        }

        public Builder clearCountValue() {
            copyOnWrite();
            ((FitnessProtoV2$StrengthCourseData) this.instance).clearCountValue();
            return this;
        }

        public Builder clearDuration() {
            copyOnWrite();
            ((FitnessProtoV2$StrengthCourseData) this.instance).clearDuration();
            return this;
        }

        public Builder clearExerciseType() {
            copyOnWrite();
            ((FitnessProtoV2$StrengthCourseData) this.instance).clearExerciseType();
            return this;
        }

        public Builder clearGroupId() {
            copyOnWrite();
            ((FitnessProtoV2$StrengthCourseData) this.instance).clearGroupId();
            return this;
        }

        public Builder clearInnerSerial() {
            copyOnWrite();
            ((FitnessProtoV2$StrengthCourseData) this.instance).clearInnerSerial();
            return this;
        }

        public Builder clearRestDuration() {
            copyOnWrite();
            ((FitnessProtoV2$StrengthCourseData) this.instance).clearRestDuration();
            return this;
        }

        public Builder clearSeqId() {
            copyOnWrite();
            ((FitnessProtoV2$StrengthCourseData) this.instance).clearSeqId();
            return this;
        }

        public Builder clearWeight() {
            copyOnWrite();
            ((FitnessProtoV2$StrengthCourseData) this.instance).clearWeight();
            return this;
        }

        public Builder clearWeightType() {
            copyOnWrite();
            ((FitnessProtoV2$StrengthCourseData) this.instance).clearWeightType();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
        public int getCountType(int i) {
            return ((FitnessProtoV2$StrengthCourseData) this.instance).getCountType(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
        public int getCountTypeCount() {
            return ((FitnessProtoV2$StrengthCourseData) this.instance).getCountTypeCount();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
        public List<Integer> getCountTypeList() {
            return Collections.unmodifiableList(((FitnessProtoV2$StrengthCourseData) this.instance).getCountTypeList());
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
        public int getCountValue(int i) {
            return ((FitnessProtoV2$StrengthCourseData) this.instance).getCountValue(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
        public int getCountValueCount() {
            return ((FitnessProtoV2$StrengthCourseData) this.instance).getCountValueCount();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
        public List<Integer> getCountValueList() {
            return Collections.unmodifiableList(((FitnessProtoV2$StrengthCourseData) this.instance).getCountValueList());
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
        public int getDuration(int i) {
            return ((FitnessProtoV2$StrengthCourseData) this.instance).getDuration(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
        public int getDurationCount() {
            return ((FitnessProtoV2$StrengthCourseData) this.instance).getDurationCount();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
        public List<Integer> getDurationList() {
            return Collections.unmodifiableList(((FitnessProtoV2$StrengthCourseData) this.instance).getDurationList());
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
        public int getExerciseType(int i) {
            return ((FitnessProtoV2$StrengthCourseData) this.instance).getExerciseType(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
        public int getExerciseTypeCount() {
            return ((FitnessProtoV2$StrengthCourseData) this.instance).getExerciseTypeCount();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
        public List<Integer> getExerciseTypeList() {
            return Collections.unmodifiableList(((FitnessProtoV2$StrengthCourseData) this.instance).getExerciseTypeList());
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
        public int getGroupId(int i) {
            return ((FitnessProtoV2$StrengthCourseData) this.instance).getGroupId(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
        public int getGroupIdCount() {
            return ((FitnessProtoV2$StrengthCourseData) this.instance).getGroupIdCount();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
        public List<Integer> getGroupIdList() {
            return Collections.unmodifiableList(((FitnessProtoV2$StrengthCourseData) this.instance).getGroupIdList());
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
        public int getInnerSerial(int i) {
            return ((FitnessProtoV2$StrengthCourseData) this.instance).getInnerSerial(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
        public int getInnerSerialCount() {
            return ((FitnessProtoV2$StrengthCourseData) this.instance).getInnerSerialCount();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
        public List<Integer> getInnerSerialList() {
            return Collections.unmodifiableList(((FitnessProtoV2$StrengthCourseData) this.instance).getInnerSerialList());
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
        public int getRestDuration(int i) {
            return ((FitnessProtoV2$StrengthCourseData) this.instance).getRestDuration(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
        public int getRestDurationCount() {
            return ((FitnessProtoV2$StrengthCourseData) this.instance).getRestDurationCount();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
        public List<Integer> getRestDurationList() {
            return Collections.unmodifiableList(((FitnessProtoV2$StrengthCourseData) this.instance).getRestDurationList());
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
        public int getSeqId(int i) {
            return ((FitnessProtoV2$StrengthCourseData) this.instance).getSeqId(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
        public int getSeqIdCount() {
            return ((FitnessProtoV2$StrengthCourseData) this.instance).getSeqIdCount();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
        public List<Integer> getSeqIdList() {
            return Collections.unmodifiableList(((FitnessProtoV2$StrengthCourseData) this.instance).getSeqIdList());
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
        public int getWeight(int i) {
            return ((FitnessProtoV2$StrengthCourseData) this.instance).getWeight(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
        public int getWeightCount() {
            return ((FitnessProtoV2$StrengthCourseData) this.instance).getWeightCount();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
        public List<Integer> getWeightList() {
            return Collections.unmodifiableList(((FitnessProtoV2$StrengthCourseData) this.instance).getWeightList());
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
        public int getWeightType(int i) {
            return ((FitnessProtoV2$StrengthCourseData) this.instance).getWeightType(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
        public int getWeightTypeCount() {
            return ((FitnessProtoV2$StrengthCourseData) this.instance).getWeightTypeCount();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
        public List<Integer> getWeightTypeList() {
            return Collections.unmodifiableList(((FitnessProtoV2$StrengthCourseData) this.instance).getWeightTypeList());
        }

        public Builder setCountType(int i, int i2) {
            copyOnWrite();
            ((FitnessProtoV2$StrengthCourseData) this.instance).setCountType(i, i2);
            return this;
        }

        public Builder setCountValue(int i, int i2) {
            copyOnWrite();
            ((FitnessProtoV2$StrengthCourseData) this.instance).setCountValue(i, i2);
            return this;
        }

        public Builder setDuration(int i, int i2) {
            copyOnWrite();
            ((FitnessProtoV2$StrengthCourseData) this.instance).setDuration(i, i2);
            return this;
        }

        public Builder setExerciseType(int i, int i2) {
            copyOnWrite();
            ((FitnessProtoV2$StrengthCourseData) this.instance).setExerciseType(i, i2);
            return this;
        }

        public Builder setGroupId(int i, int i2) {
            copyOnWrite();
            ((FitnessProtoV2$StrengthCourseData) this.instance).setGroupId(i, i2);
            return this;
        }

        public Builder setInnerSerial(int i, int i2) {
            copyOnWrite();
            ((FitnessProtoV2$StrengthCourseData) this.instance).setInnerSerial(i, i2);
            return this;
        }

        public Builder setRestDuration(int i, int i2) {
            copyOnWrite();
            ((FitnessProtoV2$StrengthCourseData) this.instance).setRestDuration(i, i2);
            return this;
        }

        public Builder setSeqId(int i, int i2) {
            copyOnWrite();
            ((FitnessProtoV2$StrengthCourseData) this.instance).setSeqId(i, i2);
            return this;
        }

        public Builder setWeight(int i, int i2) {
            copyOnWrite();
            ((FitnessProtoV2$StrengthCourseData) this.instance).setWeight(i, i2);
            return this;
        }

        public Builder setWeightType(int i, int i2) {
            copyOnWrite();
            ((FitnessProtoV2$StrengthCourseData) this.instance).setWeightType(i, i2);
            return this;
        }

        private Builder() {
            super(FitnessProtoV2$StrengthCourseData.DEFAULT_INSTANCE);
        }
    }

    static {
        FitnessProtoV2$StrengthCourseData fitnessProtoV2$StrengthCourseData = new FitnessProtoV2$StrengthCourseData();
        DEFAULT_INSTANCE = fitnessProtoV2$StrengthCourseData;
        GeneratedMessageLite.registerDefaultInstance(FitnessProtoV2$StrengthCourseData.class, fitnessProtoV2$StrengthCourseData);
    }

    private FitnessProtoV2$StrengthCourseData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllCountType(Iterable<? extends Integer> iterable) {
        ensureCountTypeIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.countType_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllCountValue(Iterable<? extends Integer> iterable) {
        ensureCountValueIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.countValue_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllDuration(Iterable<? extends Integer> iterable) {
        ensureDurationIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.duration_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllExerciseType(Iterable<? extends Integer> iterable) {
        ensureExerciseTypeIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.exerciseType_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllGroupId(Iterable<? extends Integer> iterable) {
        ensureGroupIdIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.groupId_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllInnerSerial(Iterable<? extends Integer> iterable) {
        ensureInnerSerialIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.innerSerial_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllRestDuration(Iterable<? extends Integer> iterable) {
        ensureRestDurationIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.restDuration_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllSeqId(Iterable<? extends Integer> iterable) {
        ensureSeqIdIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.seqId_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllWeight(Iterable<? extends Integer> iterable) {
        ensureWeightIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.weight_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllWeightType(Iterable<? extends Integer> iterable) {
        ensureWeightTypeIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.weightType_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addCountType(int i) {
        ensureCountTypeIsMutable();
        this.countType_.addInt(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addCountValue(int i) {
        ensureCountValueIsMutable();
        this.countValue_.addInt(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addDuration(int i) {
        ensureDurationIsMutable();
        this.duration_.addInt(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addExerciseType(int i) {
        ensureExerciseTypeIsMutable();
        this.exerciseType_.addInt(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addGroupId(int i) {
        ensureGroupIdIsMutable();
        this.groupId_.addInt(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addInnerSerial(int i) {
        ensureInnerSerialIsMutable();
        this.innerSerial_.addInt(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRestDuration(int i) {
        ensureRestDurationIsMutable();
        this.restDuration_.addInt(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addSeqId(int i) {
        ensureSeqIdIsMutable();
        this.seqId_.addInt(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addWeight(int i) {
        ensureWeightIsMutable();
        this.weight_.addInt(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addWeightType(int i) {
        ensureWeightTypeIsMutable();
        this.weightType_.addInt(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCountType() {
        this.countType_ = GeneratedMessageLite.emptyIntList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCountValue() {
        this.countValue_ = GeneratedMessageLite.emptyIntList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDuration() {
        this.duration_ = GeneratedMessageLite.emptyIntList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearExerciseType() {
        this.exerciseType_ = GeneratedMessageLite.emptyIntList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearGroupId() {
        this.groupId_ = GeneratedMessageLite.emptyIntList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearInnerSerial() {
        this.innerSerial_ = GeneratedMessageLite.emptyIntList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRestDuration() {
        this.restDuration_ = GeneratedMessageLite.emptyIntList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSeqId() {
        this.seqId_ = GeneratedMessageLite.emptyIntList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearWeight() {
        this.weight_ = GeneratedMessageLite.emptyIntList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearWeightType() {
        this.weightType_ = GeneratedMessageLite.emptyIntList();
    }

    private void ensureCountTypeIsMutable() {
        Internal.IntList intList = this.countType_;
        if (intList.isModifiable()) {
            return;
        }
        this.countType_ = GeneratedMessageLite.mutableCopy(intList);
    }

    private void ensureCountValueIsMutable() {
        Internal.IntList intList = this.countValue_;
        if (intList.isModifiable()) {
            return;
        }
        this.countValue_ = GeneratedMessageLite.mutableCopy(intList);
    }

    private void ensureDurationIsMutable() {
        Internal.IntList intList = this.duration_;
        if (intList.isModifiable()) {
            return;
        }
        this.duration_ = GeneratedMessageLite.mutableCopy(intList);
    }

    private void ensureExerciseTypeIsMutable() {
        Internal.IntList intList = this.exerciseType_;
        if (intList.isModifiable()) {
            return;
        }
        this.exerciseType_ = GeneratedMessageLite.mutableCopy(intList);
    }

    private void ensureGroupIdIsMutable() {
        Internal.IntList intList = this.groupId_;
        if (intList.isModifiable()) {
            return;
        }
        this.groupId_ = GeneratedMessageLite.mutableCopy(intList);
    }

    private void ensureInnerSerialIsMutable() {
        Internal.IntList intList = this.innerSerial_;
        if (intList.isModifiable()) {
            return;
        }
        this.innerSerial_ = GeneratedMessageLite.mutableCopy(intList);
    }

    private void ensureRestDurationIsMutable() {
        Internal.IntList intList = this.restDuration_;
        if (intList.isModifiable()) {
            return;
        }
        this.restDuration_ = GeneratedMessageLite.mutableCopy(intList);
    }

    private void ensureSeqIdIsMutable() {
        Internal.IntList intList = this.seqId_;
        if (intList.isModifiable()) {
            return;
        }
        this.seqId_ = GeneratedMessageLite.mutableCopy(intList);
    }

    private void ensureWeightIsMutable() {
        Internal.IntList intList = this.weight_;
        if (intList.isModifiable()) {
            return;
        }
        this.weight_ = GeneratedMessageLite.mutableCopy(intList);
    }

    private void ensureWeightTypeIsMutable() {
        Internal.IntList intList = this.weightType_;
        if (intList.isModifiable()) {
            return;
        }
        this.weightType_ = GeneratedMessageLite.mutableCopy(intList);
    }

    public static FitnessProtoV2$StrengthCourseData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProtoV2$StrengthCourseData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProtoV2$StrengthCourseData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProtoV2$StrengthCourseData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$StrengthCourseData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProtoV2$StrengthCourseData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCountType(int i, int i2) {
        ensureCountTypeIsMutable();
        this.countType_.setInt(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCountValue(int i, int i2) {
        ensureCountValueIsMutable();
        this.countValue_.setInt(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDuration(int i, int i2) {
        ensureDurationIsMutable();
        this.duration_.setInt(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setExerciseType(int i, int i2) {
        ensureExerciseTypeIsMutable();
        this.exerciseType_.setInt(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGroupId(int i, int i2) {
        ensureGroupIdIsMutable();
        this.groupId_.setInt(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setInnerSerial(int i, int i2) {
        ensureInnerSerialIsMutable();
        this.innerSerial_.setInt(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRestDuration(int i, int i2) {
        ensureRestDurationIsMutable();
        this.restDuration_.setInt(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSeqId(int i, int i2) {
        ensureSeqIdIsMutable();
        this.seqId_.setInt(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWeight(int i, int i2) {
        ensureWeightIsMutable();
        this.weight_.setInt(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWeightType(int i, int i2) {
        ensureWeightTypeIsMutable();
        this.weightType_.setInt(i, i2);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = iv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProtoV2$StrengthCourseData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\n\u0000\u0000\u0001\n\n\u0000\n\u0000\u0001+\u0002+\u0003+\u0004+\u0005+\u0006+\u0007+\b+\t+\n+", new Object[]{"seqId_", "exerciseType_", "countType_", "countValue_", "weightType_", "weight_", "duration_", "restDuration_", "groupId_", "innerSerial_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProtoV2$StrengthCourseData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProtoV2$StrengthCourseData.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
    public int getCountType(int i) {
        return this.countType_.getInt(i);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
    public int getCountTypeCount() {
        return this.countType_.size();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
    public List<Integer> getCountTypeList() {
        return this.countType_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
    public int getCountValue(int i) {
        return this.countValue_.getInt(i);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
    public int getCountValueCount() {
        return this.countValue_.size();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
    public List<Integer> getCountValueList() {
        return this.countValue_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
    public int getDuration(int i) {
        return this.duration_.getInt(i);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
    public int getDurationCount() {
        return this.duration_.size();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
    public List<Integer> getDurationList() {
        return this.duration_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
    public int getExerciseType(int i) {
        return this.exerciseType_.getInt(i);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
    public int getExerciseTypeCount() {
        return this.exerciseType_.size();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
    public List<Integer> getExerciseTypeList() {
        return this.exerciseType_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
    public int getGroupId(int i) {
        return this.groupId_.getInt(i);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
    public int getGroupIdCount() {
        return this.groupId_.size();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
    public List<Integer> getGroupIdList() {
        return this.groupId_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
    public int getInnerSerial(int i) {
        return this.innerSerial_.getInt(i);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
    public int getInnerSerialCount() {
        return this.innerSerial_.size();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
    public List<Integer> getInnerSerialList() {
        return this.innerSerial_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
    public int getRestDuration(int i) {
        return this.restDuration_.getInt(i);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
    public int getRestDurationCount() {
        return this.restDuration_.size();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
    public List<Integer> getRestDurationList() {
        return this.restDuration_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
    public int getSeqId(int i) {
        return this.seqId_.getInt(i);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
    public int getSeqIdCount() {
        return this.seqId_.size();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
    public List<Integer> getSeqIdList() {
        return this.seqId_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
    public int getWeight(int i) {
        return this.weight_.getInt(i);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
    public int getWeightCount() {
        return this.weight_.size();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
    public List<Integer> getWeightList() {
        return this.weight_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
    public int getWeightType(int i) {
        return this.weightType_.getInt(i);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
    public int getWeightTypeCount() {
        return this.weightType_.size();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseDataOrBuilder
    public List<Integer> getWeightTypeList() {
        return this.weightType_;
    }

    public static Builder newBuilder(FitnessProtoV2$StrengthCourseData fitnessProtoV2$StrengthCourseData) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProtoV2$StrengthCourseData);
    }

    public static FitnessProtoV2$StrengthCourseData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProtoV2$StrengthCourseData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProtoV2$StrengthCourseData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$StrengthCourseData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProtoV2$StrengthCourseData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$StrengthCourseData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FitnessProtoV2$StrengthCourseData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$StrengthCourseData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProtoV2$StrengthCourseData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$StrengthCourseData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProtoV2$StrengthCourseData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$StrengthCourseData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProtoV2$StrengthCourseData parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProtoV2$StrengthCourseData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProtoV2$StrengthCourseData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProtoV2$StrengthCourseData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProtoV2$StrengthCourseData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProtoV2$StrengthCourseData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProtoV2$StrengthCourseData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProtoV2$StrengthCourseData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
