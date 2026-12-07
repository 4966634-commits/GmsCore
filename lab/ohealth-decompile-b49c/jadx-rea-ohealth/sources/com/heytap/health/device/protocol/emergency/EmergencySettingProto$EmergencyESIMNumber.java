package com.heytap.health.device.protocol.emergency;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.tv6;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public final class EmergencySettingProto$EmergencyESIMNumber extends GeneratedMessageLite<EmergencySettingProto$EmergencyESIMNumber, Builder> implements EmergencySettingProto$EmergencyESIMNumberOrBuilder {
    private static final EmergencySettingProto$EmergencyESIMNumber DEFAULT_INSTANCE;
    public static final int NUMBER_FIELD_NUMBER = 1;
    private static volatile Parser<EmergencySettingProto$EmergencyESIMNumber> PARSER;
    private String number_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<EmergencySettingProto$EmergencyESIMNumber, Builder> implements EmergencySettingProto$EmergencyESIMNumberOrBuilder {
        public Builder clearNumber() {
            copyOnWrite();
            ((EmergencySettingProto$EmergencyESIMNumber) this.instance).clearNumber();
            return this;
        }

        @Override // com.heytap.health.device.protocol.emergency.EmergencySettingProto$EmergencyESIMNumberOrBuilder
        public String getNumber() {
            return ((EmergencySettingProto$EmergencyESIMNumber) this.instance).getNumber();
        }

        @Override // com.heytap.health.device.protocol.emergency.EmergencySettingProto$EmergencyESIMNumberOrBuilder
        public ByteString getNumberBytes() {
            return ((EmergencySettingProto$EmergencyESIMNumber) this.instance).getNumberBytes();
        }

        public Builder setNumber(String str) {
            copyOnWrite();
            ((EmergencySettingProto$EmergencyESIMNumber) this.instance).setNumber(str);
            return this;
        }

        public Builder setNumberBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((EmergencySettingProto$EmergencyESIMNumber) this.instance).setNumberBytes(byteString);
            return this;
        }

        private Builder() {
            super(EmergencySettingProto$EmergencyESIMNumber.DEFAULT_INSTANCE);
        }
    }

    static {
        EmergencySettingProto$EmergencyESIMNumber emergencySettingProto$EmergencyESIMNumber = new EmergencySettingProto$EmergencyESIMNumber();
        DEFAULT_INSTANCE = emergencySettingProto$EmergencyESIMNumber;
        GeneratedMessageLite.registerDefaultInstance(EmergencySettingProto$EmergencyESIMNumber.class, emergencySettingProto$EmergencyESIMNumber);
    }

    private EmergencySettingProto$EmergencyESIMNumber() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNumber() {
        this.number_ = getDefaultInstance().getNumber();
    }

    public static EmergencySettingProto$EmergencyESIMNumber getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static EmergencySettingProto$EmergencyESIMNumber parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (EmergencySettingProto$EmergencyESIMNumber) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static EmergencySettingProto$EmergencyESIMNumber parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (EmergencySettingProto$EmergencyESIMNumber) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<EmergencySettingProto$EmergencyESIMNumber> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNumber(String str) {
        str.getClass();
        this.number_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNumberBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.number_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = tv6.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new EmergencySettingProto$EmergencyESIMNumber();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"number_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<EmergencySettingProto$EmergencyESIMNumber> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (EmergencySettingProto$EmergencyESIMNumber.class) {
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

    @Override // com.heytap.health.device.protocol.emergency.EmergencySettingProto$EmergencyESIMNumberOrBuilder
    public String getNumber() {
        return this.number_;
    }

    @Override // com.heytap.health.device.protocol.emergency.EmergencySettingProto$EmergencyESIMNumberOrBuilder
    public ByteString getNumberBytes() {
        return ByteString.copyFromUtf8(this.number_);
    }

    public static Builder newBuilder(EmergencySettingProto$EmergencyESIMNumber emergencySettingProto$EmergencyESIMNumber) {
        return DEFAULT_INSTANCE.createBuilder(emergencySettingProto$EmergencyESIMNumber);
    }

    public static EmergencySettingProto$EmergencyESIMNumber parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (EmergencySettingProto$EmergencyESIMNumber) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static EmergencySettingProto$EmergencyESIMNumber parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (EmergencySettingProto$EmergencyESIMNumber) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static EmergencySettingProto$EmergencyESIMNumber parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (EmergencySettingProto$EmergencyESIMNumber) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static EmergencySettingProto$EmergencyESIMNumber parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (EmergencySettingProto$EmergencyESIMNumber) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static EmergencySettingProto$EmergencyESIMNumber parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (EmergencySettingProto$EmergencyESIMNumber) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static EmergencySettingProto$EmergencyESIMNumber parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (EmergencySettingProto$EmergencyESIMNumber) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static EmergencySettingProto$EmergencyESIMNumber parseFrom(InputStream inputStream) throws IOException {
        return (EmergencySettingProto$EmergencyESIMNumber) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static EmergencySettingProto$EmergencyESIMNumber parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (EmergencySettingProto$EmergencyESIMNumber) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static EmergencySettingProto$EmergencyESIMNumber parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (EmergencySettingProto$EmergencyESIMNumber) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static EmergencySettingProto$EmergencyESIMNumber parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (EmergencySettingProto$EmergencyESIMNumber) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
