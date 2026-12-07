package com.op.proto;

import com.google.protobuf.AbstractMessageLite;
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

/* loaded from: classes7.dex */
public final class LocalLanguageData {

    /* renamed from: com.op.proto.LocalLanguageData$1, reason: invalid class name */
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

    public static final class LocalLanguage extends GeneratedMessageLite<LocalLanguage, Builder> implements LocalLanguageOrBuilder {
        private static final LocalLanguage DEFAULT_INSTANCE;
        public static final int LANGUAGE_FIELD_NUMBER = 2;
        public static final int LOCAL_FIELD_NUMBER = 1;
        private static volatile Parser<LocalLanguage> PARSER;
        private String local_ = "";
        private String language_ = "";

        public static final class Builder extends GeneratedMessageLite.Builder<LocalLanguage, Builder> implements LocalLanguageOrBuilder {
            public Builder clearLanguage() {
                copyOnWrite();
                ((LocalLanguage) this.instance).clearLanguage();
                return this;
            }

            public Builder clearLocal() {
                copyOnWrite();
                ((LocalLanguage) this.instance).clearLocal();
                return this;
            }

            @Override // com.op.proto.LocalLanguageData.LocalLanguageOrBuilder
            public String getLanguage() {
                return ((LocalLanguage) this.instance).getLanguage();
            }

            @Override // com.op.proto.LocalLanguageData.LocalLanguageOrBuilder
            public ByteString getLanguageBytes() {
                return ((LocalLanguage) this.instance).getLanguageBytes();
            }

            @Override // com.op.proto.LocalLanguageData.LocalLanguageOrBuilder
            public String getLocal() {
                return ((LocalLanguage) this.instance).getLocal();
            }

            @Override // com.op.proto.LocalLanguageData.LocalLanguageOrBuilder
            public ByteString getLocalBytes() {
                return ((LocalLanguage) this.instance).getLocalBytes();
            }

            public Builder setLanguage(String str) {
                copyOnWrite();
                ((LocalLanguage) this.instance).setLanguage(str);
                return this;
            }

            public Builder setLanguageBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((LocalLanguage) this.instance).setLanguageBytes(byteString);
                return this;
            }

            public Builder setLocal(String str) {
                copyOnWrite();
                ((LocalLanguage) this.instance).setLocal(str);
                return this;
            }

            public Builder setLocalBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((LocalLanguage) this.instance).setLocalBytes(byteString);
                return this;
            }

