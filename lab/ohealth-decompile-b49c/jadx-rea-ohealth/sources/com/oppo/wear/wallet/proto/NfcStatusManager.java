package com.oppo.wear.wallet.proto;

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

/* loaded from: classes12.dex */
public final class NfcStatusManager {

    public static final class GetWatchApkVersionMessage extends GeneratedMessageLite<GetWatchApkVersionMessage, Builder> implements GetWatchApkVersionMessageOrBuilder {
        private static final GetWatchApkVersionMessage DEFAULT_INSTANCE;
        private static volatile Parser<GetWatchApkVersionMessage> PARSER = null;
        public static final int PIXELX_FIELD_NUMBER = 2;
        public static final int PIXELY_FIELD_NUMBER = 3;
        public static final int WATCHAPKVERSION_FIELD_NUMBER = 1;
        private int pixelX_;
        private int pixelY_;
        private String watchApkVersion_ = "";

        public static final class Builder extends GeneratedMessageLite.Builder<GetWatchApkVersionMessage, Builder> implements GetWatchApkVersionMessageOrBuilder {
            public Builder clearPixelX() {
                copyOnWrite();
                ((GetWatchApkVersionMessage) this.instance).clearPixelX();
                return this;
            }

            public Builder clearPixelY() {
                copyOnWrite();
                ((GetWatchApkVersionMessage) this.instance).clearPixelY();
                return this;
            }

            public Builder clearWatchApkVersion() {
                copyOnWrite();
                ((GetWatchApkVersionMessage) this.instance).clearWatchApkVersion();
                return this;
            }

            @Override // com.oppo.wear.wallet.proto.NfcStatusManager.GetWatchApkVersionMessageOrBuilder
            public int getPixelX() {
                return ((GetWatchApkVersionMessage) this.instance).getPixelX();
            }

            @Override // com.oppo.wear.wallet.proto.NfcStatusManager.GetWatchApkVersionMessageOrBuilder
            public int getPixelY() {
                return ((GetWatchApkVersionMessage) this.instance).getPixelY();
            }

            @Override // com.oppo.wear.wallet.proto.NfcStatusManager.GetWatchApkVersionMessageOrBuilder
            public String getWatchApkVersion() {
                return ((GetWatchApkVersionMessage) this.instance).getWatchApkVersion();
            }

            @Override // com.oppo.wear.wallet.proto.NfcStatusManager.GetWatchApkVersionMessageOrBuilder
            public ByteString getWatchApkVersionBytes() {
                return ((GetWatchApkVersionMessage) this.instance).getWatchApkVersionBytes();
            }

            public Builder setPixelX(int i) {
                copyOnWrite();
                ((GetWatchApkVersionMessage) this.instance).setPixelX(i);
                return this;
            }

            public Builder setPixelY(int i) {
                copyOnWrite();
                ((GetWatchApkVersionMessage) this.instance).setPixelY(i);
                return this;
            }

            public Builder setWatchApkVersion(String str) {
                copyOnWrite();
                ((GetWatchApkVersionMessage) this.instance).setWatchApkVersion(str);
                return this;
            }

            public Builder setWatchApkVersionBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((GetWatchApkVersionMessage) this.instance).setWatchApkVersionBytes(byteString);
                return this;
            }

            private Builder() {
                super(GetWatchApkVersionMessage.DEFAULT_INSTANCE);
            }
        }

        static {
            GetWatchApkVersionMessage getWatchApkVersionMessage = new GetWatchApkVersionMessage();
            DEFAULT_INSTANCE = getWatchApkVersionMessage;
            GeneratedMessageLite.registerDefaultInstance(GetWatchApkVersionMessage.class, getWatchApkVersionMessage);
        }

