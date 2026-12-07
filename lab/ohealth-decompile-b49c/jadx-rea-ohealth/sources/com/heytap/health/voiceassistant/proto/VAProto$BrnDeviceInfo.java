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
public final class VAProto$BrnDeviceInfo extends GeneratedMessageLite<VAProto$BrnDeviceInfo, Builder> implements VAProto$BrnDeviceInfoOrBuilder {
    public static final int BRAND_FIELD_NUMBER = 1;
    public static final int CHANNEL_FIELD_NUMBER = 2;
    private static final VAProto$BrnDeviceInfo DEFAULT_INSTANCE;
    public static final int DEVICEMODEL_FIELD_NUMBER = 5;
    public static final int DEVICEOTAVERSION_FIELD_NUMBER = 3;
    private static volatile Parser<VAProto$BrnDeviceInfo> PARSER = null;
    public static final int SN_FIELD_NUMBER = 4;
    private String brand_ = "";
    private String channel_ = "";
    private String deviceOtaVersion_ = "";
    private String sn_ = "";
    private String deviceModel_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<VAProto$BrnDeviceInfo, Builder> implements VAProto$BrnDeviceInfoOrBuilder {
        public Builder clearBrand() {
            copyOnWrite();
            ((VAProto$BrnDeviceInfo) this.instance).clearBrand();
            return this;
        }

        public Builder clearChannel() {
            copyOnWrite();
            ((VAProto$BrnDeviceInfo) this.instance).clearChannel();
            return this;
        }

        public Builder clearDeviceModel() {
            copyOnWrite();
            ((VAProto$BrnDeviceInfo) this.instance).clearDeviceModel();
            return this;
        }

        public Builder clearDeviceOtaVersion() {
            copyOnWrite();
            ((VAProto$BrnDeviceInfo) this.instance).clearDeviceOtaVersion();
            return this;
        }

        public Builder clearSn() {
            copyOnWrite();
            ((VAProto$BrnDeviceInfo) this.instance).clearSn();
            return this;
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnDeviceInfoOrBuilder
        public String getBrand() {
            return ((VAProto$BrnDeviceInfo) this.instance).getBrand();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnDeviceInfoOrBuilder
        public ByteString getBrandBytes() {
            return ((VAProto$BrnDeviceInfo) this.instance).getBrandBytes();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnDeviceInfoOrBuilder
        public String getChannel() {
            return ((VAProto$BrnDeviceInfo) this.instance).getChannel();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnDeviceInfoOrBuilder
        public ByteString getChannelBytes() {
            return ((VAProto$BrnDeviceInfo) this.instance).getChannelBytes();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnDeviceInfoOrBuilder
        public String getDeviceModel() {
            return ((VAProto$BrnDeviceInfo) this.instance).getDeviceModel();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnDeviceInfoOrBuilder
        public ByteString getDeviceModelBytes() {
            return ((VAProto$BrnDeviceInfo) this.instance).getDeviceModelBytes();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnDeviceInfoOrBuilder
        public String getDeviceOtaVersion() {
            return ((VAProto$BrnDeviceInfo) this.instance).getDeviceOtaVersion();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnDeviceInfoOrBuilder
        public ByteString getDeviceOtaVersionBytes() {
            return ((VAProto$BrnDeviceInfo) this.instance).getDeviceOtaVersionBytes();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnDeviceInfoOrBuilder
        public String getSn() {
            return ((VAProto$BrnDeviceInfo) this.instance).getSn();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnDeviceInfoOrBuilder
        public ByteString getSnBytes() {
            return ((VAProto$BrnDeviceInfo) this.instance).getSnBytes();
        }

        public Builder setBrand(String str) {
            copyOnWrite();
            ((VAProto$BrnDeviceInfo) this.instance).setBrand(str);
            return this;
        }

        public Builder setBrandBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((VAProto$BrnDeviceInfo) this.instance).setBrandBytes(byteString);
            return this;
        }

        public Builder setChannel(String str) {
            copyOnWrite();
            ((VAProto$BrnDeviceInfo) this.instance).setChannel(str);
            return this;
        }

        public Builder setChannelBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((VAProto$BrnDeviceInfo) this.instance).setChannelBytes(byteString);
            return this;
        }

        public Builder setDeviceModel(String str) {
            copyOnWrite();
            ((VAProto$BrnDeviceInfo) this.instance).setDeviceModel(str);
            return this;
        }

        public Builder setDeviceModelBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((VAProto$BrnDeviceInfo) this.instance).setDeviceModelBytes(byteString);
            return this;
        }

        public Builder setDeviceOtaVersion(String str) {
            copyOnWrite();
            ((VAProto$BrnDeviceInfo) this.instance).setDeviceOtaVersion(str);
            return this;
        }

        public Builder setDeviceOtaVersionBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((VAProto$BrnDeviceInfo) this.instance).setDeviceOtaVersionBytes(byteString);
            return this;
        }

        public Builder setSn(String str) {
            copyOnWrite();
            ((VAProto$BrnDeviceInfo) this.instance).setSn(str);
            return this;
        }

        public Builder setSnBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((VAProto$BrnDeviceInfo) this.instance).setSnBytes(byteString);
            return this;
        }

        private Builder() {
            super(VAProto$BrnDeviceInfo.DEFAULT_INSTANCE);
        }
    }

    static {
        VAProto$BrnDeviceInfo vAProto$BrnDeviceInfo = new VAProto$BrnDeviceInfo();
        DEFAULT_INSTANCE = vAProto$BrnDeviceInfo;
        GeneratedMessageLite.registerDefaultInstance(VAProto$BrnDeviceInfo.class, vAProto$BrnDeviceInfo);
    }

    private VAProto$BrnDeviceInfo() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBrand() {
        this.brand_ = getDefaultInstance().getBrand();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearChannel() {
        this.channel_ = getDefaultInstance().getChannel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDeviceModel() {
        this.deviceModel_ = getDefaultInstance().getDeviceModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDeviceOtaVersion() {
        this.deviceOtaVersion_ = getDefaultInstance().getDeviceOtaVersion();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSn() {
        this.sn_ = getDefaultInstance().getSn();
    }

    public static VAProto$BrnDeviceInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static VAProto$BrnDeviceInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (VAProto$BrnDeviceInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static VAProto$BrnDeviceInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (VAProto$BrnDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<VAProto$BrnDeviceInfo> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBrand(String str) {
        str.getClass();
        this.brand_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBrandBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.brand_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setChannel(String str) {
        str.getClass();
        this.channel_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setChannelBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.channel_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceModel(String str) {
        str.getClass();
        this.deviceModel_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceModelBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.deviceModel_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceOtaVersion(String str) {
        str.getClass();
        this.deviceOtaVersion_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceOtaVersionBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.deviceOtaVersion_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSn(String str) {
        str.getClass();
        this.sn_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSnBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.sn_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = nao.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new VAProto$BrnDeviceInfo();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ", new Object[]{"brand_", "channel_", "deviceOtaVersion_", "sn_", "deviceModel_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<VAProto$BrnDeviceInfo> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (VAProto$BrnDeviceInfo.class) {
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

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnDeviceInfoOrBuilder
    public String getBrand() {
        return this.brand_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnDeviceInfoOrBuilder
    public ByteString getBrandBytes() {
        return ByteString.copyFromUtf8(this.brand_);
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnDeviceInfoOrBuilder
    public String getChannel() {
        return this.channel_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnDeviceInfoOrBuilder
    public ByteString getChannelBytes() {
        return ByteString.copyFromUtf8(this.channel_);
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnDeviceInfoOrBuilder
    public String getDeviceModel() {
        return this.deviceModel_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnDeviceInfoOrBuilder
    public ByteString getDeviceModelBytes() {
        return ByteString.copyFromUtf8(this.deviceModel_);
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnDeviceInfoOrBuilder
    public String getDeviceOtaVersion() {
        return this.deviceOtaVersion_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnDeviceInfoOrBuilder
    public ByteString getDeviceOtaVersionBytes() {
        return ByteString.copyFromUtf8(this.deviceOtaVersion_);
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnDeviceInfoOrBuilder
    public String getSn() {
        return this.sn_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnDeviceInfoOrBuilder
    public ByteString getSnBytes() {
        return ByteString.copyFromUtf8(this.sn_);
    }

    public static Builder newBuilder(VAProto$BrnDeviceInfo vAProto$BrnDeviceInfo) {
        return DEFAULT_INSTANCE.createBuilder(vAProto$BrnDeviceInfo);
    }

    public static VAProto$BrnDeviceInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$BrnDeviceInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static VAProto$BrnDeviceInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$BrnDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static VAProto$BrnDeviceInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (VAProto$BrnDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static VAProto$BrnDeviceInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$BrnDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static VAProto$BrnDeviceInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (VAProto$BrnDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static VAProto$BrnDeviceInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$BrnDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static VAProto$BrnDeviceInfo parseFrom(InputStream inputStream) throws IOException {
        return (VAProto$BrnDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static VAProto$BrnDeviceInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$BrnDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static VAProto$BrnDeviceInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (VAProto$BrnDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static VAProto$BrnDeviceInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$BrnDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
