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
public final class WorkoutProto$DataChangedNotify extends GeneratedMessageLite<WorkoutProto$DataChangedNotify, Builder> implements WorkoutProto$DataChangedNotifyOrBuilder {
    public static final int DATA_CHANGE_TIME_FIELD_NUMBER = 2;
    public static final int DATA_TYPE_FIELD_NUMBER = 1;
    private static final WorkoutProto$DataChangedNotify DEFAULT_INSTANCE;
    public static final int EXTRA_FIELD_NUMBER = 3;
    private static volatile Parser<WorkoutProto$DataChangedNotify> PARSER;
    private int dataChangeTime_;
    private int dataType_;
    private String extra_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<WorkoutProto$DataChangedNotify, Builder> implements WorkoutProto$DataChangedNotifyOrBuilder {
        public Builder clearDataChangeTime() {
            copyOnWrite();
            ((WorkoutProto$DataChangedNotify) this.instance).clearDataChangeTime();
            return this;
        }

        public Builder clearDataType() {
            copyOnWrite();
            ((WorkoutProto$DataChangedNotify) this.instance).clearDataType();
            return this;
        }

        public Builder clearExtra() {
            copyOnWrite();
            ((WorkoutProto$DataChangedNotify) this.instance).clearExtra();
            return this;
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$DataChangedNotifyOrBuilder
        public int getDataChangeTime() {
            return ((WorkoutProto$DataChangedNotify) this.instance).getDataChangeTime();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$DataChangedNotifyOrBuilder
        public int getDataType() {
            return ((WorkoutProto$DataChangedNotify) this.instance).getDataType();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$DataChangedNotifyOrBuilder
        public String getExtra() {
            return ((WorkoutProto$DataChangedNotify) this.instance).getExtra();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$DataChangedNotifyOrBuilder
        public ByteString getExtraBytes() {
            return ((WorkoutProto$DataChangedNotify) this.instance).getExtraBytes();
        }

        public Builder setDataChangeTime(int i) {
            copyOnWrite();
            ((WorkoutProto$DataChangedNotify) this.instance).setDataChangeTime(i);
            return this;
        }

        public Builder setDataType(int i) {
            copyOnWrite();
            ((WorkoutProto$DataChangedNotify) this.instance).setDataType(i);
            return this;
        }

        public Builder setExtra(String str) {
            copyOnWrite();
            ((WorkoutProto$DataChangedNotify) this.instance).setExtra(str);
            return this;
        }

        public Builder setExtraBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((WorkoutProto$DataChangedNotify) this.instance).setExtraBytes(byteString);
            return this;
        }

        private Builder() {
            super(WorkoutProto$DataChangedNotify.DEFAULT_INSTANCE);
        }
    }

    static {
        WorkoutProto$DataChangedNotify workoutProto$DataChangedNotify = new WorkoutProto$DataChangedNotify();
        DEFAULT_INSTANCE = workoutProto$DataChangedNotify;
        GeneratedMessageLite.registerDefaultInstance(WorkoutProto$DataChangedNotify.class, workoutProto$DataChangedNotify);
    }

    private WorkoutProto$DataChangedNotify() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDataChangeTime() {
        this.dataChangeTime_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDataType() {
        this.dataType_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearExtra() {
        this.extra_ = getDefaultInstance().getExtra();
    }

    public static WorkoutProto$DataChangedNotify getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WorkoutProto$DataChangedNotify parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$DataChangedNotify) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$DataChangedNotify parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WorkoutProto$DataChangedNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WorkoutProto$DataChangedNotify> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDataChangeTime(int i) {
        this.dataChangeTime_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDataType(int i) {
        this.dataType_ = i;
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
                return new WorkoutProto$DataChangedNotify();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\u000b\u0003Ȉ", new Object[]{"dataType_", "dataChangeTime_", "extra_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WorkoutProto$DataChangedNotify> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WorkoutProto$DataChangedNotify.class) {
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

    @Override // com.heytap.health.protocol.workout.WorkoutProto$DataChangedNotifyOrBuilder
    public int getDataChangeTime() {
        return this.dataChangeTime_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$DataChangedNotifyOrBuilder
    public int getDataType() {
        return this.dataType_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$DataChangedNotifyOrBuilder
    public String getExtra() {
        return this.extra_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$DataChangedNotifyOrBuilder
    public ByteString getExtraBytes() {
        return ByteString.copyFromUtf8(this.extra_);
    }

    public static Builder newBuilder(WorkoutProto$DataChangedNotify workoutProto$DataChangedNotify) {
        return DEFAULT_INSTANCE.createBuilder(workoutProto$DataChangedNotify);
    }

    public static WorkoutProto$DataChangedNotify parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$DataChangedNotify) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$DataChangedNotify parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$DataChangedNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WorkoutProto$DataChangedNotify parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WorkoutProto$DataChangedNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WorkoutProto$DataChangedNotify parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$DataChangedNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WorkoutProto$DataChangedNotify parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WorkoutProto$DataChangedNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WorkoutProto$DataChangedNotify parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$DataChangedNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WorkoutProto$DataChangedNotify parseFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$DataChangedNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$DataChangedNotify parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$DataChangedNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$DataChangedNotify parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WorkoutProto$DataChangedNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WorkoutProto$DataChangedNotify parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$DataChangedNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
