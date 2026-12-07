package com.heytap.health.protocol.iwatch;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.dy9;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class IWatch$RetryResult extends GeneratedMessageLite<IWatch$RetryResult, Builder> implements IWatch$RetryResultOrBuilder {
    private static final IWatch$RetryResult DEFAULT_INSTANCE;
    public static final int DEVICEID_FIELD_NUMBER = 1;
    public static final int KEY_FIELD_NUMBER = 3;
    private static volatile Parser<IWatch$RetryResult> PARSER = null;
    public static final int R1_FIELD_NUMBER = 2;
    private String deviceId_ = "";
    private String r1_ = "";
    private String key_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<IWatch$RetryResult, Builder> implements IWatch$RetryResultOrBuilder {
        public Builder clearDeviceId() {
            copyOnWrite();
            ((IWatch$RetryResult) this.instance).clearDeviceId();
            return this;
        }

        public Builder clearKey() {
            copyOnWrite();
            ((IWatch$RetryResult) this.instance).clearKey();
            return this;
        }

        public Builder clearR1() {
            copyOnWrite();
            ((IWatch$RetryResult) this.instance).clearR1();
            return this;
        }

        @Override // com.heytap.health.protocol.iwatch.IWatch$RetryResultOrBuilder
        public String getDeviceId() {
            return ((IWatch$RetryResult) this.instance).getDeviceId();
        }

        @Override // com.heytap.health.protocol.iwatch.IWatch$RetryResultOrBuilder
        public ByteString getDeviceIdBytes() {
            return ((IWatch$RetryResult) this.instance).getDeviceIdBytes();
        }

        @Override // com.heytap.health.protocol.iwatch.IWatch$RetryResultOrBuilder
        public String getKey() {
            return ((IWatch$RetryResult) this.instance).getKey();
        }

        @Override // com.heytap.health.protocol.iwatch.IWatch$RetryResultOrBuilder
        public ByteString getKeyBytes() {
            return ((IWatch$RetryResult) this.instance).getKeyBytes();
        }

        @Override // com.heytap.health.protocol.iwatch.IWatch$RetryResultOrBuilder
        public String getR1() {
            return ((IWatch$RetryResult) this.instance).getR1();
        }

        @Override // com.heytap.health.protocol.iwatch.IWatch$RetryResultOrBuilder
        public ByteString getR1Bytes() {
            return ((IWatch$RetryResult) this.instance).getR1Bytes();
        }

        public Builder setDeviceId(String str) {
            copyOnWrite();
            ((IWatch$RetryResult) this.instance).setDeviceId(str);
            return this;
        }

        public Builder setDeviceIdBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((IWatch$RetryResult) this.instance).setDeviceIdBytes(byteString);
            return this;
        }

        public Builder setKey(String str) {
            copyOnWrite();
            ((IWatch$RetryResult) this.instance).setKey(str);
            return this;
        }

        public Builder setKeyBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((IWatch$RetryResult) this.instance).setKeyBytes(byteString);
            return this;
        }

        public Builder setR1(String str) {
            copyOnWrite();
            ((IWatch$RetryResult) this.instance).setR1(str);
            return this;
        }

        public Builder setR1Bytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((IWatch$RetryResult) this.instance).setR1Bytes(byteString);
            return this;
        }

        private Builder() {
            super(IWatch$RetryResult.DEFAULT_INSTANCE);
        }
    }

    static {
        IWatch$RetryResult iWatch$RetryResult = new IWatch$RetryResult();
        DEFAULT_INSTANCE = iWatch$RetryResult;
        GeneratedMessageLite.registerDefaultInstance(IWatch$RetryResult.class, iWatch$RetryResult);
    }

    private IWatch$RetryResult() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDeviceId() {
        this.deviceId_ = getDefaultInstance().getDeviceId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearKey() {
        this.key_ = getDefaultInstance().getKey();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearR1() {
        this.r1_ = getDefaultInstance().getR1();
    }

    public static IWatch$RetryResult getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static IWatch$RetryResult parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (IWatch$RetryResult) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static IWatch$RetryResult parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (IWatch$RetryResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<IWatch$RetryResult> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceId(String str) {
        str.getClass();
        this.deviceId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceIdBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.deviceId_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setKey(String str) {
        str.getClass();
        this.key_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setKeyBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.key_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setR1(String str) {
        str.getClass();
        this.r1_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setR1Bytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.r1_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = dy9.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new IWatch$RetryResult();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ", new Object[]{"deviceId_", "r1_", "key_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<IWatch$RetryResult> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (IWatch$RetryResult.class) {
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

    @Override // com.heytap.health.protocol.iwatch.IWatch$RetryResultOrBuilder
    public String getDeviceId() {
        return this.deviceId_;
    }

    @Override // com.heytap.health.protocol.iwatch.IWatch$RetryResultOrBuilder
    public ByteString getDeviceIdBytes() {
        return ByteString.copyFromUtf8(this.deviceId_);
    }

    @Override // com.heytap.health.protocol.iwatch.IWatch$RetryResultOrBuilder
    public String getKey() {
        return this.key_;
    }

    @Override // com.heytap.health.protocol.iwatch.IWatch$RetryResultOrBuilder
    public ByteString getKeyBytes() {
        return ByteString.copyFromUtf8(this.key_);
    }

    @Override // com.heytap.health.protocol.iwatch.IWatch$RetryResultOrBuilder
    public String getR1() {
        return this.r1_;
    }

    @Override // com.heytap.health.protocol.iwatch.IWatch$RetryResultOrBuilder
    public ByteString getR1Bytes() {
        return ByteString.copyFromUtf8(this.r1_);
    }

    public static Builder newBuilder(IWatch$RetryResult iWatch$RetryResult) {
        return DEFAULT_INSTANCE.createBuilder(iWatch$RetryResult);
    }

    public static IWatch$RetryResult parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (IWatch$RetryResult) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static IWatch$RetryResult parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (IWatch$RetryResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static IWatch$RetryResult parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (IWatch$RetryResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static IWatch$RetryResult parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (IWatch$RetryResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static IWatch$RetryResult parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (IWatch$RetryResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static IWatch$RetryResult parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (IWatch$RetryResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static IWatch$RetryResult parseFrom(InputStream inputStream) throws IOException {
        return (IWatch$RetryResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static IWatch$RetryResult parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (IWatch$RetryResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static IWatch$RetryResult parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (IWatch$RetryResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static IWatch$RetryResult parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (IWatch$RetryResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
