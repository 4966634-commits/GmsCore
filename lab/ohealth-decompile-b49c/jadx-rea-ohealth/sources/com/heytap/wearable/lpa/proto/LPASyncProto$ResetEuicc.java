package com.heytap.wearable.lpa.proto;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.rpa;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes7.dex */
public final class LPASyncProto$ResetEuicc extends GeneratedMessageLite<LPASyncProto$ResetEuicc, Builder> implements LPASyncProto$ResetEuiccOrBuilder {
    private static final LPASyncProto$ResetEuicc DEFAULT_INSTANCE;
    public static final int DEVICE_MAC_FIELD_NUMBER = 1;
    private static volatile Parser<LPASyncProto$ResetEuicc> PARSER;
    private String deviceMac_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<LPASyncProto$ResetEuicc, Builder> implements LPASyncProto$ResetEuiccOrBuilder {
        public Builder clearDeviceMac() {
            copyOnWrite();
            ((LPASyncProto$ResetEuicc) this.instance).clearDeviceMac();
            return this;
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$ResetEuiccOrBuilder
        public String getDeviceMac() {
            return ((LPASyncProto$ResetEuicc) this.instance).getDeviceMac();
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$ResetEuiccOrBuilder
        public ByteString getDeviceMacBytes() {
            return ((LPASyncProto$ResetEuicc) this.instance).getDeviceMacBytes();
        }

        public Builder setDeviceMac(String str) {
            copyOnWrite();
            ((LPASyncProto$ResetEuicc) this.instance).setDeviceMac(str);
            return this;
        }

        public Builder setDeviceMacBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((LPASyncProto$ResetEuicc) this.instance).setDeviceMacBytes(byteString);
            return this;
        }

        private Builder() {
            super(LPASyncProto$ResetEuicc.DEFAULT_INSTANCE);
        }
    }

    static {
        LPASyncProto$ResetEuicc lPASyncProto$ResetEuicc = new LPASyncProto$ResetEuicc();
        DEFAULT_INSTANCE = lPASyncProto$ResetEuicc;
        GeneratedMessageLite.registerDefaultInstance(LPASyncProto$ResetEuicc.class, lPASyncProto$ResetEuicc);
    }

    private LPASyncProto$ResetEuicc() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDeviceMac() {
        this.deviceMac_ = getDefaultInstance().getDeviceMac();
    }

    public static LPASyncProto$ResetEuicc getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static LPASyncProto$ResetEuicc parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (LPASyncProto$ResetEuicc) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LPASyncProto$ResetEuicc parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (LPASyncProto$ResetEuicc) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<LPASyncProto$ResetEuicc> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceMac(String str) {
        str.getClass();
        this.deviceMac_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceMacBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.deviceMac_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = rpa.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new LPASyncProto$ResetEuicc();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"deviceMac_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<LPASyncProto$ResetEuicc> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (LPASyncProto$ResetEuicc.class) {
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

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$ResetEuiccOrBuilder
    public String getDeviceMac() {
        return this.deviceMac_;
    }

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$ResetEuiccOrBuilder
    public ByteString getDeviceMacBytes() {
        return ByteString.copyFromUtf8(this.deviceMac_);
    }

    public static Builder newBuilder(LPASyncProto$ResetEuicc lPASyncProto$ResetEuicc) {
        return DEFAULT_INSTANCE.createBuilder(lPASyncProto$ResetEuicc);
    }

    public static LPASyncProto$ResetEuicc parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LPASyncProto$ResetEuicc) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LPASyncProto$ResetEuicc parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LPASyncProto$ResetEuicc) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static LPASyncProto$ResetEuicc parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (LPASyncProto$ResetEuicc) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static LPASyncProto$ResetEuicc parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LPASyncProto$ResetEuicc) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static LPASyncProto$ResetEuicc parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (LPASyncProto$ResetEuicc) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static LPASyncProto$ResetEuicc parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LPASyncProto$ResetEuicc) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static LPASyncProto$ResetEuicc parseFrom(InputStream inputStream) throws IOException {
        return (LPASyncProto$ResetEuicc) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LPASyncProto$ResetEuicc parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LPASyncProto$ResetEuicc) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LPASyncProto$ResetEuicc parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (LPASyncProto$ResetEuicc) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static LPASyncProto$ResetEuicc parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LPASyncProto$ResetEuicc) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
