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
public final class WorkoutProto$MedalType extends GeneratedMessageLite<WorkoutProto$MedalType, Builder> implements WorkoutProto$MedalTypeOrBuilder {
    public static final int CODETYPE_FIELD_NUMBER = 1;
    private static final WorkoutProto$MedalType DEFAULT_INSTANCE;
    private static volatile Parser<WorkoutProto$MedalType> PARSER;
    private String codeType_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<WorkoutProto$MedalType, Builder> implements WorkoutProto$MedalTypeOrBuilder {
        public Builder clearCodeType() {
            copyOnWrite();
            ((WorkoutProto$MedalType) this.instance).clearCodeType();
            return this;
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$MedalTypeOrBuilder
        public String getCodeType() {
            return ((WorkoutProto$MedalType) this.instance).getCodeType();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$MedalTypeOrBuilder
        public ByteString getCodeTypeBytes() {
            return ((WorkoutProto$MedalType) this.instance).getCodeTypeBytes();
        }

        public Builder setCodeType(String str) {
            copyOnWrite();
            ((WorkoutProto$MedalType) this.instance).setCodeType(str);
            return this;
        }

        public Builder setCodeTypeBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((WorkoutProto$MedalType) this.instance).setCodeTypeBytes(byteString);
            return this;
        }

        private Builder() {
            super(WorkoutProto$MedalType.DEFAULT_INSTANCE);
        }
    }

    static {
        WorkoutProto$MedalType workoutProto$MedalType = new WorkoutProto$MedalType();
        DEFAULT_INSTANCE = workoutProto$MedalType;
        GeneratedMessageLite.registerDefaultInstance(WorkoutProto$MedalType.class, workoutProto$MedalType);
    }

    private WorkoutProto$MedalType() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCodeType() {
        this.codeType_ = getDefaultInstance().getCodeType();
    }

    public static WorkoutProto$MedalType getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WorkoutProto$MedalType parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$MedalType) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$MedalType parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WorkoutProto$MedalType) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WorkoutProto$MedalType> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCodeType(String str) {
        str.getClass();
        this.codeType_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCodeTypeBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.codeType_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = uvp.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WorkoutProto$MedalType();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"codeType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WorkoutProto$MedalType> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WorkoutProto$MedalType.class) {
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

    @Override // com.heytap.health.protocol.workout.WorkoutProto$MedalTypeOrBuilder
    public String getCodeType() {
        return this.codeType_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$MedalTypeOrBuilder
    public ByteString getCodeTypeBytes() {
        return ByteString.copyFromUtf8(this.codeType_);
    }

    public static Builder newBuilder(WorkoutProto$MedalType workoutProto$MedalType) {
        return DEFAULT_INSTANCE.createBuilder(workoutProto$MedalType);
    }

    public static WorkoutProto$MedalType parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$MedalType) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$MedalType parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$MedalType) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WorkoutProto$MedalType parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WorkoutProto$MedalType) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WorkoutProto$MedalType parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$MedalType) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WorkoutProto$MedalType parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WorkoutProto$MedalType) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WorkoutProto$MedalType parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$MedalType) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WorkoutProto$MedalType parseFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$MedalType) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$MedalType parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$MedalType) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$MedalType parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WorkoutProto$MedalType) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WorkoutProto$MedalType parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$MedalType) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