            private Builder() {
                super(LocalLanguage.DEFAULT_INSTANCE);
            }
        }

        static {
            LocalLanguage localLanguage = new LocalLanguage();
            DEFAULT_INSTANCE = localLanguage;
            GeneratedMessageLite.registerDefaultInstance(LocalLanguage.class, localLanguage);
        }

        private LocalLanguage() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLanguage() {
            this.language_ = getDefaultInstance().getLanguage();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLocal() {
            this.local_ = getDefaultInstance().getLocal();
        }

        public static LocalLanguage getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static LocalLanguage parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (LocalLanguage) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static LocalLanguage parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (LocalLanguage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<LocalLanguage> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLanguage(String str) {
            str.getClass();
            this.language_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLanguageBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.language_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLocal(String str) {
            str.getClass();
            this.local_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLocalBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.local_ = byteString.toStringUtf8();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new LocalLanguage();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"local_", "language_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<LocalLanguage> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (LocalLanguage.class) {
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

        @Override // com.op.proto.LocalLanguageData.LocalLanguageOrBuilder
        public String getLanguage() {
            return this.language_;
        }

        @Override // com.op.proto.LocalLanguageData.LocalLanguageOrBuilder
        public ByteString getLanguageBytes() {
            return ByteString.copyFromUtf8(this.language_);
        }

        @Override // com.op.proto.LocalLanguageData.LocalLanguageOrBuilder
        public String getLocal() {
            return this.local_;
        }

        @Override // com.op.proto.LocalLanguageData.LocalLanguageOrBuilder
        public ByteString getLocalBytes() {
            return ByteString.copyFromUtf8(this.local_);
        }

        public static Builder newBuilder(LocalLanguage localLanguage) {
            return DEFAULT_INSTANCE.createBuilder(localLanguage);
        }

        public static LocalLanguage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (LocalLanguage) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static LocalLanguage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (LocalLanguage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static LocalLanguage parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (LocalLanguage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static LocalLanguage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (LocalLanguage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static LocalLanguage parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (LocalLanguage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static LocalLanguage parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (LocalLanguage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static LocalLanguage parseFrom(InputStream inputStream) throws IOException {
            return (LocalLanguage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static LocalLanguage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (LocalLanguage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static LocalLanguage parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (LocalLanguage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static LocalLanguage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (LocalLanguage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface LocalLanguageOrBuilder extends MessageLiteOrBuilder {
        String getLanguage();

        ByteString getLanguageBytes();

        String getLocal();

        ByteString getLocalBytes();
    }

    public static final class LocaleRegionInfo extends GeneratedMessageLite<LocaleRegionInfo, Builder> implements LocaleRegionInfoOrBuilder {
        private static final LocaleRegionInfo DEFAULT_INSTANCE;
        public static final int LANGUAGE_FIELD_NUMBER = 1;
        private static volatile Parser<LocaleRegionInfo> PARSER = null;
        public static final int REGION_FIELD_NUMBER = 2;
        private String language_ = "";
        private String region_ = "";

        public static final class Builder extends GeneratedMessageLite.Builder<LocaleRegionInfo, Builder> implements LocaleRegionInfoOrBuilder {
            public Builder clearLanguage() {
                copyOnWrite();
                ((LocaleRegionInfo) this.instance).clearLanguage();
                return this;
            }

            public Builder clearRegion() {
                copyOnWrite();
                ((LocaleRegionInfo) this.instance).clearRegion();
                return this;
            }

            @Override // com.op.proto.LocalLanguageData.LocaleRegionInfoOrBuilder
            public String getLanguage() {
                return ((LocaleRegionInfo) this.instance).getLanguage();
            }

            @Override // com.op.proto.LocalLanguageData.LocaleRegionInfoOrBuilder
            public ByteString getLanguageBytes() {
                return ((LocaleRegionInfo) this.instance).getLanguageBytes();
            }

            @Override // com.op.proto.LocalLanguageData.LocaleRegionInfoOrBuilder
            public String getRegion() {
                return ((LocaleRegionInfo) this.instance).getRegion();
            }

            @Override // com.op.proto.LocalLanguageData.LocaleRegionInfoOrBuilder
            public ByteString getRegionBytes() {
                return ((LocaleRegionInfo) this.instance).getRegionBytes();
            }

            public Builder setLanguage(String str) {
                copyOnWrite();
                ((LocaleRegionInfo) this.instance).setLanguage(str);
                return this;
            }

            public Builder setLanguageBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((LocaleRegionInfo) this.instance).setLanguageBytes(byteString);
                return this;
            }

            public Builder setRegion(String str) {
                copyOnWrite();
                ((LocaleRegionInfo) this.instance).setRegion(str);
                return this;
            }

            public Builder setRegionBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((LocaleRegionInfo) this.instance).setRegionBytes(byteString);
                return this;
            }

            private Builder() {
                super(LocaleRegionInfo.DEFAULT_INSTANCE);
            }
        }

        static {
            LocaleRegionInfo localeRegionInfo = new LocaleRegionInfo();
            DEFAULT_INSTANCE = localeRegionInfo;
            GeneratedMessageLite.registerDefaultInstance(LocaleRegionInfo.class, localeRegionInfo);
        }

        private LocaleRegionInfo() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLanguage() {
            this.language_ = getDefaultInstance().getLanguage();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRegion() {
            this.region_ = getDefaultInstance().getRegion();
        }

        public static LocaleRegionInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static LocaleRegionInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (LocaleRegionInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static LocaleRegionInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (LocaleRegionInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<LocaleRegionInfo> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLanguage(String str) {
            str.getClass();
            this.language_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLanguageBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.language_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRegion(String str) {
            str.getClass();
            this.region_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRegionBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.region_ = byteString.toStringUtf8();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new LocaleRegionInfo();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"language_", "region_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<LocaleRegionInfo> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (LocaleRegionInfo.class) {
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

        @Override // com.op.proto.LocalLanguageData.LocaleRegionInfoOrBuilder
        public String getLanguage() {
            return this.language_;
        }

        @Override // com.op.proto.LocalLanguageData.LocaleRegionInfoOrBuilder
        public ByteString getLanguageBytes() {
            return ByteString.copyFromUtf8(this.language_);
        }

        @Override // com.op.proto.LocalLanguageData.LocaleRegionInfoOrBuilder
        public String getRegion() {
            return this.region_;
        }

        @Override // com.op.proto.LocalLanguageData.LocaleRegionInfoOrBuilder
        public ByteString getRegionBytes() {
            return ByteString.copyFromUtf8(this.region_);
        }

        public static Builder newBuilder(LocaleRegionInfo localeRegionInfo) {
            return DEFAULT_INSTANCE.createBuilder(localeRegionInfo);
        }

        public static LocaleRegionInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (LocaleRegionInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static LocaleRegionInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (LocaleRegionInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static LocaleRegionInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (LocaleRegionInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static LocaleRegionInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (LocaleRegionInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static LocaleRegionInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (LocaleRegionInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static LocaleRegionInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (LocaleRegionInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static LocaleRegionInfo parseFrom(InputStream inputStream) throws IOException {
            return (LocaleRegionInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static LocaleRegionInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (LocaleRegionInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static LocaleRegionInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (LocaleRegionInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static LocaleRegionInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (LocaleRegionInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface LocaleRegionInfoOrBuilder extends MessageLiteOrBuilder {
        String getLanguage();

        ByteString getLanguageBytes();

        String getRegion();

        ByteString getRegionBytes();
    }

    private LocalLanguageData() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }
}
