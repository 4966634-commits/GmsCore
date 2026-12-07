package com.heytap.health.ntf.proto;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.ntf.proto.BigPictureProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public final class BigPictureStyleProto extends GeneratedMessageLite<BigPictureStyleProto, Builder> implements BigPictureStyleProtoOrBuilder {
    public static final int BIGTITLE_FIELD_NUMBER = 2;
    public static final int BODY_FIELD_NUMBER = 1;
    private static final BigPictureStyleProto DEFAULT_INSTANCE;
    private static volatile Parser<BigPictureStyleProto> PARSER = null;
    public static final int PICTURE_FIELD_NUMBER = 4;
    public static final int SUMMARY_FIELD_NUMBER = 3;
    private int bitField0_;
    private BigPictureProto picture_;
    private String body_ = "";
    private String bigTitle_ = "";
    private String summary_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<BigPictureStyleProto, Builder> implements BigPictureStyleProtoOrBuilder {
        public Builder clearBigTitle() {
            copyOnWrite();
            ((BigPictureStyleProto) this.instance).clearBigTitle();
            return this;
        }

        public Builder clearBody() {
            copyOnWrite();
            ((BigPictureStyleProto) this.instance).clearBody();
            return this;
        }

        public Builder clearPicture() {
            copyOnWrite();
            ((BigPictureStyleProto) this.instance).clearPicture();
            return this;
        }

        public Builder clearSummary() {
            copyOnWrite();
            ((BigPictureStyleProto) this.instance).clearSummary();
            return this;
        }

        @Override // com.heytap.health.ntf.proto.BigPictureStyleProtoOrBuilder
        public String getBigTitle() {
            return ((BigPictureStyleProto) this.instance).getBigTitle();
        }

        @Override // com.heytap.health.ntf.proto.BigPictureStyleProtoOrBuilder
        public ByteString getBigTitleBytes() {
            return ((BigPictureStyleProto) this.instance).getBigTitleBytes();
        }

        @Override // com.heytap.health.ntf.proto.BigPictureStyleProtoOrBuilder
        public String getBody() {
            return ((BigPictureStyleProto) this.instance).getBody();
        }

        @Override // com.heytap.health.ntf.proto.BigPictureStyleProtoOrBuilder
        public ByteString getBodyBytes() {
            return ((BigPictureStyleProto) this.instance).getBodyBytes();
        }

        @Override // com.heytap.health.ntf.proto.BigPictureStyleProtoOrBuilder
        public BigPictureProto getPicture() {
            return ((BigPictureStyleProto) this.instance).getPicture();
        }

        @Override // com.heytap.health.ntf.proto.BigPictureStyleProtoOrBuilder
        public String getSummary() {
            return ((BigPictureStyleProto) this.instance).getSummary();
        }

        @Override // com.heytap.health.ntf.proto.BigPictureStyleProtoOrBuilder
        public ByteString getSummaryBytes() {
            return ((BigPictureStyleProto) this.instance).getSummaryBytes();
        }

        @Override // com.heytap.health.ntf.proto.BigPictureStyleProtoOrBuilder
        public boolean hasPicture() {
            return ((BigPictureStyleProto) this.instance).hasPicture();
        }

        public Builder mergePicture(BigPictureProto bigPictureProto) {
            copyOnWrite();
            ((BigPictureStyleProto) this.instance).mergePicture(bigPictureProto);
            return this;
        }

        public Builder setBigTitle(String str) {
            copyOnWrite();
            ((BigPictureStyleProto) this.instance).setBigTitle(str);
            return this;
        }

        public Builder setBigTitleBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((BigPictureStyleProto) this.instance).setBigTitleBytes(byteString);
            return this;
        }

        public Builder setBody(String str) {
            copyOnWrite();
            ((BigPictureStyleProto) this.instance).setBody(str);
            return this;
        }

        public Builder setBodyBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((BigPictureStyleProto) this.instance).setBodyBytes(byteString);
            return this;
        }

        public Builder setPicture(BigPictureProto bigPictureProto) {
            copyOnWrite();
            ((BigPictureStyleProto) this.instance).setPicture(bigPictureProto);
            return this;
        }

        public Builder setSummary(String str) {
            copyOnWrite();
            ((BigPictureStyleProto) this.instance).setSummary(str);
            return this;
        }

        public Builder setSummaryBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((BigPictureStyleProto) this.instance).setSummaryBytes(byteString);
            return this;
        }

        private Builder() {
            super(BigPictureStyleProto.DEFAULT_INSTANCE);
        }

        public Builder setPicture(BigPictureProto.Builder builder) {
            copyOnWrite();
            ((BigPictureStyleProto) this.instance).setPicture(builder.build());
            return this;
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
        BigPictureStyleProto bigPictureStyleProto = new BigPictureStyleProto();
        DEFAULT_INSTANCE = bigPictureStyleProto;
        GeneratedMessageLite.registerDefaultInstance(BigPictureStyleProto.class, bigPictureStyleProto);
    }

    private BigPictureStyleProto() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBigTitle() {
        this.bigTitle_ = getDefaultInstance().getBigTitle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBody() {
        this.body_ = getDefaultInstance().getBody();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPicture() {
        this.picture_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSummary() {
        this.summary_ = getDefaultInstance().getSummary();
    }

    public static BigPictureStyleProto getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergePicture(BigPictureProto bigPictureProto) {
        bigPictureProto.getClass();
        BigPictureProto bigPictureProto2 = this.picture_;
        if (bigPictureProto2 == null || bigPictureProto2 == BigPictureProto.getDefaultInstance()) {
            this.picture_ = bigPictureProto;
        } else {
            this.picture_ = BigPictureProto.newBuilder(this.picture_).mergeFrom((BigPictureProto.Builder) bigPictureProto).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static BigPictureStyleProto parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (BigPictureStyleProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BigPictureStyleProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (BigPictureStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<BigPictureStyleProto> parser() {
        return DEFAULT_INSTANCE.getParserForType();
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

    /* JADX INFO: Access modifiers changed from: private */
    public void setPicture(BigPictureProto bigPictureProto) {
        bigPictureProto.getClass();
        this.picture_ = bigPictureProto;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSummary(String str) {
        str.getClass();
        this.summary_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSummaryBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.summary_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = a.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new BigPictureStyleProto();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004ဉ\u0000", new Object[]{"bitField0_", "body_", "bigTitle_", "summary_", "picture_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<BigPictureStyleProto> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (BigPictureStyleProto.class) {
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

    @Override // com.heytap.health.ntf.proto.BigPictureStyleProtoOrBuilder
    public String getBigTitle() {
        return this.bigTitle_;
    }

    @Override // com.heytap.health.ntf.proto.BigPictureStyleProtoOrBuilder
    public ByteString getBigTitleBytes() {
        return ByteString.copyFromUtf8(this.bigTitle_);
    }

    @Override // com.heytap.health.ntf.proto.BigPictureStyleProtoOrBuilder
    public String getBody() {
        return this.body_;
    }

    @Override // com.heytap.health.ntf.proto.BigPictureStyleProtoOrBuilder
    public ByteString getBodyBytes() {
        return ByteString.copyFromUtf8(this.body_);
    }

    @Override // com.heytap.health.ntf.proto.BigPictureStyleProtoOrBuilder
    public BigPictureProto getPicture() {
        BigPictureProto bigPictureProto = this.picture_;
        return bigPictureProto == null ? BigPictureProto.getDefaultInstance() : bigPictureProto;
    }

    @Override // com.heytap.health.ntf.proto.BigPictureStyleProtoOrBuilder
    public String getSummary() {
        return this.summary_;
    }

    @Override // com.heytap.health.ntf.proto.BigPictureStyleProtoOrBuilder
    public ByteString getSummaryBytes() {
        return ByteString.copyFromUtf8(this.summary_);
    }

    @Override // com.heytap.health.ntf.proto.BigPictureStyleProtoOrBuilder
    public boolean hasPicture() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(BigPictureStyleProto bigPictureStyleProto) {
        return DEFAULT_INSTANCE.createBuilder(bigPictureStyleProto);
    }

    public static BigPictureStyleProto parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BigPictureStyleProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BigPictureStyleProto parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BigPictureStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static BigPictureStyleProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (BigPictureStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static BigPictureStyleProto parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BigPictureStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static BigPictureStyleProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (BigPictureStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static BigPictureStyleProto parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BigPictureStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static BigPictureStyleProto parseFrom(InputStream inputStream) throws IOException {
        return (BigPictureStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BigPictureStyleProto parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BigPictureStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BigPictureStyleProto parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (BigPictureStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static BigPictureStyleProto parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BigPictureStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
