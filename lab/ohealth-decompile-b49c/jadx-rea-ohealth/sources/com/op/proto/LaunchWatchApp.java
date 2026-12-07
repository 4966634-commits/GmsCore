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
public final class LaunchWatchApp {

    /* renamed from: com.op.proto.LaunchWatchApp$1, reason: invalid class name */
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

    public static final class LaunchWatchAppMessage extends GeneratedMessageLite<LaunchWatchAppMessage, Builder> implements LaunchWatchAppMessageOrBuilder {
        public static final int ACTION_FIELD_NUMBER = 2;
        private static final LaunchWatchAppMessage DEFAULT_INSTANCE;
        public static final int PACKAGENAME_FIELD_NUMBER = 1;
        private static volatile Parser<LaunchWatchAppMessage> PARSER;
        private String packageName_ = "";
        private String action_ = "";

        public static final class Builder extends GeneratedMessageLite.Builder<LaunchWatchAppMessage, Builder> implements LaunchWatchAppMessageOrBuilder {
            public Builder clearAction() {
                copyOnWrite();
                ((LaunchWatchAppMessage) this.instance).clearAction();
                return this;
            }

            public Builder clearPackageName() {
                copyOnWrite();
                ((LaunchWatchAppMessage) this.instance).clearPackageName();
                return this;
            }

            @Override // com.op.proto.LaunchWatchApp.LaunchWatchAppMessageOrBuilder
            public String getAction() {
                return ((LaunchWatchAppMessage) this.instance).getAction();
            }

            @Override // com.op.proto.LaunchWatchApp.LaunchWatchAppMessageOrBuilder
            public ByteString getActionBytes() {
                return ((LaunchWatchAppMessage) this.instance).getActionBytes();
            }

            @Override // com.op.proto.LaunchWatchApp.LaunchWatchAppMessageOrBuilder
            public String getPackageName() {
                return ((LaunchWatchAppMessage) this.instance).getPackageName();
            }

            @Override // com.op.proto.LaunchWatchApp.LaunchWatchAppMessageOrBuilder
            public ByteString getPackageNameBytes() {
                return ((LaunchWatchAppMessage) this.instance).getPackageNameBytes();
            }

            public Builder setAction(String str) {
                copyOnWrite();
                ((LaunchWatchAppMessage) this.instance).setAction(str);
                return this;
            }

            public Builder setActionBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((LaunchWatchAppMessage) this.instance).setActionBytes(byteString);
                return this;
            }

            public Builder setPackageName(String str) {
                copyOnWrite();
                ((LaunchWatchAppMessage) this.instance).setPackageName(str);
                return this;
            }

            public Builder setPackageNameBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((LaunchWatchAppMessage) this.instance).setPackageNameBytes(byteString);
                return this;
            }

            private Builder() {
                super(LaunchWatchAppMessage.DEFAULT_INSTANCE);
            }
        }

        static {
            LaunchWatchAppMessage launchWatchAppMessage = new LaunchWatchAppMessage();
            DEFAULT_INSTANCE = launchWatchAppMessage;
            GeneratedMessageLite.registerDefaultInstance(LaunchWatchAppMessage.class, launchWatchAppMessage);
        }

        private LaunchWatchAppMessage() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAction() {
            this.action_ = getDefaultInstance().getAction();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPackageName() {
            this.packageName_ = getDefaultInstance().getPackageName();
        }

        public static LaunchWatchAppMessage getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static LaunchWatchAppMessage parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (LaunchWatchAppMessage) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static LaunchWatchAppMessage parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (LaunchWatchAppMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<LaunchWatchAppMessage> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAction(String str) {
            str.getClass();
            this.action_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setActionBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.action_ = byteString.toStringUtf8();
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

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new LaunchWatchAppMessage();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"packageName_", "action_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<LaunchWatchAppMessage> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (LaunchWatchAppMessage.class) {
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

        @Override // com.op.proto.LaunchWatchApp.LaunchWatchAppMessageOrBuilder
        public String getAction() {
            return this.action_;
        }

        @Override // com.op.proto.LaunchWatchApp.LaunchWatchAppMessageOrBuilder
        public ByteString getActionBytes() {
            return ByteString.copyFromUtf8(this.action_);
        }

        @Override // com.op.proto.LaunchWatchApp.LaunchWatchAppMessageOrBuilder
        public String getPackageName() {
            return this.packageName_;
        }

        @Override // com.op.proto.LaunchWatchApp.LaunchWatchAppMessageOrBuilder
        public ByteString getPackageNameBytes() {
            return ByteString.copyFromUtf8(this.packageName_);
        }

        public static Builder newBuilder(LaunchWatchAppMessage launchWatchAppMessage) {
            return DEFAULT_INSTANCE.createBuilder(launchWatchAppMessage);
        }

        public static LaunchWatchAppMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (LaunchWatchAppMessage) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static LaunchWatchAppMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (LaunchWatchAppMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static LaunchWatchAppMessage parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (LaunchWatchAppMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static LaunchWatchAppMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (LaunchWatchAppMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static LaunchWatchAppMessage parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (LaunchWatchAppMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static LaunchWatchAppMessage parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (LaunchWatchAppMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static LaunchWatchAppMessage parseFrom(InputStream inputStream) throws IOException {
            return (LaunchWatchAppMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static LaunchWatchAppMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (LaunchWatchAppMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static LaunchWatchAppMessage parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (LaunchWatchAppMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static LaunchWatchAppMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (LaunchWatchAppMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface LaunchWatchAppMessageOrBuilder extends MessageLiteOrBuilder {
        String getAction();

        ByteString getActionBytes();

        String getPackageName();

        ByteString getPackageNameBytes();
    }

    private LaunchWatchApp() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }
}
