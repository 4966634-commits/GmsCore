package com.heytap.health.voiceassistant.proto;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.voiceassistant.proto.VAProto$BrnDeviceInfo;
import com.oplus.aiunit.vision.nao;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public final class VAProto$BrnGreetingRequest extends GeneratedMessageLite<VAProto$BrnGreetingRequest, Builder> implements VAProto$BrnGreetingRequestOrBuilder {
    private static final VAProto$BrnGreetingRequest DEFAULT_INSTANCE;
    public static final int DEVICEINFO_FIELD_NUMBER = 1;
    private static volatile Parser<VAProto$BrnGreetingRequest> PARSER = null;
    public static final int REQID_FIELD_NUMBER = 2;
    private int bitField0_;
    private VAProto$BrnDeviceInfo deviceInfo_;
    private String reqId_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<VAProto$BrnGreetingRequest, Builder> implements VAProto$BrnGreetingRequestOrBuilder {
        public Builder clearDeviceInfo() {
            copyOnWrite();
            ((VAProto$BrnGreetingRequest) this.instance).clearDeviceInfo();
            return this;
        }

        public Builder clearReqId() {
            copyOnWrite();
            ((VAProto$BrnGreetingRequest) this.instance).clearReqId();
            return this;
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnGreetingRequestOrBuilder
        public VAProto$BrnDeviceInfo getDeviceInfo() {
            return ((VAProto$BrnGreetingRequest) this.instance).getDeviceInfo();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnGreetingRequestOrBuilder
        public String getReqId() {
            return ((VAProto$BrnGreetingRequest) this.instance).getReqId();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnGreetingRequestOrBuilder
        public ByteString getReqIdBytes() {
            return ((VAProto$BrnGreetingRequest) this.instance).getReqIdBytes();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnGreetingRequestOrBuilder
        public boolean hasDeviceInfo() {
            return ((VAProto$BrnGreetingRequest) this.instance).hasDeviceInfo();
        }

        public Builder mergeDeviceInfo(VAProto$BrnDeviceInfo vAProto$BrnDeviceInfo) {
            copyOnWrite();
            ((VAProto$BrnGreetingRequest) this.instance).mergeDeviceInfo(vAProto$BrnDeviceInfo);
            return this;
        }

        public Builder setDeviceInfo(VAProto$BrnDeviceInfo vAProto$BrnDeviceInfo) {
            copyOnWrite();
            ((VAProto$BrnGreetingRequest) this.instance).setDeviceInfo(vAProto$BrnDeviceInfo);
            return this;
        }

        public Builder setReqId(String str) {
            copyOnWrite();
            ((VAProto$BrnGreetingRequest) this.instance).setReqId(str);
            return this;
        }

        public Builder setReqIdBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((VAProto$BrnGreetingRequest) this.instance).setReqIdBytes(byteString);
            return this;
        }

        private Builder() {
            super(VAProto$BrnGreetingRequest.DEFAULT_INSTANCE);
        }

        public Builder setDeviceInfo(VAProto$BrnDeviceInfo.Builder builder) {
            copyOnWrite();
            ((VAProto$BrnGreetingRequest) this.instance).setDeviceInfo(builder.build());
            return this;
        }
    }

    static {
        VAProto$BrnGreetingRequest vAProto$BrnGreetingRequest = new VAProto$BrnGreetingRequest();
        DEFAULT_INSTANCE = vAProto$BrnGreetingRequest;
        GeneratedMessageLite.registerDefaultInstance(VAProto$BrnGreetingRequest.class, vAProto$BrnGreetingRequest);
    }

    private VAProto$BrnGreetingRequest() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDeviceInfo() {
        this.deviceInfo_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReqId() {
        this.reqId_ = getDefaultInstance().getReqId();
    }

    public static VAProto$BrnGreetingRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeDeviceInfo(VAProto$BrnDeviceInfo vAProto$BrnDeviceInfo) {
        vAProto$BrnDeviceInfo.getClass();
        VAProto$BrnDeviceInfo vAProto$BrnDeviceInfo2 = this.deviceInfo_;
        if (vAProto$BrnDeviceInfo2 == null || vAProto$BrnDeviceInfo2 == VAProto$BrnDeviceInfo.getDefaultInstance()) {
            this.deviceInfo_ = vAProto$BrnDeviceInfo;
        } else {
            this.deviceInfo_ = VAProto$BrnDeviceInfo.newBuilder(this.deviceInfo_).mergeFrom((VAProto$BrnDeviceInfo.Builder) vAProto$BrnDeviceInfo).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static VAProto$BrnGreetingRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (VAProto$BrnGreetingRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static VAProto$BrnGreetingRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (VAProto$BrnGreetingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<VAProto$BrnGreetingRequest> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceInfo(VAProto$BrnDeviceInfo vAProto$BrnDeviceInfo) {
        vAProto$BrnDeviceInfo.getClass();
        this.deviceInfo_ = vAProto$BrnDeviceInfo;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReqId(String str) {
        str.getClass();
        this.reqId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReqIdBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.reqId_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = nao.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new VAProto$BrnGreetingRequest();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002Ȉ", new Object[]{"bitField0_", "deviceInfo_", "reqId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<VAProto$BrnGreetingRequest> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (VAProto$BrnGreetingRequest.class) {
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

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnGreetingRequestOrBuilder
    public VAProto$BrnDeviceInfo getDeviceInfo() {
        VAProto$BrnDeviceInfo vAProto$BrnDeviceInfo = this.deviceInfo_;
        return vAProto$BrnDeviceInfo == null ? VAProto$BrnDeviceInfo.getDefaultInstance() : vAProto$BrnDeviceInfo;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnGreetingRequestOrBuilder
    public String getReqId() {
        return this.reqId_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnGreetingRequestOrBuilder
    public ByteString getReqIdBytes() {
        return ByteString.copyFromUtf8(this.reqId_);
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnGreetingRequestOrBuilder
    public boolean hasDeviceInfo() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(VAProto$BrnGreetingRequest vAProto$BrnGreetingRequest) {
        return DEFAULT_INSTANCE.createBuilder(vAProto$BrnGreetingRequest);
    }

    public static VAProto$BrnGreetingRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$BrnGreetingRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static VAProto$BrnGreetingRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$BrnGreetingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static VAProto$BrnGreetingRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (VAProto$BrnGreetingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static VAProto$BrnGreetingRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$BrnGreetingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static VAProto$BrnGreetingRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (VAProto$BrnGreetingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static VAProto$BrnGreetingRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$BrnGreetingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static VAProto$BrnGreetingRequest parseFrom(InputStream inputStream) throws IOException {
        return (VAProto$BrnGreetingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static VAProto$BrnGreetingRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$BrnGreetingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static VAProto$BrnGreetingRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (VAProto$BrnGreetingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static VAProto$BrnGreetingRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$BrnGreetingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
