package com.heytap.health.ntf.proto;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.ntf.proto.ParsedRemoteInputProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public final class IWatchActionProto extends GeneratedMessageLite<IWatchActionProto, Builder> implements IWatchActionProtoOrBuilder {
    public static final int ALLOWGENERATEDREPLIES_FIELD_NUMBER = 3;
    private static final IWatchActionProto DEFAULT_INSTANCE;
    public static final int HINTDISPLAYACTIONINLINE_FIELD_NUMBER = 6;
    public static final int INTENTID_FIELD_NUMBER = 2;
    public static final int ISWATCHCONTENTINTENT_FIELD_NUMBER = 8;
    private static volatile Parser<IWatchActionProto> PARSER = null;
    public static final int REMOTEINPUTS_FIELD_NUMBER = 4;
    public static final int REPLY_FIELD_NUMBER = 9;
    public static final int TITLE_FIELD_NUMBER = 1;
    private boolean allowGeneratedReplies_;
    private int bitField0_;
    private boolean hintDisplayActionInline_;
    private boolean isWatchContentIntent_;
    private ParsedRemoteInputProto remoteInputs_;
    private String title_ = "";
    private String intentId_ = "";
    private String reply_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<IWatchActionProto, Builder> implements IWatchActionProtoOrBuilder {
        public Builder clearAllowGeneratedReplies() {
            copyOnWrite();
            ((IWatchActionProto) this.instance).clearAllowGeneratedReplies();
            return this;
        }

        public Builder clearHintDisplayActionInline() {
            copyOnWrite();
            ((IWatchActionProto) this.instance).clearHintDisplayActionInline();
            return this;
        }

        public Builder clearIntentId() {
            copyOnWrite();
            ((IWatchActionProto) this.instance).clearIntentId();
            return this;
        }

        public Builder clearIsWatchContentIntent() {
            copyOnWrite();
            ((IWatchActionProto) this.instance).clearIsWatchContentIntent();
            return this;
        }

        public Builder clearRemoteInputs() {
            copyOnWrite();
            ((IWatchActionProto) this.instance).clearRemoteInputs();
            return this;
        }

        public Builder clearReply() {
            copyOnWrite();
            ((IWatchActionProto) this.instance).clearReply();
            return this;
        }

        public Builder clearTitle() {
            copyOnWrite();
            ((IWatchActionProto) this.instance).clearTitle();
            return this;
        }

        @Override // com.heytap.health.ntf.proto.IWatchActionProtoOrBuilder
        public boolean getAllowGeneratedReplies() {
            return ((IWatchActionProto) this.instance).getAllowGeneratedReplies();
        }

        @Override // com.heytap.health.ntf.proto.IWatchActionProtoOrBuilder
        public boolean getHintDisplayActionInline() {
            return ((IWatchActionProto) this.instance).getHintDisplayActionInline();
        }

        @Override // com.heytap.health.ntf.proto.IWatchActionProtoOrBuilder
        public String getIntentId() {
            return ((IWatchActionProto) this.instance).getIntentId();
        }

        @Override // com.heytap.health.ntf.proto.IWatchActionProtoOrBuilder
        public ByteString getIntentIdBytes() {
            return ((IWatchActionProto) this.instance).getIntentIdBytes();
        }

        @Override // com.heytap.health.ntf.proto.IWatchActionProtoOrBuilder
        public boolean getIsWatchContentIntent() {
            return ((IWatchActionProto) this.instance).getIsWatchContentIntent();
        }

        @Override // com.heytap.health.ntf.proto.IWatchActionProtoOrBuilder
        public ParsedRemoteInputProto getRemoteInputs() {
            return ((IWatchActionProto) this.instance).getRemoteInputs();
        }

        @Override // com.heytap.health.ntf.proto.IWatchActionProtoOrBuilder
        public String getReply() {
            return ((IWatchActionProto) this.instance).getReply();
        }

        @Override // com.heytap.health.ntf.proto.IWatchActionProtoOrBuilder
        public ByteString getReplyBytes() {
            return ((IWatchActionProto) this.instance).getReplyBytes();
        }

        @Override // com.heytap.health.ntf.proto.IWatchActionProtoOrBuilder
        public String getTitle() {
            return ((IWatchActionProto) this.instance).getTitle();
        }

        @Override // com.heytap.health.ntf.proto.IWatchActionProtoOrBuilder
        public ByteString getTitleBytes() {
            return ((IWatchActionProto) this.instance).getTitleBytes();
        }

        @Override // com.heytap.health.ntf.proto.IWatchActionProtoOrBuilder
        public boolean hasRemoteInputs() {
            return ((IWatchActionProto) this.instance).hasRemoteInputs();
        }

        public Builder mergeRemoteInputs(ParsedRemoteInputProto parsedRemoteInputProto) {
            copyOnWrite();
            ((IWatchActionProto) this.instance).mergeRemoteInputs(parsedRemoteInputProto);
            return this;
        }

        public Builder setAllowGeneratedReplies(boolean z) {
            copyOnWrite();
            ((IWatchActionProto) this.instance).setAllowGeneratedReplies(z);
            return this;
        }

        public Builder setHintDisplayActionInline(boolean z) {
            copyOnWrite();
            ((IWatchActionProto) this.instance).setHintDisplayActionInline(z);
            return this;
        }

        public Builder setIntentId(String str) {
            copyOnWrite();
            ((IWatchActionProto) this.instance).setIntentId(str);
            return this;
        }

        public Builder setIntentIdBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((IWatchActionProto) this.instance).setIntentIdBytes(byteString);
            return this;
        }

        public Builder setIsWatchContentIntent(boolean z) {
            copyOnWrite();
            ((IWatchActionProto) this.instance).setIsWatchContentIntent(z);
            return this;
        }

        public Builder setRemoteInputs(ParsedRemoteInputProto parsedRemoteInputProto) {
            copyOnWrite();
            ((IWatchActionProto) this.instance).setRemoteInputs(parsedRemoteInputProto);
            return this;
        }

        public Builder setReply(String str) {
            copyOnWrite();
            ((IWatchActionProto) this.instance).setReply(str);
            return this;
        }

        public Builder setReplyBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((IWatchActionProto) this.instance).setReplyBytes(byteString);
            return this;
        }

        public Builder setTitle(String str) {
            copyOnWrite();
            ((IWatchActionProto) this.instance).setTitle(str);
            return this;
        }

        public Builder setTitleBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((IWatchActionProto) this.instance).setTitleBytes(byteString);
            return this;
        }

        private Builder() {
            super(IWatchActionProto.DEFAULT_INSTANCE);
        }

        public Builder setRemoteInputs(ParsedRemoteInputProto.Builder builder) {
            copyOnWrite();
            ((IWatchActionProto) this.instance).setRemoteInputs(builder.build());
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
        IWatchActionProto iWatchActionProto = new IWatchActionProto();
        DEFAULT_INSTANCE = iWatchActionProto;
        GeneratedMessageLite.registerDefaultInstance(IWatchActionProto.class, iWatchActionProto);
    }

    private IWatchActionProto() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAllowGeneratedReplies() {
        this.allowGeneratedReplies_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHintDisplayActionInline() {
        this.hintDisplayActionInline_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIntentId() {
        this.intentId_ = getDefaultInstance().getIntentId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIsWatchContentIntent() {
        this.isWatchContentIntent_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRemoteInputs() {
        this.remoteInputs_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReply() {
        this.reply_ = getDefaultInstance().getReply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTitle() {
        this.title_ = getDefaultInstance().getTitle();
    }

    public static IWatchActionProto getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeRemoteInputs(ParsedRemoteInputProto parsedRemoteInputProto) {
        parsedRemoteInputProto.getClass();
        ParsedRemoteInputProto parsedRemoteInputProto2 = this.remoteInputs_;
        if (parsedRemoteInputProto2 == null || parsedRemoteInputProto2 == ParsedRemoteInputProto.getDefaultInstance()) {
            this.remoteInputs_ = parsedRemoteInputProto;
        } else {
            this.remoteInputs_ = ParsedRemoteInputProto.newBuilder(this.remoteInputs_).mergeFrom((ParsedRemoteInputProto.Builder) parsedRemoteInputProto).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static IWatchActionProto parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (IWatchActionProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static IWatchActionProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (IWatchActionProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<IWatchActionProto> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAllowGeneratedReplies(boolean z) {
        this.allowGeneratedReplies_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHintDisplayActionInline(boolean z) {
        this.hintDisplayActionInline_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIntentId(String str) {
        str.getClass();
        this.intentId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIntentIdBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.intentId_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIsWatchContentIntent(boolean z) {
        this.isWatchContentIntent_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRemoteInputs(ParsedRemoteInputProto parsedRemoteInputProto) {
        parsedRemoteInputProto.getClass();
        this.remoteInputs_ = parsedRemoteInputProto;
        this.bitField0_ |= 1;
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
    public void setTitle(String str) {
        str.getClass();
        this.title_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTitleBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.title_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = a.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new IWatchActionProto();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0001\u0001\t\u0007\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u0007\u0004ဉ\u0000\u0006\u0007\b\u0007\tȈ", new Object[]{"bitField0_", "title_", "intentId_", "allowGeneratedReplies_", "remoteInputs_", "hintDisplayActionInline_", "isWatchContentIntent_", "reply_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<IWatchActionProto> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (IWatchActionProto.class) {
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

    @Override // com.heytap.health.ntf.proto.IWatchActionProtoOrBuilder
    public boolean getAllowGeneratedReplies() {
        return this.allowGeneratedReplies_;
    }

    @Override // com.heytap.health.ntf.proto.IWatchActionProtoOrBuilder
    public boolean getHintDisplayActionInline() {
        return this.hintDisplayActionInline_;
    }

    @Override // com.heytap.health.ntf.proto.IWatchActionProtoOrBuilder
    public String getIntentId() {
        return this.intentId_;
    }

    @Override // com.heytap.health.ntf.proto.IWatchActionProtoOrBuilder
    public ByteString getIntentIdBytes() {
        return ByteString.copyFromUtf8(this.intentId_);
    }

    @Override // com.heytap.health.ntf.proto.IWatchActionProtoOrBuilder
    public boolean getIsWatchContentIntent() {
        return this.isWatchContentIntent_;
    }

    @Override // com.heytap.health.ntf.proto.IWatchActionProtoOrBuilder
    public ParsedRemoteInputProto getRemoteInputs() {
        ParsedRemoteInputProto parsedRemoteInputProto = this.remoteInputs_;
        return parsedRemoteInputProto == null ? ParsedRemoteInputProto.getDefaultInstance() : parsedRemoteInputProto;
    }

    @Override // com.heytap.health.ntf.proto.IWatchActionProtoOrBuilder
    public String getReply() {
        return this.reply_;
    }

    @Override // com.heytap.health.ntf.proto.IWatchActionProtoOrBuilder
    public ByteString getReplyBytes() {
        return ByteString.copyFromUtf8(this.reply_);
    }

    @Override // com.heytap.health.ntf.proto.IWatchActionProtoOrBuilder
    public String getTitle() {
        return this.title_;
    }

    @Override // com.heytap.health.ntf.proto.IWatchActionProtoOrBuilder
    public ByteString getTitleBytes() {
        return ByteString.copyFromUtf8(this.title_);
    }

    @Override // com.heytap.health.ntf.proto.IWatchActionProtoOrBuilder
    public boolean hasRemoteInputs() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(IWatchActionProto iWatchActionProto) {
        return DEFAULT_INSTANCE.createBuilder(iWatchActionProto);
    }

    public static IWatchActionProto parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (IWatchActionProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static IWatchActionProto parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (IWatchActionProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static IWatchActionProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (IWatchActionProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static IWatchActionProto parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (IWatchActionProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static IWatchActionProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (IWatchActionProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static IWatchActionProto parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (IWatchActionProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static IWatchActionProto parseFrom(InputStream inputStream) throws IOException {
        return (IWatchActionProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static IWatchActionProto parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (IWatchActionProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static IWatchActionProto parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (IWatchActionProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static IWatchActionProto parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (IWatchActionProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
