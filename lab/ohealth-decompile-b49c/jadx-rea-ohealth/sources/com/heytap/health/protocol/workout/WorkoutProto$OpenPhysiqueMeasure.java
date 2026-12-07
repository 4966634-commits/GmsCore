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
public final class WorkoutProto$OpenPhysiqueMeasure extends GeneratedMessageLite<WorkoutProto$OpenPhysiqueMeasure, Builder> implements WorkoutProto$OpenPhysiqueMeasureOrBuilder {
    private static final WorkoutProto$OpenPhysiqueMeasure DEFAULT_INSTANCE;
    private static volatile Parser<WorkoutProto$OpenPhysiqueMeasure> PARSER = null;
    public static final int TRAINID_FIELD_NUMBER = 1;
    private int trainId_;

    public static final class Builder extends GeneratedMessageLite.Builder<WorkoutProto$OpenPhysiqueMeasure, Builder> implements WorkoutProto$OpenPhysiqueMeasureOrBuilder {
        public Builder clearTrainId() {
            copyOnWrite();
            ((WorkoutProto$OpenPhysiqueMeasure) this.instance).clearTrainId();
            return this;
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$OpenPhysiqueMeasureOrBuilder
        public int getTrainId() {
            return ((WorkoutProto$OpenPhysiqueMeasure) this.instance).getTrainId();
        }

        public Builder setTrainId(int i) {
            copyOnWrite();
            ((WorkoutProto$OpenPhysiqueMeasure) this.instance).setTrainId(i);
            return this;
        }

        private Builder() {
            super(WorkoutProto$OpenPhysiqueMeasure.DEFAULT_INSTANCE);
        }
    }

    static {
        WorkoutProto$OpenPhysiqueMeasure workoutProto$OpenPhysiqueMeasure = new WorkoutProto$OpenPhysiqueMeasure();
        DEFAULT_INSTANCE = workoutProto$OpenPhysiqueMeasure;
        GeneratedMessageLite.registerDefaultInstance(WorkoutProto$OpenPhysiqueMeasure.class, workoutProto$OpenPhysiqueMeasure);
    }

    private WorkoutProto$OpenPhysiqueMeasure() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTrainId() {
        this.trainId_ = 0;
    }

    public static WorkoutProto$OpenPhysiqueMeasure getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WorkoutProto$OpenPhysiqueMeasure parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$OpenPhysiqueMeasure) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$OpenPhysiqueMeasure parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WorkoutProto$OpenPhysiqueMeasure) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WorkoutProto$OpenPhysiqueMeasure> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTrainId(int i) {
        this.trainId_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = uvp.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WorkoutProto$OpenPhysiqueMeasure();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"trainId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WorkoutProto$OpenPhysiqueMeasure> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WorkoutProto$OpenPhysiqueMeasure.class) {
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

    @Override // com.heytap.health.protocol.workout.WorkoutProto$OpenPhysiqueMeasureOrBuilder
    public int getTrainId() {
        return this.trainId_;
    }

    public static Builder newBuilder(WorkoutProto$OpenPhysiqueMeasure workoutProto$OpenPhysiqueMeasure) {
        return DEFAULT_INSTANCE.createBuilder(workoutProto$OpenPhysiqueMeasure);
    }

    public static WorkoutProto$OpenPhysiqueMeasure parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$OpenPhysiqueMeasure) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$OpenPhysiqueMeasure parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$OpenPhysiqueMeasure) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WorkoutProto$OpenPhysiqueMeasure parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WorkoutProto$OpenPhysiqueMeasure) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WorkoutProto$OpenPhysiqueMeasure parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$OpenPhysiqueMeasure) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WorkoutProto$OpenPhysiqueMeasure parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WorkoutProto$OpenPhysiqueMeasure) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WorkoutProto$OpenPhysiqueMeasure parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$OpenPhysiqueMeasure) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WorkoutProto$OpenPhysiqueMeasure parseFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$OpenPhysiqueMeasure) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$OpenPhysiqueMeasure parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$OpenPhysiqueMeasure) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$OpenPhysiqueMeasure parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WorkoutProto$OpenPhysiqueMeasure) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WorkoutProto$OpenPhysiqueMeasure parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$OpenPhysiqueMeasure) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
