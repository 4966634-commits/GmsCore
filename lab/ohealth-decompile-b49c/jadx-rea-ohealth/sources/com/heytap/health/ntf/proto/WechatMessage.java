package com.heytap.health.ntf.proto;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.ntf.proto.Extend;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public final class WechatMessage extends GeneratedMessageLite<WechatMessage, Builder> implements WechatMessageOrBuilder {
    public static final int CANSLIDEOUT_FIELD_NUMBER = 4;
    public static final int CONTENT_FIELD_NUMBER = 2;
    private static final WechatMessage DEFAULT_INSTANCE;
    public static final int EXT_FIELD_NUMBER = 99;
    public static final int PACKAGENAME_FIELD_NUMBER = 5;
    private static volatile Parser<WechatMessage> PARSER = null;
    public static final int TITLE_FIELD_NUMBER = 1;
    public static final int VIBRATEDURATION_FIELD_NUMBER = 3;
    private int bitField0_;
    private boolean canSlideOut_;
    private Extend ext_;
    private int vibrateDuration_;
    private String title_ = "";
    private String content_ = "";
    private String packageName_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<WechatMessage, Builder> implements WechatMessageOrBuilder {
        public Builder clearCanSlideOut() {
            copyOnWrite();
            ((WechatMessage) this.instance).clearCanSlideOut();
            return this;
        }

        public Builder clearContent() {
            copyOnWrite();
            ((WechatMessage) this.instance).clearContent();
            return this;
        }

        public Builder clearExt() {
            copyOnWrite();
            ((WechatMessage) this.instance).clearExt();
            return this;
        }

        public Builder clearPackageName() {
            copyOnWrite();
            ((WechatMessage) this.instance).clearPackageName();
            return this;
        }

        public Builder clearTitle() {
            copyOnWrite();
            ((WechatMessage) this.instance).clearTitle();
            return this;
        }

        public Builder clearVibrateDuration() {
            copyOnWrite();
            ((WechatMessage) this.instance).clearVibrateDuration();
            return this;
        }

        @Override // com.heytap.health.ntf.proto.WechatMessageOrBuilder
        public boolean getCanSlideOut() {
            return ((WechatMessage) this.instance).getCanSlideOut();
        }

        @Override // com.heytap.health.ntf.proto.WechatMessageOrBuilder
        public String getContent() {
            return ((WechatMessage) this.instance).getContent();
        }

        @Override // com.heytap.health.ntf.proto.WechatMessageOrBuilder
        public ByteString getContentBytes() {
            return ((WechatMessage) this.instance).getContentBytes();
        }

        @Override // com.heytap.health.ntf.proto.WechatMessageOrBuilder
        public Extend getExt() {
            return ((WechatMessage) this.instance).getExt();
        }

        @Override // com.heytap.health.ntf.proto.WechatMessageOrBuilder
        public String getPackageName() {
            return ((WechatMessage) this.instance).getPackageName();
        }

        @Override // com.heytap.health.ntf.proto.WechatMessageOrBuilder
        public ByteString getPackageNameBytes() {
            return ((WechatMessage) this.instance).getPackageNameBytes();
        }

        @Override // com.heytap.health.ntf.proto.WechatMessageOrBuilder
        public String getTitle() {
            return ((WechatMessage) this.instance).getTitle();
        }

        @Override // com.heytap.health.ntf.proto.WechatMessageOrBuilder
        public ByteString getTitleBytes() {
            return ((WechatMessage) this.instance).getTitleBytes();
        }

        @Override // com.heytap.health.ntf.proto.WechatMessageOrBuilder
        public int getVibrateDuration() {
            return ((WechatMessage) this.instance).getVibrateDuration();
        }

        @Override // com.heytap.health.ntf.proto.WechatMessageOrBuilder
        public boolean hasExt() {
            return ((WechatMessage) this.instance).hasExt();
        }

        public Builder mergeExt(Extend extend) {
            copyOnWrite();
            ((WechatMessage) this.instance).mergeExt(extend);
            return this;
        }

        public Builder setCanSlideOut(boolean z) {
            copyOnWrite();
            ((WechatMessage) this.instance).setCanSlideOut(z);
            return this;
        }

        public Builder setContent(String str) {
            copyOnWrite();
            ((WechatMessage) this.instance).setContent(str);
            return this;
        }

        public Builder setContentBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((WechatMessage) this.instance).setContentBytes(byteString);
            return this;
        }

        public Builder setExt(Extend extend) {
            copyOnWrite();
            ((WechatMessage) this.instance).setExt(extend);
            return this;
        }

        public Builder setPackageName(String str) {
            copyOnWrite();
            ((WechatMessage) this.instance).setPackageName(str);
            return this;
        }

        public Builder setPackageNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((WechatMessage) this.instance).setPackageNameBytes(byteString);
            return this;
        }

        public Builder setTitle(String str) {
            copyOnWrite();
            ((WechatMessage) this.instance).setTitle(str);
            return this;
        }

        public Builder setTitleBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((WechatMessage) this.instance).setTitleBytes(byteString);
            return this;
        }

        public Builder setVibrateDuration(int i) {
            copyOnWrite();
            ((WechatMessage) this.instance).setVibrateDuration(i);
            return this;
        }

        private Builder() {
            super(WechatMessage.DEFAULT_INSTANCE);
        }

        public Builder setExt(Extend.Builder builder) {
            copyOnWrite();
            ((WechatMessage) this.instance).setExt(builder.build());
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
        WechatMessage wechatMessage = new WechatMessage();
        DEFAULT_INSTANCE = wechatMessage;
        GeneratedMessageLite.registerDefaultInstance(WechatMessage.class, wechatMessage);
    }

    private WechatMessage() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCanSlideOut() {
        this.canSlideOut_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearContent() {
        this.content_ = getDefaultInstance().getContent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearExt() {
        this.ext_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPackageName() {
        this.packageName_ = getDefaultInstance().getPackageName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTitle() {
        this.title_ = getDefaultInstance().getTitle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearVibrateDuration() {
        this.vibrateDuration_ = 0;
    }

    public static WechatMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeExt(Extend extend) {
        extend.getClass();
        Extend extend2 = this.ext_;
        if (extend2 == null || extend2 == Extend.getDefaultInstance()) {
            this.ext_ = extend;
        } else {
            this.ext_ = Extend.newBuilder(this.ext_).mergeFrom((Extend.Builder) extend).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WechatMessage parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WechatMessage) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WechatMessage parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WechatMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WechatMessage> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCanSlideOut(boolean z) {
        this.canSlideOut_ = z;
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
    public void setExt(Extend extend) {
        extend.getClass();
        this.ext_ = extend;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPackageName(String str) {
        str.getClass();
        this.packageName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPackageNameBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.packageName_ = byteString.toStringUtf8();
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

    /* JADX INFO: Access modifiers changed from: private */
    public void setVibrateDuration(int i) {
        this.vibrateDuration_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = a.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WechatMessage();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0001\u0001c\u0006\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u0004\u0004\u0007\u0005Ȉcဉ\u0000", new Object[]{"bitField0_", "title_", "content_", "vibrateDuration_", "canSlideOut_", "packageName_", "ext_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WechatMessage> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WechatMessage.class) {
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

    @Override // com.heytap.health.ntf.proto.WechatMessageOrBuilder
    public boolean getCanSlideOut() {
        return this.canSlideOut_;
    }

    @Override // com.heytap.health.ntf.proto.WechatMessageOrBuilder
    public String getContent() {
        return this.content_;
    }

    @Override // com.heytap.health.ntf.proto.WechatMessageOrBuilder
    public ByteString getContentBytes() {
        return ByteString.copyFromUtf8(this.content_);
    }

    @Override // com.heytap.health.ntf.proto.WechatMessageOrBuilder
    public Extend getExt() {
        Extend extend = this.ext_;
        return extend == null ? Extend.getDefaultInstance() : extend;
    }

    @Override // com.heytap.health.ntf.proto.WechatMessageOrBuilder
    public String getPackageName() {
        return this.packageName_;
    }

    @Override // com.heytap.health.ntf.proto.WechatMessageOrBuilder
    public ByteString getPackageNameBytes() {
        return ByteString.copyFromUtf8(this.packageName_);
    }

    @Override // com.heytap.health.ntf.proto.WechatMessageOrBuilder
    public String getTitle() {
        return this.title_;
    }

    @Override // com.heytap.health.ntf.proto.WechatMessageOrBuilder
    public ByteString getTitleBytes() {
        return ByteString.copyFromUtf8(this.title_);
    }

    @Override // com.heytap.health.ntf.proto.WechatMessageOrBuilder
    public int getVibrateDuration() {
        return this.vibrateDuration_;
    }

    @Override // com.heytap.health.ntf.proto.WechatMessageOrBuilder
    public boolean hasExt() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(WechatMessage wechatMessage) {
        return DEFAULT_INSTANCE.createBuilder(wechatMessage);
    }

    public static WechatMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WechatMessage) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WechatMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WechatMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WechatMessage parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WechatMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WechatMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WechatMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WechatMessage parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WechatMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WechatMessage parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WechatMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WechatMessage parseFrom(InputStream inputStream) throws IOException {
        return (WechatMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WechatMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WechatMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WechatMessage parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WechatMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WechatMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WechatMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
