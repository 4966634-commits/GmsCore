package com.heytap.health.voiceassistant.proto;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.nao;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public final class VAProto$VmDevice extends GeneratedMessageLite<VAProto$VmDevice, Builder> implements VAProto$VmDeviceOrBuilder {
    private static final VAProto$VmDevice DEFAULT_INSTANCE;
    private static volatile Parser<VAProto$VmDevice> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private String version_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<VAProto$VmDevice, Builder> implements VAProto$VmDeviceOrBuilder {
        public Builder clearVersion() {
            copyOnWrite();
            ((VAProto$VmDevice) this.instance).clearVersion();
            return this;
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$VmDeviceOrBuilder
        public String getVersion() {
            return ((VAProto$VmDevice) this.instance).getVersion();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$VmDeviceOrBuilder
        public ByteString getVersionBytes() {
            return ((VAProto$VmDevice) this.instance).getVersionBytes();
        }

        public Builder setVersion(String str) {
            copyOnWrite();
            ((VAProto$VmDevice) this.instance).setVersion(str);
            return this;
        }

        public Builder setVersionBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((VAProto$VmDevice) this.instance).setVersionBytes(byteString);
            return this;
        }

        private Builder() {
            super(VAProto$VmDevice.DEFAULT_INSTANCE);
        }
    }

    static {
        VAProto$VmDevice vAProto$VmDevice = new VAProto$VmDevice();
        DEFAULT_INSTANCE = vAProto$VmDevice;
        GeneratedMessageLite.registerDefaultInstance(VAProto$VmDevice.class, vAProto$VmDevice);
    }

    private VAProto$VmDevice() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearVersion() {
        this.version_ = getDefaultInstance().getVersion();
    }

    public static VAProto$VmDevice getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static VAProto$VmDevice parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (VAProto$VmDevice) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static VAProto$VmDevice parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (VAProto$VmDevice) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<VAProto$VmDevice> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVersion(String str) {
        str.getClass();
        this.version_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVersionBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.version_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = nao.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new VAProto$VmDevice();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"version_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<VAProto$VmDevice> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (VAProto$VmDevice.class) {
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

    @Override // com.heytap.health.voiceassistant.proto.VAProto$VmDeviceOrBuilder
    public String getVersion() {
        return this.version_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$VmDeviceOrBuilder
    public ByteString getVersionBytes() {
        return ByteString.copyFromUtf8(this.version_);
    }

    public static Builder newBuilder(VAProto$VmDevice vAProto$VmDevice) {
        return DEFAULT_INSTANCE.createBuilder(vAProto$VmDevice);
    }

    public static VAProto$VmDevice parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$VmDevice) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static VAProto$VmDevice parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$VmDevice) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static VAProto$VmDevice parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (VAProto$VmDevice) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static VAProto$VmDevice parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$VmDevice) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static VAProto$VmDevice parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (VAProto$VmDevice) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static VAProto$VmDevice parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$VmDevice) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static VAProto$VmDevice parseFrom(InputStream inputStream) throws IOException {
        return (VAProto$VmDevice) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static VAProto$VmDevice parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$VmDevice) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static VAProto$VmDevice parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (VAProto$VmDevice) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static VAProto$VmDevice parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$VmDevice) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
