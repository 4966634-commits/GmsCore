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
public final class BleNotificationPosted extends GeneratedMessageLite<BleNotificationPosted, Builder> implements BleNotificationPostedOrBuilder {
    private static final BleNotificationPosted DEFAULT_INSTANCE;
    public static final int HASREMOTEINPUT_FIELD_NUMBER = 11;
    public static final int ICONTYPE_FIELD_NUMBER = 8;
    public static final int INTID_FIELD_NUMBER = 1;
    public static final int INTTYPE_FIELD_NUMBER = 2;
    private static volatile Parser<BleNotificationPosted> PARSER = null;
    public static final int PHONESTATE_FIELD_NUMBER = 10;
    public static final int POSTTIME_FIELD_NUMBER = 7;
    public static final int STRAPPNAME_FIELD_NUMBER = 9;
    public static final int STRCONTENT_FIELD_NUMBER = 6;
    public static final int STRKEY_FIELD_NUMBER = 12;
    public static final int STRPACKAGENAME_FIELD_NUMBER = 3;
    public static final int STRTAG_FIELD_NUMBER = 4;
    public static final int STRTITLE_FIELD_NUMBER = 5;
    private boolean hasRemoteInput_;
    private int iconType_;
    private int intId_;
    private int intType_;
    private int phoneState_;
    private int postTime_;
    private String strPackageName_ = "";
    private String strTag_ = "";
    private String strTitle_ = "";
    private String strContent_ = "";
    private String strAppName_ = "";
    private String strKey_ = "";

