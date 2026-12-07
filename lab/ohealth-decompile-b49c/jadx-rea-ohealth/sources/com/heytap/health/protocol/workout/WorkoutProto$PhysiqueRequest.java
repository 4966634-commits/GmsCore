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
public final class WorkoutProto$PhysiqueRequest extends GeneratedMessageLite<WorkoutProto$PhysiqueRequest, Builder> implements WorkoutProto$PhysiqueRequestOrBuilder {
    public static final int DATATYPE_FIELD_NUMBER = 1;
    private static final WorkoutProto$PhysiqueRequest DEFAULT_INSTANCE;
    private static volatile Parser<WorkoutProto$PhysiqueRequest> PARSER;
    private int dataType_;

    public static final class Builder extends GeneratedMessageLite.Builder<WorkoutProto$PhysiqueRequest, Builder> implements WorkoutProto$PhysiqueRequestOrBuilder {
        public Builder clearDataType() {
            copyOnWrite();
            ((WorkoutProto$PhysiqueRequest) this.instance).clearDataType();
            return this;
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueRequestOrBuilder
        public int getDataType() {
            return ((WorkoutProto$PhysiqueRequest) this.instance).getDataType();
        }

        public Builder setDataType(int i) {
            copyOnWrite();
            ((WorkoutProto$PhysiqueRequest) this.instance).setDataType(i);
            return this;
        }

        private Builder() {
            super(WorkoutProto$PhysiqueRequest.DEFAULT_INSTANCE);
        }
    }

    static {
        WorkoutProto$PhysiqueRequest workoutProto$PhysiqueRequest = new WorkoutProto$PhysiqueRequest();
        DEFAULT_INSTANCE = workoutProto$PhysiqueRequest;
        GeneratedMessageLite.registerDefaultInstance(WorkoutProto$PhysiqueRequest.class, workoutProto$PhysiqueRequest);
    }

    private WorkoutProto$PhysiqueRequest() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDataType() {
        this.dataType_ = 0;
    }

    public static WorkoutProto$PhysiqueRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WorkoutProto$PhysiqueRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$PhysiqueRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$PhysiqueRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WorkoutProto$PhysiqueRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WorkoutProto$PhysiqueRequest> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDataType(int i) {
        this.dataType_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = uvp.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WorkoutProto$PhysiqueRequest();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"dataType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WorkoutProto$PhysiqueRequest> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WorkoutProto$PhysiqueRequest.class) {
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

    @Override // com.heytap.health.protocol.workout.WorkoutProto$PhysiqueRequestOrBuilder
    public int getDataType() {
        return this.dataType_;
    }

    public static Builder newBuilder(WorkoutProto$PhysiqueRequest workoutProto$PhysiqueRequest) {
        return DEFAULT_INSTANCE.createBuilder(workoutProto$PhysiqueRequest);
    }

    public static WorkoutProto$PhysiqueRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$PhysiqueRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$PhysiqueRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$PhysiqueRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WorkoutProto$PhysiqueRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WorkoutProto$PhysiqueRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WorkoutProto$PhysiqueRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$PhysiqueRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WorkoutProto$PhysiqueRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WorkoutProto$PhysiqueRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WorkoutProto$PhysiqueRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$PhysiqueRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WorkoutProto$PhysiqueRequest parseFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$PhysiqueRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$PhysiqueRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$PhysiqueRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$PhysiqueRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WorkoutProto$PhysiqueRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WorkoutProto$PhysiqueRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$PhysiqueRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
