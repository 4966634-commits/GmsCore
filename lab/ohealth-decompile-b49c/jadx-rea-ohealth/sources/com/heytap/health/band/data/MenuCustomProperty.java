package com.heytap.health.band.data;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public final class MenuCustomProperty {

    /* renamed from: com.heytap.health.band.data.MenuCustomProperty$1, reason: invalid class name */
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

    public static final class MenuCustomInfo extends GeneratedMessageLite<MenuCustomInfo, Builder> implements MenuCustomInfoOrBuilder {
        private static final MenuCustomInfo DEFAULT_INSTANCE;
        public static final int DISABLE_PAGE_LIST_FIELD_NUMBER = 3;
        public static final int ENABLE_DISABLE_CONTROL_FIELD_NUMBER = 2;
        public static final int PAGE_LIST_FIELD_NUMBER = 1;
        private static volatile Parser<MenuCustomInfo> PARSER;
        private ByteString disablePageList_;
        private boolean enableDisableControl_;
        private ByteString pageList_;

        public static final class Builder extends GeneratedMessageLite.Builder<MenuCustomInfo, Builder> implements MenuCustomInfoOrBuilder {
            public Builder clearDisablePageList() {
                copyOnWrite();
                ((MenuCustomInfo) this.instance).clearDisablePageList();
                return this;
            }

            public Builder clearEnableDisableControl() {
                copyOnWrite();
                ((MenuCustomInfo) this.instance).clearEnableDisableControl();
                return this;
            }

            public Builder clearPageList() {
                copyOnWrite();
                ((MenuCustomInfo) this.instance).clearPageList();
                return this;
            }

            @Override // com.heytap.health.band.data.MenuCustomProperty.MenuCustomInfoOrBuilder
            public ByteString getDisablePageList() {
                return ((MenuCustomInfo) this.instance).getDisablePageList();
            }

            @Override // com.heytap.health.band.data.MenuCustomProperty.MenuCustomInfoOrBuilder
            public boolean getEnableDisableControl() {
                return ((MenuCustomInfo) this.instance).getEnableDisableControl();
            }

            @Override // com.heytap.health.band.data.MenuCustomProperty.MenuCustomInfoOrBuilder
            public ByteString getPageList() {
                return ((MenuCustomInfo) this.instance).getPageList();
            }

            public Builder setDisablePageList(ByteString byteString) {
                copyOnWrite();
                ((MenuCustomInfo) this.instance).setDisablePageList(byteString);
                return this;
            }

            public Builder setEnableDisableControl(boolean z) {
                copyOnWrite();
                ((MenuCustomInfo) this.instance).setEnableDisableControl(z);
                return this;
            }

            public Builder setPageList(ByteString byteString) {
                copyOnWrite();
                ((MenuCustomInfo) this.instance).setPageList(byteString);
                return this;
            }

            private Builder() {
                super(MenuCustomInfo.DEFAULT_INSTANCE);
            }
        }

        static {
            MenuCustomInfo menuCustomInfo = new MenuCustomInfo();
            DEFAULT_INSTANCE = menuCustomInfo;
            GeneratedMessageLite.registerDefaultInstance(MenuCustomInfo.class, menuCustomInfo);
        }

        private MenuCustomInfo() {
            ByteString byteString = ByteString.EMPTY;
            this.pageList_ = byteString;
            this.disablePageList_ = byteString;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDisablePageList() {
            this.disablePageList_ = getDefaultInstance().getDisablePageList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEnableDisableControl() {
            this.enableDisableControl_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPageList() {
            this.pageList_ = getDefaultInstance().getPageList();
        }

        public static MenuCustomInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static MenuCustomInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (MenuCustomInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static MenuCustomInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (MenuCustomInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<MenuCustomInfo> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDisablePageList(ByteString byteString) {
            byteString.getClass();
            this.disablePageList_ = byteString;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEnableDisableControl(boolean z) {
            this.enableDisableControl_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPageList(ByteString byteString) {
            byteString.getClass();
            this.pageList_ = byteString;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new MenuCustomInfo();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\n\u0002\u0007\u0003\n", new Object[]{"pageList_", "enableDisableControl_", "disablePageList_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<MenuCustomInfo> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (MenuCustomInfo.class) {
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

        @Override // com.heytap.health.band.data.MenuCustomProperty.MenuCustomInfoOrBuilder
        public ByteString getDisablePageList() {
            return this.disablePageList_;
        }

        @Override // com.heytap.health.band.data.MenuCustomProperty.MenuCustomInfoOrBuilder
        public boolean getEnableDisableControl() {
            return this.enableDisableControl_;
        }

        @Override // com.heytap.health.band.data.MenuCustomProperty.MenuCustomInfoOrBuilder
        public ByteString getPageList() {
            return this.pageList_;
        }

        public static Builder newBuilder(MenuCustomInfo menuCustomInfo) {
            return DEFAULT_INSTANCE.createBuilder(menuCustomInfo);
        }

        public static MenuCustomInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MenuCustomInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static MenuCustomInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MenuCustomInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static MenuCustomInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (MenuCustomInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static MenuCustomInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MenuCustomInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static MenuCustomInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (MenuCustomInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static MenuCustomInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MenuCustomInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static MenuCustomInfo parseFrom(InputStream inputStream) throws IOException {
            return (MenuCustomInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static MenuCustomInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MenuCustomInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static MenuCustomInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (MenuCustomInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static MenuCustomInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MenuCustomInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface MenuCustomInfoOrBuilder extends MessageLiteOrBuilder {
        ByteString getDisablePageList();

        boolean getEnableDisableControl();

        ByteString getPageList();
    }

    private MenuCustomProperty() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }
}
