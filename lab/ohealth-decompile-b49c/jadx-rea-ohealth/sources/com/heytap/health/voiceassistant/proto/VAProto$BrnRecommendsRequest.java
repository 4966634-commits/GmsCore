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
public final class VAProto$BrnRecommendsRequest extends GeneratedMessageLite<VAProto$BrnRecommendsRequest, Builder> implements VAProto$BrnRecommendsRequestOrBuilder {
    private static final VAProto$BrnRecommendsRequest DEFAULT_INSTANCE;
    public static final int DEVICEINFO_FIELD_NUMBER = 1;
    private static volatile Parser<VAProto$BrnRecommendsRequest> PARSER = null;
    public static final int REQID_FIELD_NUMBER = 2;
    public static final int REQTYPE_FIELD_NUMBER = 3;
    private int bitField0_;
    private VAProto$BrnDeviceInfo deviceInfo_;
    private String reqId_ = "";
    private int reqType_;

    public static final class Builder extends GeneratedMessageLite.Builder<VAProto$BrnRecommendsRequest, Builder> implements VAProto$BrnRecommendsRequestOrBuilder {
        public Builder clearDeviceInfo() {
            copyOnWrite();
            ((VAProto$BrnRecommendsRequest) this.instance).clearDeviceInfo();
            return this;
        }

        public Builder clearReqId() {
            copyOnWrite();
            ((VAProto$BrnRecommendsRequest) this.instance).clearReqId();
            return this;
        }

        public Builder clearReqType() {
            copyOnWrite();
            ((VAProto$BrnRecommendsRequest) this.instance).clearReqType();
            return this;
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnRecommendsRequestOrBuilder
        public VAProto$BrnDeviceInfo getDeviceInfo() {
            return ((VAProto$BrnRecommendsRequest) this.instance).getDeviceInfo();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnRecommendsRequestOrBuilder
        public String getReqId() {
            return ((VAProto$BrnRecommendsRequest) this.instance).getReqId();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnRecommendsRequestOrBuilder
        public ByteString getReqIdBytes() {
            return ((VAProto$BrnRecommendsRequest) this.instance).getReqIdBytes();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnRecommendsRequestOrBuilder
        public int getReqType() {
            return ((VAProto$BrnRecommendsRequest) this.instance).getReqType();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnRecommendsRequestOrBuilder
        public boolean hasDeviceInfo() {
            return ((VAProto$BrnRecommendsRequest) this.instance).hasDeviceInfo();
        }

        public Builder mergeDeviceInfo(VAProto$BrnDeviceInfo vAProto$BrnDeviceInfo) {
            copyOnWrite();
            ((VAProto$BrnRecommendsRequest) this.instance).mergeDeviceInfo(vAProto$BrnDeviceInfo);
            return this;
        }

        public Builder setDeviceInfo(VAProto$BrnDeviceInfo vAProto$BrnDeviceInfo) {
            copyOnWrite();
            ((VAProto$BrnRecommendsRequest) this.instance).setDeviceInfo(vAProto$BrnDeviceInfo);
            return this;
        }

        public Builder setReqId(String str) {
            copyOnWrite();
            ((VAProto$BrnRecommendsRequest) this.instance).setReqId(str);
            return this;
        }

        public Builder setReqIdBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((VAProto$BrnRecommendsRequest) this.instance).setReqIdBytes(byteString);
            return this;
        }

        public Builder setReqType(int i) {
            copyOnWrite();
            ((VAProto$BrnRecommendsRequest) this.instance).setReqType(i);
            return this;
        }

        private Builder() {
            super(VAProto$BrnRecommendsRequest.DEFAULT_INSTANCE);
        }

        public Builder setDeviceInfo(VAProto$BrnDeviceInfo.Builder builder) {
            copyOnWrite();
            ((VAProto$BrnRecommendsRequest) this.instance).setDeviceInfo(builder.build());
            return this;
        }
    }

    static {
        VAProto$BrnRecommendsRequest vAProto$BrnRecommendsRequest = new VAProto$BrnRecommendsRequest();
        DEFAULT_INSTANCE = vAProto$BrnRecommendsRequest;
        GeneratedMessageLite.registerDefaultInstance(VAProto$BrnRecommendsRequest.class, vAProto$BrnRecommendsRequest);
    }

    private VAProto$BrnRecommendsRequest() {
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

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReqType() {
        this.reqType_ = 0;
    }

    public static VAProto$BrnRecommendsRequest getDefaultInstance() {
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

    public static VAProto$BrnRecommendsRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (VAProto$BrnRecommendsRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static VAProto$BrnRecommendsRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (VAProto$BrnRecommendsRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<VAProto$BrnRecommendsRequest> parser() {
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

    /* JADX INFO: Access modifiers changed from: private */
    public void setReqType(int i) {
        this.reqType_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = nao.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new VAProto$BrnRecommendsRequest();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002Ȉ\u0003\u0004", new Object[]{"bitField0_", "deviceInfo_", "reqId_", "reqType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<VAProto$BrnRecommendsRequest> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (VAProto$BrnRecommendsRequest.class) {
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

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnRecommendsRequestOrBuilder
    public VAProto$BrnDeviceInfo getDeviceInfo() {
        VAProto$BrnDeviceInfo vAProto$BrnDeviceInfo = this.deviceInfo_;
        return vAProto$BrnDeviceInfo == null ? VAProto$BrnDeviceInfo.getDefaultInstance() : vAProto$BrnDeviceInfo;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnRecommendsRequestOrBuilder
    public String getReqId() {
        return this.reqId_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnRecommendsRequestOrBuilder
    public ByteString getReqIdBytes() {
        return ByteString.copyFromUtf8(this.reqId_);
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnRecommendsRequestOrBuilder
    public int getReqType() {
        return this.reqType_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnRecommendsRequestOrBuilder
    public boolean hasDeviceInfo() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(VAProto$BrnRecommendsRequest vAProto$BrnRecommendsRequest) {
        return DEFAULT_INSTANCE.createBuilder(vAProto$BrnRecommendsRequest);
    }

    public static VAProto$BrnRecommendsRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$BrnRecommendsRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static VAProto$BrnRecommendsRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$BrnRecommendsRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static VAProto$BrnRecommendsRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (VAProto$BrnRecommendsRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static VAProto$BrnRecommendsRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$BrnRecommendsRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static VAProto$BrnRecommendsRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (VAProto$BrnRecommendsRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static VAProto$BrnRecommendsRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$BrnRecommendsRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static VAProto$BrnRecommendsRequest parseFrom(InputStream inputStream) throws IOException {
        return (VAProto$BrnRecommendsRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static VAProto$BrnRecommendsRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$BrnRecommendsRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static VAProto$BrnRecommendsRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (VAProto$BrnRecommendsRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static VAProto$BrnRecommendsRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$BrnRecommendsRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
