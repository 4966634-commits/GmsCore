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
public final class WorkoutProto$PhysiqueAll extends GeneratedMessageLite<WorkoutProto$PhysiqueAll, Builder> implements WorkoutProto$PhysiqueAllOrBuilder {
    private static final WorkoutProto$PhysiqueAll DEFAULT_INSTANCE;
    public static final int GENDER_FIELD_NUMBER = 7;
    private static volatile Parser<WorkoutProto$PhysiqueAll> PARSER = null;
    public static final int TRAINCONCLUSION_FIELD_NUMBER = 4;
    public static final int TRAINEVALUATION_FIELD_NUMBER = 3;
    public static final int TRAINRANK_FIELD_NUMBER = 5;
    public static final int TRAINRESULT_FIELD_NUMBER = 2;
    public static final int TRAINSCORE_FIELD_NUMBER = 6;
    public static final int TRAINTIME_FIELD_NUMBER = 1;
    private int gender_;
    private String trainConclusion_ = "";
    private int trainEvaluation_;
    private int trainRank_;
    private int trainResult_;
    private int trainScore_;
    private int trainTime_;

    public static final class Builder extends GeneratedMessageLite.Builder<WorkoutProto$PhysiqueAll, Builder> implements WorkoutProto$PhysiqueAllOrBuilder {
        public Builder clearGender() {
            copyOnWrite();
            ((WorkoutProto$PhysiqueAll) this.instance).clearGender();
            return this;
        }

        public Builder clearTrainConclusion() {
            copyOnWrite();
            ((WorkoutProto$PhysiqueAll) this.instance).clearTrainConclusion();
            return this;
        }

        public Builder clearTrainEvaluation() {
            copyOnWrite();
            ((WorkoutProto$PhysiqueAll) this.instance).clearTrainEvaluation();
            return this;
        }

        public Builder clearTrainRank() {
            copyOnWrite();
            ((WorkoutProto$PhysiqueAll) this.instance).clearTrainRank();
            return this;
        }

        public Builder clearTrainResult() {
            copyOnWrite();
            ((WorkoutProto$PhysiqueAll) this.instance).clearTrainResult();
            return this;
        }

        public Builder clearTrainScore() {
            copyOnWrite();
            ((WorkoutProto$PhysiqueAll) this.instance).clearTrainScore();
            return this;
        }

