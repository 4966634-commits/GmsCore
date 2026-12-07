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
public final class WorkoutProto$ErrorCode extends GeneratedMessageLite<WorkoutProto$ErrorCode, Builder> implements WorkoutProto$ErrorCodeOrBuilder {
    public static final int CODE_FIELD_NUMBER = 1;
    private static final WorkoutProto$ErrorCode DEFAULT_INSTANCE;
    public static final int EXTRADATA_FIELD_NUMBER = 2;
    private static volatile Parser<WorkoutProto$ErrorCode> PARSER;
    private int code_;
    private String extraData_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<WorkoutProto$ErrorCode, Builder> implements WorkoutProto$ErrorCodeOrBuilder {
        public Builder clearCode() {
            copyOnWrite();
            ((WorkoutProto$ErrorCode) this.instance).clearCode();
            return this;
        }

        public Builder clearExtraData() {
            copyOnWrite();
            ((WorkoutProto$ErrorCode) this.instance).clearExtraData();
            return this;
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$ErrorCodeOrBuilder
        public int getCode() {
            return ((WorkoutProto$ErrorCode) this.instance).getCode();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$ErrorCodeOrBuilder
        public String getExtraData() {
            return ((WorkoutProto$ErrorCode) this.instance).getExtraData();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$ErrorCodeOrBuilder
        public ByteString getExtraDataBytes() {
            return ((WorkoutProto$ErrorCode) this.instance).getExtraDataBytes();
        }

        public Builder setCode(int i) {
            copyOnWrite();
            ((WorkoutProto$ErrorCode) this.instance).setCode(i);
            return this;
        }

        public Builder setExtraData(String str) {
            copyOnWrite();
            ((WorkoutProto$ErrorCode) this.instance).setExtraData(str);
            return this;
        }

        public Builder setExtraDataBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((WorkoutProto$ErrorCode) this.instance).setExtraDataBytes(byteString);
            return this;
        }

        private Builder() {
            super(WorkoutProto$ErrorCode.DEFAULT_INSTANCE);
        }
    }

    static {
        WorkoutProto$ErrorCode workoutProto$ErrorCode = new WorkoutProto$ErrorCode();
        DEFAULT_INSTANCE = workoutProto$ErrorCode;
        GeneratedMessageLite.registerDefaultInstance(WorkoutProto$ErrorCode.class, workoutProto$ErrorCode);
    }

    private WorkoutProto$ErrorCode() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCode() {
        this.code_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearExtraData() {
        this.extraData_ = getDefaultInstance().getExtraData();
    }

    public static WorkoutProto$ErrorCode getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WorkoutProto$ErrorCode parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$ErrorCode) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$ErrorCode parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WorkoutProto$ErrorCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WorkoutProto$ErrorCode> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCode(int i) {
        this.code_ = i;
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

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = uvp.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WorkoutProto$ErrorCode();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002Ȉ", new Object[]{"code_", "extraData_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WorkoutProto$ErrorCode> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WorkoutProto$ErrorCode.class) {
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

    @Override // com.heytap.health.protocol.workout.WorkoutProto$ErrorCodeOrBuilder
    public int getCode() {
        return this.code_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$ErrorCodeOrBuilder
    public String getExtraData() {
        return this.extraData_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$ErrorCodeOrBuilder
    public ByteString getExtraDataBytes() {
        return ByteString.copyFromUtf8(this.extraData_);
    }

    public static Builder newBuilder(WorkoutProto$ErrorCode workoutProto$ErrorCode) {
        return DEFAULT_INSTANCE.createBuilder(workoutProto$ErrorCode);
    }

    public static WorkoutProto$ErrorCode parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$ErrorCode) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$ErrorCode parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$ErrorCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WorkoutProto$ErrorCode parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WorkoutProto$ErrorCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WorkoutProto$ErrorCode parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$ErrorCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WorkoutProto$ErrorCode parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WorkoutProto$ErrorCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WorkoutProto$ErrorCode parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$ErrorCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WorkoutProto$ErrorCode parseFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$ErrorCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$ErrorCode parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$ErrorCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$ErrorCode parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WorkoutProto$ErrorCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WorkoutProto$ErrorCode parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$ErrorCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
