package com.heytap.health.protocol.dm;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.fq4;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class DMOverseaProto$OverseaWatch1ExtraDeviceInfo extends GeneratedMessageLite<DMOverseaProto$OverseaWatch1ExtraDeviceInfo, Builder> implements DMOverseaProto$OverseaWatch1ExtraDeviceInfoOrBuilder {
    private static final DMOverseaProto$OverseaWatch1ExtraDeviceInfo DEFAULT_INSTANCE;
    public static final int DEVICE_NODE_FIELD_NUMBER = 18;
    private static volatile Parser<DMOverseaProto$OverseaWatch1ExtraDeviceInfo> PARSER;
    private String deviceNode_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<DMOverseaProto$OverseaWatch1ExtraDeviceInfo, Builder> implements DMOverseaProto$OverseaWatch1ExtraDeviceInfoOrBuilder {
        public Builder clearDeviceNode() {
            copyOnWrite();
            ((DMOverseaProto$OverseaWatch1ExtraDeviceInfo) this.instance).clearDeviceNode();
            return this;
        }

        @Override // com.heytap.health.protocol.dm.DMOverseaProto$OverseaWatch1ExtraDeviceInfoOrBuilder
        public String getDeviceNode() {
            return ((DMOverseaProto$OverseaWatch1ExtraDeviceInfo) this.instance).getDeviceNode();
        }

        @Override // com.heytap.health.protocol.dm.DMOverseaProto$OverseaWatch1ExtraDeviceInfoOrBuilder
        public ByteString getDeviceNodeBytes() {
            return ((DMOverseaProto$OverseaWatch1ExtraDeviceInfo) this.instance).getDeviceNodeBytes();
        }

        public Builder setDeviceNode(String str) {
            copyOnWrite();
            ((DMOverseaProto$OverseaWatch1ExtraDeviceInfo) this.instance).setDeviceNode(str);
            return this;
        }

        public Builder setDeviceNodeBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DMOverseaProto$OverseaWatch1ExtraDeviceInfo) this.instance).setDeviceNodeBytes(byteString);
            return this;
        }

        private Builder() {
            super(DMOverseaProto$OverseaWatch1ExtraDeviceInfo.DEFAULT_INSTANCE);
        }
    }

    static {
        DMOverseaProto$OverseaWatch1ExtraDeviceInfo dMOverseaProto$OverseaWatch1ExtraDeviceInfo = new DMOverseaProto$OverseaWatch1ExtraDeviceInfo();
        DEFAULT_INSTANCE = dMOverseaProto$OverseaWatch1ExtraDeviceInfo;
        GeneratedMessageLite.registerDefaultInstance(DMOverseaProto$OverseaWatch1ExtraDeviceInfo.class, dMOverseaProto$OverseaWatch1ExtraDeviceInfo);
    }

    private DMOverseaProto$OverseaWatch1ExtraDeviceInfo() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDeviceNode() {
        this.deviceNode_ = getDefaultInstance().getDeviceNode();
    }

    public static DMOverseaProto$OverseaWatch1ExtraDeviceInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static DMOverseaProto$OverseaWatch1ExtraDeviceInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DMOverseaProto$OverseaWatch1ExtraDeviceInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMOverseaProto$OverseaWatch1ExtraDeviceInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DMOverseaProto$OverseaWatch1ExtraDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<DMOverseaProto$OverseaWatch1ExtraDeviceInfo> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceNode(String str) {
        str.getClass();
        this.deviceNode_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceNodeBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.deviceNode_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = fq4.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new DMOverseaProto$OverseaWatch1ExtraDeviceInfo();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0012\u0012\u0001\u0000\u0000\u0000\u0012Ȉ", new Object[]{"deviceNode_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DMOverseaProto$OverseaWatch1ExtraDeviceInfo> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DMOverseaProto$OverseaWatch1ExtraDeviceInfo.class) {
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

    @Override // com.heytap.health.protocol.dm.DMOverseaProto$OverseaWatch1ExtraDeviceInfoOrBuilder
    public String getDeviceNode() {
        return this.deviceNode_;
    }

    @Override // com.heytap.health.protocol.dm.DMOverseaProto$OverseaWatch1ExtraDeviceInfoOrBuilder
    public ByteString getDeviceNodeBytes() {
        return ByteString.copyFromUtf8(this.deviceNode_);
    }

    public static Builder newBuilder(DMOverseaProto$OverseaWatch1ExtraDeviceInfo dMOverseaProto$OverseaWatch1ExtraDeviceInfo) {
        return DEFAULT_INSTANCE.createBuilder(dMOverseaProto$OverseaWatch1ExtraDeviceInfo);
    }

    public static DMOverseaProto$OverseaWatch1ExtraDeviceInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMOverseaProto$OverseaWatch1ExtraDeviceInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMOverseaProto$OverseaWatch1ExtraDeviceInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMOverseaProto$OverseaWatch1ExtraDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DMOverseaProto$OverseaWatch1ExtraDeviceInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DMOverseaProto$OverseaWatch1ExtraDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static DMOverseaProto$OverseaWatch1ExtraDeviceInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMOverseaProto$OverseaWatch1ExtraDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DMOverseaProto$OverseaWatch1ExtraDeviceInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DMOverseaProto$OverseaWatch1ExtraDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DMOverseaProto$OverseaWatch1ExtraDeviceInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMOverseaProto$OverseaWatch1ExtraDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DMOverseaProto$OverseaWatch1ExtraDeviceInfo parseFrom(InputStream inputStream) throws IOException {
        return (DMOverseaProto$OverseaWatch1ExtraDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMOverseaProto$OverseaWatch1ExtraDeviceInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMOverseaProto$OverseaWatch1ExtraDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMOverseaProto$OverseaWatch1ExtraDeviceInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DMOverseaProto$OverseaWatch1ExtraDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DMOverseaProto$OverseaWatch1ExtraDeviceInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMOverseaProto$OverseaWatch1ExtraDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
