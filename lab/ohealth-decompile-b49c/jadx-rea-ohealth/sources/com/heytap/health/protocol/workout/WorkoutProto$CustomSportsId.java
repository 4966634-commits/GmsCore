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
public final class WorkoutProto$CustomSportsId extends GeneratedMessageLite<WorkoutProto$CustomSportsId, Builder> implements WorkoutProto$CustomSportsIdOrBuilder {
    private static final WorkoutProto$CustomSportsId DEFAULT_INSTANCE;
    public static final int ID_FIELD_NUMBER = 1;
    private static volatile Parser<WorkoutProto$CustomSportsId> PARSER;
    private String id_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<WorkoutProto$CustomSportsId, Builder> implements WorkoutProto$CustomSportsIdOrBuilder {
        public Builder clearId() {
            copyOnWrite();
            ((WorkoutProto$CustomSportsId) this.instance).clearId();
            return this;
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CustomSportsIdOrBuilder
        public String getId() {
            return ((WorkoutProto$CustomSportsId) this.instance).getId();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CustomSportsIdOrBuilder
        public ByteString getIdBytes() {
            return ((WorkoutProto$CustomSportsId) this.instance).getIdBytes();
        }

        public Builder setId(String str) {
            copyOnWrite();
            ((WorkoutProto$CustomSportsId) this.instance).setId(str);
            return this;
        }

        public Builder setIdBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((WorkoutProto$CustomSportsId) this.instance).setIdBytes(byteString);
            return this;
        }

        private Builder() {
            super(WorkoutProto$CustomSportsId.DEFAULT_INSTANCE);
        }
    }

    static {
        WorkoutProto$CustomSportsId workoutProto$CustomSportsId = new WorkoutProto$CustomSportsId();
        DEFAULT_INSTANCE = workoutProto$CustomSportsId;
        GeneratedMessageLite.registerDefaultInstance(WorkoutProto$CustomSportsId.class, workoutProto$CustomSportsId);
    }

    private WorkoutProto$CustomSportsId() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearId() {
        this.id_ = getDefaultInstance().getId();
    }

    public static WorkoutProto$CustomSportsId getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WorkoutProto$CustomSportsId parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$CustomSportsId) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$CustomSportsId parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WorkoutProto$CustomSportsId) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WorkoutProto$CustomSportsId> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setId(String str) {
        str.getClass();
        this.id_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIdBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.id_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = uvp.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WorkoutProto$CustomSportsId();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"id_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WorkoutProto$CustomSportsId> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WorkoutProto$CustomSportsId.class) {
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

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CustomSportsIdOrBuilder
    public String getId() {
        return this.id_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CustomSportsIdOrBuilder
    public ByteString getIdBytes() {
        return ByteString.copyFromUtf8(this.id_);
    }

    public static Builder newBuilder(WorkoutProto$CustomSportsId workoutProto$CustomSportsId) {
        return DEFAULT_INSTANCE.createBuilder(workoutProto$CustomSportsId);
    }

    public static WorkoutProto$CustomSportsId parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$CustomSportsId) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$CustomSportsId parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$CustomSportsId) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WorkoutProto$CustomSportsId parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WorkoutProto$CustomSportsId) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WorkoutProto$CustomSportsId parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$CustomSportsId) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WorkoutProto$CustomSportsId parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WorkoutProto$CustomSportsId) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WorkoutProto$CustomSportsId parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$CustomSportsId) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WorkoutProto$CustomSportsId parseFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$CustomSportsId) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$CustomSportsId parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$CustomSportsId) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$CustomSportsId parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WorkoutProto$CustomSportsId) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WorkoutProto$CustomSportsId parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$CustomSportsId) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
