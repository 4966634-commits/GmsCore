package com.heytap.health.protocol.dm;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.hq4;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class DMProto$ResetDevice extends GeneratedMessageLite<DMProto$ResetDevice, Builder> implements DMProto$ResetDeviceOrBuilder {
    private static final DMProto$ResetDevice DEFAULT_INSTANCE;
    private static volatile Parser<DMProto$ResetDevice> PARSER = null;
    public static final int RESET_TYPE_FIELD_NUMBER = 1;
    public static final int SEQUENCE_FIELD_NUMBER = 2;
    private int resetType_;
    private int sequence_;

    public static final class Builder extends GeneratedMessageLite.Builder<DMProto$ResetDevice, Builder> implements DMProto$ResetDeviceOrBuilder {
        public Builder clearResetType() {
            copyOnWrite();
            ((DMProto$ResetDevice) this.instance).clearResetType();
            return this;
        }

        public Builder clearSequence() {
            copyOnWrite();
            ((DMProto$ResetDevice) this.instance).clearSequence();
            return this;
        }

        @Override // com.heytap.health.protocol.dm.DMProto$ResetDeviceOrBuilder
        public int getResetType() {
            return ((DMProto$ResetDevice) this.instance).getResetType();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$ResetDeviceOrBuilder
        public int getSequence() {
            return ((DMProto$ResetDevice) this.instance).getSequence();
        }

        public Builder setResetType(int i) {
            copyOnWrite();
            ((DMProto$ResetDevice) this.instance).setResetType(i);
            return this;
        }

        public Builder setSequence(int i) {
            copyOnWrite();
            ((DMProto$ResetDevice) this.instance).setSequence(i);
            return this;
        }

        private Builder() {
            super(DMProto$ResetDevice.DEFAULT_INSTANCE);
        }
    }

    static {
        DMProto$ResetDevice dMProto$ResetDevice = new DMProto$ResetDevice();
        DEFAULT_INSTANCE = dMProto$ResetDevice;
        GeneratedMessageLite.registerDefaultInstance(DMProto$ResetDevice.class, dMProto$ResetDevice);
    }

    private DMProto$ResetDevice() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResetType() {
        this.resetType_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSequence() {
        this.sequence_ = 0;
    }

    public static DMProto$ResetDevice getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static DMProto$ResetDevice parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DMProto$ResetDevice) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$ResetDevice parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DMProto$ResetDevice) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<DMProto$ResetDevice> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResetType(int i) {
        this.resetType_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSequence(int i) {
        this.sequence_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = hq4.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new DMProto$ResetDevice();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0004\u0002\u0004", new Object[]{"resetType_", "sequence_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DMProto$ResetDevice> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DMProto$ResetDevice.class) {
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

    @Override // com.heytap.health.protocol.dm.DMProto$ResetDeviceOrBuilder
    public int getResetType() {
        return this.resetType_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$ResetDeviceOrBuilder
    public int getSequence() {
        return this.sequence_;
    }

    public static Builder newBuilder(DMProto$ResetDevice dMProto$ResetDevice) {
        return DEFAULT_INSTANCE.createBuilder(dMProto$ResetDevice);
    }

    public static DMProto$ResetDevice parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$ResetDevice) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$ResetDevice parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$ResetDevice) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DMProto$ResetDevice parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DMProto$ResetDevice) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static DMProto$ResetDevice parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$ResetDevice) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DMProto$ResetDevice parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DMProto$ResetDevice) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DMProto$ResetDevice parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$ResetDevice) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DMProto$ResetDevice parseFrom(InputStream inputStream) throws IOException {
        return (DMProto$ResetDevice) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$ResetDevice parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$ResetDevice) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$ResetDevice parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DMProto$ResetDevice) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DMProto$ResetDevice parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$ResetDevice) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
