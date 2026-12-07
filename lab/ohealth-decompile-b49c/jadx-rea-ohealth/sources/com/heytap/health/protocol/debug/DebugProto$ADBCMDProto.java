package com.heytap.health.protocol.debug;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.t75;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class DebugProto$ADBCMDProto extends GeneratedMessageLite<DebugProto$ADBCMDProto, Builder> implements DebugProto$ADBCMDProtoOrBuilder {
    private static final DebugProto$ADBCMDProto DEFAULT_INSTANCE;
    private static volatile Parser<DebugProto$ADBCMDProto> PARSER = null;
    public static final int PAYLOAD_FIELD_NUMBER = 2;
    public static final int PORT_FIELD_NUMBER = 1;
    private ByteString payload_ = ByteString.EMPTY;
    private int port_;

    public static final class Builder extends GeneratedMessageLite.Builder<DebugProto$ADBCMDProto, Builder> implements DebugProto$ADBCMDProtoOrBuilder {
        public Builder clearPayload() {
            copyOnWrite();
            ((DebugProto$ADBCMDProto) this.instance).clearPayload();
            return this;
        }

        public Builder clearPort() {
            copyOnWrite();
            ((DebugProto$ADBCMDProto) this.instance).clearPort();
            return this;
        }

        @Override // com.heytap.health.protocol.debug.DebugProto$ADBCMDProtoOrBuilder
        public ByteString getPayload() {
            return ((DebugProto$ADBCMDProto) this.instance).getPayload();
        }

        @Override // com.heytap.health.protocol.debug.DebugProto$ADBCMDProtoOrBuilder
        public int getPort() {
            return ((DebugProto$ADBCMDProto) this.instance).getPort();
        }

        public Builder setPayload(ByteString byteString) {
            copyOnWrite();
            ((DebugProto$ADBCMDProto) this.instance).setPayload(byteString);
            return this;
        }

        public Builder setPort(int i) {
            copyOnWrite();
            ((DebugProto$ADBCMDProto) this.instance).setPort(i);
            return this;
        }

        private Builder() {
            super(DebugProto$ADBCMDProto.DEFAULT_INSTANCE);
        }
    }

    static {
        DebugProto$ADBCMDProto debugProto$ADBCMDProto = new DebugProto$ADBCMDProto();
        DEFAULT_INSTANCE = debugProto$ADBCMDProto;
        GeneratedMessageLite.registerDefaultInstance(DebugProto$ADBCMDProto.class, debugProto$ADBCMDProto);
    }

    private DebugProto$ADBCMDProto() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPayload() {
        this.payload_ = getDefaultInstance().getPayload();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPort() {
        this.port_ = 0;
    }

    public static DebugProto$ADBCMDProto getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static DebugProto$ADBCMDProto parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DebugProto$ADBCMDProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DebugProto$ADBCMDProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DebugProto$ADBCMDProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<DebugProto$ADBCMDProto> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPayload(ByteString byteString) {
        byteString.getClass();
        this.payload_ = byteString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPort(int i) {
        this.port_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = t75.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new DebugProto$ADBCMDProto();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0004\u0002\n", new Object[]{"port_", "payload_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DebugProto$ADBCMDProto> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DebugProto$ADBCMDProto.class) {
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

    @Override // com.heytap.health.protocol.debug.DebugProto$ADBCMDProtoOrBuilder
    public ByteString getPayload() {
        return this.payload_;
    }

    @Override // com.heytap.health.protocol.debug.DebugProto$ADBCMDProtoOrBuilder
    public int getPort() {
        return this.port_;
    }

    public static Builder newBuilder(DebugProto$ADBCMDProto debugProto$ADBCMDProto) {
        return DEFAULT_INSTANCE.createBuilder(debugProto$ADBCMDProto);
    }

    public static DebugProto$ADBCMDProto parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DebugProto$ADBCMDProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DebugProto$ADBCMDProto parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DebugProto$ADBCMDProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DebugProto$ADBCMDProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DebugProto$ADBCMDProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static DebugProto$ADBCMDProto parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DebugProto$ADBCMDProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DebugProto$ADBCMDProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DebugProto$ADBCMDProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DebugProto$ADBCMDProto parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DebugProto$ADBCMDProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DebugProto$ADBCMDProto parseFrom(InputStream inputStream) throws IOException {
        return (DebugProto$ADBCMDProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DebugProto$ADBCMDProto parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DebugProto$ADBCMDProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DebugProto$ADBCMDProto parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DebugProto$ADBCMDProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DebugProto$ADBCMDProto parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DebugProto$ADBCMDProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
