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
public final class DeviceBreenoProto$BreenoSkillCmd extends GeneratedMessageLite<DeviceBreenoProto$BreenoSkillCmd, Builder> implements DeviceBreenoProto$BreenoSkillCmdOrBuilder {
    public static final int CMD_FIELD_NUMBER = 1;
    private static final DeviceBreenoProto$BreenoSkillCmd DEFAULT_INSTANCE;
    private static volatile Parser<DeviceBreenoProto$BreenoSkillCmd> PARSER;
    private String cmd_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<DeviceBreenoProto$BreenoSkillCmd, Builder> implements DeviceBreenoProto$BreenoSkillCmdOrBuilder {
        public Builder clearCmd() {
            copyOnWrite();
            ((DeviceBreenoProto$BreenoSkillCmd) this.instance).clearCmd();
            return this;
        }

        @Override // com.heytap.health.protocol.device_breeno.DeviceBreenoProto$BreenoSkillCmdOrBuilder
        public String getCmd() {
            return ((DeviceBreenoProto$BreenoSkillCmd) this.instance).getCmd();
        }

        @Override // com.heytap.health.protocol.device_breeno.DeviceBreenoProto$BreenoSkillCmdOrBuilder
        public ByteString getCmdBytes() {
            return ((DeviceBreenoProto$BreenoSkillCmd) this.instance).getCmdBytes();
        }

        public Builder setCmd(String str) {
            copyOnWrite();
            ((DeviceBreenoProto$BreenoSkillCmd) this.instance).setCmd(str);
            return this;
        }

        public Builder setCmdBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DeviceBreenoProto$BreenoSkillCmd) this.instance).setCmdBytes(byteString);
            return this;
        }

        private Builder() {
            super(DeviceBreenoProto$BreenoSkillCmd.DEFAULT_INSTANCE);
        }
    }

    static {
        DeviceBreenoProto$BreenoSkillCmd deviceBreenoProto$BreenoSkillCmd = new DeviceBreenoProto$BreenoSkillCmd();
        DEFAULT_INSTANCE = deviceBreenoProto$BreenoSkillCmd;
        GeneratedMessageLite.registerDefaultInstance(DeviceBreenoProto$BreenoSkillCmd.class, deviceBreenoProto$BreenoSkillCmd);
    }

    private DeviceBreenoProto$BreenoSkillCmd() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCmd() {
        this.cmd_ = getDefaultInstance().getCmd();
    }

    public static DeviceBreenoProto$BreenoSkillCmd getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static DeviceBreenoProto$BreenoSkillCmd parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DeviceBreenoProto$BreenoSkillCmd) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DeviceBreenoProto$BreenoSkillCmd parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DeviceBreenoProto$BreenoSkillCmd) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<DeviceBreenoProto$BreenoSkillCmd> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCmd(String str) {
        str.getClass();
        this.cmd_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCmdBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.cmd_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = br5.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new DeviceBreenoProto$BreenoSkillCmd();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"cmd_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DeviceBreenoProto$BreenoSkillCmd> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DeviceBreenoProto$BreenoSkillCmd.class) {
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

    @Override // com.heytap.health.protocol.device_breeno.DeviceBreenoProto$BreenoSkillCmdOrBuilder
    public String getCmd() {
        return this.cmd_;
    }

    @Override // com.heytap.health.protocol.device_breeno.DeviceBreenoProto$BreenoSkillCmdOrBuilder
    public ByteString getCmdBytes() {
        return ByteString.copyFromUtf8(this.cmd_);
    }

    public static Builder newBuilder(DeviceBreenoProto$BreenoSkillCmd deviceBreenoProto$BreenoSkillCmd) {
        return DEFAULT_INSTANCE.createBuilder(deviceBreenoProto$BreenoSkillCmd);
    }

    public static DeviceBreenoProto$BreenoSkillCmd parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DeviceBreenoProto$BreenoSkillCmd) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DeviceBreenoProto$BreenoSkillCmd parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DeviceBreenoProto$BreenoSkillCmd) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DeviceBreenoProto$BreenoSkillCmd parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DeviceBreenoProto$BreenoSkillCmd) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static DeviceBreenoProto$BreenoSkillCmd parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DeviceBreenoProto$BreenoSkillCmd) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DeviceBreenoProto$BreenoSkillCmd parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DeviceBreenoProto$BreenoSkillCmd) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DeviceBreenoProto$BreenoSkillCmd parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DeviceBreenoProto$BreenoSkillCmd) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DeviceBreenoProto$BreenoSkillCmd parseFrom(InputStream inputStream) throws IOException {
        return (DeviceBreenoProto$BreenoSkillCmd) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DeviceBreenoProto$BreenoSkillCmd parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DeviceBreenoProto$BreenoSkillCmd) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DeviceBreenoProto$BreenoSkillCmd parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DeviceBreenoProto$BreenoSkillCmd) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DeviceBreenoProto$BreenoSkillCmd parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DeviceBreenoProto$BreenoSkillCmd) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
