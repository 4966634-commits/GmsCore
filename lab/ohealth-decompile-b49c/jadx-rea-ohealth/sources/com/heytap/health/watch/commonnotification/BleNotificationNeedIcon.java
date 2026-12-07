package com.heytap.health.watch.commonnotification;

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

/* loaded from: classes2.dex */
public final class BleNotificationNeedIcon extends GeneratedMessageLite<BleNotificationNeedIcon, Builder> implements BleNotificationNeedIconOrBuilder {
    private static final BleNotificationNeedIcon DEFAULT_INSTANCE;
    private static volatile Parser<BleNotificationNeedIcon> PARSER = null;
    public static final int STRKEY_FIELD_NUMBER = 1;
    private String strKey_ = "";

    /* renamed from: com.heytap.health.watch.commonnotification.BleNotificationNeedIcon$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static final class Builder extends GeneratedMessageLite.Builder<BleNotificationNeedIcon, Builder> implements BleNotificationNeedIconOrBuilder {
        public Builder clearStrKey() {
            copyOnWrite();
            ((BleNotificationNeedIcon) this.instance).clearStrKey();
            return this;
        }

        @Override // com.heytap.health.watch.commonnotification.BleNotificationNeedIconOrBuilder
        public String getStrKey() {
            return ((BleNotificationNeedIcon) this.instance).getStrKey();
        }

        @Override // com.heytap.health.watch.commonnotification.BleNotificationNeedIconOrBuilder
        public ByteString getStrKeyBytes() {
            return ((BleNotificationNeedIcon) this.instance).getStrKeyBytes();
        }

        public Builder setStrKey(String str) {
            copyOnWrite();
            ((BleNotificationNeedIcon) this.instance).setStrKey(str);
            return this;
        }

        public Builder setStrKeyBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((BleNotificationNeedIcon) this.instance).setStrKeyBytes(byteString);
            return this;
        }

        private Builder() {
            super(BleNotificationNeedIcon.DEFAULT_INSTANCE);
        }
    }

    static {
        BleNotificationNeedIcon bleNotificationNeedIcon = new BleNotificationNeedIcon();
        DEFAULT_INSTANCE = bleNotificationNeedIcon;
        GeneratedMessageLite.registerDefaultInstance(BleNotificationNeedIcon.class, bleNotificationNeedIcon);
    }

    private BleNotificationNeedIcon() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStrKey() {
        this.strKey_ = getDefaultInstance().getStrKey();
    }

    public static BleNotificationNeedIcon getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static BleNotificationNeedIcon parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (BleNotificationNeedIcon) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BleNotificationNeedIcon parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (BleNotificationNeedIcon) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<BleNotificationNeedIcon> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStrKey(String str) {
        str.getClass();
        this.strKey_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStrKeyBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.strKey_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new BleNotificationNeedIcon();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"strKey_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<BleNotificationNeedIcon> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (BleNotificationNeedIcon.class) {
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

    @Override // com.heytap.health.watch.commonnotification.BleNotificationNeedIconOrBuilder
    public String getStrKey() {
        return this.strKey_;
    }

    @Override // com.heytap.health.watch.commonnotification.BleNotificationNeedIconOrBuilder
    public ByteString getStrKeyBytes() {
        return ByteString.copyFromUtf8(this.strKey_);
    }

    public static Builder newBuilder(BleNotificationNeedIcon bleNotificationNeedIcon) {
        return DEFAULT_INSTANCE.createBuilder(bleNotificationNeedIcon);
    }

    public static BleNotificationNeedIcon parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BleNotificationNeedIcon) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BleNotificationNeedIcon parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BleNotificationNeedIcon) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static BleNotificationNeedIcon parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (BleNotificationNeedIcon) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static BleNotificationNeedIcon parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BleNotificationNeedIcon) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static BleNotificationNeedIcon parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (BleNotificationNeedIcon) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static BleNotificationNeedIcon parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BleNotificationNeedIcon) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static BleNotificationNeedIcon parseFrom(InputStream inputStream) throws IOException {
        return (BleNotificationNeedIcon) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BleNotificationNeedIcon parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BleNotificationNeedIcon) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BleNotificationNeedIcon parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (BleNotificationNeedIcon) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static BleNotificationNeedIcon parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BleNotificationNeedIcon) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
