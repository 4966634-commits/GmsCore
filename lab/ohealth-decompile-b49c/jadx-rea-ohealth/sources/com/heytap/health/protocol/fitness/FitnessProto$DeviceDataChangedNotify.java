package com.heytap.health.protocol.fitness;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.gv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class FitnessProto$DeviceDataChangedNotify extends GeneratedMessageLite<FitnessProto$DeviceDataChangedNotify, Builder> implements FitnessProto$DeviceDataChangedNotifyOrBuilder {
    public static final int DATA_CHANGE_TIME_FIELD_NUMBER = 2;
    public static final int DATA_TYPE_FIELD_NUMBER = 1;
    private static final FitnessProto$DeviceDataChangedNotify DEFAULT_INSTANCE;
    public static final int EXTRA_FIELD_NUMBER = 3;
    private static volatile Parser<FitnessProto$DeviceDataChangedNotify> PARSER;
    private int dataChangeTime_;
    private int dataType_;
    private String extra_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProto$DeviceDataChangedNotify, Builder> implements FitnessProto$DeviceDataChangedNotifyOrBuilder {
        public Builder clearDataChangeTime() {
            copyOnWrite();
            ((FitnessProto$DeviceDataChangedNotify) this.instance).clearDataChangeTime();
            return this;
        }

        public Builder clearDataType() {
            copyOnWrite();
            ((FitnessProto$DeviceDataChangedNotify) this.instance).clearDataType();
            return this;
        }

        public Builder clearExtra() {
            copyOnWrite();
            ((FitnessProto$DeviceDataChangedNotify) this.instance).clearExtra();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$DeviceDataChangedNotifyOrBuilder
        public int getDataChangeTime() {
            return ((FitnessProto$DeviceDataChangedNotify) this.instance).getDataChangeTime();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$DeviceDataChangedNotifyOrBuilder
        public int getDataType() {
            return ((FitnessProto$DeviceDataChangedNotify) this.instance).getDataType();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$DeviceDataChangedNotifyOrBuilder
        public String getExtra() {
            return ((FitnessProto$DeviceDataChangedNotify) this.instance).getExtra();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$DeviceDataChangedNotifyOrBuilder
        public ByteString getExtraBytes() {
            return ((FitnessProto$DeviceDataChangedNotify) this.instance).getExtraBytes();
        }

        public Builder setDataChangeTime(int i) {
            copyOnWrite();
            ((FitnessProto$DeviceDataChangedNotify) this.instance).setDataChangeTime(i);
            return this;
        }

        public Builder setDataType(int i) {
            copyOnWrite();
            ((FitnessProto$DeviceDataChangedNotify) this.instance).setDataType(i);
            return this;
        }

        public Builder setExtra(String str) {
            copyOnWrite();
            ((FitnessProto$DeviceDataChangedNotify) this.instance).setExtra(str);
            return this;
        }

        public Builder setExtraBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FitnessProto$DeviceDataChangedNotify) this.instance).setExtraBytes(byteString);
            return this;
        }

        private Builder() {
            super(FitnessProto$DeviceDataChangedNotify.DEFAULT_INSTANCE);
        }
    }

    static {
        FitnessProto$DeviceDataChangedNotify fitnessProto$DeviceDataChangedNotify = new FitnessProto$DeviceDataChangedNotify();
        DEFAULT_INSTANCE = fitnessProto$DeviceDataChangedNotify;
        GeneratedMessageLite.registerDefaultInstance(FitnessProto$DeviceDataChangedNotify.class, fitnessProto$DeviceDataChangedNotify);
    }

    private FitnessProto$DeviceDataChangedNotify() {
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

    public static FitnessProto$DeviceDataChangedNotify getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProto$DeviceDataChangedNotify parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$DeviceDataChangedNotify) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$DeviceDataChangedNotify parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProto$DeviceDataChangedNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProto$DeviceDataChangedNotify> parser() {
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
        int i = gv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProto$DeviceDataChangedNotify();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\u000b\u0003Ȉ", new Object[]{"dataType_", "dataChangeTime_", "extra_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProto$DeviceDataChangedNotify> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProto$DeviceDataChangedNotify.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProto$DeviceDataChangedNotifyOrBuilder
    public int getDataChangeTime() {
        return this.dataChangeTime_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$DeviceDataChangedNotifyOrBuilder
    public int getDataType() {
        return this.dataType_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$DeviceDataChangedNotifyOrBuilder
    public String getExtra() {
        return this.extra_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$DeviceDataChangedNotifyOrBuilder
    public ByteString getExtraBytes() {
        return ByteString.copyFromUtf8(this.extra_);
    }

    public static Builder newBuilder(FitnessProto$DeviceDataChangedNotify fitnessProto$DeviceDataChangedNotify) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProto$DeviceDataChangedNotify);
    }

    public static FitnessProto$DeviceDataChangedNotify parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$DeviceDataChangedNotify) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$DeviceDataChangedNotify parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$DeviceDataChangedNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProto$DeviceDataChangedNotify parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProto$DeviceDataChangedNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FitnessProto$DeviceDataChangedNotify parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$DeviceDataChangedNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProto$DeviceDataChangedNotify parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProto$DeviceDataChangedNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProto$DeviceDataChangedNotify parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$DeviceDataChangedNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProto$DeviceDataChangedNotify parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$DeviceDataChangedNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$DeviceDataChangedNotify parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$DeviceDataChangedNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$DeviceDataChangedNotify parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProto$DeviceDataChangedNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProto$DeviceDataChangedNotify parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$DeviceDataChangedNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
