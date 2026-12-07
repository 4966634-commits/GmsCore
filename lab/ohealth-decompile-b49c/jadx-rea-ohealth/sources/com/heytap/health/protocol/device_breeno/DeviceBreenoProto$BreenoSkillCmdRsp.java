package com.heytap.health.protocol.device_breeno;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.br5;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class DeviceBreenoProto$BreenoSkillCmdRsp extends GeneratedMessageLite<DeviceBreenoProto$BreenoSkillCmdRsp, Builder> implements DeviceBreenoProto$BreenoSkillCmdRspOrBuilder {
    public static final int CODE_FIELD_NUMBER = 1;
    private static final DeviceBreenoProto$BreenoSkillCmdRsp DEFAULT_INSTANCE;
    private static volatile Parser<DeviceBreenoProto$BreenoSkillCmdRsp> PARSER;
    private String code_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<DeviceBreenoProto$BreenoSkillCmdRsp, Builder> implements DeviceBreenoProto$BreenoSkillCmdRspOrBuilder {
        public Builder clearCode() {
            copyOnWrite();
            ((DeviceBreenoProto$BreenoSkillCmdRsp) this.instance).clearCode();
            return this;
        }

        @Override // com.heytap.health.protocol.device_breeno.DeviceBreenoProto$BreenoSkillCmdRspOrBuilder
        public String getCode() {
            return ((DeviceBreenoProto$BreenoSkillCmdRsp) this.instance).getCode();
        }

        @Override // com.heytap.health.protocol.device_breeno.DeviceBreenoProto$BreenoSkillCmdRspOrBuilder
        public ByteString getCodeBytes() {
            return ((DeviceBreenoProto$BreenoSkillCmdRsp) this.instance).getCodeBytes();
        }

        public Builder setCode(String str) {
            copyOnWrite();
            ((DeviceBreenoProto$BreenoSkillCmdRsp) this.instance).setCode(str);
            return this;
        }

        public Builder setCodeBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DeviceBreenoProto$BreenoSkillCmdRsp) this.instance).setCodeBytes(byteString);
            return this;
        }

        private Builder() {
            super(DeviceBreenoProto$BreenoSkillCmdRsp.DEFAULT_INSTANCE);
        }
    }

    static {
        DeviceBreenoProto$BreenoSkillCmdRsp deviceBreenoProto$BreenoSkillCmdRsp = new DeviceBreenoProto$BreenoSkillCmdRsp();
        DEFAULT_INSTANCE = deviceBreenoProto$BreenoSkillCmdRsp;
        GeneratedMessageLite.registerDefaultInstance(DeviceBreenoProto$BreenoSkillCmdRsp.class, deviceBreenoProto$BreenoSkillCmdRsp);
    }

    private DeviceBreenoProto$BreenoSkillCmdRsp() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCode() {
        this.code_ = getDefaultInstance().getCode();
    }

    public static DeviceBreenoProto$BreenoSkillCmdRsp getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static DeviceBreenoProto$BreenoSkillCmdRsp parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DeviceBreenoProto$BreenoSkillCmdRsp) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DeviceBreenoProto$BreenoSkillCmdRsp parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DeviceBreenoProto$BreenoSkillCmdRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<DeviceBreenoProto$BreenoSkillCmdRsp> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCode(String str) {
        str.getClass();
        this.code_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCodeBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.code_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = br5.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new DeviceBreenoProto$BreenoSkillCmdRsp();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"code_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DeviceBreenoProto$BreenoSkillCmdRsp> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DeviceBreenoProto$BreenoSkillCmdRsp.class) {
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

    @Override // com.heytap.health.protocol.device_breeno.DeviceBreenoProto$BreenoSkillCmdRspOrBuilder
    public String getCode() {
        return this.code_;
    }

    @Override // com.heytap.health.protocol.device_breeno.DeviceBreenoProto$BreenoSkillCmdRspOrBuilder
    public ByteString getCodeBytes() {
        return ByteString.copyFromUtf8(this.code_);
    }

    public static Builder newBuilder(DeviceBreenoProto$BreenoSkillCmdRsp deviceBreenoProto$BreenoSkillCmdRsp) {
        return DEFAULT_INSTANCE.createBuilder(deviceBreenoProto$BreenoSkillCmdRsp);
    }

    public static DeviceBreenoProto$BreenoSkillCmdRsp parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DeviceBreenoProto$BreenoSkillCmdRsp) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DeviceBreenoProto$BreenoSkillCmdRsp parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DeviceBreenoProto$BreenoSkillCmdRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DeviceBreenoProto$BreenoSkillCmdRsp parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DeviceBreenoProto$BreenoSkillCmdRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static DeviceBreenoProto$BreenoSkillCmdRsp parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DeviceBreenoProto$BreenoSkillCmdRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DeviceBreenoProto$BreenoSkillCmdRsp parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DeviceBreenoProto$BreenoSkillCmdRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DeviceBreenoProto$BreenoSkillCmdRsp parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DeviceBreenoProto$BreenoSkillCmdRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DeviceBreenoProto$BreenoSkillCmdRsp parseFrom(InputStream inputStream) throws IOException {
        return (DeviceBreenoProto$BreenoSkillCmdRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DeviceBreenoProto$BreenoSkillCmdRsp parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DeviceBreenoProto$BreenoSkillCmdRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DeviceBreenoProto$BreenoSkillCmdRsp parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DeviceBreenoProto$BreenoSkillCmdRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DeviceBreenoProto$BreenoSkillCmdRsp parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DeviceBreenoProto$BreenoSkillCmdRsp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
