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
public final class WorkoutProto$PhysiqueSingle extends GeneratedMessageLite<WorkoutProto$PhysiqueSingle, Builder> implements WorkoutProto$PhysiqueSingleOrBuilder {
    private static final WorkoutProto$PhysiqueSingle DEFAULT_INSTANCE;
    public static final int EXTRADATA_FIELD_NUMBER = 9;
    public static final int GENDER_FIELD_NUMBER = 8;
    private static volatile Parser<WorkoutProto$PhysiqueSingle> PARSER = null;
    public static final int TRAINEVALUATION_FIELD_NUMBER = 5;
    public static final int TRAINID_FIELD_NUMBER = 1;
    public static final int TRAINPARENTID_FIELD_NUMBER = 2;
    public static final int TRAINRANK_FIELD_NUMBER = 7;
    public static final int TRAINRESULT_FIELD_NUMBER = 4;
    public static final int TRAINSCORE_FIELD_NUMBER = 6;
    public static final int TRAINTIME_FIELD_NUMBER = 3;
    private String extraData_ = "";
    private int gender_;
    private int trainEvaluation_;
    private int trainId_;
    private int trainParentId_;
    private int trainRank_;
    private int trainResult_;
    private int trainScore_;
    private int trainTime_;

    public static final class Builder extends GeneratedMessageLite.Builder<WorkoutProto$PhysiqueSingle, Builder> implements WorkoutProto$PhysiqueSingleOrBuilder {
        public Builder clearExtraData() {
            copyOnWrite();
            ((WorkoutProto$PhysiqueSingle) this.instance).clearExtraData();
            return this;
        }

        public Builder clearGender() {
            copyOnWrite();
            ((WorkoutProto$PhysiqueSingle) this.instance).clearGender();
            return this;
        }

        public Builder clearTrainEvaluation() {
            copyOnWrite();
            ((WorkoutProto$PhysiqueSingle) this.instance).clearTrainEvaluation();
            return this;
        }

        public Builder clearTrainId() {
            copyOnWrite();
            ((WorkoutProto$PhysiqueSingle) this.instance).clearTrainId();
            return this;
        }

        public Builder clearTrainParentId() {
            copyOnWrite();
            ((WorkoutProto$PhysiqueSingle) this.instance).clearTrainParentId();
            return this;
        }

        public Builder clearTrainRank() {
            copyOnWrite();
            ((WorkoutProto$PhysiqueSingle) this.instance).clearTrainRank();
            return this;
        }

        public Builder clearTrainResult() {
            copyOnWrite();
            ((WorkoutProto$PhysiqueSingle) this.instance).clearTrainResult();
            return this;
        }

        public Builder clearTrainScore() {
            copyOnWrite();
            ((WorkoutProto$PhysiqueSingle) this.instance).clearTrainScore();
            return this;
        }

        public Builder clearTrainTime() {
            copyOnWrite();
            ((WorkoutProto$PhysiqueSingle) this.instance).clearTrainTime();
            return this;
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueSingleOrBuilder
        public String getExtraData() {
            return ((WorkoutProto$PhysiqueSingle) this.instance).getExtraData();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueSingleOrBuilder
        public ByteString getExtraDataBytes() {
            return ((WorkoutProto$PhysiqueSingle) this.instance).getExtraDataBytes();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueSingleOrBuilder
        public int getGender() {
            return ((WorkoutProto$PhysiqueSingle) this.instance).getGender();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueSingleOrBuilder
        public int getTrainEvaluation() {
            return ((WorkoutProto$PhysiqueSingle) this.instance).getTrainEvaluation();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueSingleOrBuilder
        public int getTrainId() {
            return ((WorkoutProto$PhysiqueSingle) this.instance).getTrainId();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueSingleOrBuilder
        public int getTrainParentId() {
            return ((WorkoutProto$PhysiqueSingle) this.instance).getTrainParentId();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueSingleOrBuilder
        public int getTrainRank() {
            return ((WorkoutProto$PhysiqueSingle) this.instance).getTrainRank();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueSingleOrBuilder
        public int getTrainResult() {
            return ((WorkoutProto$PhysiqueSingle) this.instance).getTrainResult();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueSingleOrBuilder
        public int getTrainScore() {
            return ((WorkoutProto$PhysiqueSingle) this.instance).getTrainScore();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueSingleOrBuilder
        public int getTrainTime() {
            return ((WorkoutProto$PhysiqueSingle) this.instance).getTrainTime();
        }

        public Builder setExtraData(String str) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueSingle) this.instance).setExtraData(str);
            return this;
        }

        public Builder setExtraDataBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((WorkoutProto$PhysiqueSingle) this.instance).setExtraDataBytes(byteString);
            return this;
        }

        public Builder setGender(int i) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueSingle) this.instance).setGender(i);
            return this;
        }

        public Builder setTrainEvaluation(int i) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueSingle) this.instance).setTrainEvaluation(i);
            return this;
        }

