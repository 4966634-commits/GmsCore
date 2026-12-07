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
public final class WatchReplyProto extends GeneratedMessageLite<WatchReplyProto, Builder> implements WatchReplyProtoOrBuilder {
    private static final WatchReplyProto DEFAULT_INSTANCE;
    private static volatile Parser<WatchReplyProto> PARSER = null;
    public static final int REPLY_FIELD_NUMBER = 2;
    public static final int RESULTKEY_FIELD_NUMBER = 1;
    private String resultKey_ = "";
    private String reply_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<WatchReplyProto, Builder> implements WatchReplyProtoOrBuilder {
        public Builder clearReply() {
            copyOnWrite();
            ((WatchReplyProto) this.instance).clearReply();
            return this;
        }

        public Builder clearResultKey() {
            copyOnWrite();
            ((WatchReplyProto) this.instance).clearResultKey();
            return this;
        }

        @Override // com.heytap.health.ntf.proto.WatchReplyProtoOrBuilder
        public String getReply() {
            return ((WatchReplyProto) this.instance).getReply();
        }

        @Override // com.heytap.health.ntf.proto.WatchReplyProtoOrBuilder
        public ByteString getReplyBytes() {
            return ((WatchReplyProto) this.instance).getReplyBytes();
        }

        @Override // com.heytap.health.ntf.proto.WatchReplyProtoOrBuilder
        public String getResultKey() {
            return ((WatchReplyProto) this.instance).getResultKey();
        }

        @Override // com.heytap.health.ntf.proto.WatchReplyProtoOrBuilder
        public ByteString getResultKeyBytes() {
            return ((WatchReplyProto) this.instance).getResultKeyBytes();
        }

        public Builder setReply(String str) {
            copyOnWrite();
            ((WatchReplyProto) this.instance).setReply(str);
            return this;
        }

        public Builder setReplyBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((WatchReplyProto) this.instance).setReplyBytes(byteString);
            return this;
        }

        public Builder setResultKey(String str) {
            copyOnWrite();
            ((WatchReplyProto) this.instance).setResultKey(str);
            return this;
        }

        public Builder setResultKeyBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((WatchReplyProto) this.instance).setResultKeyBytes(byteString);
            return this;
        }

        private Builder() {
            super(WatchReplyProto.DEFAULT_INSTANCE);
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
        WatchReplyProto watchReplyProto = new WatchReplyProto();
        DEFAULT_INSTANCE = watchReplyProto;
        GeneratedMessageLite.registerDefaultInstance(WatchReplyProto.class, watchReplyProto);
    }

    private WatchReplyProto() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReply() {
        this.reply_ = getDefaultInstance().getReply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResultKey() {
        this.resultKey_ = getDefaultInstance().getResultKey();
    }

    public static WatchReplyProto getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WatchReplyProto parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WatchReplyProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WatchReplyProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WatchReplyProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WatchReplyProto> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReply(String str) {
        str.getClass();
        this.reply_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReplyBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.reply_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResultKey(String str) {
        str.getClass();
        this.resultKey_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResultKeyBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.resultKey_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = a.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WatchReplyProto();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"resultKey_", "reply_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WatchReplyProto> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WatchReplyProto.class) {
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

    @Override // com.heytap.health.ntf.proto.WatchReplyProtoOrBuilder
    public String getReply() {
        return this.reply_;
    }

    @Override // com.heytap.health.ntf.proto.WatchReplyProtoOrBuilder
    public ByteString getReplyBytes() {
        return ByteString.copyFromUtf8(this.reply_);
    }

    @Override // com.heytap.health.ntf.proto.WatchReplyProtoOrBuilder
    public String getResultKey() {
        return this.resultKey_;
    }

    @Override // com.heytap.health.ntf.proto.WatchReplyProtoOrBuilder
    public ByteString getResultKeyBytes() {
        return ByteString.copyFromUtf8(this.resultKey_);
    }

    public static Builder newBuilder(WatchReplyProto watchReplyProto) {
        return DEFAULT_INSTANCE.createBuilder(watchReplyProto);
    }

    public static WatchReplyProto parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WatchReplyProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WatchReplyProto parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WatchReplyProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WatchReplyProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WatchReplyProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WatchReplyProto parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WatchReplyProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WatchReplyProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WatchReplyProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WatchReplyProto parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WatchReplyProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WatchReplyProto parseFrom(InputStream inputStream) throws IOException {
        return (WatchReplyProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WatchReplyProto parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WatchReplyProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WatchReplyProto parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WatchReplyProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WatchReplyProto parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WatchReplyProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
