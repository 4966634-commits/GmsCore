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
public final class WorkoutProto$PlanConfig extends GeneratedMessageLite<WorkoutProto$PlanConfig, Builder> implements WorkoutProto$PlanConfigOrBuilder {
    private static final WorkoutProto$PlanConfig DEFAULT_INSTANCE;
    public static final int DIETPLANBREAKFASTTIME_FIELD_NUMBER = 4;
    public static final int DIETPLANDINNERTIME_FIELD_NUMBER = 6;
    public static final int DIETPLANLUNCHTIME_FIELD_NUMBER = 5;
    public static final int DIETPLANSTATE_FIELD_NUMBER = 3;
    public static final int EVERYALARMSTATE_FIELD_NUMBER = 1;
    public static final int EVERYALARMTIME_FIELD_NUMBER = 2;
    public static final int EXCITATIONSTATE_FIELD_NUMBER = 7;
    private static volatile Parser<WorkoutProto$PlanConfig> PARSER;
    private int dietPlanState_;
    private int everyAlarmState_;
    private int excitationState_;
    private String everyAlarmTime_ = "";
    private String dietPlanBreakfastTime_ = "";
    private String dietPlanLunchTime_ = "";
    private String dietPlanDinnerTime_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<WorkoutProto$PlanConfig, Builder> implements WorkoutProto$PlanConfigOrBuilder {
        public Builder clearDietPlanBreakfastTime() {
            copyOnWrite();
            ((WorkoutProto$PlanConfig) this.instance).clearDietPlanBreakfastTime();
            return this;
        }

        public Builder clearDietPlanDinnerTime() {
            copyOnWrite();
            ((WorkoutProto$PlanConfig) this.instance).clearDietPlanDinnerTime();
            return this;
        }

        public Builder clearDietPlanLunchTime() {
            copyOnWrite();
            ((WorkoutProto$PlanConfig) this.instance).clearDietPlanLunchTime();
            return this;
        }

        public Builder clearDietPlanState() {
            copyOnWrite();
            ((WorkoutProto$PlanConfig) this.instance).clearDietPlanState();
            return this;
        }

        public Builder clearEveryAlarmState() {
            copyOnWrite();
            ((WorkoutProto$PlanConfig) this.instance).clearEveryAlarmState();
            return this;
        }

        public Builder clearEveryAlarmTime() {
            copyOnWrite();
            ((WorkoutProto$PlanConfig) this.instance).clearEveryAlarmTime();
            return this;
        }

        public Builder clearExcitationState() {
            copyOnWrite();
            ((WorkoutProto$PlanConfig) this.instance).clearExcitationState();
            return this;
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanConfigOrBuilder
        public String getDietPlanBreakfastTime() {
            return ((WorkoutProto$PlanConfig) this.instance).getDietPlanBreakfastTime();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanConfigOrBuilder
        public ByteString getDietPlanBreakfastTimeBytes() {
            return ((WorkoutProto$PlanConfig) this.instance).getDietPlanBreakfastTimeBytes();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanConfigOrBuilder
        public String getDietPlanDinnerTime() {
            return ((WorkoutProto$PlanConfig) this.instance).getDietPlanDinnerTime();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanConfigOrBuilder
        public ByteString getDietPlanDinnerTimeBytes() {
            return ((WorkoutProto$PlanConfig) this.instance).getDietPlanDinnerTimeBytes();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanConfigOrBuilder
        public String getDietPlanLunchTime() {
            return ((WorkoutProto$PlanConfig) this.instance).getDietPlanLunchTime();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanConfigOrBuilder
        public ByteString getDietPlanLunchTimeBytes() {
            return ((WorkoutProto$PlanConfig) this.instance).getDietPlanLunchTimeBytes();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanConfigOrBuilder
        public int getDietPlanState() {
            return ((WorkoutProto$PlanConfig) this.instance).getDietPlanState();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanConfigOrBuilder
        public int getEveryAlarmState() {
            return ((WorkoutProto$PlanConfig) this.instance).getEveryAlarmState();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanConfigOrBuilder
        public String getEveryAlarmTime() {
            return ((WorkoutProto$PlanConfig) this.instance).getEveryAlarmTime();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanConfigOrBuilder
        public ByteString getEveryAlarmTimeBytes() {
            return ((WorkoutProto$PlanConfig) this.instance).getEveryAlarmTimeBytes();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanConfigOrBuilder
        public int getExcitationState() {
            return ((WorkoutProto$PlanConfig) this.instance).getExcitationState();
        }

        public Builder setDietPlanBreakfastTime(String str) {
            copyOnWrite();
            ((WorkoutProto$PlanConfig) this.instance).setDietPlanBreakfastTime(str);
            return this;
        }

        public Builder setDietPlanBreakfastTimeBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((WorkoutProto$PlanConfig) this.instance).setDietPlanBreakfastTimeBytes(byteString);
            return this;
        }

        public Builder setDietPlanDinnerTime(String str) {
            copyOnWrite();
            ((WorkoutProto$PlanConfig) this.instance).setDietPlanDinnerTime(str);
            return this;
        }

        public Builder setDietPlanDinnerTimeBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((WorkoutProto$PlanConfig) this.instance).setDietPlanDinnerTimeBytes(byteString);
            return this;
        }

        public Builder setDietPlanLunchTime(String str) {
            copyOnWrite();
            ((WorkoutProto$PlanConfig) this.instance).setDietPlanLunchTime(str);
            return this;
        }

        public Builder setDietPlanLunchTimeBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((WorkoutProto$PlanConfig) this.instance).setDietPlanLunchTimeBytes(byteString);
            return this;
        }

        public Builder setDietPlanState(int i) {
            copyOnWrite();
            ((WorkoutProto$PlanConfig) this.instance).setDietPlanState(i);
            return this;
        }

        public Builder setEveryAlarmState(int i) {
            copyOnWrite();
            ((WorkoutProto$PlanConfig) this.instance).setEveryAlarmState(i);
            return this;
        }

        public Builder setEveryAlarmTime(String str) {
            copyOnWrite();
            ((WorkoutProto$PlanConfig) this.instance).setEveryAlarmTime(str);
            return this;
        }

        public Builder setEveryAlarmTimeBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((WorkoutProto$PlanConfig) this.instance).setEveryAlarmTimeBytes(byteString);
            return this;
        }

        public Builder setExcitationState(int i) {
            copyOnWrite();
            ((WorkoutProto$PlanConfig) this.instance).setExcitationState(i);
            return this;
        }

        private Builder() {
            super(WorkoutProto$PlanConfig.DEFAULT_INSTANCE);
        }
    }

    static {
        WorkoutProto$PlanConfig workoutProto$PlanConfig = new WorkoutProto$PlanConfig();
        DEFAULT_INSTANCE = workoutProto$PlanConfig;
        GeneratedMessageLite.registerDefaultInstance(WorkoutProto$PlanConfig.class, workoutProto$PlanConfig);
    }

    private WorkoutProto$PlanConfig() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDietPlanBreakfastTime() {
        this.dietPlanBreakfastTime_ = getDefaultInstance().getDietPlanBreakfastTime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDietPlanDinnerTime() {
        this.dietPlanDinnerTime_ = getDefaultInstance().getDietPlanDinnerTime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDietPlanLunchTime() {
        this.dietPlanLunchTime_ = getDefaultInstance().getDietPlanLunchTime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDietPlanState() {
        this.dietPlanState_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEveryAlarmState() {
        this.everyAlarmState_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEveryAlarmTime() {
        this.everyAlarmTime_ = getDefaultInstance().getEveryAlarmTime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearExcitationState() {
        this.excitationState_ = 0;
    }

    public static WorkoutProto$PlanConfig getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WorkoutProto$PlanConfig parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$PlanConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$PlanConfig parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WorkoutProto$PlanConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WorkoutProto$PlanConfig> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDietPlanBreakfastTime(String str) {
        str.getClass();
        this.dietPlanBreakfastTime_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDietPlanBreakfastTimeBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.dietPlanBreakfastTime_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDietPlanDinnerTime(String str) {
        str.getClass();
        this.dietPlanDinnerTime_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDietPlanDinnerTimeBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.dietPlanDinnerTime_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDietPlanLunchTime(String str) {
        str.getClass();
        this.dietPlanLunchTime_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDietPlanLunchTimeBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.dietPlanLunchTime_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDietPlanState(int i) {
        this.dietPlanState_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEveryAlarmState(int i) {
        this.everyAlarmState_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEveryAlarmTime(String str) {
        str.getClass();
        this.everyAlarmTime_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEveryAlarmTimeBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.everyAlarmTime_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setExcitationState(int i) {
        this.excitationState_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = uvp.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WorkoutProto$PlanConfig();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001\u000b\u0002Ȉ\u0003\u000b\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007\u000b", new Object[]{"everyAlarmState_", "everyAlarmTime_", "dietPlanState_", "dietPlanBreakfastTime_", "dietPlanLunchTime_", "dietPlanDinnerTime_", "excitationState_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WorkoutProto$PlanConfig> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WorkoutProto$PlanConfig.class) {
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

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanConfigOrBuilder
    public String getDietPlanBreakfastTime() {
        return this.dietPlanBreakfastTime_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanConfigOrBuilder
    public ByteString getDietPlanBreakfastTimeBytes() {
        return ByteString.copyFromUtf8(this.dietPlanBreakfastTime_);
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanConfigOrBuilder
    public String getDietPlanDinnerTime() {
        return this.dietPlanDinnerTime_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanConfigOrBuilder
    public ByteString getDietPlanDinnerTimeBytes() {
        return ByteString.copyFromUtf8(this.dietPlanDinnerTime_);
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanConfigOrBuilder
    public String getDietPlanLunchTime() {
        return this.dietPlanLunchTime_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanConfigOrBuilder
    public ByteString getDietPlanLunchTimeBytes() {
        return ByteString.copyFromUtf8(this.dietPlanLunchTime_);
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanConfigOrBuilder
    public int getDietPlanState() {
        return this.dietPlanState_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanConfigOrBuilder
    public int getEveryAlarmState() {
        return this.everyAlarmState_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanConfigOrBuilder
    public String getEveryAlarmTime() {
        return this.everyAlarmTime_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanConfigOrBuilder
    public ByteString getEveryAlarmTimeBytes() {
        return ByteString.copyFromUtf8(this.everyAlarmTime_);
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PlanConfigOrBuilder
    public int getExcitationState() {
        return this.excitationState_;
    }

    public static Builder newBuilder(WorkoutProto$PlanConfig workoutProto$PlanConfig) {
        return DEFAULT_INSTANCE.createBuilder(workoutProto$PlanConfig);
    }

    public static WorkoutProto$PlanConfig parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$PlanConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$PlanConfig parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$PlanConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WorkoutProto$PlanConfig parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WorkoutProto$PlanConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WorkoutProto$PlanConfig parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$PlanConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WorkoutProto$PlanConfig parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WorkoutProto$PlanConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WorkoutProto$PlanConfig parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$PlanConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WorkoutProto$PlanConfig parseFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$PlanConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$PlanConfig parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$PlanConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$PlanConfig parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WorkoutProto$PlanConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WorkoutProto$PlanConfig parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$PlanConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
