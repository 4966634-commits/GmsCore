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
public final class PhoneStateProto extends GeneratedMessageLite<PhoneStateProto, Builder> implements PhoneStateProtoOrBuilder {
    public static final int CHANNELCONNECTED_FIELD_NUMBER = 3;
    private static final PhoneStateProto DEFAULT_INSTANCE;
    public static final int NETAVIALABLE_FIELD_NUMBER = 2;
    private static volatile Parser<PhoneStateProto> PARSER = null;
    public static final int TETHERSTATUS_FIELD_NUMBER = 1;
    private boolean channelConnected_;
    private boolean netAvialable_;
    private boolean tetherStatus_;

    /* renamed from: com.heytap.wearable.btnet.proto.PhoneStateProto$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.Builder<PhoneStateProto, Builder> implements PhoneStateProtoOrBuilder {
        public Builder clearChannelConnected() {
            copyOnWrite();
            ((PhoneStateProto) this.instance).clearChannelConnected();
            return this;
        }

        public Builder clearNetAvialable() {
            copyOnWrite();
            ((PhoneStateProto) this.instance).clearNetAvialable();
            return this;
        }

        public Builder clearTetherStatus() {
            copyOnWrite();
            ((PhoneStateProto) this.instance).clearTetherStatus();
            return this;
        }

        @Override // com.heytap.wearable.btnet.proto.PhoneStateProtoOrBuilder
        public boolean getChannelConnected() {
            return ((PhoneStateProto) this.instance).getChannelConnected();
        }

        @Override // com.heytap.wearable.btnet.proto.PhoneStateProtoOrBuilder
        public boolean getNetAvialable() {
            return ((PhoneStateProto) this.instance).getNetAvialable();
        }

        @Override // com.heytap.wearable.btnet.proto.PhoneStateProtoOrBuilder
        public boolean getTetherStatus() {
            return ((PhoneStateProto) this.instance).getTetherStatus();
        }

        public Builder setChannelConnected(boolean z) {
            copyOnWrite();
            ((PhoneStateProto) this.instance).setChannelConnected(z);
            return this;
        }

        public Builder setNetAvialable(boolean z) {
            copyOnWrite();
            ((PhoneStateProto) this.instance).setNetAvialable(z);
            return this;
        }

        public Builder setTetherStatus(boolean z) {
            copyOnWrite();
            ((PhoneStateProto) this.instance).setTetherStatus(z);
            return this;
        }

        private Builder() {
            super(PhoneStateProto.DEFAULT_INSTANCE);
        }
    }

    static {
        PhoneStateProto phoneStateProto = new PhoneStateProto();
        DEFAULT_INSTANCE = phoneStateProto;
        GeneratedMessageLite.registerDefaultInstance(PhoneStateProto.class, phoneStateProto);
    }

    private PhoneStateProto() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearChannelConnected() {
        this.channelConnected_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNetAvialable() {
        this.netAvialable_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTetherStatus() {
        this.tetherStatus_ = false;
    }

    public static PhoneStateProto getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static PhoneStateProto parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (PhoneStateProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static PhoneStateProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (PhoneStateProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<PhoneStateProto> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setChannelConnected(boolean z) {
        this.channelConnected_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNetAvialable(boolean z) {
        this.netAvialable_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTetherStatus(boolean z) {
        this.tetherStatus_ = z;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new PhoneStateProto();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0007\u0002\u0007\u0003\u0007", new Object[]{"tetherStatus_", "netAvialable_", "channelConnected_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<PhoneStateProto> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (PhoneStateProto.class) {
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

    @Override // com.heytap.wearable.btnet.proto.PhoneStateProtoOrBuilder
    public boolean getChannelConnected() {
        return this.channelConnected_;
    }

    @Override // com.heytap.wearable.btnet.proto.PhoneStateProtoOrBuilder
    public boolean getNetAvialable() {
        return this.netAvialable_;
    }

    @Override // com.heytap.wearable.btnet.proto.PhoneStateProtoOrBuilder
    public boolean getTetherStatus() {
        return this.tetherStatus_;
    }

    public static Builder newBuilder(PhoneStateProto phoneStateProto) {
        return DEFAULT_INSTANCE.createBuilder(phoneStateProto);
    }

    public static PhoneStateProto parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (PhoneStateProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static PhoneStateProto parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (PhoneStateProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static PhoneStateProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (PhoneStateProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static PhoneStateProto parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (PhoneStateProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static PhoneStateProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (PhoneStateProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static PhoneStateProto parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (PhoneStateProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static PhoneStateProto parseFrom(InputStream inputStream) throws IOException {
        return (PhoneStateProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static PhoneStateProto parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (PhoneStateProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static PhoneStateProto parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (PhoneStateProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static PhoneStateProto parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (PhoneStateProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
