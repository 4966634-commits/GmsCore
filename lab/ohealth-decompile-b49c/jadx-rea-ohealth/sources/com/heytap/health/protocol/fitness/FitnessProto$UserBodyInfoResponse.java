package com.heytap.health.protocol.fitness;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.userinfo.UserInfoProto$UserInfo;
import com.oplus.aiunit.vision.gv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class FitnessProto$UserBodyInfoResponse extends GeneratedMessageLite<FitnessProto$UserBodyInfoResponse, Builder> implements FitnessProto$UserBodyInfoResponseOrBuilder {
    private static final FitnessProto$UserBodyInfoResponse DEFAULT_INSTANCE;
    public static final int ERROR_CODE_FIELD_NUMBER = 1;
    public static final int EXTRA_FIELD_NUMBER = 3;
    private static volatile Parser<FitnessProto$UserBodyInfoResponse> PARSER = null;
    public static final int USERINFO_FIELD_NUMBER = 2;
    private int bitField0_;
    private int errorCode_;
    private String extra_ = "";
    private UserInfoProto$UserInfo userinfo_;

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProto$UserBodyInfoResponse, Builder> implements FitnessProto$UserBodyInfoResponseOrBuilder {
        private Builder() {
            super(FitnessProto$UserBodyInfoResponse.DEFAULT_INSTANCE);
        }

        public Builder clearErrorCode() {
            copyOnWrite();
            ((FitnessProto$UserBodyInfoResponse) this.instance).clearErrorCode();
            return this;
        }

        public Builder clearExtra() {
            copyOnWrite();
            ((FitnessProto$UserBodyInfoResponse) this.instance).clearExtra();
            return this;
        }

        public Builder clearUserinfo() {
            copyOnWrite();
            ((FitnessProto$UserBodyInfoResponse) this.instance).clearUserinfo();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$UserBodyInfoResponseOrBuilder
        public int getErrorCode() {
            return ((FitnessProto$UserBodyInfoResponse) this.instance).getErrorCode();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$UserBodyInfoResponseOrBuilder
        public String getExtra() {
            return ((FitnessProto$UserBodyInfoResponse) this.instance).getExtra();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$UserBodyInfoResponseOrBuilder
        public ByteString getExtraBytes() {
            return ((FitnessProto$UserBodyInfoResponse) this.instance).getExtraBytes();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$UserBodyInfoResponseOrBuilder
        public UserInfoProto$UserInfo getUserinfo() {
            return ((FitnessProto$UserBodyInfoResponse) this.instance).getUserinfo();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$UserBodyInfoResponseOrBuilder
        public boolean hasUserinfo() {
            return ((FitnessProto$UserBodyInfoResponse) this.instance).hasUserinfo();
        }

        public Builder mergeUserinfo(UserInfoProto$UserInfo userInfoProto$UserInfo) {
            copyOnWrite();
            ((FitnessProto$UserBodyInfoResponse) this.instance).mergeUserinfo(userInfoProto$UserInfo);
            return this;
        }

        public Builder setErrorCode(int i) {
            copyOnWrite();
            ((FitnessProto$UserBodyInfoResponse) this.instance).setErrorCode(i);
            return this;
        }

        public Builder setExtra(String str) {
            copyOnWrite();
            ((FitnessProto$UserBodyInfoResponse) this.instance).setExtra(str);
            return this;
        }

        public Builder setExtraBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FitnessProto$UserBodyInfoResponse) this.instance).setExtraBytes(byteString);
            return this;
        }

        public Builder setUserinfo(UserInfoProto$UserInfo.Builder builder) {
            copyOnWrite();
            ((FitnessProto$UserBodyInfoResponse) this.instance).setUserinfo(builder.build());
            return this;
        }

        public Builder setUserinfo(UserInfoProto$UserInfo userInfoProto$UserInfo) {
            copyOnWrite();
            ((FitnessProto$UserBodyInfoResponse) this.instance).setUserinfo(userInfoProto$UserInfo);
            return this;
        }
    }

    static {
        FitnessProto$UserBodyInfoResponse fitnessProto$UserBodyInfoResponse = new FitnessProto$UserBodyInfoResponse();
        DEFAULT_INSTANCE = fitnessProto$UserBodyInfoResponse;
        GeneratedMessageLite.registerDefaultInstance(FitnessProto$UserBodyInfoResponse.class, fitnessProto$UserBodyInfoResponse);
    }

    private FitnessProto$UserBodyInfoResponse() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearErrorCode() {
        this.errorCode_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearExtra() {
        this.extra_ = getDefaultInstance().getExtra();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUserinfo() {
        this.userinfo_ = null;
        this.bitField0_ &= -2;
    }

    public static FitnessProto$UserBodyInfoResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeUserinfo(UserInfoProto$UserInfo userInfoProto$UserInfo) {
        userInfoProto$UserInfo.getClass();
        UserInfoProto$UserInfo userInfoProto$UserInfo2 = this.userinfo_;
        if (userInfoProto$UserInfo2 != null && userInfoProto$UserInfo2 != UserInfoProto$UserInfo.getDefaultInstance()) {
            userInfoProto$UserInfo = UserInfoProto$UserInfo.newBuilder(this.userinfo_).mergeFrom((UserInfoProto$UserInfo.Builder) userInfoProto$UserInfo).buildPartial();
        }
        this.userinfo_ = userInfoProto$UserInfo;
        this.bitField0_ |= 1;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProto$UserBodyInfoResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$UserBodyInfoResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$UserBodyInfoResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProto$UserBodyInfoResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Parser<FitnessProto$UserBodyInfoResponse> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setErrorCode(int i) {
        this.errorCode_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setExtra(String str) {
        str.getClass();
        this.extra_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setExtraBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.extra_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUserinfo(UserInfoProto$UserInfo userInfoProto$UserInfo) {
        userInfoProto$UserInfo.getClass();
        this.userinfo_ = userInfoProto$UserInfo;
        this.bitField0_ |= 1;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = gv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProto$UserBodyInfoResponse();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0004\u0002ဉ\u0000\u0003Ȉ", new Object[]{"bitField0_", "errorCode_", "userinfo_", "extra_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProto$UserBodyInfoResponse> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProto$UserBodyInfoResponse.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProto$UserBodyInfoResponseOrBuilder
    public int getErrorCode() {
        return this.errorCode_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$UserBodyInfoResponseOrBuilder
    public String getExtra() {
        return this.extra_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$UserBodyInfoResponseOrBuilder
    public ByteString getExtraBytes() {
        return ByteString.copyFromUtf8(this.extra_);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$UserBodyInfoResponseOrBuilder
    public UserInfoProto$UserInfo getUserinfo() {
        UserInfoProto$UserInfo userInfoProto$UserInfo = this.userinfo_;
        return userInfoProto$UserInfo == null ? UserInfoProto$UserInfo.getDefaultInstance() : userInfoProto$UserInfo;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$UserBodyInfoResponseOrBuilder
    public boolean hasUserinfo() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(FitnessProto$UserBodyInfoResponse fitnessProto$UserBodyInfoResponse) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProto$UserBodyInfoResponse);
    }

    public static FitnessProto$UserBodyInfoResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$UserBodyInfoResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$UserBodyInfoResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$UserBodyInfoResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProto$UserBodyInfoResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProto$UserBodyInfoResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProto$UserBodyInfoResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$UserBodyInfoResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static FitnessProto$UserBodyInfoResponse parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$UserBodyInfoResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$UserBodyInfoResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$UserBodyInfoResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$UserBodyInfoResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProto$UserBodyInfoResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static FitnessProto$UserBodyInfoResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$UserBodyInfoResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProto$UserBodyInfoResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProto$UserBodyInfoResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProto$UserBodyInfoResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$UserBodyInfoResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }
}
