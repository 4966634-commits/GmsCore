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
public final class ConnectResult {

    /* renamed from: com.op.proto.ConnectResult$1, reason: invalid class name */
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

    public static final class ConnectResultData extends GeneratedMessageLite<ConnectResultData, Builder> implements ConnectResultDataOrBuilder {
        public static final int CONNECT_RESULT_FIELD_NUMBER = 1;
        public static final int CONNECT_RESULT_SYNC_FIELD_NUMBER = 2;
        private static final ConnectResultData DEFAULT_INSTANCE;
        private static volatile Parser<ConnectResultData> PARSER = null;
        public static final int SSOID_FIELD_NUMBER = 3;
        private int connectResultSync_;
        private int connectResult_;
        private String ssoid_ = "";

        public static final class Builder extends GeneratedMessageLite.Builder<ConnectResultData, Builder> implements ConnectResultDataOrBuilder {
            public Builder clearConnectResult() {
                copyOnWrite();
                ((ConnectResultData) this.instance).clearConnectResult();
                return this;
            }

            public Builder clearConnectResultSync() {
                copyOnWrite();
                ((ConnectResultData) this.instance).clearConnectResultSync();
                return this;
            }

            public Builder clearSsoid() {
                copyOnWrite();
                ((ConnectResultData) this.instance).clearSsoid();
                return this;
            }

            @Override // com.op.proto.ConnectResult.ConnectResultDataOrBuilder
            public int getConnectResult() {
                return ((ConnectResultData) this.instance).getConnectResult();
            }

            @Override // com.op.proto.ConnectResult.ConnectResultDataOrBuilder
            public int getConnectResultSync() {
                return ((ConnectResultData) this.instance).getConnectResultSync();
            }

            @Override // com.op.proto.ConnectResult.ConnectResultDataOrBuilder
            public String getSsoid() {
                return ((ConnectResultData) this.instance).getSsoid();
            }

            @Override // com.op.proto.ConnectResult.ConnectResultDataOrBuilder
            public ByteString getSsoidBytes() {
                return ((ConnectResultData) this.instance).getSsoidBytes();
            }

            public Builder setConnectResult(int i) {
                copyOnWrite();
                ((ConnectResultData) this.instance).setConnectResult(i);
                return this;
            }

            public Builder setConnectResultSync(int i) {
                copyOnWrite();
                ((ConnectResultData) this.instance).setConnectResultSync(i);
                return this;
            }

            public Builder setSsoid(String str) {
                copyOnWrite();
                ((ConnectResultData) this.instance).setSsoid(str);
                return this;
            }

            public Builder setSsoidBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((ConnectResultData) this.instance).setSsoidBytes(byteString);
                return this;
            }

            private Builder() {
                super(ConnectResultData.DEFAULT_INSTANCE);
            }
        }

        static {
            ConnectResultData connectResultData = new ConnectResultData();
            DEFAULT_INSTANCE = connectResultData;
            GeneratedMessageLite.registerDefaultInstance(ConnectResultData.class, connectResultData);
        }

        private ConnectResultData() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearConnectResult() {
            this.connectResult_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearConnectResultSync() {
            this.connectResultSync_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSsoid() {
            this.ssoid_ = getDefaultInstance().getSsoid();
        }

        public static ConnectResultData getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static ConnectResultData parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ConnectResultData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ConnectResultData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ConnectResultData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<ConnectResultData> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setConnectResult(int i) {
            this.connectResult_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setConnectResultSync(int i) {
            this.connectResultSync_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSsoid(String str) {
            str.getClass();
            this.ssoid_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSsoidBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.ssoid_ = byteString.toStringUtf8();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new ConnectResultData();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003Ȉ", new Object[]{"connectResult_", "connectResultSync_", "ssoid_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ConnectResultData> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ConnectResultData.class) {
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

        @Override // com.op.proto.ConnectResult.ConnectResultDataOrBuilder
        public int getConnectResult() {
            return this.connectResult_;
        }

        @Override // com.op.proto.ConnectResult.ConnectResultDataOrBuilder
        public int getConnectResultSync() {
            return this.connectResultSync_;
        }

        @Override // com.op.proto.ConnectResult.ConnectResultDataOrBuilder
        public String getSsoid() {
            return this.ssoid_;
        }

        @Override // com.op.proto.ConnectResult.ConnectResultDataOrBuilder
        public ByteString getSsoidBytes() {
            return ByteString.copyFromUtf8(this.ssoid_);
        }

        public static Builder newBuilder(ConnectResultData connectResultData) {
            return DEFAULT_INSTANCE.createBuilder(connectResultData);
        }

        public static ConnectResultData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ConnectResultData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ConnectResultData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ConnectResultData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ConnectResultData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ConnectResultData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ConnectResultData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ConnectResultData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ConnectResultData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ConnectResultData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ConnectResultData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ConnectResultData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ConnectResultData parseFrom(InputStream inputStream) throws IOException {
            return (ConnectResultData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ConnectResultData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ConnectResultData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ConnectResultData parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ConnectResultData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ConnectResultData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ConnectResultData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface ConnectResultDataOrBuilder extends MessageLiteOrBuilder {
        int getConnectResult();

        int getConnectResultSync();

        String getSsoid();

        ByteString getSsoidBytes();
    }

    private ConnectResult() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }
}
