package com.heytap.health.ntf.proto;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public final class VerifyCodeStyleProto extends GeneratedMessageLite<VerifyCodeStyleProto, Builder> implements VerifyCodeStyleProtoOrBuilder {
    public static final int BODY_FIELD_NUMBER = 1;
    private static final VerifyCodeStyleProto DEFAULT_INSTANCE;
    private static volatile Parser<VerifyCodeStyleProto> PARSER = null;
    public static final int UUIDKEY_FIELD_NUMBER = 3;
    public static final int VERIFYCODEENCODE_FIELD_NUMBER = 4;
    public static final int VERIFYCODE_FIELD_NUMBER = 2;
    private String body_ = "";
    private String verifyCode_ = "";
    private String uuidKey_ = "";
    private ByteString verifyCodeEncode_ = ByteString.EMPTY;

    public static final class Builder extends GeneratedMessageLite.Builder<VerifyCodeStyleProto, Builder> implements VerifyCodeStyleProtoOrBuilder {
        public Builder clearBody() {
            copyOnWrite();
            ((VerifyCodeStyleProto) this.instance).clearBody();
            return this;
        }

        public Builder clearUuidKey() {
            copyOnWrite();
            ((VerifyCodeStyleProto) this.instance).clearUuidKey();
            return this;
        }

        public Builder clearVerifyCode() {
            copyOnWrite();
            ((VerifyCodeStyleProto) this.instance).clearVerifyCode();
            return this;
        }

        public Builder clearVerifyCodeEncode() {
            copyOnWrite();
            ((VerifyCodeStyleProto) this.instance).clearVerifyCodeEncode();
            return this;
        }

        @Override // com.heytap.health.ntf.proto.VerifyCodeStyleProtoOrBuilder
        public String getBody() {
            return ((VerifyCodeStyleProto) this.instance).getBody();
        }

        @Override // com.heytap.health.ntf.proto.VerifyCodeStyleProtoOrBuilder
        public ByteString getBodyBytes() {
            return ((VerifyCodeStyleProto) this.instance).getBodyBytes();
        }

        @Override // com.heytap.health.ntf.proto.VerifyCodeStyleProtoOrBuilder
        public String getUuidKey() {
            return ((VerifyCodeStyleProto) this.instance).getUuidKey();
        }

        @Override // com.heytap.health.ntf.proto.VerifyCodeStyleProtoOrBuilder
        public ByteString getUuidKeyBytes() {
            return ((VerifyCodeStyleProto) this.instance).getUuidKeyBytes();
        }

        @Override // com.heytap.health.ntf.proto.VerifyCodeStyleProtoOrBuilder
        public String getVerifyCode() {
            return ((VerifyCodeStyleProto) this.instance).getVerifyCode();
        }

        @Override // com.heytap.health.ntf.proto.VerifyCodeStyleProtoOrBuilder
        public ByteString getVerifyCodeBytes() {
            return ((VerifyCodeStyleProto) this.instance).getVerifyCodeBytes();
        }

        @Override // com.heytap.health.ntf.proto.VerifyCodeStyleProtoOrBuilder
        public ByteString getVerifyCodeEncode() {
            return ((VerifyCodeStyleProto) this.instance).getVerifyCodeEncode();
        }

        public Builder setBody(String str) {
            copyOnWrite();
            ((VerifyCodeStyleProto) this.instance).setBody(str);
            return this;
        }

        public Builder setBodyBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((VerifyCodeStyleProto) this.instance).setBodyBytes(byteString);
            return this;
        }

        public Builder setUuidKey(String str) {
            copyOnWrite();
            ((VerifyCodeStyleProto) this.instance).setUuidKey(str);
            return this;
        }

        public Builder setUuidKeyBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((VerifyCodeStyleProto) this.instance).setUuidKeyBytes(byteString);
            return this;
        }

        public Builder setVerifyCode(String str) {
            copyOnWrite();
            ((VerifyCodeStyleProto) this.instance).setVerifyCode(str);
            return this;
        }

        public Builder setVerifyCodeBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((VerifyCodeStyleProto) this.instance).setVerifyCodeBytes(byteString);
            return this;
        }

        public Builder setVerifyCodeEncode(ByteString byteString) {
            copyOnWrite();
            ((VerifyCodeStyleProto) this.instance).setVerifyCodeEncode(byteString);
            return this;
        }

        private Builder() {
            super(VerifyCodeStyleProto.DEFAULT_INSTANCE);
        }
    }

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    static {
        VerifyCodeStyleProto verifyCodeStyleProto = new VerifyCodeStyleProto();
        DEFAULT_INSTANCE = verifyCodeStyleProto;
        GeneratedMessageLite.registerDefaultInstance(VerifyCodeStyleProto.class, verifyCodeStyleProto);
    }

    private VerifyCodeStyleProto() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBody() {
        this.body_ = getDefaultInstance().getBody();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUuidKey() {
        this.uuidKey_ = getDefaultInstance().getUuidKey();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearVerifyCode() {
        this.verifyCode_ = getDefaultInstance().getVerifyCode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearVerifyCodeEncode() {
        this.verifyCodeEncode_ = getDefaultInstance().getVerifyCodeEncode();
    }

    public static VerifyCodeStyleProto getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static VerifyCodeStyleProto parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (VerifyCodeStyleProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static VerifyCodeStyleProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (VerifyCodeStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<VerifyCodeStyleProto> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBody(String str) {
        str.getClass();
        this.body_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBodyBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.body_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUuidKey(String str) {
        str.getClass();
        this.uuidKey_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUuidKeyBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.uuidKey_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVerifyCode(String str) {
        str.getClass();
        this.verifyCode_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVerifyCodeBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.verifyCode_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVerifyCodeEncode(ByteString byteString) {
        byteString.getClass();
        this.verifyCodeEncode_ = byteString;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = a.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new VerifyCodeStyleProto();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004\n", new Object[]{"body_", "verifyCode_", "uuidKey_", "verifyCodeEncode_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<VerifyCodeStyleProto> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (VerifyCodeStyleProto.class) {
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

    @Override // com.heytap.health.ntf.proto.VerifyCodeStyleProtoOrBuilder
    public String getBody() {
        return this.body_;
    }

    @Override // com.heytap.health.ntf.proto.VerifyCodeStyleProtoOrBuilder
    public ByteString getBodyBytes() {
        return ByteString.copyFromUtf8(this.body_);
    }

    @Override // com.heytap.health.ntf.proto.VerifyCodeStyleProtoOrBuilder
    public String getUuidKey() {
        return this.uuidKey_;
    }

    @Override // com.heytap.health.ntf.proto.VerifyCodeStyleProtoOrBuilder
    public ByteString getUuidKeyBytes() {
        return ByteString.copyFromUtf8(this.uuidKey_);
    }

    @Override // com.heytap.health.ntf.proto.VerifyCodeStyleProtoOrBuilder
    public String getVerifyCode() {
        return this.verifyCode_;
    }

    @Override // com.heytap.health.ntf.proto.VerifyCodeStyleProtoOrBuilder
    public ByteString getVerifyCodeBytes() {
        return ByteString.copyFromUtf8(this.verifyCode_);
    }

    @Override // com.heytap.health.ntf.proto.VerifyCodeStyleProtoOrBuilder
    public ByteString getVerifyCodeEncode() {
        return this.verifyCodeEncode_;
    }

    public static Builder newBuilder(VerifyCodeStyleProto verifyCodeStyleProto) {
        return DEFAULT_INSTANCE.createBuilder(verifyCodeStyleProto);
    }

    public static VerifyCodeStyleProto parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VerifyCodeStyleProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static VerifyCodeStyleProto parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VerifyCodeStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static VerifyCodeStyleProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (VerifyCodeStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static VerifyCodeStyleProto parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VerifyCodeStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static VerifyCodeStyleProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (VerifyCodeStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static VerifyCodeStyleProto parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VerifyCodeStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static VerifyCodeStyleProto parseFrom(InputStream inputStream) throws IOException {
        return (VerifyCodeStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static VerifyCodeStyleProto parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VerifyCodeStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static VerifyCodeStyleProto parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (VerifyCodeStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static VerifyCodeStyleProto parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VerifyCodeStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
