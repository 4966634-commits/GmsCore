package com.heytap.health.protocol.workout;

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
public final class WorkoutProto$WeightInfo extends GeneratedMessageLite<WorkoutProto$WeightInfo, Builder> implements WorkoutProto$WeightInfoOrBuilder {
    private static final WorkoutProto$WeightInfo DEFAULT_INSTANCE;
    private static volatile Parser<WorkoutProto$WeightInfo> PARSER = null;
    public static final int WEIGHT_KG_X100_FIELD_NUMBER = 1;
    public static final int WEIGHT_LB_X100_FIELD_NUMBER = 2;
    private int bitField0_;
    private int weightKgX100_;
    private int weightLbX100_;

    public static final class Builder extends GeneratedMessageLite.Builder<WorkoutProto$WeightInfo, Builder> implements WorkoutProto$WeightInfoOrBuilder {
        public Builder clearWeightKgX100() {
            copyOnWrite();
            ((WorkoutProto$WeightInfo) this.instance).clearWeightKgX100();
            return this;
        }

        public Builder clearWeightLbX100() {
            copyOnWrite();
            ((WorkoutProto$WeightInfo) this.instance).clearWeightLbX100();
            return this;
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$WeightInfoOrBuilder
        public int getWeightKgX100() {
            return ((WorkoutProto$WeightInfo) this.instance).getWeightKgX100();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$WeightInfoOrBuilder
        public int getWeightLbX100() {
            return ((WorkoutProto$WeightInfo) this.instance).getWeightLbX100();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$WeightInfoOrBuilder
        public boolean hasWeightKgX100() {
            return ((WorkoutProto$WeightInfo) this.instance).hasWeightKgX100();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$WeightInfoOrBuilder
        public boolean hasWeightLbX100() {
            return ((WorkoutProto$WeightInfo) this.instance).hasWeightLbX100();
        }

        public Builder setWeightKgX100(int i) {
            copyOnWrite();
            ((WorkoutProto$WeightInfo) this.instance).setWeightKgX100(i);
            return this;
        }

        public Builder setWeightLbX100(int i) {
            copyOnWrite();
            ((WorkoutProto$WeightInfo) this.instance).setWeightLbX100(i);
            return this;
        }

        private Builder() {
            super(WorkoutProto$WeightInfo.DEFAULT_INSTANCE);
        }
    }

    static {
        WorkoutProto$WeightInfo workoutProto$WeightInfo = new WorkoutProto$WeightInfo();
        DEFAULT_INSTANCE = workoutProto$WeightInfo;
        GeneratedMessageLite.registerDefaultInstance(WorkoutProto$WeightInfo.class, workoutProto$WeightInfo);
    }

    private WorkoutProto$WeightInfo() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearWeightKgX100() {
        this.bitField0_ &= -2;
        this.weightKgX100_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearWeightLbX100() {
        this.bitField0_ &= -3;
        this.weightLbX100_ = 0;
    }

    public static WorkoutProto$WeightInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WorkoutProto$WeightInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$WeightInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$WeightInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WorkoutProto$WeightInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WorkoutProto$WeightInfo> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWeightKgX100(int i) {
        this.bitField0_ |= 1;
        this.weightKgX100_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWeightLbX100(int i) {
        this.bitField0_ |= 2;
        this.weightLbX100_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = uvp.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WorkoutProto$WeightInfo();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဋ\u0000\u0002ဋ\u0001", new Object[]{"bitField0_", "weightKgX100_", "weightLbX100_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WorkoutProto$WeightInfo> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WorkoutProto$WeightInfo.class) {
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

    @Override // com.heytap.health.protocol.workout.WorkoutProto$WeightInfoOrBuilder
    public int getWeightKgX100() {
        return this.weightKgX100_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$WeightInfoOrBuilder
    public int getWeightLbX100() {
        return this.weightLbX100_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$WeightInfoOrBuilder
    public boolean hasWeightKgX100() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$WeightInfoOrBuilder
    public boolean hasWeightLbX100() {
        return (this.bitField0_ & 2) != 0;
    }

    public static Builder newBuilder(WorkoutProto$WeightInfo workoutProto$WeightInfo) {
        return DEFAULT_INSTANCE.createBuilder(workoutProto$WeightInfo);
    }

    public static WorkoutProto$WeightInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$WeightInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$WeightInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$WeightInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WorkoutProto$WeightInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WorkoutProto$WeightInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WorkoutProto$WeightInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$WeightInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WorkoutProto$WeightInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WorkoutProto$WeightInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WorkoutProto$WeightInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$WeightInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WorkoutProto$WeightInfo parseFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$WeightInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$WeightInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$WeightInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$WeightInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WorkoutProto$WeightInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WorkoutProto$WeightInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$WeightInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
