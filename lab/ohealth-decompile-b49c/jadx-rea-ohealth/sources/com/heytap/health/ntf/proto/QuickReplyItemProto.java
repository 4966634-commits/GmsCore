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
public final class QuickReplyItemProto extends GeneratedMessageLite<QuickReplyItemProto, Builder> implements QuickReplyItemProtoOrBuilder {
    public static final int CONTENT_FIELD_NUMBER = 3;
    private static final QuickReplyItemProto DEFAULT_INSTANCE;
    private static volatile Parser<QuickReplyItemProto> PARSER = null;
    public static final int TERMID_FIELD_NUMBER = 2;
    public static final int TYPE_FIELD_NUMBER = 1;
    private String content_ = "";
    private int termId_;
    private int type_;

    public static final class Builder extends GeneratedMessageLite.Builder<QuickReplyItemProto, Builder> implements QuickReplyItemProtoOrBuilder {
        public Builder clearContent() {
            copyOnWrite();
            ((QuickReplyItemProto) this.instance).clearContent();
            return this;
        }

        public Builder clearTermId() {
            copyOnWrite();
            ((QuickReplyItemProto) this.instance).clearTermId();
            return this;
        }

        public Builder clearType() {
            copyOnWrite();
            ((QuickReplyItemProto) this.instance).clearType();
            return this;
        }

        @Override // com.heytap.health.ntf.proto.QuickReplyItemProtoOrBuilder
        public String getContent() {
            return ((QuickReplyItemProto) this.instance).getContent();
        }

        @Override // com.heytap.health.ntf.proto.QuickReplyItemProtoOrBuilder
        public ByteString getContentBytes() {
            return ((QuickReplyItemProto) this.instance).getContentBytes();
        }

        @Override // com.heytap.health.ntf.proto.QuickReplyItemProtoOrBuilder
        public int getTermId() {
            return ((QuickReplyItemProto) this.instance).getTermId();
        }

        @Override // com.heytap.health.ntf.proto.QuickReplyItemProtoOrBuilder
        public int getType() {
            return ((QuickReplyItemProto) this.instance).getType();
        }

        public Builder setContent(String str) {
            copyOnWrite();
            ((QuickReplyItemProto) this.instance).setContent(str);
            return this;
        }

        public Builder setContentBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((QuickReplyItemProto) this.instance).setContentBytes(byteString);
            return this;
        }

        public Builder setTermId(int i) {
            copyOnWrite();
            ((QuickReplyItemProto) this.instance).setTermId(i);
            return this;
        }

        public Builder setType(int i) {
            copyOnWrite();
            ((QuickReplyItemProto) this.instance).setType(i);
            return this;
        }

        private Builder() {
            super(QuickReplyItemProto.DEFAULT_INSTANCE);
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
        QuickReplyItemProto quickReplyItemProto = new QuickReplyItemProto();
        DEFAULT_INSTANCE = quickReplyItemProto;
        GeneratedMessageLite.registerDefaultInstance(QuickReplyItemProto.class, quickReplyItemProto);
    }

    private QuickReplyItemProto() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearContent() {
        this.content_ = getDefaultInstance().getContent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTermId() {
        this.termId_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearType() {
        this.type_ = 0;
    }

    public static QuickReplyItemProto getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static QuickReplyItemProto parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (QuickReplyItemProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static QuickReplyItemProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (QuickReplyItemProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<QuickReplyItemProto> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setContent(String str) {
        str.getClass();
        this.content_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setContentBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.content_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTermId(int i) {
        this.termId_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setType(int i) {
        this.type_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = a.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new QuickReplyItemProto();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\u000b\u0003Ȉ", new Object[]{"type_", "termId_", "content_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<QuickReplyItemProto> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (QuickReplyItemProto.class) {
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

    @Override // com.heytap.health.ntf.proto.QuickReplyItemProtoOrBuilder
    public String getContent() {
        return this.content_;
    }

    @Override // com.heytap.health.ntf.proto.QuickReplyItemProtoOrBuilder
    public ByteString getContentBytes() {
        return ByteString.copyFromUtf8(this.content_);
    }

    @Override // com.heytap.health.ntf.proto.QuickReplyItemProtoOrBuilder
    public int getTermId() {
        return this.termId_;
    }

    @Override // com.heytap.health.ntf.proto.QuickReplyItemProtoOrBuilder
    public int getType() {
        return this.type_;
    }

    public static Builder newBuilder(QuickReplyItemProto quickReplyItemProto) {
        return DEFAULT_INSTANCE.createBuilder(quickReplyItemProto);
    }

    public static QuickReplyItemProto parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (QuickReplyItemProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static QuickReplyItemProto parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (QuickReplyItemProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static QuickReplyItemProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (QuickReplyItemProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static QuickReplyItemProto parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (QuickReplyItemProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static QuickReplyItemProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (QuickReplyItemProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static QuickReplyItemProto parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (QuickReplyItemProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static QuickReplyItemProto parseFrom(InputStream inputStream) throws IOException {
        return (QuickReplyItemProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static QuickReplyItemProto parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (QuickReplyItemProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static QuickReplyItemProto parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (QuickReplyItemProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static QuickReplyItemProto parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (QuickReplyItemProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
