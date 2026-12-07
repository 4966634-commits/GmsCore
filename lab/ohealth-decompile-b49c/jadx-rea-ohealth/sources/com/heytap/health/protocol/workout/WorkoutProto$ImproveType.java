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
public final class WorkoutProto$ImproveType extends GeneratedMessageLite<WorkoutProto$ImproveType, Builder> implements WorkoutProto$ImproveTypeOrBuilder {
    private static final WorkoutProto$ImproveType DEFAULT_INSTANCE;
    private static volatile Parser<WorkoutProto$ImproveType> PARSER = null;
    public static final int TYPE_FIELD_NUMBER = 1;
    public static final int UPDATETIME_FIELD_NUMBER = 2;
    private int type_;
    private int updateTime_;

    public static final class Builder extends GeneratedMessageLite.Builder<WorkoutProto$ImproveType, Builder> implements WorkoutProto$ImproveTypeOrBuilder {
        public Builder clearType() {
            copyOnWrite();
            ((WorkoutProto$ImproveType) this.instance).clearType();
            return this;
        }

        public Builder clearUpdateTime() {
            copyOnWrite();
            ((WorkoutProto$ImproveType) this.instance).clearUpdateTime();
            return this;
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$ImproveTypeOrBuilder
        public WorkoutProto$IMPROVE_TYPE getType() {
            return ((WorkoutProto$ImproveType) this.instance).getType();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$ImproveTypeOrBuilder
        public int getTypeValue() {
            return ((WorkoutProto$ImproveType) this.instance).getTypeValue();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$ImproveTypeOrBuilder
        public int getUpdateTime() {
            return ((WorkoutProto$ImproveType) this.instance).getUpdateTime();
        }

        public Builder setType(WorkoutProto$IMPROVE_TYPE workoutProto$IMPROVE_TYPE) {
            copyOnWrite();
            ((WorkoutProto$ImproveType) this.instance).setType(workoutProto$IMPROVE_TYPE);
            return this;
        }

        public Builder setTypeValue(int i) {
            copyOnWrite();
            ((WorkoutProto$ImproveType) this.instance).setTypeValue(i);
            return this;
        }

        public Builder setUpdateTime(int i) {
            copyOnWrite();
            ((WorkoutProto$ImproveType) this.instance).setUpdateTime(i);
            return this;
        }

        private Builder() {
            super(WorkoutProto$ImproveType.DEFAULT_INSTANCE);
        }
    }

    static {
        WorkoutProto$ImproveType workoutProto$ImproveType = new WorkoutProto$ImproveType();
        DEFAULT_INSTANCE = workoutProto$ImproveType;
        GeneratedMessageLite.registerDefaultInstance(WorkoutProto$ImproveType.class, workoutProto$ImproveType);
    }

    private WorkoutProto$ImproveType() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearType() {
        this.type_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUpdateTime() {
        this.updateTime_ = 0;
    }

    public static WorkoutProto$ImproveType getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WorkoutProto$ImproveType parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$ImproveType) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$ImproveType parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WorkoutProto$ImproveType) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WorkoutProto$ImproveType> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setType(WorkoutProto$IMPROVE_TYPE workoutProto$IMPROVE_TYPE) {
        this.type_ = workoutProto$IMPROVE_TYPE.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTypeValue(int i) {
        this.type_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUpdateTime(int i) {
        this.updateTime_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = uvp.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WorkoutProto$ImproveType();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\u000b", new Object[]{"type_", "updateTime_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WorkoutProto$ImproveType> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WorkoutProto$ImproveType.class) {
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

    @Override // com.heytap.health.protocol.workout.WorkoutProto$ImproveTypeOrBuilder
    public WorkoutProto$IMPROVE_TYPE getType() {
        WorkoutProto$IMPROVE_TYPE workoutProto$IMPROVE_TYPEForNumber = WorkoutProto$IMPROVE_TYPE.forNumber(this.type_);
        return workoutProto$IMPROVE_TYPEForNumber == null ? WorkoutProto$IMPROVE_TYPE.UNRECOGNIZED : workoutProto$IMPROVE_TYPEForNumber;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$ImproveTypeOrBuilder
    public int getTypeValue() {
        return this.type_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$ImproveTypeOrBuilder
    public int getUpdateTime() {
        return this.updateTime_;
    }

    public static Builder newBuilder(WorkoutProto$ImproveType workoutProto$ImproveType) {
        return DEFAULT_INSTANCE.createBuilder(workoutProto$ImproveType);
    }

    public static WorkoutProto$ImproveType parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$ImproveType) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$ImproveType parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$ImproveType) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WorkoutProto$ImproveType parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WorkoutProto$ImproveType) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WorkoutProto$ImproveType parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$ImproveType) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WorkoutProto$ImproveType parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WorkoutProto$ImproveType) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WorkoutProto$ImproveType parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$ImproveType) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WorkoutProto$ImproveType parseFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$ImproveType) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$ImproveType parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$ImproveType) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$ImproveType parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WorkoutProto$ImproveType) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WorkoutProto$ImproveType parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$ImproveType) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
