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
public final class VAProto$BrnSkillDetailRequest extends GeneratedMessageLite<VAProto$BrnSkillDetailRequest, Builder> implements VAProto$BrnSkillDetailRequestOrBuilder {
    private static final VAProto$BrnSkillDetailRequest DEFAULT_INSTANCE;
    public static final int DEVICEINFO_FIELD_NUMBER = 1;
    private static volatile Parser<VAProto$BrnSkillDetailRequest> PARSER = null;
    public static final int REQID_FIELD_NUMBER = 2;
    public static final int SKILLID_FIELD_NUMBER = 3;
    private int bitField0_;
    private VAProto$BrnDeviceInfo deviceInfo_;
    private String reqId_ = "";
    private int skillId_;

    public static final class Builder extends GeneratedMessageLite.Builder<VAProto$BrnSkillDetailRequest, Builder> implements VAProto$BrnSkillDetailRequestOrBuilder {
        public Builder clearDeviceInfo() {
            copyOnWrite();
            ((VAProto$BrnSkillDetailRequest) this.instance).clearDeviceInfo();
            return this;
        }

        public Builder clearReqId() {
            copyOnWrite();
            ((VAProto$BrnSkillDetailRequest) this.instance).clearReqId();
            return this;
        }

        public Builder clearSkillId() {
            copyOnWrite();
            ((VAProto$BrnSkillDetailRequest) this.instance).clearSkillId();
            return this;
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillDetailRequestOrBuilder
        public VAProto$BrnDeviceInfo getDeviceInfo() {
            return ((VAProto$BrnSkillDetailRequest) this.instance).getDeviceInfo();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillDetailRequestOrBuilder
        public String getReqId() {
            return ((VAProto$BrnSkillDetailRequest) this.instance).getReqId();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillDetailRequestOrBuilder
        public ByteString getReqIdBytes() {
            return ((VAProto$BrnSkillDetailRequest) this.instance).getReqIdBytes();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillDetailRequestOrBuilder
        public int getSkillId() {
            return ((VAProto$BrnSkillDetailRequest) this.instance).getSkillId();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillDetailRequestOrBuilder
        public boolean hasDeviceInfo() {
            return ((VAProto$BrnSkillDetailRequest) this.instance).hasDeviceInfo();
        }

        public Builder mergeDeviceInfo(VAProto$BrnDeviceInfo vAProto$BrnDeviceInfo) {
            copyOnWrite();
            ((VAProto$BrnSkillDetailRequest) this.instance).mergeDeviceInfo(vAProto$BrnDeviceInfo);
            return this;
        }

        public Builder setDeviceInfo(VAProto$BrnDeviceInfo vAProto$BrnDeviceInfo) {
            copyOnWrite();
            ((VAProto$BrnSkillDetailRequest) this.instance).setDeviceInfo(vAProto$BrnDeviceInfo);
            return this;
        }

        public Builder setReqId(String str) {
            copyOnWrite();
            ((VAProto$BrnSkillDetailRequest) this.instance).setReqId(str);
            return this;
        }

        public Builder setReqIdBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((VAProto$BrnSkillDetailRequest) this.instance).setReqIdBytes(byteString);
            return this;
        }

        public Builder setSkillId(int i) {
            copyOnWrite();
            ((VAProto$BrnSkillDetailRequest) this.instance).setSkillId(i);
            return this;
        }

        private Builder() {
            super(VAProto$BrnSkillDetailRequest.DEFAULT_INSTANCE);
        }

        public Builder setDeviceInfo(VAProto$BrnDeviceInfo.Builder builder) {
            copyOnWrite();
            ((VAProto$BrnSkillDetailRequest) this.instance).setDeviceInfo(builder.build());
            return this;
        }
    }

    static {
        VAProto$BrnSkillDetailRequest vAProto$BrnSkillDetailRequest = new VAProto$BrnSkillDetailRequest();
        DEFAULT_INSTANCE = vAProto$BrnSkillDetailRequest;
        GeneratedMessageLite.registerDefaultInstance(VAProto$BrnSkillDetailRequest.class, vAProto$BrnSkillDetailRequest);
    }

    private VAProto$BrnSkillDetailRequest() {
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
    public void clearSkillId() {
        this.skillId_ = 0;
    }

    public static VAProto$BrnSkillDetailRequest getDefaultInstance() {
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

    public static VAProto$BrnSkillDetailRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (VAProto$BrnSkillDetailRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static VAProto$BrnSkillDetailRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (VAProto$BrnSkillDetailRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<VAProto$BrnSkillDetailRequest> parser() {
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
    public void setSkillId(int i) {
        this.skillId_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = nao.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new VAProto$BrnSkillDetailRequest();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002Ȉ\u0003\u000b", new Object[]{"bitField0_", "deviceInfo_", "reqId_", "skillId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<VAProto$BrnSkillDetailRequest> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (VAProto$BrnSkillDetailRequest.class) {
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

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillDetailRequestOrBuilder
    public VAProto$BrnDeviceInfo getDeviceInfo() {
        VAProto$BrnDeviceInfo vAProto$BrnDeviceInfo = this.deviceInfo_;
        return vAProto$BrnDeviceInfo == null ? VAProto$BrnDeviceInfo.getDefaultInstance() : vAProto$BrnDeviceInfo;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillDetailRequestOrBuilder
    public String getReqId() {
        return this.reqId_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillDetailRequestOrBuilder
    public ByteString getReqIdBytes() {
        return ByteString.copyFromUtf8(this.reqId_);
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillDetailRequestOrBuilder
    public int getSkillId() {
        return this.skillId_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillDetailRequestOrBuilder
    public boolean hasDeviceInfo() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(VAProto$BrnSkillDetailRequest vAProto$BrnSkillDetailRequest) {
        return DEFAULT_INSTANCE.createBuilder(vAProto$BrnSkillDetailRequest);
    }

    public static VAProto$BrnSkillDetailRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$BrnSkillDetailRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static VAProto$BrnSkillDetailRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$BrnSkillDetailRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static VAProto$BrnSkillDetailRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (VAProto$BrnSkillDetailRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static VAProto$BrnSkillDetailRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$BrnSkillDetailRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static VAProto$BrnSkillDetailRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (VAProto$BrnSkillDetailRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static VAProto$BrnSkillDetailRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$BrnSkillDetailRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static VAProto$BrnSkillDetailRequest parseFrom(InputStream inputStream) throws IOException {
        return (VAProto$BrnSkillDetailRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static VAProto$BrnSkillDetailRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$BrnSkillDetailRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static VAProto$BrnSkillDetailRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (VAProto$BrnSkillDetailRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static VAProto$BrnSkillDetailRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$BrnSkillDetailRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
