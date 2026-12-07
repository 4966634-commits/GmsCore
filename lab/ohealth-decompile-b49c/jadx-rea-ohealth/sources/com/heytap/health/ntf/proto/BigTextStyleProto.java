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
public final class BigTextStyleProto extends GeneratedMessageLite<BigTextStyleProto, Builder> implements BigTextStyleProtoOrBuilder {
    public static final int BIGTEXT_FIELD_NUMBER = 2;
    public static final int BIGTITLE_FIELD_NUMBER = 3;
    public static final int BODY_FIELD_NUMBER = 1;
    private static final BigTextStyleProto DEFAULT_INSTANCE;
    private static volatile Parser<BigTextStyleProto> PARSER;
    private String body_ = "";
    private String bigText_ = "";
    private String bigTitle_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<BigTextStyleProto, Builder> implements BigTextStyleProtoOrBuilder {
        public Builder clearBigText() {
            copyOnWrite();
            ((BigTextStyleProto) this.instance).clearBigText();
            return this;
        }

        public Builder clearBigTitle() {
            copyOnWrite();
            ((BigTextStyleProto) this.instance).clearBigTitle();
            return this;
        }

        public Builder clearBody() {
            copyOnWrite();
            ((BigTextStyleProto) this.instance).clearBody();
            return this;
        }

        @Override // com.heytap.health.ntf.proto.BigTextStyleProtoOrBuilder
        public String getBigText() {
            return ((BigTextStyleProto) this.instance).getBigText();
        }

        @Override // com.heytap.health.ntf.proto.BigTextStyleProtoOrBuilder
        public ByteString getBigTextBytes() {
            return ((BigTextStyleProto) this.instance).getBigTextBytes();
        }

        @Override // com.heytap.health.ntf.proto.BigTextStyleProtoOrBuilder
        public String getBigTitle() {
            return ((BigTextStyleProto) this.instance).getBigTitle();
        }

        @Override // com.heytap.health.ntf.proto.BigTextStyleProtoOrBuilder
        public ByteString getBigTitleBytes() {
            return ((BigTextStyleProto) this.instance).getBigTitleBytes();
        }

        @Override // com.heytap.health.ntf.proto.BigTextStyleProtoOrBuilder
        public String getBody() {
            return ((BigTextStyleProto) this.instance).getBody();
        }

        @Override // com.heytap.health.ntf.proto.BigTextStyleProtoOrBuilder
        public ByteString getBodyBytes() {
            return ((BigTextStyleProto) this.instance).getBodyBytes();
        }

        public Builder setBigText(String str) {
            copyOnWrite();
            ((BigTextStyleProto) this.instance).setBigText(str);
            return this;
        }

        public Builder setBigTextBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((BigTextStyleProto) this.instance).setBigTextBytes(byteString);
            return this;
        }

        public Builder setBigTitle(String str) {
            copyOnWrite();
            ((BigTextStyleProto) this.instance).setBigTitle(str);
            return this;
        }

        public Builder setBigTitleBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((BigTextStyleProto) this.instance).setBigTitleBytes(byteString);
            return this;
        }

        public Builder setBody(String str) {
            copyOnWrite();
            ((BigTextStyleProto) this.instance).setBody(str);
            return this;
        }

        public Builder setBodyBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((BigTextStyleProto) this.instance).setBodyBytes(byteString);
            return this;
        }

        private Builder() {
            super(BigTextStyleProto.DEFAULT_INSTANCE);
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
        BigTextStyleProto bigTextStyleProto = new BigTextStyleProto();
        DEFAULT_INSTANCE = bigTextStyleProto;
        GeneratedMessageLite.registerDefaultInstance(BigTextStyleProto.class, bigTextStyleProto);
    }

    private BigTextStyleProto() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBigText() {
        this.bigText_ = getDefaultInstance().getBigText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBigTitle() {
        this.bigTitle_ = getDefaultInstance().getBigTitle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBody() {
        this.body_ = getDefaultInstance().getBody();
    }

    public static BigTextStyleProto getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static BigTextStyleProto parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (BigTextStyleProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BigTextStyleProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (BigTextStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<BigTextStyleProto> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBigText(String str) {
        str.getClass();
        this.bigText_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBigTextBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.bigText_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBigTitle(String str) {
        str.getClass();
        this.bigTitle_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBigTitleBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.bigTitle_ = byteString.toStringUtf8();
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

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = a.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new BigTextStyleProto();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ", new Object[]{"body_", "bigText_", "bigTitle_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<BigTextStyleProto> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (BigTextStyleProto.class) {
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

    @Override // com.heytap.health.ntf.proto.BigTextStyleProtoOrBuilder
    public String getBigText() {
        return this.bigText_;
    }

    @Override // com.heytap.health.ntf.proto.BigTextStyleProtoOrBuilder
    public ByteString getBigTextBytes() {
        return ByteString.copyFromUtf8(this.bigText_);
    }

    @Override // com.heytap.health.ntf.proto.BigTextStyleProtoOrBuilder
    public String getBigTitle() {
        return this.bigTitle_;
    }

    @Override // com.heytap.health.ntf.proto.BigTextStyleProtoOrBuilder
    public ByteString getBigTitleBytes() {
        return ByteString.copyFromUtf8(this.bigTitle_);
    }

    @Override // com.heytap.health.ntf.proto.BigTextStyleProtoOrBuilder
    public String getBody() {
        return this.body_;
    }

    @Override // com.heytap.health.ntf.proto.BigTextStyleProtoOrBuilder
    public ByteString getBodyBytes() {
        return ByteString.copyFromUtf8(this.body_);
    }

    public static Builder newBuilder(BigTextStyleProto bigTextStyleProto) {
        return DEFAULT_INSTANCE.createBuilder(bigTextStyleProto);
    }

    public static BigTextStyleProto parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BigTextStyleProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BigTextStyleProto parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BigTextStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static BigTextStyleProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (BigTextStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static BigTextStyleProto parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BigTextStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static BigTextStyleProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (BigTextStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static BigTextStyleProto parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BigTextStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static BigTextStyleProto parseFrom(InputStream inputStream) throws IOException {
        return (BigTextStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BigTextStyleProto parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BigTextStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BigTextStyleProto parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (BigTextStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static BigTextStyleProto parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BigTextStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
