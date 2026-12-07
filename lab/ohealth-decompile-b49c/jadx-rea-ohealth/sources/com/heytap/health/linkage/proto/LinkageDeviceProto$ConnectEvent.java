package com.heytap.health.linkage.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.linkage.proto.LinkageDeviceProto$LinkageDeviceInfo;
import com.oplus.aiunit.vision.cva;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public final class LinkageDeviceProto$ConnectEvent extends GeneratedMessageLite<LinkageDeviceProto$ConnectEvent, Builder> implements LinkageDeviceProto$ConnectEventOrBuilder {
    public static final int CODE_FIELD_NUMBER = 3;
    private static final LinkageDeviceProto$ConnectEvent DEFAULT_INSTANCE;
    public static final int DEVICE_FIELD_NUMBER = 1;
    private static volatile Parser<LinkageDeviceProto$ConnectEvent> PARSER = null;
    public static final int SCENES_FIELD_NUMBER = 2;
    private int bitField0_;
    private int code_;
    private LinkageDeviceProto$LinkageDeviceInfo device_;
    private int scenes_;

    public static final class Builder extends GeneratedMessageLite.Builder<LinkageDeviceProto$ConnectEvent, Builder> implements LinkageDeviceProto$ConnectEventOrBuilder {
        public Builder clearCode() {
            copyOnWrite();
            ((LinkageDeviceProto$ConnectEvent) this.instance).clearCode();
            return this;
        }

        public Builder clearDevice() {
            copyOnWrite();
            ((LinkageDeviceProto$ConnectEvent) this.instance).clearDevice();
            return this;
        }

        public Builder clearScenes() {
            copyOnWrite();
            ((LinkageDeviceProto$ConnectEvent) this.instance).clearScenes();
            return this;
        }

        @Override // com.heytap.health.linkage.proto.LinkageDeviceProto$ConnectEventOrBuilder
        public int getCode() {
            return ((LinkageDeviceProto$ConnectEvent) this.instance).getCode();
        }

        @Override // com.heytap.health.linkage.proto.LinkageDeviceProto$ConnectEventOrBuilder
        public LinkageDeviceProto$LinkageDeviceInfo getDevice() {
            return ((LinkageDeviceProto$ConnectEvent) this.instance).getDevice();
        }

        @Override // com.heytap.health.linkage.proto.LinkageDeviceProto$ConnectEventOrBuilder
        public LinkageDeviceProto$Scenes getScenes() {
            return ((LinkageDeviceProto$ConnectEvent) this.instance).getScenes();
        }

        @Override // com.heytap.health.linkage.proto.LinkageDeviceProto$ConnectEventOrBuilder
        public int getScenesValue() {
            return ((LinkageDeviceProto$ConnectEvent) this.instance).getScenesValue();
        }

        @Override // com.heytap.health.linkage.proto.LinkageDeviceProto$ConnectEventOrBuilder
        public boolean hasDevice() {
            return ((LinkageDeviceProto$ConnectEvent) this.instance).hasDevice();
        }

        public Builder mergeDevice(LinkageDeviceProto$LinkageDeviceInfo linkageDeviceProto$LinkageDeviceInfo) {
            copyOnWrite();
            ((LinkageDeviceProto$ConnectEvent) this.instance).mergeDevice(linkageDeviceProto$LinkageDeviceInfo);
            return this;
        }

        public Builder setCode(int i) {
            copyOnWrite();
            ((LinkageDeviceProto$ConnectEvent) this.instance).setCode(i);
            return this;
        }

        public Builder setDevice(LinkageDeviceProto$LinkageDeviceInfo linkageDeviceProto$LinkageDeviceInfo) {
            copyOnWrite();
            ((LinkageDeviceProto$ConnectEvent) this.instance).setDevice(linkageDeviceProto$LinkageDeviceInfo);
            return this;
        }

        public Builder setScenes(LinkageDeviceProto$Scenes linkageDeviceProto$Scenes) {
            copyOnWrite();
            ((LinkageDeviceProto$ConnectEvent) this.instance).setScenes(linkageDeviceProto$Scenes);
            return this;
        }

        public Builder setScenesValue(int i) {
            copyOnWrite();
            ((LinkageDeviceProto$ConnectEvent) this.instance).setScenesValue(i);
            return this;
        }

        private Builder() {
            super(LinkageDeviceProto$ConnectEvent.DEFAULT_INSTANCE);
        }

        public Builder setDevice(LinkageDeviceProto$LinkageDeviceInfo.Builder builder) {
            copyOnWrite();
            ((LinkageDeviceProto$ConnectEvent) this.instance).setDevice(builder.build());
            return this;
        }
    }

    static {
        LinkageDeviceProto$ConnectEvent linkageDeviceProto$ConnectEvent = new LinkageDeviceProto$ConnectEvent();
        DEFAULT_INSTANCE = linkageDeviceProto$ConnectEvent;
        GeneratedMessageLite.registerDefaultInstance(LinkageDeviceProto$ConnectEvent.class, linkageDeviceProto$ConnectEvent);
    }

    private LinkageDeviceProto$ConnectEvent() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCode() {
        this.code_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDevice() {
        this.device_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearScenes() {
        this.scenes_ = 0;
    }

    public static LinkageDeviceProto$ConnectEvent getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeDevice(LinkageDeviceProto$LinkageDeviceInfo linkageDeviceProto$LinkageDeviceInfo) {
        linkageDeviceProto$LinkageDeviceInfo.getClass();
        LinkageDeviceProto$LinkageDeviceInfo linkageDeviceProto$LinkageDeviceInfo2 = this.device_;
        if (linkageDeviceProto$LinkageDeviceInfo2 == null || linkageDeviceProto$LinkageDeviceInfo2 == LinkageDeviceProto$LinkageDeviceInfo.getDefaultInstance()) {
            this.device_ = linkageDeviceProto$LinkageDeviceInfo;
        } else {
            this.device_ = LinkageDeviceProto$LinkageDeviceInfo.newBuilder(this.device_).mergeFrom((LinkageDeviceProto$LinkageDeviceInfo.Builder) linkageDeviceProto$LinkageDeviceInfo).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static LinkageDeviceProto$ConnectEvent parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (LinkageDeviceProto$ConnectEvent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LinkageDeviceProto$ConnectEvent parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (LinkageDeviceProto$ConnectEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<LinkageDeviceProto$ConnectEvent> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCode(int i) {
        this.code_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDevice(LinkageDeviceProto$LinkageDeviceInfo linkageDeviceProto$LinkageDeviceInfo) {
        linkageDeviceProto$LinkageDeviceInfo.getClass();
        this.device_ = linkageDeviceProto$LinkageDeviceInfo;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScenes(LinkageDeviceProto$Scenes linkageDeviceProto$Scenes) {
        this.scenes_ = linkageDeviceProto$Scenes.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScenesValue(int i) {
        this.scenes_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = cva.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new LinkageDeviceProto$ConnectEvent();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003\u0004", new Object[]{"bitField0_", "device_", "scenes_", "code_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<LinkageDeviceProto$ConnectEvent> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (LinkageDeviceProto$ConnectEvent.class) {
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

    @Override // com.heytap.health.linkage.proto.LinkageDeviceProto$ConnectEventOrBuilder
    public int getCode() {
        return this.code_;
    }

    @Override // com.heytap.health.linkage.proto.LinkageDeviceProto$ConnectEventOrBuilder
    public LinkageDeviceProto$LinkageDeviceInfo getDevice() {
        LinkageDeviceProto$LinkageDeviceInfo linkageDeviceProto$LinkageDeviceInfo = this.device_;
        return linkageDeviceProto$LinkageDeviceInfo == null ? LinkageDeviceProto$LinkageDeviceInfo.getDefaultInstance() : linkageDeviceProto$LinkageDeviceInfo;
    }

    @Override // com.heytap.health.linkage.proto.LinkageDeviceProto$ConnectEventOrBuilder
    public LinkageDeviceProto$Scenes getScenes() {
        LinkageDeviceProto$Scenes linkageDeviceProto$ScenesForNumber = LinkageDeviceProto$Scenes.forNumber(this.scenes_);
        return linkageDeviceProto$ScenesForNumber == null ? LinkageDeviceProto$Scenes.UNRECOGNIZED : linkageDeviceProto$ScenesForNumber;
    }

    @Override // com.heytap.health.linkage.proto.LinkageDeviceProto$ConnectEventOrBuilder
    public int getScenesValue() {
        return this.scenes_;
    }

    @Override // com.heytap.health.linkage.proto.LinkageDeviceProto$ConnectEventOrBuilder
    public boolean hasDevice() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(LinkageDeviceProto$ConnectEvent linkageDeviceProto$ConnectEvent) {
        return DEFAULT_INSTANCE.createBuilder(linkageDeviceProto$ConnectEvent);
    }

    public static LinkageDeviceProto$ConnectEvent parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LinkageDeviceProto$ConnectEvent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LinkageDeviceProto$ConnectEvent parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LinkageDeviceProto$ConnectEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static LinkageDeviceProto$ConnectEvent parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (LinkageDeviceProto$ConnectEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static LinkageDeviceProto$ConnectEvent parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LinkageDeviceProto$ConnectEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static LinkageDeviceProto$ConnectEvent parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (LinkageDeviceProto$ConnectEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static LinkageDeviceProto$ConnectEvent parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LinkageDeviceProto$ConnectEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static LinkageDeviceProto$ConnectEvent parseFrom(InputStream inputStream) throws IOException {
        return (LinkageDeviceProto$ConnectEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LinkageDeviceProto$ConnectEvent parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LinkageDeviceProto$ConnectEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LinkageDeviceProto$ConnectEvent parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (LinkageDeviceProto$ConnectEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static LinkageDeviceProto$ConnectEvent parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LinkageDeviceProto$ConnectEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
