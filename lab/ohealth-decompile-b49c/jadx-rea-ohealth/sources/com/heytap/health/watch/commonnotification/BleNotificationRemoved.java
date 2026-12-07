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
public final class BleNotificationRemoved extends GeneratedMessageLite<BleNotificationRemoved, Builder> implements BleNotificationRemovedOrBuilder {
    private static final BleNotificationRemoved DEFAULT_INSTANCE;
    public static final int INTID_FIELD_NUMBER = 1;
    public static final int INTTYPE_FIELD_NUMBER = 2;
    public static final int ISREMOVEALL_FIELD_NUMBER = 5;
    private static volatile Parser<BleNotificationRemoved> PARSER = null;
    public static final int STRKEY_FIELD_NUMBER = 6;
    public static final int STRPACKAGENAME_FIELD_NUMBER = 3;
    public static final int STRTAG_FIELD_NUMBER = 4;
    private int intId_;
    private int intType_;
    private int isRemoveAll_;
    private String strPackageName_ = "";
    private String strTag_ = "";
    private String strKey_ = "";

    /* renamed from: com.heytap.health.watch.commonnotification.BleNotificationRemoved$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.Builder<BleNotificationRemoved, Builder> implements BleNotificationRemovedOrBuilder {
        public Builder clearIntId() {
            copyOnWrite();
            ((BleNotificationRemoved) this.instance).clearIntId();
            return this;
        }

        public Builder clearIntType() {
            copyOnWrite();
            ((BleNotificationRemoved) this.instance).clearIntType();
            return this;
        }

        public Builder clearIsRemoveAll() {
            copyOnWrite();
            ((BleNotificationRemoved) this.instance).clearIsRemoveAll();
            return this;
        }

        public Builder clearStrKey() {
            copyOnWrite();
            ((BleNotificationRemoved) this.instance).clearStrKey();
            return this;
        }

        public Builder clearStrPackageName() {
            copyOnWrite();
            ((BleNotificationRemoved) this.instance).clearStrPackageName();
            return this;
        }

        public Builder clearStrTag() {
            copyOnWrite();
            ((BleNotificationRemoved) this.instance).clearStrTag();
            return this;
        }

        @Override // com.heytap.health.watch.commonnotification.BleNotificationRemovedOrBuilder
        public int getIntId() {
            return ((BleNotificationRemoved) this.instance).getIntId();
        }

        @Override // com.heytap.health.watch.commonnotification.BleNotificationRemovedOrBuilder
        public int getIntType() {
            return ((BleNotificationRemoved) this.instance).getIntType();
        }

        @Override // com.heytap.health.watch.commonnotification.BleNotificationRemovedOrBuilder
        public int getIsRemoveAll() {
            return ((BleNotificationRemoved) this.instance).getIsRemoveAll();
        }

        @Override // com.heytap.health.watch.commonnotification.BleNotificationRemovedOrBuilder
        public String getStrKey() {
            return ((BleNotificationRemoved) this.instance).getStrKey();
        }

        @Override // com.heytap.health.watch.commonnotification.BleNotificationRemovedOrBuilder
        public ByteString getStrKeyBytes() {
            return ((BleNotificationRemoved) this.instance).getStrKeyBytes();
        }

        @Override // com.heytap.health.watch.commonnotification.BleNotificationRemovedOrBuilder
        public String getStrPackageName() {
            return ((BleNotificationRemoved) this.instance).getStrPackageName();
        }

        @Override // com.heytap.health.watch.commonnotification.BleNotificationRemovedOrBuilder
        public ByteString getStrPackageNameBytes() {
            return ((BleNotificationRemoved) this.instance).getStrPackageNameBytes();
        }

        @Override // com.heytap.health.watch.commonnotification.BleNotificationRemovedOrBuilder
        public String getStrTag() {
            return ((BleNotificationRemoved) this.instance).getStrTag();
        }

        @Override // com.heytap.health.watch.commonnotification.BleNotificationRemovedOrBuilder
        public ByteString getStrTagBytes() {
            return ((BleNotificationRemoved) this.instance).getStrTagBytes();
        }

        public Builder setIntId(int i) {
            copyOnWrite();
            ((BleNotificationRemoved) this.instance).setIntId(i);
            return this;
        }

        public Builder setIntType(int i) {
            copyOnWrite();
            ((BleNotificationRemoved) this.instance).setIntType(i);
            return this;
        }

        public Builder setIsRemoveAll(int i) {
            copyOnWrite();
            ((BleNotificationRemoved) this.instance).setIsRemoveAll(i);
            return this;
        }

        public Builder setStrKey(String str) {
            copyOnWrite();
            ((BleNotificationRemoved) this.instance).setStrKey(str);
            return this;
        }

        public Builder setStrKeyBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((BleNotificationRemoved) this.instance).setStrKeyBytes(byteString);
            return this;
        }

        public Builder setStrPackageName(String str) {
            copyOnWrite();
            ((BleNotificationRemoved) this.instance).setStrPackageName(str);
            return this;
        }

        public Builder setStrPackageNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((BleNotificationRemoved) this.instance).setStrPackageNameBytes(byteString);
            return this;
        }

        public Builder setStrTag(String str) {
            copyOnWrite();
            ((BleNotificationRemoved) this.instance).setStrTag(str);
            return this;
        }

        public Builder setStrTagBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((BleNotificationRemoved) this.instance).setStrTagBytes(byteString);
            return this;
        }

        private Builder() {
            super(BleNotificationRemoved.DEFAULT_INSTANCE);
        }
    }

    static {
        BleNotificationRemoved bleNotificationRemoved = new BleNotificationRemoved();
        DEFAULT_INSTANCE = bleNotificationRemoved;
        GeneratedMessageLite.registerDefaultInstance(BleNotificationRemoved.class, bleNotificationRemoved);
    }

    private BleNotificationRemoved() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIntId() {
        this.intId_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIntType() {
        this.intType_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIsRemoveAll() {
        this.isRemoveAll_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStrKey() {
        this.strKey_ = getDefaultInstance().getStrKey();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStrPackageName() {
        this.strPackageName_ = getDefaultInstance().getStrPackageName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStrTag() {
        this.strTag_ = getDefaultInstance().getStrTag();
    }

    public static BleNotificationRemoved getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static BleNotificationRemoved parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (BleNotificationRemoved) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BleNotificationRemoved parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (BleNotificationRemoved) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<BleNotificationRemoved> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIntId(int i) {
        this.intId_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIntType(int i) {
        this.intType_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIsRemoveAll(int i) {
        this.isRemoveAll_ = i;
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

    /* JADX INFO: Access modifiers changed from: private */
    public void setStrPackageName(String str) {
        str.getClass();
        this.strPackageName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStrPackageNameBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.strPackageName_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStrTag(String str) {
        str.getClass();
        this.strTag_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStrTagBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.strTag_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new BleNotificationRemoved();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u000b\u0002\u000b\u0003Ȉ\u0004Ȉ\u0005\u000b\u0006Ȉ", new Object[]{"intId_", "intType_", "strPackageName_", "strTag_", "isRemoveAll_", "strKey_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<BleNotificationRemoved> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (BleNotificationRemoved.class) {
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

    @Override // com.heytap.health.watch.commonnotification.BleNotificationRemovedOrBuilder
    public int getIntId() {
        return this.intId_;
    }

    @Override // com.heytap.health.watch.commonnotification.BleNotificationRemovedOrBuilder
    public int getIntType() {
        return this.intType_;
    }

    @Override // com.heytap.health.watch.commonnotification.BleNotificationRemovedOrBuilder
    public int getIsRemoveAll() {
        return this.isRemoveAll_;
    }

    @Override // com.heytap.health.watch.commonnotification.BleNotificationRemovedOrBuilder
    public String getStrKey() {
        return this.strKey_;
    }

    @Override // com.heytap.health.watch.commonnotification.BleNotificationRemovedOrBuilder
    public ByteString getStrKeyBytes() {
        return ByteString.copyFromUtf8(this.strKey_);
    }

    @Override // com.heytap.health.watch.commonnotification.BleNotificationRemovedOrBuilder
    public String getStrPackageName() {
        return this.strPackageName_;
    }

    @Override // com.heytap.health.watch.commonnotification.BleNotificationRemovedOrBuilder
    public ByteString getStrPackageNameBytes() {
        return ByteString.copyFromUtf8(this.strPackageName_);
    }

    @Override // com.heytap.health.watch.commonnotification.BleNotificationRemovedOrBuilder
    public String getStrTag() {
        return this.strTag_;
    }

    @Override // com.heytap.health.watch.commonnotification.BleNotificationRemovedOrBuilder
    public ByteString getStrTagBytes() {
        return ByteString.copyFromUtf8(this.strTag_);
    }

    public static Builder newBuilder(BleNotificationRemoved bleNotificationRemoved) {
        return DEFAULT_INSTANCE.createBuilder(bleNotificationRemoved);
    }

    public static BleNotificationRemoved parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BleNotificationRemoved) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BleNotificationRemoved parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BleNotificationRemoved) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static BleNotificationRemoved parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (BleNotificationRemoved) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static BleNotificationRemoved parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BleNotificationRemoved) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static BleNotificationRemoved parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (BleNotificationRemoved) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static BleNotificationRemoved parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BleNotificationRemoved) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static BleNotificationRemoved parseFrom(InputStream inputStream) throws IOException {
        return (BleNotificationRemoved) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BleNotificationRemoved parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BleNotificationRemoved) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BleNotificationRemoved parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (BleNotificationRemoved) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static BleNotificationRemoved parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BleNotificationRemoved) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
