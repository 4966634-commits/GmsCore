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
public final class SwipeIndexConfigProto {

    public static final class SwipeIndexConfig extends GeneratedMessageLite<SwipeIndexConfig, Builder> implements SwipeIndexConfigOrBuilder {
        public static final int AID_FIELD_NUMBER = 1;
        public static final int APPCODE_FIELD_NUMBER = 2;
        public static final int CURRENTINDEX_FIELD_NUMBER = 3;
        private static final SwipeIndexConfig DEFAULT_INSTANCE;
        private static volatile Parser<SwipeIndexConfig> PARSER = null;
        public static final int STATE_FIELD_NUMBER = 5;
        public static final int SUMINDEX_FIELD_NUMBER = 4;
        private String aid_ = "";
        private String appCode_ = "";
        private int currentIndex_;
        private int state_;
        private int sumIndex_;

        public static final class Builder extends GeneratedMessageLite.Builder<SwipeIndexConfig, Builder> implements SwipeIndexConfigOrBuilder {
            public Builder clearAid() {
                copyOnWrite();
                ((SwipeIndexConfig) this.instance).clearAid();
                return this;
            }

            public Builder clearAppCode() {
                copyOnWrite();
                ((SwipeIndexConfig) this.instance).clearAppCode();
                return this;
            }

            public Builder clearCurrentIndex() {
                copyOnWrite();
                ((SwipeIndexConfig) this.instance).clearCurrentIndex();
                return this;
            }

            public Builder clearState() {
                copyOnWrite();
                ((SwipeIndexConfig) this.instance).clearState();
                return this;
            }

            public Builder clearSumIndex() {
                copyOnWrite();
                ((SwipeIndexConfig) this.instance).clearSumIndex();
                return this;
            }

            @Override // com.oppo.wear.wallet.proto.SwipeIndexConfigProto.SwipeIndexConfigOrBuilder
            public String getAid() {
                return ((SwipeIndexConfig) this.instance).getAid();
            }

            @Override // com.oppo.wear.wallet.proto.SwipeIndexConfigProto.SwipeIndexConfigOrBuilder
            public ByteString getAidBytes() {
                return ((SwipeIndexConfig) this.instance).getAidBytes();
            }

            @Override // com.oppo.wear.wallet.proto.SwipeIndexConfigProto.SwipeIndexConfigOrBuilder
            public String getAppCode() {
                return ((SwipeIndexConfig) this.instance).getAppCode();
            }

            @Override // com.oppo.wear.wallet.proto.SwipeIndexConfigProto.SwipeIndexConfigOrBuilder
            public ByteString getAppCodeBytes() {
                return ((SwipeIndexConfig) this.instance).getAppCodeBytes();
            }

            @Override // com.oppo.wear.wallet.proto.SwipeIndexConfigProto.SwipeIndexConfigOrBuilder
            public int getCurrentIndex() {
                return ((SwipeIndexConfig) this.instance).getCurrentIndex();
            }

            @Override // com.oppo.wear.wallet.proto.SwipeIndexConfigProto.SwipeIndexConfigOrBuilder
            public int getState() {
                return ((SwipeIndexConfig) this.instance).getState();
            }

            @Override // com.oppo.wear.wallet.proto.SwipeIndexConfigProto.SwipeIndexConfigOrBuilder
            public int getSumIndex() {
                return ((SwipeIndexConfig) this.instance).getSumIndex();
            }

            public Builder setAid(String str) {
                copyOnWrite();
                ((SwipeIndexConfig) this.instance).setAid(str);
                return this;
            }

            public Builder setAidBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((SwipeIndexConfig) this.instance).setAidBytes(byteString);
                return this;
            }

            public Builder setAppCode(String str) {
                copyOnWrite();
                ((SwipeIndexConfig) this.instance).setAppCode(str);
                return this;
            }

            public Builder setAppCodeBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((SwipeIndexConfig) this.instance).setAppCodeBytes(byteString);
                return this;
            }

            public Builder setCurrentIndex(int i) {
                copyOnWrite();
                ((SwipeIndexConfig) this.instance).setCurrentIndex(i);
                return this;
            }

            public Builder setState(int i) {
                copyOnWrite();
                ((SwipeIndexConfig) this.instance).setState(i);
                return this;
            }

