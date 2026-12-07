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
public final class WorkoutProto$Plan extends GeneratedMessageLite<WorkoutProto$Plan, Builder> implements WorkoutProto$PlanOrBuilder {
    private static final WorkoutProto$Plan DEFAULT_INSTANCE;
    public static final int DETAIL_FIELD_NUMBER = 8;
    private static volatile Parser<WorkoutProto$Plan> PARSER = null;
    public static final int PLANENDDATE_FIELD_NUMBER = 5;
    public static final int PLANGENERATEWAY_FIELD_NUMBER = 7;
    public static final int PLANID_FIELD_NUMBER = 1;
    public static final int PLANNAME_FIELD_NUMBER = 3;
    public static final int PLANSTARTDATE_FIELD_NUMBER = 4;
    public static final int PLANSTATE_FIELD_NUMBER = 6;
    public static final int PLANTYPE_FIELD_NUMBER = 2;
    public static final int WEIGHTTARGET_FIELD_NUMBER = 9;
    private int planEndDate_;
    private int planGenerateWay_;
    private int planStartDate_;
    private int planState_;
    private int planType_;
    private int weightTarget_;
    private String planId_ = "";
    private String planName_ = "";
    private Internal.ProtobufList<WorkoutProto$CourseDetail> detail_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<WorkoutProto$Plan, Builder> implements WorkoutProto$PlanOrBuilder {
        public Builder addAllDetail(Iterable<? extends WorkoutProto$CourseDetail> iterable) {
            copyOnWrite();
            ((WorkoutProto$Plan) this.instance).addAllDetail(iterable);
            return this;
        }

        public Builder addDetail(WorkoutProto$CourseDetail workoutProto$CourseDetail) {
            copyOnWrite();
            ((WorkoutProto$Plan) this.instance).addDetail(workoutProto$CourseDetail);
            return this;
        }

        public Builder clearDetail() {
            copyOnWrite();
            ((WorkoutProto$Plan) this.instance).clearDetail();
            return this;
        }

        public Builder clearPlanEndDate() {
            copyOnWrite();
            ((WorkoutProto$Plan) this.instance).clearPlanEndDate();
            return this;
        }

        public Builder clearPlanGenerateWay() {
            copyOnWrite();
            ((WorkoutProto$Plan) this.instance).clearPlanGenerateWay();
            return this;
        }

        public Builder clearPlanId() {
            copyOnWrite();
            ((WorkoutProto$Plan) this.instance).clearPlanId();
            return this;
        }

        public Builder clearPlanName() {
            copyOnWrite();
            ((WorkoutProto$Plan) this.instance).clearPlanName();
            return this;
        }

        public Builder clearPlanStartDate() {
            copyOnWrite();
            ((WorkoutProto$Plan) this.instance).clearPlanStartDate();
            return this;
        }

        public Builder clearPlanState() {
            copyOnWrite();
            ((WorkoutProto$Plan) this.instance).clearPlanState();
            return this;
        }

        public Builder clearPlanType() {
            copyOnWrite();
            ((WorkoutProto$Plan) this.instance).clearPlanType();
            return this;
        }

        public Builder clearWeightTarget() {
            copyOnWrite();
            ((WorkoutProto$Plan) this.instance).clearWeightTarget();
            return this;
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanOrBuilder
        public WorkoutProto$CourseDetail getDetail(int i) {
            return ((WorkoutProto$Plan) this.instance).getDetail(i);
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanOrBuilder
        public int getDetailCount() {
            return ((WorkoutProto$Plan) this.instance).getDetailCount();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanOrBuilder
        public List<WorkoutProto$CourseDetail> getDetailList() {
            return Collections.unmodifiableList(((WorkoutProto$Plan) this.instance).getDetailList());
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanOrBuilder
        public int getPlanEndDate() {
            return ((WorkoutProto$Plan) this.instance).getPlanEndDate();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanOrBuilder
        public int getPlanGenerateWay() {
            return ((WorkoutProto$Plan) this.instance).getPlanGenerateWay();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanOrBuilder
        public String getPlanId() {
            return ((WorkoutProto$Plan) this.instance).getPlanId();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanOrBuilder
        public ByteString getPlanIdBytes() {
            return ((WorkoutProto$Plan) this.instance).getPlanIdBytes();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanOrBuilder
        public String getPlanName() {
            return ((WorkoutProto$Plan) this.instance).getPlanName();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanOrBuilder
        public ByteString getPlanNameBytes() {
            return ((WorkoutProto$Plan) this.instance).getPlanNameBytes();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanOrBuilder
        public int getPlanStartDate() {
            return ((WorkoutProto$Plan) this.instance).getPlanStartDate();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanOrBuilder
        public int getPlanState() {
            return ((WorkoutProto$Plan) this.instance).getPlanState();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanOrBuilder
        public int getPlanType() {
            return ((WorkoutProto$Plan) this.instance).getPlanType();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanOrBuilder
        public int getWeightTarget() {
            return ((WorkoutProto$Plan) this.instance).getWeightTarget();
        }

        public Builder removeDetail(int i) {
            copyOnWrite();
            ((WorkoutProto$Plan) this.instance).removeDetail(i);
            return this;
        }

        public Builder setDetail(int i, WorkoutProto$CourseDetail workoutProto$CourseDetail) {
            copyOnWrite();
            ((WorkoutProto$Plan) this.instance).setDetail(i, workoutProto$CourseDetail);
            return this;
        }

        public Builder setPlanEndDate(int i) {
            copyOnWrite();
            ((WorkoutProto$Plan) this.instance).setPlanEndDate(i);
            return this;
        }

        public Builder setPlanGenerateWay(int i) {
            copyOnWrite();
            ((WorkoutProto$Plan) this.instance).setPlanGenerateWay(i);
            return this;
        }

        public Builder setPlanId(String str) {
            copyOnWrite();
            ((WorkoutProto$Plan) this.instance).setPlanId(str);
            return this;
        }

        public Builder setPlanIdBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((WorkoutProto$Plan) this.instance).setPlanIdBytes(byteString);
            return this;
        }

        public Builder setPlanName(String str) {
            copyOnWrite();
            ((WorkoutProto$Plan) this.instance).setPlanName(str);
            return this;
        }

        public Builder setPlanNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((WorkoutProto$Plan) this.instance).setPlanNameBytes(byteString);
            return this;
        }

        public Builder setPlanStartDate(int i) {
            copyOnWrite();
            ((WorkoutProto$Plan) this.instance).setPlanStartDate(i);
            return this;
        }

        public Builder setPlanState(int i) {
            copyOnWrite();
            ((WorkoutProto$Plan) this.instance).setPlanState(i);
            return this;
        }

        public Builder setPlanType(int i) {
            copyOnWrite();
            ((WorkoutProto$Plan) this.instance).setPlanType(i);
            return this;
        }

        public Builder setWeightTarget(int i) {
            copyOnWrite();
            ((WorkoutProto$Plan) this.instance).setWeightTarget(i);
            return this;
        }

        private Builder() {
            super(WorkoutProto$Plan.DEFAULT_INSTANCE);
        }

        public Builder addDetail(int i, WorkoutProto$CourseDetail workoutProto$CourseDetail) {
            copyOnWrite();
            ((WorkoutProto$Plan) this.instance).addDetail(i, workoutProto$CourseDetail);
            return this;
        }

        public Builder setDetail(int i, WorkoutProto$CourseDetail.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$Plan) this.instance).setDetail(i, builder.build());
            return this;
        }

        public Builder addDetail(WorkoutProto$CourseDetail.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$Plan) this.instance).addDetail(builder.build());
            return this;
        }

        public Builder addDetail(int i, WorkoutProto$CourseDetail.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$Plan) this.instance).addDetail(i, builder.build());
            return this;
        }
    }

    static {
        WorkoutProto$Plan workoutProto$Plan = new WorkoutProto$Plan();
        DEFAULT_INSTANCE = workoutProto$Plan;
        GeneratedMessageLite.registerDefaultInstance(WorkoutProto$Plan.class, workoutProto$Plan);
    }

    private WorkoutProto$Plan() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllDetail(Iterable<? extends WorkoutProto$CourseDetail> iterable) {
        ensureDetailIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.detail_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addDetail(WorkoutProto$CourseDetail workoutProto$CourseDetail) {
        workoutProto$CourseDetail.getClass();
        ensureDetailIsMutable();
        this.detail_.add(workoutProto$CourseDetail);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDetail() {
        this.detail_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPlanEndDate() {
        this.planEndDate_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPlanGenerateWay() {
        this.planGenerateWay_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPlanId() {
        this.planId_ = getDefaultInstance().getPlanId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPlanName() {
        this.planName_ = getDefaultInstance().getPlanName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPlanStartDate() {
        this.planStartDate_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPlanState() {
        this.planState_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPlanType() {
        this.planType_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearWeightTarget() {
        this.weightTarget_ = 0;
    }

    private void ensureDetailIsMutable() {
        Internal.ProtobufList<WorkoutProto$CourseDetail> protobufList = this.detail_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.detail_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static WorkoutProto$Plan getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WorkoutProto$Plan parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$Plan) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$Plan parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WorkoutProto$Plan) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WorkoutProto$Plan> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeDetail(int i) {
        ensureDetailIsMutable();
        this.detail_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDetail(int i, WorkoutProto$CourseDetail workoutProto$CourseDetail) {
        workoutProto$CourseDetail.getClass();
        ensureDetailIsMutable();
        this.detail_.set(i, workoutProto$CourseDetail);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlanEndDate(int i) {
        this.planEndDate_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlanGenerateWay(int i) {
        this.planGenerateWay_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlanId(String str) {
        str.getClass();
        this.planId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlanIdBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.planId_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlanName(String str) {
        str.getClass();
        this.planName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlanNameBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.planName_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlanStartDate(int i) {
        this.planStartDate_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlanState(int i) {
        this.planState_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlanType(int i) {
        this.planType_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWeightTarget(int i) {
        this.weightTarget_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = uvp.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WorkoutProto$Plan();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\t\u0000\u0000\u0001\t\t\u0000\u0001\u0000\u0001Ȉ\u0002\u000b\u0003Ȉ\u0004\u000b\u0005\u000b\u0006\u000b\u0007\u000b\b\u001b\t\u000b", new Object[]{"planId_", "planType_", "planName_", "planStartDate_", "planEndDate_", "planState_", "planGenerateWay_", "detail_", WorkoutProto$CourseDetail.class, "weightTarget_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WorkoutProto$Plan> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WorkoutProto$Plan.class) {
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

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanOrBuilder
    public WorkoutProto$CourseDetail getDetail(int i) {
        return this.detail_.get(i);
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanOrBuilder
    public int getDetailCount() {
        return this.detail_.size();
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanOrBuilder
    public List<WorkoutProto$CourseDetail> getDetailList() {
        return this.detail_;
    }

    public WorkoutProto$CourseDetailOrBuilder getDetailOrBuilder(int i) {
        return this.detail_.get(i);
    }

    public List<? extends WorkoutProto$CourseDetailOrBuilder> getDetailOrBuilderList() {
        return this.detail_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanOrBuilder
    public int getPlanEndDate() {
        return this.planEndDate_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanOrBuilder
    public int getPlanGenerateWay() {
        return this.planGenerateWay_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanOrBuilder
    public String getPlanId() {
        return this.planId_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanOrBuilder
    public ByteString getPlanIdBytes() {
        return ByteString.copyFromUtf8(this.planId_);
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanOrBuilder
    public String getPlanName() {
        return this.planName_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanOrBuilder
    public ByteString getPlanNameBytes() {
        return ByteString.copyFromUtf8(this.planName_);
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanOrBuilder
    public int getPlanStartDate() {
        return this.planStartDate_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanOrBuilder
    public int getPlanState() {
        return this.planState_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanOrBuilder
    public int getPlanType() {
        return this.planType_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanOrBuilder
    public int getWeightTarget() {
        return this.weightTarget_;
    }

    public static Builder newBuilder(WorkoutProto$Plan workoutProto$Plan) {
        return DEFAULT_INSTANCE.createBuilder(workoutProto$Plan);
    }

    public static WorkoutProto$Plan parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$Plan) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$Plan parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$Plan) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WorkoutProto$Plan parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WorkoutProto$Plan) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addDetail(int i, WorkoutProto$CourseDetail workoutProto$CourseDetail) {
        workoutProto$CourseDetail.getClass();
        ensureDetailIsMutable();
        this.detail_.add(i, workoutProto$CourseDetail);
    }

    public static WorkoutProto$Plan parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$Plan) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WorkoutProto$Plan parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WorkoutProto$Plan) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WorkoutProto$Plan parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$Plan) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WorkoutProto$Plan parseFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$Plan) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$Plan parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$Plan) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$Plan parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WorkoutProto$Plan) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WorkoutProto$Plan parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$Plan) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
