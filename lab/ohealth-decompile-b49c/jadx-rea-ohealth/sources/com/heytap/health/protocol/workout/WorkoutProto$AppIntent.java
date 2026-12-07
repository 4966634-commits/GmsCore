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
public final class WorkoutProto$AppIntent extends GeneratedMessageLite<WorkoutProto$AppIntent, Builder> implements WorkoutProto$AppIntentOrBuilder {
    public static final int ACTION_FIELD_NUMBER = 2;
    public static final int CLSNAME_FIELD_NUMBER = 4;
    private static final WorkoutProto$AppIntent DEFAULT_INSTANCE;
    public static final int PACKAGENAME_FIELD_NUMBER = 1;
    public static final int PARAMS_FIELD_NUMBER = 3;
    private static volatile Parser<WorkoutProto$AppIntent> PARSER;
    private String packageName_ = "";
    private String action_ = "";
    private String params_ = "";
    private String clsName_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<WorkoutProto$AppIntent, Builder> implements WorkoutProto$AppIntentOrBuilder {
        public Builder clearAction() {
            copyOnWrite();
            ((WorkoutProto$AppIntent) this.instance).clearAction();
            return this;
        }

        public Builder clearClsName() {
            copyOnWrite();
            ((WorkoutProto$AppIntent) this.instance).clearClsName();
            return this;
        }

        public Builder clearPackageName() {
            copyOnWrite();
            ((WorkoutProto$AppIntent) this.instance).clearPackageName();
            return this;
        }

        public Builder clearParams() {
            copyOnWrite();
            ((WorkoutProto$AppIntent) this.instance).clearParams();
            return this;
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$AppIntentOrBuilder
        public String getAction() {
            return ((WorkoutProto$AppIntent) this.instance).getAction();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$AppIntentOrBuilder
        public ByteString getActionBytes() {
            return ((WorkoutProto$AppIntent) this.instance).getActionBytes();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$AppIntentOrBuilder
        public String getClsName() {
            return ((WorkoutProto$AppIntent) this.instance).getClsName();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$AppIntentOrBuilder
        public ByteString getClsNameBytes() {
            return ((WorkoutProto$AppIntent) this.instance).getClsNameBytes();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$AppIntentOrBuilder
        public String getPackageName() {
            return ((WorkoutProto$AppIntent) this.instance).getPackageName();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$AppIntentOrBuilder
        public ByteString getPackageNameBytes() {
            return ((WorkoutProto$AppIntent) this.instance).getPackageNameBytes();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$AppIntentOrBuilder
        public String getParams() {
            return ((WorkoutProto$AppIntent) this.instance).getParams();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$AppIntentOrBuilder
        public ByteString getParamsBytes() {
            return ((WorkoutProto$AppIntent) this.instance).getParamsBytes();
        }

        public Builder setAction(String str) {
            copyOnWrite();
            ((WorkoutProto$AppIntent) this.instance).setAction(str);
            return this;
        }

        public Builder setActionBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((WorkoutProto$AppIntent) this.instance).setActionBytes(byteString);
            return this;
        }

        public Builder setClsName(String str) {
            copyOnWrite();
            ((WorkoutProto$AppIntent) this.instance).setClsName(str);
            return this;
        }

        public Builder setClsNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((WorkoutProto$AppIntent) this.instance).setClsNameBytes(byteString);
            return this;
        }

        public Builder setPackageName(String str) {
            copyOnWrite();
            ((WorkoutProto$AppIntent) this.instance).setPackageName(str);
            return this;
        }

        public Builder setPackageNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((WorkoutProto$AppIntent) this.instance).setPackageNameBytes(byteString);
            return this;
        }

        public Builder setParams(String str) {
            copyOnWrite();
            ((WorkoutProto$AppIntent) this.instance).setParams(str);
            return this;
        }

        public Builder setParamsBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((WorkoutProto$AppIntent) this.instance).setParamsBytes(byteString);
            return this;
        }

        private Builder() {
            super(WorkoutProto$AppIntent.DEFAULT_INSTANCE);
        }
    }

    static {
        WorkoutProto$AppIntent workoutProto$AppIntent = new WorkoutProto$AppIntent();
        DEFAULT_INSTANCE = workoutProto$AppIntent;
        GeneratedMessageLite.registerDefaultInstance(WorkoutProto$AppIntent.class, workoutProto$AppIntent);
    }

    private WorkoutProto$AppIntent() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAction() {
        this.action_ = getDefaultInstance().getAction();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearClsName() {
        this.clsName_ = getDefaultInstance().getClsName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPackageName() {
        this.packageName_ = getDefaultInstance().getPackageName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearParams() {
        this.params_ = getDefaultInstance().getParams();
    }

    public static WorkoutProto$AppIntent getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WorkoutProto$AppIntent parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$AppIntent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$AppIntent parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WorkoutProto$AppIntent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WorkoutProto$AppIntent> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAction(String str) {
        str.getClass();
        this.action_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setActionBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.action_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setClsName(String str) {
        str.getClass();
        this.clsName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setClsNameBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.clsName_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPackageName(String str) {
        str.getClass();
        this.packageName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPackageNameBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.packageName_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setParams(String str) {
        str.getClass();
        this.params_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setParamsBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.params_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = uvp.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WorkoutProto$AppIntent();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ", new Object[]{"packageName_", "action_", "params_", "clsName_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WorkoutProto$AppIntent> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WorkoutProto$AppIntent.class) {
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

    @Override // com.heytap.health.protocol.workout.WorkoutProto$AppIntentOrBuilder
    public String getAction() {
        return this.action_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$AppIntentOrBuilder
    public ByteString getActionBytes() {
        return ByteString.copyFromUtf8(this.action_);
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$AppIntentOrBuilder
    public String getClsName() {
        return this.clsName_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$AppIntentOrBuilder
    public ByteString getClsNameBytes() {
        return ByteString.copyFromUtf8(this.clsName_);
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$AppIntentOrBuilder
    public String getPackageName() {
        return this.packageName_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$AppIntentOrBuilder
    public ByteString getPackageNameBytes() {
        return ByteString.copyFromUtf8(this.packageName_);
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$AppIntentOrBuilder
    public String getParams() {
        return this.params_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$AppIntentOrBuilder
    public ByteString getParamsBytes() {
        return ByteString.copyFromUtf8(this.params_);
    }

    public static Builder newBuilder(WorkoutProto$AppIntent workoutProto$AppIntent) {
        return DEFAULT_INSTANCE.createBuilder(workoutProto$AppIntent);
    }

    public static WorkoutProto$AppIntent parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$AppIntent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$AppIntent parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$AppIntent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WorkoutProto$AppIntent parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WorkoutProto$AppIntent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WorkoutProto$AppIntent parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$AppIntent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WorkoutProto$AppIntent parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WorkoutProto$AppIntent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WorkoutProto$AppIntent parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$AppIntent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WorkoutProto$AppIntent parseFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$AppIntent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$AppIntent parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$AppIntent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$AppIntent parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WorkoutProto$AppIntent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WorkoutProto$AppIntent parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$AppIntent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