            public Builder setSumIndex(int i) {
                copyOnWrite();
                ((SwipeIndexConfig) this.instance).setSumIndex(i);
                return this;
            }

            private Builder() {
                super(SwipeIndexConfig.DEFAULT_INSTANCE);
            }
        }

        static {
            SwipeIndexConfig swipeIndexConfig = new SwipeIndexConfig();
            DEFAULT_INSTANCE = swipeIndexConfig;
            GeneratedMessageLite.registerDefaultInstance(SwipeIndexConfig.class, swipeIndexConfig);
        }

        private SwipeIndexConfig() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAid() {
            this.aid_ = getDefaultInstance().getAid();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAppCode() {
            this.appCode_ = getDefaultInstance().getAppCode();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCurrentIndex() {
            this.currentIndex_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearState() {
            this.state_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSumIndex() {
            this.sumIndex_ = 0;
        }

        public static SwipeIndexConfig getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static SwipeIndexConfig parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SwipeIndexConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SwipeIndexConfig parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (SwipeIndexConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<SwipeIndexConfig> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAid(String str) {
            str.getClass();
            this.aid_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAidBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.aid_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAppCode(String str) {
            str.getClass();
            this.appCode_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAppCodeBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.appCode_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCurrentIndex(int i) {
            this.currentIndex_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setState(int i) {
            this.state_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSumIndex(int i) {
            this.sumIndex_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = a.a[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new SwipeIndexConfig();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u0004\u0004\u0004\u0005\u0004", new Object[]{"aid_", "appCode_", "currentIndex_", "sumIndex_", "state_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SwipeIndexConfig> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (SwipeIndexConfig.class) {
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

        @Override // com.oppo.wear.wallet.proto.SwipeIndexConfigProto.SwipeIndexConfigOrBuilder
        public String getAid() {
            return this.aid_;
        }

        @Override // com.oppo.wear.wallet.proto.SwipeIndexConfigProto.SwipeIndexConfigOrBuilder
        public ByteString getAidBytes() {
            return ByteString.copyFromUtf8(this.aid_);
        }

        @Override // com.oppo.wear.wallet.proto.SwipeIndexConfigProto.SwipeIndexConfigOrBuilder
        public String getAppCode() {
            return this.appCode_;
        }

        @Override // com.oppo.wear.wallet.proto.SwipeIndexConfigProto.SwipeIndexConfigOrBuilder
        public ByteString getAppCodeBytes() {
            return ByteString.copyFromUtf8(this.appCode_);
        }

        @Override // com.oppo.wear.wallet.proto.SwipeIndexConfigProto.SwipeIndexConfigOrBuilder
        public int getCurrentIndex() {
            return this.currentIndex_;
        }

        @Override // com.oppo.wear.wallet.proto.SwipeIndexConfigProto.SwipeIndexConfigOrBuilder
        public int getState() {
            return this.state_;
        }

        @Override // com.oppo.wear.wallet.proto.SwipeIndexConfigProto.SwipeIndexConfigOrBuilder
        public int getSumIndex() {
            return this.sumIndex_;
        }

        public static Builder newBuilder(SwipeIndexConfig swipeIndexConfig) {
            return DEFAULT_INSTANCE.createBuilder(swipeIndexConfig);
        }

        public static SwipeIndexConfig parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SwipeIndexConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SwipeIndexConfig parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SwipeIndexConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static SwipeIndexConfig parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (SwipeIndexConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static SwipeIndexConfig parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SwipeIndexConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static SwipeIndexConfig parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (SwipeIndexConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SwipeIndexConfig parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SwipeIndexConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static SwipeIndexConfig parseFrom(InputStream inputStream) throws IOException {
            return (SwipeIndexConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SwipeIndexConfig parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SwipeIndexConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SwipeIndexConfig parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (SwipeIndexConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static SwipeIndexConfig parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SwipeIndexConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface SwipeIndexConfigOrBuilder extends MessageLiteOrBuilder {
        String getAid();

        ByteString getAidBytes();

        String getAppCode();

        ByteString getAppCodeBytes();

        int getCurrentIndex();

        int getState();

        int getSumIndex();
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

    private SwipeIndexConfigProto() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }
}
