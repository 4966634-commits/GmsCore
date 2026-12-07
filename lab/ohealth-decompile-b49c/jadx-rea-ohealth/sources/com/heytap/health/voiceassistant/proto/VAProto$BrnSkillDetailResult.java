package com.heytap.health.voiceassistant.proto;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.voiceassistant.proto.VAProto$BrnSkillDetail;
import com.oplus.aiunit.vision.nao;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public final class VAProto$BrnSkillDetailResult extends GeneratedMessageLite<VAProto$BrnSkillDetailResult, Builder> implements VAProto$BrnSkillDetailResultOrBuilder {
    public static final int CODE_FIELD_NUMBER = 1;
    private static final VAProto$BrnSkillDetailResult DEFAULT_INSTANCE;
    private static volatile Parser<VAProto$BrnSkillDetailResult> PARSER = null;
    public static final int REQID_FIELD_NUMBER = 2;
    public static final int SKILLDETAIL_FIELD_NUMBER = 3;
    private int bitField0_;
    private int code_;
    private String reqId_ = "";
    private VAProto$BrnSkillDetail skillDetail_;

    public static final class Builder extends GeneratedMessageLite.Builder<VAProto$BrnSkillDetailResult, Builder> implements VAProto$BrnSkillDetailResultOrBuilder {
        public Builder clearCode() {
            copyOnWrite();
            ((VAProto$BrnSkillDetailResult) this.instance).clearCode();
            return this;
        }

        public Builder clearReqId() {
            copyOnWrite();
            ((VAProto$BrnSkillDetailResult) this.instance).clearReqId();
            return this;
        }

        public Builder clearSkillDetail() {
            copyOnWrite();
            ((VAProto$BrnSkillDetailResult) this.instance).clearSkillDetail();
            return this;
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillDetailResultOrBuilder
        public int getCode() {
            return ((VAProto$BrnSkillDetailResult) this.instance).getCode();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillDetailResultOrBuilder
        public String getReqId() {
            return ((VAProto$BrnSkillDetailResult) this.instance).getReqId();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillDetailResultOrBuilder
        public ByteString getReqIdBytes() {
            return ((VAProto$BrnSkillDetailResult) this.instance).getReqIdBytes();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillDetailResultOrBuilder
        public VAProto$BrnSkillDetail getSkillDetail() {
            return ((VAProto$BrnSkillDetailResult) this.instance).getSkillDetail();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillDetailResultOrBuilder
        public boolean hasSkillDetail() {
            return ((VAProto$BrnSkillDetailResult) this.instance).hasSkillDetail();
        }

        public Builder mergeSkillDetail(VAProto$BrnSkillDetail vAProto$BrnSkillDetail) {
            copyOnWrite();
            ((VAProto$BrnSkillDetailResult) this.instance).mergeSkillDetail(vAProto$BrnSkillDetail);
            return this;
        }

        public Builder setCode(int i) {
            copyOnWrite();
            ((VAProto$BrnSkillDetailResult) this.instance).setCode(i);
            return this;
        }

        public Builder setReqId(String str) {
            copyOnWrite();
            ((VAProto$BrnSkillDetailResult) this.instance).setReqId(str);
            return this;
        }

        public Builder setReqIdBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((VAProto$BrnSkillDetailResult) this.instance).setReqIdBytes(byteString);
            return this;
        }

        public Builder setSkillDetail(VAProto$BrnSkillDetail vAProto$BrnSkillDetail) {
            copyOnWrite();
            ((VAProto$BrnSkillDetailResult) this.instance).setSkillDetail(vAProto$BrnSkillDetail);
            return this;
        }

        private Builder() {
            super(VAProto$BrnSkillDetailResult.DEFAULT_INSTANCE);
        }

        public Builder setSkillDetail(VAProto$BrnSkillDetail.Builder builder) {
            copyOnWrite();
            ((VAProto$BrnSkillDetailResult) this.instance).setSkillDetail(builder.build());
            return this;
        }
    }

    static {
        VAProto$BrnSkillDetailResult vAProto$BrnSkillDetailResult = new VAProto$BrnSkillDetailResult();
        DEFAULT_INSTANCE = vAProto$BrnSkillDetailResult;
        GeneratedMessageLite.registerDefaultInstance(VAProto$BrnSkillDetailResult.class, vAProto$BrnSkillDetailResult);
    }

    private VAProto$BrnSkillDetailResult() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCode() {
        this.code_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReqId() {
        this.reqId_ = getDefaultInstance().getReqId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSkillDetail() {
        this.skillDetail_ = null;
        this.bitField0_ &= -2;
    }

    public static VAProto$BrnSkillDetailResult getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeSkillDetail(VAProto$BrnSkillDetail vAProto$BrnSkillDetail) {
        vAProto$BrnSkillDetail.getClass();
        VAProto$BrnSkillDetail vAProto$BrnSkillDetail2 = this.skillDetail_;
        if (vAProto$BrnSkillDetail2 == null || vAProto$BrnSkillDetail2 == VAProto$BrnSkillDetail.getDefaultInstance()) {
            this.skillDetail_ = vAProto$BrnSkillDetail;
        } else {
            this.skillDetail_ = VAProto$BrnSkillDetail.newBuilder(this.skillDetail_).mergeFrom((VAProto$BrnSkillDetail.Builder) vAProto$BrnSkillDetail).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static VAProto$BrnSkillDetailResult parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (VAProto$BrnSkillDetailResult) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static VAProto$BrnSkillDetailResult parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (VAProto$BrnSkillDetailResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<VAProto$BrnSkillDetailResult> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCode(int i) {
        this.code_ = i;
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
    public void setSkillDetail(VAProto$BrnSkillDetail vAProto$BrnSkillDetail) {
        vAProto$BrnSkillDetail.getClass();
        this.skillDetail_ = vAProto$BrnSkillDetail;
        this.bitField0_ |= 1;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = nao.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new VAProto$BrnSkillDetailResult();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002Ȉ\u0003ဉ\u0000", new Object[]{"bitField0_", "code_", "reqId_", "skillDetail_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<VAProto$BrnSkillDetailResult> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (VAProto$BrnSkillDetailResult.class) {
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

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillDetailResultOrBuilder
    public int getCode() {
        return this.code_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillDetailResultOrBuilder
    public String getReqId() {
        return this.reqId_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillDetailResultOrBuilder
    public ByteString getReqIdBytes() {
        return ByteString.copyFromUtf8(this.reqId_);
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillDetailResultOrBuilder
    public VAProto$BrnSkillDetail getSkillDetail() {
        VAProto$BrnSkillDetail vAProto$BrnSkillDetail = this.skillDetail_;
        return vAProto$BrnSkillDetail == null ? VAProto$BrnSkillDetail.getDefaultInstance() : vAProto$BrnSkillDetail;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillDetailResultOrBuilder
    public boolean hasSkillDetail() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(VAProto$BrnSkillDetailResult vAProto$BrnSkillDetailResult) {
        return DEFAULT_INSTANCE.createBuilder(vAProto$BrnSkillDetailResult);
    }

    public static VAProto$BrnSkillDetailResult parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$BrnSkillDetailResult) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static VAProto$BrnSkillDetailResult parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$BrnSkillDetailResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static VAProto$BrnSkillDetailResult parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (VAProto$BrnSkillDetailResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static VAProto$BrnSkillDetailResult parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$BrnSkillDetailResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static VAProto$BrnSkillDetailResult parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (VAProto$BrnSkillDetailResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static VAProto$BrnSkillDetailResult parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$BrnSkillDetailResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static VAProto$BrnSkillDetailResult parseFrom(InputStream inputStream) throws IOException {
        return (VAProto$BrnSkillDetailResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static VAProto$BrnSkillDetailResult parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$BrnSkillDetailResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static VAProto$BrnSkillDetailResult parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (VAProto$BrnSkillDetailResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static VAProto$BrnSkillDetailResult parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$BrnSkillDetailResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