    /* renamed from: com.heytap.health.watch.commonnotification.BleNotificationPosted$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.Builder<BleNotificationPosted, Builder> implements BleNotificationPostedOrBuilder {
        public Builder clearHasRemoteInput() {
            copyOnWrite();
            ((BleNotificationPosted) this.instance).clearHasRemoteInput();
            return this;
        }

        public Builder clearIconType() {
            copyOnWrite();
            ((BleNotificationPosted) this.instance).clearIconType();
            return this;
        }

        public Builder clearIntId() {
            copyOnWrite();
            ((BleNotificationPosted) this.instance).clearIntId();
            return this;
        }

        public Builder clearIntType() {
            copyOnWrite();
            ((BleNotificationPosted) this.instance).clearIntType();
            return this;
        }

        public Builder clearPhoneState() {
            copyOnWrite();
            ((BleNotificationPosted) this.instance).clearPhoneState();
            return this;
        }

        public Builder clearPostTime() {
            copyOnWrite();
            ((BleNotificationPosted) this.instance).clearPostTime();
            return this;
        }

        public Builder clearStrAppName() {
            copyOnWrite();
            ((BleNotificationPosted) this.instance).clearStrAppName();
            return this;
        }

        public Builder clearStrContent() {
            copyOnWrite();
            ((BleNotificationPosted) this.instance).clearStrContent();
            return this;
        }

        public Builder clearStrKey() {
            copyOnWrite();
            ((BleNotificationPosted) this.instance).clearStrKey();
            return this;
        }

        public Builder clearStrPackageName() {
            copyOnWrite();
            ((BleNotificationPosted) this.instance).clearStrPackageName();
            return this;
        }

        public Builder clearStrTag() {
            copyOnWrite();
            ((BleNotificationPosted) this.instance).clearStrTag();
            return this;
        }

        public Builder clearStrTitle() {
            copyOnWrite();
            ((BleNotificationPosted) this.instance).clearStrTitle();
            return this;
        }

        @Override // com.heytap.health.watch.commonnotification.BleNotificationPostedOrBuilder
        public boolean getHasRemoteInput() {
            return ((BleNotificationPosted) this.instance).getHasRemoteInput();
        }

        @Override // com.heytap.health.watch.commonnotification.BleNotificationPostedOrBuilder
        public int getIconType() {
            return ((BleNotificationPosted) this.instance).getIconType();
        }

        @Override // com.heytap.health.watch.commonnotification.BleNotificationPostedOrBuilder
        public int getIntId() {
            return ((BleNotificationPosted) this.instance).getIntId();
        }

        @Override // com.heytap.health.watch.commonnotification.BleNotificationPostedOrBuilder
        public int getIntType() {
            return ((BleNotificationPosted) this.instance).getIntType();
        }

        @Override // com.heytap.health.watch.commonnotification.BleNotificationPostedOrBuilder
        public int getPhoneState() {
            return ((BleNotificationPosted) this.instance).getPhoneState();
        }

        @Override // com.heytap.health.watch.commonnotification.BleNotificationPostedOrBuilder
        public int getPostTime() {
            return ((BleNotificationPosted) this.instance).getPostTime();
        }

        @Override // com.heytap.health.watch.commonnotification.BleNotificationPostedOrBuilder
        public String getStrAppName() {
            return ((BleNotificationPosted) this.instance).getStrAppName();
        }

        @Override // com.heytap.health.watch.commonnotification.BleNotificationPostedOrBuilder
        public ByteString getStrAppNameBytes() {
            return ((BleNotificationPosted) this.instance).getStrAppNameBytes();
        }

        @Override // com.heytap.health.watch.commonnotification.BleNotificationPostedOrBuilder
        public String getStrContent() {
            return ((BleNotificationPosted) this.instance).getStrContent();
        }

        @Override // com.heytap.health.watch.commonnotification.BleNotificationPostedOrBuilder
        public ByteString getStrContentBytes() {
            return ((BleNotificationPosted) this.instance).getStrContentBytes();
        }

        @Override // com.heytap.health.watch.commonnotification.BleNotificationPostedOrBuilder
        public String getStrKey() {
            return ((BleNotificationPosted) this.instance).getStrKey();
        }

        @Override // com.heytap.health.watch.commonnotification.BleNotificationPostedOrBuilder
        public ByteString getStrKeyBytes() {
            return ((BleNotificationPosted) this.instance).getStrKeyBytes();
        }

        @Override // com.heytap.health.watch.commonnotification.BleNotificationPostedOrBuilder
        public String getStrPackageName() {
            return ((BleNotificationPosted) this.instance).getStrPackageName();
        }

        @Override // com.heytap.health.watch.commonnotification.BleNotificationPostedOrBuilder
        public ByteString getStrPackageNameBytes() {
            return ((BleNotificationPosted) this.instance).getStrPackageNameBytes();
        }

        @Override // com.heytap.health.watch.commonnotification.BleNotificationPostedOrBuilder
        public String getStrTag() {
            return ((BleNotificationPosted) this.instance).getStrTag();
        }

        @Override // com.heytap.health.watch.commonnotification.BleNotificationPostedOrBuilder
        public ByteString getStrTagBytes() {
            return ((BleNotificationPosted) this.instance).getStrTagBytes();
        }

        @Override // com.heytap.health.watch.commonnotification.BleNotificationPostedOrBuilder
        public String getStrTitle() {
            return ((BleNotificationPosted) this.instance).getStrTitle();
        }

        @Override // com.heytap.health.watch.commonnotification.BleNotificationPostedOrBuilder
        public ByteString getStrTitleBytes() {
            return ((BleNotificationPosted) this.instance).getStrTitleBytes();
        }

        public Builder setHasRemoteInput(boolean z) {
            copyOnWrite();
            ((BleNotificationPosted) this.instance).setHasRemoteInput(z);
            return this;
        }

        public Builder setIconType(int i) {
            copyOnWrite();
            ((BleNotificationPosted) this.instance).setIconType(i);
            return this;
        }

        public Builder setIntId(int i) {
            copyOnWrite();
            ((BleNotificationPosted) this.instance).setIntId(i);
            return this;
        }

        public Builder setIntType(int i) {
            copyOnWrite();
            ((BleNotificationPosted) this.instance).setIntType(i);
            return this;
        }

        public Builder setPhoneState(int i) {
            copyOnWrite();
            ((BleNotificationPosted) this.instance).setPhoneState(i);
            return this;
        }

        public Builder setPostTime(int i) {
            copyOnWrite();
            ((BleNotificationPosted) this.instance).setPostTime(i);
            return this;
        }

        public Builder setStrAppName(String str) {
            copyOnWrite();
            ((BleNotificationPosted) this.instance).setStrAppName(str);
            return this;
        }

        public Builder setStrAppNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((BleNotificationPosted) this.instance).setStrAppNameBytes(byteString);
            return this;
        }

        public Builder setStrContent(String str) {
            copyOnWrite();
            ((BleNotificationPosted) this.instance).setStrContent(str);
            return this;
        }

        public Builder setStrContentBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((BleNotificationPosted) this.instance).setStrContentBytes(byteString);
            return this;
        }

        public Builder setStrKey(String str) {
            copyOnWrite();
            ((BleNotificationPosted) this.instance).setStrKey(str);
            return this;
        }

        public Builder setStrKeyBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((BleNotificationPosted) this.instance).setStrKeyBytes(byteString);
            return this;
        }

        public Builder setStrPackageName(String str) {
            copyOnWrite();
            ((BleNotificationPosted) this.instance).setStrPackageName(str);
            return this;
        }

        public Builder setStrPackageNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((BleNotificationPosted) this.instance).setStrPackageNameBytes(byteString);
            return this;
        }

        public Builder setStrTag(String str) {
            copyOnWrite();
            ((BleNotificationPosted) this.instance).setStrTag(str);
            return this;
        }

        public Builder setStrTagBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((BleNotificationPosted) this.instance).setStrTagBytes(byteString);
            return this;
        }

        public Builder setStrTitle(String str) {
            copyOnWrite();
            ((BleNotificationPosted) this.instance).setStrTitle(str);
            return this;
        }

        public Builder setStrTitleBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((BleNotificationPosted) this.instance).setStrTitleBytes(byteString);
            return this;
        }

        private Builder() {
            super(BleNotificationPosted.DEFAULT_INSTANCE);
        }
    }

    static {
        BleNotificationPosted bleNotificationPosted = new BleNotificationPosted();
        DEFAULT_INSTANCE = bleNotificationPosted;
        GeneratedMessageLite.registerDefaultInstance(BleNotificationPosted.class, bleNotificationPosted);
    }

    private BleNotificationPosted() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHasRemoteInput() {
        this.hasRemoteInput_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIconType() {
        this.iconType_ = 0;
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
    public void clearPhoneState() {
        this.phoneState_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPostTime() {
        this.postTime_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStrAppName() {
        this.strAppName_ = getDefaultInstance().getStrAppName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStrContent() {
        this.strContent_ = getDefaultInstance().getStrContent();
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

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStrTitle() {
        this.strTitle_ = getDefaultInstance().getStrTitle();
    }

    public static BleNotificationPosted getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static BleNotificationPosted parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (BleNotificationPosted) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BleNotificationPosted parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (BleNotificationPosted) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<BleNotificationPosted> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHasRemoteInput(boolean z) {
        this.hasRemoteInput_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIconType(int i) {
        this.iconType_ = i;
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
    public void setPhoneState(int i) {
        this.phoneState_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPostTime(int i) {
        this.postTime_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStrAppName(String str) {
        str.getClass();
        this.strAppName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStrAppNameBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.strAppName_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStrContent(String str) {
        str.getClass();
        this.strContent_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStrContentBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.strContent_ = byteString.toStringUtf8();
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

    /* JADX INFO: Access modifiers changed from: private */
    public void setStrTitle(String str) {
        str.getClass();
        this.strTitle_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStrTitleBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.strTitle_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new BleNotificationPosted();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\f\u0000\u0000\u0001\f\f\u0000\u0000\u0000\u0001\u000b\u0002\u000b\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007\u000b\b\u000b\tȈ\n\u000b\u000b\u0007\fȈ", new Object[]{"intId_", "intType_", "strPackageName_", "strTag_", "strTitle_", "strContent_", "postTime_", "iconType_", "strAppName_", "phoneState_", "hasRemoteInput_", "strKey_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<BleNotificationPosted> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (BleNotificationPosted.class) {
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

    @Override // com.heytap.health.watch.commonnotification.BleNotificationPostedOrBuilder
    public boolean getHasRemoteInput() {
        return this.hasRemoteInput_;
    }

    @Override // com.heytap.health.watch.commonnotification.BleNotificationPostedOrBuilder
    public int getIconType() {
        return this.iconType_;
    }

    @Override // com.heytap.health.watch.commonnotification.BleNotificationPostedOrBuilder
    public int getIntId() {
        return this.intId_;
    }

    @Override // com.heytap.health.watch.commonnotification.BleNotificationPostedOrBuilder
    public int getIntType() {
        return this.intType_;
    }

    @Override // com.heytap.health.watch.commonnotification.BleNotificationPostedOrBuilder
    public int getPhoneState() {
        return this.phoneState_;
    }

    @Override // com.heytap.health.watch.commonnotification.BleNotificationPostedOrBuilder
    public int getPostTime() {
        return this.postTime_;
    }

    @Override // com.heytap.health.watch.commonnotification.BleNotificationPostedOrBuilder
    public String getStrAppName() {
        return this.strAppName_;
    }

    @Override // com.heytap.health.watch.commonnotification.BleNotificationPostedOrBuilder
    public ByteString getStrAppNameBytes() {
        return ByteString.copyFromUtf8(this.strAppName_);
    }

    @Override // com.heytap.health.watch.commonnotification.BleNotificationPostedOrBuilder
    public String getStrContent() {
        return this.strContent_;
    }

    @Override // com.heytap.health.watch.commonnotification.BleNotificationPostedOrBuilder
    public ByteString getStrContentBytes() {
        return ByteString.copyFromUtf8(this.strContent_);
    }

    @Override // com.heytap.health.watch.commonnotification.BleNotificationPostedOrBuilder
    public String getStrKey() {
        return this.strKey_;
    }

    @Override // com.heytap.health.watch.commonnotification.BleNotificationPostedOrBuilder
    public ByteString getStrKeyBytes() {
        return ByteString.copyFromUtf8(this.strKey_);
    }

    @Override // com.heytap.health.watch.commonnotification.BleNotificationPostedOrBuilder
    public String getStrPackageName() {
        return this.strPackageName_;
    }

    @Override // com.heytap.health.watch.commonnotification.BleNotificationPostedOrBuilder
    public ByteString getStrPackageNameBytes() {
        return ByteString.copyFromUtf8(this.strPackageName_);
    }

    @Override // com.heytap.health.watch.commonnotification.BleNotificationPostedOrBuilder
    public String getStrTag() {
        return this.strTag_;
    }

    @Override // com.heytap.health.watch.commonnotification.BleNotificationPostedOrBuilder
    public ByteString getStrTagBytes() {
        return ByteString.copyFromUtf8(this.strTag_);
    }

    @Override // com.heytap.health.watch.commonnotification.BleNotificationPostedOrBuilder
    public String getStrTitle() {
        return this.strTitle_;
    }

    @Override // com.heytap.health.watch.commonnotification.BleNotificationPostedOrBuilder
    public ByteString getStrTitleBytes() {
        return ByteString.copyFromUtf8(this.strTitle_);
    }

    public static Builder newBuilder(BleNotificationPosted bleNotificationPosted) {
        return DEFAULT_INSTANCE.createBuilder(bleNotificationPosted);
    }

    public static BleNotificationPosted parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BleNotificationPosted) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BleNotificationPosted parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BleNotificationPosted) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static BleNotificationPosted parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (BleNotificationPosted) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static BleNotificationPosted parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BleNotificationPosted) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static BleNotificationPosted parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (BleNotificationPosted) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static BleNotificationPosted parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BleNotificationPosted) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static BleNotificationPosted parseFrom(InputStream inputStream) throws IOException {
        return (BleNotificationPosted) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BleNotificationPosted parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BleNotificationPosted) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BleNotificationPosted parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (BleNotificationPosted) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static BleNotificationPosted parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BleNotificationPosted) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
