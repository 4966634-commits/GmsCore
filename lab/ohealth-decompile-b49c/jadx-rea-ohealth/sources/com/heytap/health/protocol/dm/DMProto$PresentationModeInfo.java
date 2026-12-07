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
public final class DMProto$PresentationModeInfo extends GeneratedMessageLite<DMProto$PresentationModeInfo, Builder> implements DMProto$PresentationModeInfoOrBuilder {
    private static final DMProto$PresentationModeInfo DEFAULT_INSTANCE;
    public static final int DEVICE_ID_FIELD_NUMBER = 1;
    private static volatile Parser<DMProto$PresentationModeInfo> PARSER = null;
    public static final int REGION_FIELD_NUMBER = 2;
    public static final int TYPE_FIELD_NUMBER = 3;
    private String deviceId_ = "";
    private String region_ = "";
    private int type_;

    public static final class Builder extends GeneratedMessageLite.Builder<DMProto$PresentationModeInfo, Builder> implements DMProto$PresentationModeInfoOrBuilder {
        public Builder clearDeviceId() {
            copyOnWrite();
            ((DMProto$PresentationModeInfo) this.instance).clearDeviceId();
            return this;
        }

        public Builder clearRegion() {
            copyOnWrite();
            ((DMProto$PresentationModeInfo) this.instance).clearRegion();
            return this;
        }

        public Builder clearType() {
            copyOnWrite();
            ((DMProto$PresentationModeInfo) this.instance).clearType();
            return this;
        }

        @Override // com.heytap.health.protocol.dm.DMProto$PresentationModeInfoOrBuilder
        public String getDeviceId() {
            return ((DMProto$PresentationModeInfo) this.instance).getDeviceId();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$PresentationModeInfoOrBuilder
        public ByteString getDeviceIdBytes() {
            return ((DMProto$PresentationModeInfo) this.instance).getDeviceIdBytes();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$PresentationModeInfoOrBuilder
        public String getRegion() {
            return ((DMProto$PresentationModeInfo) this.instance).getRegion();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$PresentationModeInfoOrBuilder
        public ByteString getRegionBytes() {
            return ((DMProto$PresentationModeInfo) this.instance).getRegionBytes();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$PresentationModeInfoOrBuilder
        public int getType() {
            return ((DMProto$PresentationModeInfo) this.instance).getType();
        }

        public Builder setDeviceId(String str) {
            copyOnWrite();
            ((DMProto$PresentationModeInfo) this.instance).setDeviceId(str);
            return this;
        }

        public Builder setDeviceIdBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DMProto$PresentationModeInfo) this.instance).setDeviceIdBytes(byteString);
            return this;
        }

        public Builder setRegion(String str) {
            copyOnWrite();
            ((DMProto$PresentationModeInfo) this.instance).setRegion(str);
            return this;
        }

        public Builder setRegionBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DMProto$PresentationModeInfo) this.instance).setRegionBytes(byteString);
            return this;
        }

        public Builder setType(int i) {
            copyOnWrite();
            ((DMProto$PresentationModeInfo) this.instance).setType(i);
            return this;
        }

        private Builder() {
            super(DMProto$PresentationModeInfo.DEFAULT_INSTANCE);
        }
    }

    static {
        DMProto$PresentationModeInfo dMProto$PresentationModeInfo = new DMProto$PresentationModeInfo();
        DEFAULT_INSTANCE = dMProto$PresentationModeInfo;
        GeneratedMessageLite.registerDefaultInstance(DMProto$PresentationModeInfo.class, dMProto$PresentationModeInfo);
    }

    private DMProto$PresentationModeInfo() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDeviceId() {
        this.deviceId_ = getDefaultInstance().getDeviceId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRegion() {
        this.region_ = getDefaultInstance().getRegion();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearType() {
        this.type_ = 0;
    }

    public static DMProto$PresentationModeInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static DMProto$PresentationModeInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DMProto$PresentationModeInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$PresentationModeInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DMProto$PresentationModeInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<DMProto$PresentationModeInfo> parser() {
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
    public void setRegion(String str) {
        str.getClass();
        this.region_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRegionBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.region_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setType(int i) {
        this.type_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = hq4.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new DMProto$PresentationModeInfo();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u000b", new Object[]{"deviceId_", "region_", "type_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DMProto$PresentationModeInfo> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DMProto$PresentationModeInfo.class) {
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

    @Override // com.heytap.health.protocol.dm.DMProto$PresentationModeInfoOrBuilder
    public String getDeviceId() {
        return this.deviceId_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$PresentationModeInfoOrBuilder
    public ByteString getDeviceIdBytes() {
        return ByteString.copyFromUtf8(this.deviceId_);
    }

    @Override // com.heytap.health.protocol.dm.DMProto$PresentationModeInfoOrBuilder
    public String getRegion() {
        return this.region_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$PresentationModeInfoOrBuilder
    public ByteString getRegionBytes() {
        return ByteString.copyFromUtf8(this.region_);
    }

    @Override // com.heytap.health.protocol.dm.DMProto$PresentationModeInfoOrBuilder
    public int getType() {
        return this.type_;
    }

    public static Builder newBuilder(DMProto$PresentationModeInfo dMProto$PresentationModeInfo) {
        return DEFAULT_INSTANCE.createBuilder(dMProto$PresentationModeInfo);
    }

    public static DMProto$PresentationModeInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$PresentationModeInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$PresentationModeInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$PresentationModeInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DMProto$PresentationModeInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DMProto$PresentationModeInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static DMProto$PresentationModeInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$PresentationModeInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DMProto$PresentationModeInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DMProto$PresentationModeInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DMProto$PresentationModeInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$PresentationModeInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DMProto$PresentationModeInfo parseFrom(InputStream inputStream) throws IOException {
        return (DMProto$PresentationModeInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$PresentationModeInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$PresentationModeInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$PresentationModeInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DMProto$PresentationModeInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DMProto$PresentationModeInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$PresentationModeInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
