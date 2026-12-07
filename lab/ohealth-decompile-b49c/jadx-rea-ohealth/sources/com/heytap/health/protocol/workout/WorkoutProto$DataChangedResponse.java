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
public final class WorkoutProto$DataChangedResponse extends GeneratedMessageLite<WorkoutProto$DataChangedResponse, Builder> implements WorkoutProto$DataChangedResponseOrBuilder {
    private static final WorkoutProto$DataChangedResponse DEFAULT_INSTANCE;
    public static final int ERRORCODE_FIELD_NUMBER = 1;
    public static final int EXTRA_FIELD_NUMBER = 2;
    private static volatile Parser<WorkoutProto$DataChangedResponse> PARSER;
    private int errorCode_;
    private String extra_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<WorkoutProto$DataChangedResponse, Builder> implements WorkoutProto$DataChangedResponseOrBuilder {
        public Builder clearErrorCode() {
            copyOnWrite();
            ((WorkoutProto$DataChangedResponse) this.instance).clearErrorCode();
            return this;
        }

        public Builder clearExtra() {
            copyOnWrite();
            ((WorkoutProto$DataChangedResponse) this.instance).clearExtra();
            return this;
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$DataChangedResponseOrBuilder
        public int getErrorCode() {
            return ((WorkoutProto$DataChangedResponse) this.instance).getErrorCode();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$DataChangedResponseOrBuilder
        public String getExtra() {
            return ((WorkoutProto$DataChangedResponse) this.instance).getExtra();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$DataChangedResponseOrBuilder
        public ByteString getExtraBytes() {
            return ((WorkoutProto$DataChangedResponse) this.instance).getExtraBytes();
        }

        public Builder setErrorCode(int i) {
            copyOnWrite();
            ((WorkoutProto$DataChangedResponse) this.instance).setErrorCode(i);
            return this;
        }

        public Builder setExtra(String str) {
            copyOnWrite();
            ((WorkoutProto$DataChangedResponse) this.instance).setExtra(str);
            return this;
        }

        public Builder setExtraBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((WorkoutProto$DataChangedResponse) this.instance).setExtraBytes(byteString);
            return this;
        }

        private Builder() {
            super(WorkoutProto$DataChangedResponse.DEFAULT_INSTANCE);
        }
    }

    static {
        WorkoutProto$DataChangedResponse workoutProto$DataChangedResponse = new WorkoutProto$DataChangedResponse();
        DEFAULT_INSTANCE = workoutProto$DataChangedResponse;
        GeneratedMessageLite.registerDefaultInstance(WorkoutProto$DataChangedResponse.class, workoutProto$DataChangedResponse);
    }

    private WorkoutProto$DataChangedResponse() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearErrorCode() {
        this.errorCode_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearExtra() {
        this.extra_ = getDefaultInstance().getExtra();
    }

    public static WorkoutProto$DataChangedResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WorkoutProto$DataChangedResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$DataChangedResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$DataChangedResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WorkoutProto$DataChangedResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WorkoutProto$DataChangedResponse> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setErrorCode(int i) {
        this.errorCode_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setExtra(String str) {
        str.getClass();
        this.extra_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setExtraBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.extra_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = uvp.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WorkoutProto$DataChangedResponse();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002Ȉ", new Object[]{"errorCode_", "extra_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WorkoutProto$DataChangedResponse> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WorkoutProto$DataChangedResponse.class) {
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

    @Override // com.heytap.health.protocol.workout.WorkoutProto$DataChangedResponseOrBuilder
    public int getErrorCode() {
        return this.errorCode_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$DataChangedResponseOrBuilder
    public String getExtra() {
        return this.extra_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$DataChangedResponseOrBuilder
    public ByteString getExtraBytes() {
        return ByteString.copyFromUtf8(this.extra_);
    }

    public static Builder newBuilder(WorkoutProto$DataChangedResponse workoutProto$DataChangedResponse) {
        return DEFAULT_INSTANCE.createBuilder(workoutProto$DataChangedResponse);
    }

    public static WorkoutProto$DataChangedResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$DataChangedResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$DataChangedResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$DataChangedResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WorkoutProto$DataChangedResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WorkoutProto$DataChangedResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WorkoutProto$DataChangedResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$DataChangedResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WorkoutProto$DataChangedResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WorkoutProto$DataChangedResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WorkoutProto$DataChangedResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$DataChangedResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WorkoutProto$DataChangedResponse parseFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$DataChangedResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$DataChangedResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$DataChangedResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$DataChangedResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WorkoutProto$DataChangedResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WorkoutProto$DataChangedResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$DataChangedResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
