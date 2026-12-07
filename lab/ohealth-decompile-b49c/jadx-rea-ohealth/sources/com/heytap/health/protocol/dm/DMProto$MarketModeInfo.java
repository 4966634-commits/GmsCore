package com.heytap.health.protocol.dm;

import com.google.protobuf.AbstractMessageLite;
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
public final class DMProto$MarketModeInfo extends GeneratedMessageLite<DMProto$MarketModeInfo, Builder> implements DMProto$MarketModeInfoOrBuilder {
    public static final int AREA_FIELD_NUMBER = 5;
    public static final int CODE_FIELD_NUMBER = 1;
    private static final DMProto$MarketModeInfo DEFAULT_INSTANCE;
    public static final int DEVICE_ID_FIELD_NUMBER = 3;
    public static final int DEVICE_MODEL_FIELD_NUMBER = 2;
    private static volatile Parser<DMProto$MarketModeInfo> PARSER = null;
    public static final int PRESENTATION_TYPE_FIELD_NUMBER = 4;
    private int code_;
    private int presentationType_;
    private String deviceModel_ = "";
    private String deviceId_ = "";
    private String area_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<DMProto$MarketModeInfo, Builder> implements DMProto$MarketModeInfoOrBuilder {
        public Builder clearArea() {
            copyOnWrite();
            ((DMProto$MarketModeInfo) this.instance).clearArea();
            return this;
        }

        public Builder clearCode() {
            copyOnWrite();
            ((DMProto$MarketModeInfo) this.instance).clearCode();
            return this;
        }

        public Builder clearDeviceId() {
            copyOnWrite();
            ((DMProto$MarketModeInfo) this.instance).clearDeviceId();
            return this;
        }

        public Builder clearDeviceModel() {
            copyOnWrite();
            ((DMProto$MarketModeInfo) this.instance).clearDeviceModel();
            return this;
        }

        public Builder clearPresentationType() {
            copyOnWrite();
            ((DMProto$MarketModeInfo) this.instance).clearPresentationType();
            return this;
        }

        @Override // com.heytap.health.protocol.dm.DMProto$MarketModeInfoOrBuilder
        public String getArea() {
            return ((DMProto$MarketModeInfo) this.instance).getArea();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$MarketModeInfoOrBuilder
        public ByteString getAreaBytes() {
            return ((DMProto$MarketModeInfo) this.instance).getAreaBytes();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$MarketModeInfoOrBuilder
        public int getCode() {
            return ((DMProto$MarketModeInfo) this.instance).getCode();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$MarketModeInfoOrBuilder
        public String getDeviceId() {
            return ((DMProto$MarketModeInfo) this.instance).getDeviceId();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$MarketModeInfoOrBuilder
        public ByteString getDeviceIdBytes() {
            return ((DMProto$MarketModeInfo) this.instance).getDeviceIdBytes();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$MarketModeInfoOrBuilder
        public String getDeviceModel() {
            return ((DMProto$MarketModeInfo) this.instance).getDeviceModel();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$MarketModeInfoOrBuilder
        public ByteString getDeviceModelBytes() {
            return ((DMProto$MarketModeInfo) this.instance).getDeviceModelBytes();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$MarketModeInfoOrBuilder
        public int getPresentationType() {
            return ((DMProto$MarketModeInfo) this.instance).getPresentationType();
        }

        public Builder setArea(String str) {
            copyOnWrite();
            ((DMProto$MarketModeInfo) this.instance).setArea(str);
            return this;
        }

        public Builder setAreaBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DMProto$MarketModeInfo) this.instance).setAreaBytes(byteString);
            return this;
        }

        public Builder setCode(int i) {
            copyOnWrite();
            ((DMProto$MarketModeInfo) this.instance).setCode(i);
            return this;
        }

        public Builder setDeviceId(String str) {
            copyOnWrite();
            ((DMProto$MarketModeInfo) this.instance).setDeviceId(str);
            return this;
        }

        public Builder setDeviceIdBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DMProto$MarketModeInfo) this.instance).setDeviceIdBytes(byteString);
            return this;
        }

        public Builder setDeviceModel(String str) {
            copyOnWrite();
            ((DMProto$MarketModeInfo) this.instance).setDeviceModel(str);
            return this;
        }

        public Builder setDeviceModelBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DMProto$MarketModeInfo) this.instance).setDeviceModelBytes(byteString);
            return this;
        }

        public Builder setPresentationType(int i) {
            copyOnWrite();
            ((DMProto$MarketModeInfo) this.instance).setPresentationType(i);
            return this;
        }

        private Builder() {
            super(DMProto$MarketModeInfo.DEFAULT_INSTANCE);
        }
    }

    static {
        DMProto$MarketModeInfo dMProto$MarketModeInfo = new DMProto$MarketModeInfo();
        DEFAULT_INSTANCE = dMProto$MarketModeInfo;
        GeneratedMessageLite.registerDefaultInstance(DMProto$MarketModeInfo.class, dMProto$MarketModeInfo);
    }

    private DMProto$MarketModeInfo() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearArea() {
        this.area_ = getDefaultInstance().getArea();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCode() {
        this.code_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDeviceId() {
        this.deviceId_ = getDefaultInstance().getDeviceId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDeviceModel() {
        this.deviceModel_ = getDefaultInstance().getDeviceModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPresentationType() {
        this.presentationType_ = 0;
    }

    public static DMProto$MarketModeInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static DMProto$MarketModeInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DMProto$MarketModeInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$MarketModeInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DMProto$MarketModeInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<DMProto$MarketModeInfo> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setArea(String str) {
        str.getClass();
        this.area_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAreaBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.area_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCode(int i) {
        this.code_ = i;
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
    public void setPresentationType(int i) {
        this.presentationType_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = hq4.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new DMProto$MarketModeInfo();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001\u0004\u0002Ȉ\u0003Ȉ\u0004\u0004\u0005Ȉ", new Object[]{"code_", "deviceModel_", "deviceId_", "presentationType_", "area_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DMProto$MarketModeInfo> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DMProto$MarketModeInfo.class) {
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

    @Override // com.heytap.health.protocol.dm.DMProto$MarketModeInfoOrBuilder
    public String getArea() {
        return this.area_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$MarketModeInfoOrBuilder
    public ByteString getAreaBytes() {
        return ByteString.copyFromUtf8(this.area_);
    }

    @Override // com.heytap.health.protocol.dm.DMProto$MarketModeInfoOrBuilder
    public int getCode() {
        return this.code_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$MarketModeInfoOrBuilder
    public String getDeviceId() {
        return this.deviceId_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$MarketModeInfoOrBuilder
    public ByteString getDeviceIdBytes() {
        return ByteString.copyFromUtf8(this.deviceId_);
    }

    @Override // com.heytap.health.protocol.dm.DMProto$MarketModeInfoOrBuilder
    public String getDeviceModel() {
        return this.deviceModel_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$MarketModeInfoOrBuilder
    public ByteString getDeviceModelBytes() {
        return ByteString.copyFromUtf8(this.deviceModel_);
    }

    @Override // com.heytap.health.protocol.dm.DMProto$MarketModeInfoOrBuilder
    public int getPresentationType() {
        return this.presentationType_;
    }

    public static Builder newBuilder(DMProto$MarketModeInfo dMProto$MarketModeInfo) {
        return DEFAULT_INSTANCE.createBuilder(dMProto$MarketModeInfo);
    }

    public static DMProto$MarketModeInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$MarketModeInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$MarketModeInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$MarketModeInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DMProto$MarketModeInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DMProto$MarketModeInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static DMProto$MarketModeInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$MarketModeInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DMProto$MarketModeInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DMProto$MarketModeInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DMProto$MarketModeInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$MarketModeInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DMProto$MarketModeInfo parseFrom(InputStream inputStream) throws IOException {
        return (DMProto$MarketModeInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$MarketModeInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$MarketModeInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$MarketModeInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DMProto$MarketModeInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DMProto$MarketModeInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$MarketModeInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