        public Builder setTrainId(int i) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueSingle) this.instance).setTrainId(i);
            return this;
        }

        public Builder setTrainParentId(int i) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueSingle) this.instance).setTrainParentId(i);
            return this;
        }

        public Builder setTrainRank(int i) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueSingle) this.instance).setTrainRank(i);
            return this;
        }

        public Builder setTrainResult(int i) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueSingle) this.instance).setTrainResult(i);
            return this;
        }

        public Builder setTrainScore(int i) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueSingle) this.instance).setTrainScore(i);
            return this;
        }

        public Builder setTrainTime(int i) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueSingle) this.instance).setTrainTime(i);
            return this;
        }

        private Builder() {
            super(WorkoutProto$PhysiqueSingle.DEFAULT_INSTANCE);
        }
    }

    static {
        WorkoutProto$PhysiqueSingle workoutProto$PhysiqueSingle = new WorkoutProto$PhysiqueSingle();
        DEFAULT_INSTANCE = workoutProto$PhysiqueSingle;
        GeneratedMessageLite.registerDefaultInstance(WorkoutProto$PhysiqueSingle.class, workoutProto$PhysiqueSingle);
    }

    private WorkoutProto$PhysiqueSingle() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearExtraData() {
        this.extraData_ = getDefaultInstance().getExtraData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearGender() {
        this.gender_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTrainEvaluation() {
        this.trainEvaluation_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTrainId() {
        this.trainId_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTrainParentId() {
        this.trainParentId_ = 0;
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

    public static WorkoutProto$PhysiqueSingle getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WorkoutProto$PhysiqueSingle parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$PhysiqueSingle) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$PhysiqueSingle parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WorkoutProto$PhysiqueSingle) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WorkoutProto$PhysiqueSingle> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setExtraData(String str) {
        str.getClass();
        this.extraData_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setExtraDataBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.extraData_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGender(int i) {
        this.gender_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTrainEvaluation(int i) {
        this.trainEvaluation_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTrainId(int i) {
        this.trainId_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTrainParentId(int i) {
        this.trainParentId_ = i;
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
                return new WorkoutProto$PhysiqueSingle();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\t\u0000\u0000\u0001\t\t\u0000\u0000\u0000\u0001\u000b\u0002\u000b\u0003\u000b\u0004\u000b\u0005\u000b\u0006\u000b\u0007\u000b\b\u000b\tȈ", new Object[]{"trainId_", "trainParentId_", "trainTime_", "trainResult_", "trainEvaluation_", "trainScore_", "trainRank_", "gender_", "extraData_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WorkoutProto$PhysiqueSingle> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WorkoutProto$PhysiqueSingle.class) {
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

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueSingleOrBuilder
    public String getExtraData() {
        return this.extraData_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueSingleOrBuilder
    public ByteString getExtraDataBytes() {
        return ByteString.copyFromUtf8(this.extraData_);
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueSingleOrBuilder
    public int getGender() {
        return this.gender_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueSingleOrBuilder
    public int getTrainEvaluation() {
        return this.trainEvaluation_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueSingleOrBuilder
    public int getTrainId() {
        return this.trainId_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueSingleOrBuilder
    public int getTrainParentId() {
        return this.trainParentId_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueSingleOrBuilder
    public int getTrainRank() {
        return this.trainRank_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueSingleOrBuilder
    public int getTrainResult() {
        return this.trainResult_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueSingleOrBuilder
    public int getTrainScore() {
        return this.trainScore_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueSingleOrBuilder
    public int getTrainTime() {
        return this.trainTime_;
    }

    public static Builder newBuilder(WorkoutProto$PhysiqueSingle workoutProto$PhysiqueSingle) {
        return DEFAULT_INSTANCE.createBuilder(workoutProto$PhysiqueSingle);
    }

    public static WorkoutProto$PhysiqueSingle parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$PhysiqueSingle) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$PhysiqueSingle parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$PhysiqueSingle) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WorkoutProto$PhysiqueSingle parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WorkoutProto$PhysiqueSingle) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WorkoutProto$PhysiqueSingle parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$PhysiqueSingle) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WorkoutProto$PhysiqueSingle parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WorkoutProto$PhysiqueSingle) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WorkoutProto$PhysiqueSingle parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$PhysiqueSingle) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WorkoutProto$PhysiqueSingle parseFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$PhysiqueSingle) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$PhysiqueSingle parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$PhysiqueSingle) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$PhysiqueSingle parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WorkoutProto$PhysiqueSingle) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WorkoutProto$PhysiqueSingle parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$PhysiqueSingle) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