        private GetWatchApkVersionMessage() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPixelX() {
            this.pixelX_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPixelY() {
            this.pixelY_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWatchApkVersion() {
            this.watchApkVersion_ = getDefaultInstance().getWatchApkVersion();
        }

        public static GetWatchApkVersionMessage getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static GetWatchApkVersionMessage parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (GetWatchApkVersionMessage) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static GetWatchApkVersionMessage parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (GetWatchApkVersionMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<GetWatchApkVersionMessage> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPixelX(int i) {
            this.pixelX_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPixelY(int i) {
            this.pixelY_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWatchApkVersion(String str) {
            str.getClass();
            this.watchApkVersion_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWatchApkVersionBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.watchApkVersion_ = byteString.toStringUtf8();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = a.a[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new GetWatchApkVersionMessage();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\u0004\u0003\u0004", new Object[]{"watchApkVersion_", "pixelX_", "pixelY_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<GetWatchApkVersionMessage> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (GetWatchApkVersionMessage.class) {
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

        @Override // com.oppo.wear.wallet.proto.NfcStatusManager.GetWatchApkVersionMessageOrBuilder
        public int getPixelX() {
            return this.pixelX_;
        }

        @Override // com.oppo.wear.wallet.proto.NfcStatusManager.GetWatchApkVersionMessageOrBuilder
        public int getPixelY() {
            return this.pixelY_;
        }

        @Override // com.oppo.wear.wallet.proto.NfcStatusManager.GetWatchApkVersionMessageOrBuilder
        public String getWatchApkVersion() {
            return this.watchApkVersion_;
        }

        @Override // com.oppo.wear.wallet.proto.NfcStatusManager.GetWatchApkVersionMessageOrBuilder
        public ByteString getWatchApkVersionBytes() {
            return ByteString.copyFromUtf8(this.watchApkVersion_);
        }

        public static Builder newBuilder(GetWatchApkVersionMessage getWatchApkVersionMessage) {
            return DEFAULT_INSTANCE.createBuilder(getWatchApkVersionMessage);
        }

        public static GetWatchApkVersionMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (GetWatchApkVersionMessage) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static GetWatchApkVersionMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GetWatchApkVersionMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static GetWatchApkVersionMessage parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (GetWatchApkVersionMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static GetWatchApkVersionMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GetWatchApkVersionMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static GetWatchApkVersionMessage parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (GetWatchApkVersionMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static GetWatchApkVersionMessage parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GetWatchApkVersionMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static GetWatchApkVersionMessage parseFrom(InputStream inputStream) throws IOException {
            return (GetWatchApkVersionMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static GetWatchApkVersionMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (GetWatchApkVersionMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static GetWatchApkVersionMessage parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (GetWatchApkVersionMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static GetWatchApkVersionMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (GetWatchApkVersionMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface GetWatchApkVersionMessageOrBuilder extends MessageLiteOrBuilder {
        int getPixelX();

        int getPixelY();

        String getWatchApkVersion();

        ByteString getWatchApkVersionBytes();
    }

    public static final class NfcStatusMessage extends GeneratedMessageLite<NfcStatusMessage, Builder> implements NfcStatusMessageOrBuilder {
        private static final NfcStatusMessage DEFAULT_INSTANCE;
        public static final int ISNFCOPEN_FIELD_NUMBER = 1;
        private static volatile Parser<NfcStatusMessage> PARSER;
        private boolean isNfcOpen_;

        public static final class Builder extends GeneratedMessageLite.Builder<NfcStatusMessage, Builder> implements NfcStatusMessageOrBuilder {
            public Builder clearIsNfcOpen() {
                copyOnWrite();
                ((NfcStatusMessage) this.instance).clearIsNfcOpen();
                return this;
            }

            @Override // com.oppo.wear.wallet.proto.NfcStatusManager.NfcStatusMessageOrBuilder
            public boolean getIsNfcOpen() {
                return ((NfcStatusMessage) this.instance).getIsNfcOpen();
            }

            public Builder setIsNfcOpen(boolean z) {
                copyOnWrite();
                ((NfcStatusMessage) this.instance).setIsNfcOpen(z);
                return this;
            }

            private Builder() {
                super(NfcStatusMessage.DEFAULT_INSTANCE);
            }
        }

        static {
            NfcStatusMessage nfcStatusMessage = new NfcStatusMessage();
            DEFAULT_INSTANCE = nfcStatusMessage;
            GeneratedMessageLite.registerDefaultInstance(NfcStatusMessage.class, nfcStatusMessage);
        }

        private NfcStatusMessage() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsNfcOpen() {
            this.isNfcOpen_ = false;
        }

        public static NfcStatusMessage getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static NfcStatusMessage parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (NfcStatusMessage) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static NfcStatusMessage parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (NfcStatusMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<NfcStatusMessage> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsNfcOpen(boolean z) {
            this.isNfcOpen_ = z;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = a.a[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new NfcStatusMessage();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0007", new Object[]{"isNfcOpen_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<NfcStatusMessage> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (NfcStatusMessage.class) {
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

        @Override // com.oppo.wear.wallet.proto.NfcStatusManager.NfcStatusMessageOrBuilder
        public boolean getIsNfcOpen() {
            return this.isNfcOpen_;
        }

        public static Builder newBuilder(NfcStatusMessage nfcStatusMessage) {
            return DEFAULT_INSTANCE.createBuilder(nfcStatusMessage);
        }

        public static NfcStatusMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (NfcStatusMessage) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static NfcStatusMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (NfcStatusMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static NfcStatusMessage parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (NfcStatusMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static NfcStatusMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (NfcStatusMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static NfcStatusMessage parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (NfcStatusMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static NfcStatusMessage parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (NfcStatusMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static NfcStatusMessage parseFrom(InputStream inputStream) throws IOException {
            return (NfcStatusMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static NfcStatusMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (NfcStatusMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static NfcStatusMessage parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (NfcStatusMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static NfcStatusMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (NfcStatusMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface NfcStatusMessageOrBuilder extends MessageLiteOrBuilder {
        boolean getIsNfcOpen();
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

    private NfcStatusManager() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }
}
