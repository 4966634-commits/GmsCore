package com.heytap.wearable.btnet.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes7.dex */
public final class OpenVpn extends GeneratedMessageLite<OpenVpn, Builder> implements OpenVpnOrBuilder {
    private static final OpenVpn DEFAULT_INSTANCE;
    public static final int ENABLEVPN_FIELD_NUMBER = 1;
    public static final int NETWORKTYPE_FIELD_NUMBER = 2;
    private static volatile Parser<OpenVpn> PARSER;
    private boolean enablevpn_;
    private int networkType_;

    /* renamed from: com.heytap.wearable.btnet.proto.OpenVpn$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.Builder<OpenVpn, Builder> implements OpenVpnOrBuilder {
        public Builder clearEnablevpn() {
            copyOnWrite();
            ((OpenVpn) this.instance).clearEnablevpn();
            return this;
        }

        public Builder clearNetworkType() {
            copyOnWrite();
            ((OpenVpn) this.instance).clearNetworkType();
            return this;
        }

        @Override // com.heytap.wearable.btnet.proto.OpenVpnOrBuilder
        public boolean getEnablevpn() {
            return ((OpenVpn) this.instance).getEnablevpn();
        }

        @Override // com.heytap.wearable.btnet.proto.OpenVpnOrBuilder
        public int getNetworkType() {
            return ((OpenVpn) this.instance).getNetworkType();
        }

        public Builder setEnablevpn(boolean z) {
            copyOnWrite();
            ((OpenVpn) this.instance).setEnablevpn(z);
            return this;
        }

        public Builder setNetworkType(int i) {
            copyOnWrite();
            ((OpenVpn) this.instance).setNetworkType(i);
            return this;
        }

        private Builder() {
            super(OpenVpn.DEFAULT_INSTANCE);
        }
    }

    static {
        OpenVpn openVpn = new OpenVpn();
        DEFAULT_INSTANCE = openVpn;
        GeneratedMessageLite.registerDefaultInstance(OpenVpn.class, openVpn);
    }

    private OpenVpn() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEnablevpn() {
        this.enablevpn_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNetworkType() {
        this.networkType_ = 0;
    }

    public static OpenVpn getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static OpenVpn parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (OpenVpn) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static OpenVpn parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (OpenVpn) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<OpenVpn> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEnablevpn(boolean z) {
        this.enablevpn_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNetworkType(int i) {
        this.networkType_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new OpenVpn();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0007\u0002\u0004", new Object[]{"enablevpn_", "networkType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<OpenVpn> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (OpenVpn.class) {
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

    @Override // com.heytap.wearable.btnet.proto.OpenVpnOrBuilder
    public boolean getEnablevpn() {
        return this.enablevpn_;
    }

    @Override // com.heytap.wearable.btnet.proto.OpenVpnOrBuilder
    public int getNetworkType() {
        return this.networkType_;
    }

    public static Builder newBuilder(OpenVpn openVpn) {
        return DEFAULT_INSTANCE.createBuilder(openVpn);
    }

    public static OpenVpn parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OpenVpn) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static OpenVpn parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OpenVpn) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static OpenVpn parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (OpenVpn) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static OpenVpn parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OpenVpn) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static OpenVpn parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (OpenVpn) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static OpenVpn parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OpenVpn) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static OpenVpn parseFrom(InputStream inputStream) throws IOException {
        return (OpenVpn) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static OpenVpn parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OpenVpn) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static OpenVpn parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (OpenVpn) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static OpenVpn parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OpenVpn) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