        public Builder clearTrainTime() {
            copyOnWrite();
            ((WorkoutProto$PhysiqueAll) this.instance).clearTrainTime();
            return this;
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueAllOrBuilder
        public int getGender() {
            return ((WorkoutProto$PhysiqueAll) this.instance).getGender();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueAllOrBuilder
        public String getTrainConclusion() {
            return ((WorkoutProto$PhysiqueAll) this.instance).getTrainConclusion();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueAllOrBuilder
        public ByteString getTrainConclusionBytes() {
            return ((WorkoutProto$PhysiqueAll) this.instance).getTrainConclusionBytes();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueAllOrBuilder
        public int getTrainEvaluation() {
            return ((WorkoutProto$PhysiqueAll) this.instance).getTrainEvaluation();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueAllOrBuilder
        public int getTrainRank() {
            return ((WorkoutProto$PhysiqueAll) this.instance).getTrainRank();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueAllOrBuilder
        public int getTrainResult() {
            return ((WorkoutProto$PhysiqueAll) this.instance).getTrainResult();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueAllOrBuilder
        public int getTrainScore() {
            return ((WorkoutProto$PhysiqueAll) this.instance).getTrainScore();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueAllOrBuilder
        public int getTrainTime() {
            return ((WorkoutProto$PhysiqueAll) this.instance).getTrainTime();
        }

        public Builder setGender(int i) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueAll) this.instance).setGender(i);
            return this;
        }

        public Builder setTrainConclusion(String str) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueAll) this.instance).setTrainConclusion(str);
            return this;
        }

        public Builder setTrainConclusionBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((WorkoutProto$PhysiqueAll) this.instance).setTrainConclusionBytes(byteString);
            return this;
        }

        public Builder setTrainEvaluation(int i) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueAll) this.instance).setTrainEvaluation(i);
            return this;
        }

        public Builder setTrainRank(int i) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueAll) this.instance).setTrainRank(i);
            return this;
        }

        public Builder setTrainResult(int i) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueAll) this.instance).setTrainResult(i);
            return this;
        }

        public Builder setTrainScore(int i) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueAll) this.instance).setTrainScore(i);
            return this;
        }

        public Builder setTrainTime(int i) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueAll) this.instance).setTrainTime(i);
            return this;
        }

        private Builder() {
            super(WorkoutProto$PhysiqueAll.DEFAULT_INSTANCE);
        }
    }

    static {
        WorkoutProto$PhysiqueAll workoutProto$PhysiqueAll = new WorkoutProto$PhysiqueAll();
        DEFAULT_INSTANCE = workoutProto$PhysiqueAll;
        GeneratedMessageLite.registerDefaultInstance(WorkoutProto$PhysiqueAll.class, workoutProto$PhysiqueAll);
    }

    private WorkoutProto$PhysiqueAll() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearGender() {
        this.gender_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTrainConclusion() {
        this.trainConclusion_ = getDefaultInstance().getTrainConclusion();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTrainEvaluation() {
        this.trainEvaluation_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTrainRank() {
        this.trainRank_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTrainResult() {
        this.trainResult_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTrainScore() {
        this.trainScore_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTrainTime() {
        this.trainTime_ = 0;
    }

    public static WorkoutProto$PhysiqueAll getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WorkoutProto$PhysiqueAll parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$PhysiqueAll) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$PhysiqueAll parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WorkoutProto$PhysiqueAll) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WorkoutProto$PhysiqueAll> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGender(int i) {
        this.gender_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTrainConclusion(String str) {
        str.getClass();
        this.trainConclusion_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTrainConclusionBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.trainConclusion_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTrainEvaluation(int i) {
        this.trainEvaluation_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTrainRank(int i) {
        this.trainRank_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTrainResult(int i) {
        this.trainResult_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTrainScore(int i) {
        this.trainScore_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTrainTime(int i) {
        this.trainTime_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = uvp.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WorkoutProto$PhysiqueAll();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001\u000b\u0002\u000b\u0003\u000b\u0004Ȉ\u0005\u000b\u0006\u000b\u0007\u000b", new Object[]{"trainTime_", "trainResult_", "trainEvaluation_", "trainConclusion_", "trainRank_", "trainScore_", "gender_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WorkoutProto$PhysiqueAll> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WorkoutProto$PhysiqueAll.class) {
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

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueAllOrBuilder
    public int getGender() {
        return this.gender_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueAllOrBuilder
    public String getTrainConclusion() {
        return this.trainConclusion_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueAllOrBuilder
    public ByteString getTrainConclusionBytes() {
        return ByteString.copyFromUtf8(this.trainConclusion_);
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueAllOrBuilder
    public int getTrainEvaluation() {
        return this.trainEvaluation_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueAllOrBuilder
    public int getTrainRank() {
        return this.trainRank_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueAllOrBuilder
    public int getTrainResult() {
        return this.trainResult_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueAllOrBuilder
    public int getTrainScore() {
        return this.trainScore_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueAllOrBuilder
    public int getTrainTime() {
        return this.trainTime_;
    }

    public static Builder newBuilder(WorkoutProto$PhysiqueAll workoutProto$PhysiqueAll) {
        return DEFAULT_INSTANCE.createBuilder(workoutProto$PhysiqueAll);
    }

    public static WorkoutProto$PhysiqueAll parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$PhysiqueAll) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$PhysiqueAll parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$PhysiqueAll) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WorkoutProto$PhysiqueAll parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WorkoutProto$PhysiqueAll) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WorkoutProto$PhysiqueAll parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$PhysiqueAll) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WorkoutProto$PhysiqueAll parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WorkoutProto$PhysiqueAll) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WorkoutProto$PhysiqueAll parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$PhysiqueAll) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WorkoutProto$PhysiqueAll parseFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$PhysiqueAll) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$PhysiqueAll parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$PhysiqueAll) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$PhysiqueAll parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WorkoutProto$PhysiqueAll) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WorkoutProto$PhysiqueAll parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$PhysiqueAll) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
