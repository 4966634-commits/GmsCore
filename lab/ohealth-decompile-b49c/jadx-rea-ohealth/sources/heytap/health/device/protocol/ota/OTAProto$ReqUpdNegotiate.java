package heytap.health.device.protocol.ota;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.f7d;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes12.dex */
public final class OTAProto$ReqUpdNegotiate extends GeneratedMessageLite<OTAProto$ReqUpdNegotiate, Builder> implements OTAProto$ReqUpdNegotiateOrBuilder {
    private static final OTAProto$ReqUpdNegotiate DEFAULT_INSTANCE;
    public static final int FD_FIELD_NUMBER = 1;
    private static volatile Parser<OTAProto$ReqUpdNegotiate> PARSER = null;
    public static final int UPDOFFSET_FIELD_NUMBER = 3;
    public static final int UPDTOTALSIZE_FIELD_NUMBER = 4;
    public static final int UPDVERSION_FIELD_NUMBER = 2;
    private int fd_;
    private int updOffset_;
    private int updTotalSize_;
    private String updVersion_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<OTAProto$ReqUpdNegotiate, Builder> implements OTAProto$ReqUpdNegotiateOrBuilder {
        public Builder clearFd() {
            copyOnWrite();
            ((OTAProto$ReqUpdNegotiate) this.instance).clearFd();
            return this;
        }

        public Builder clearUpdOffset() {
            copyOnWrite();
            ((OTAProto$ReqUpdNegotiate) this.instance).clearUpdOffset();
            return this;
        }

        public Builder clearUpdTotalSize() {
            copyOnWrite();
            ((OTAProto$ReqUpdNegotiate) this.instance).clearUpdTotalSize();
            return this;
        }

        public Builder clearUpdVersion() {
            copyOnWrite();
            ((OTAProto$ReqUpdNegotiate) this.instance).clearUpdVersion();
            return this;
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$ReqUpdNegotiateOrBuilder
        public int getFd() {
            return ((OTAProto$ReqUpdNegotiate) this.instance).getFd();
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$ReqUpdNegotiateOrBuilder
        public int getUpdOffset() {
            return ((OTAProto$ReqUpdNegotiate) this.instance).getUpdOffset();
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$ReqUpdNegotiateOrBuilder
        public int getUpdTotalSize() {
            return ((OTAProto$ReqUpdNegotiate) this.instance).getUpdTotalSize();
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$ReqUpdNegotiateOrBuilder
        public String getUpdVersion() {
            return ((OTAProto$ReqUpdNegotiate) this.instance).getUpdVersion();
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$ReqUpdNegotiateOrBuilder
        public ByteString getUpdVersionBytes() {
            return ((OTAProto$ReqUpdNegotiate) this.instance).getUpdVersionBytes();
        }

        public Builder setFd(int i) {
            copyOnWrite();
            ((OTAProto$ReqUpdNegotiate) this.instance).setFd(i);
            return this;
        }

        public Builder setUpdOffset(int i) {
            copyOnWrite();
            ((OTAProto$ReqUpdNegotiate) this.instance).setUpdOffset(i);
            return this;
        }

        public Builder setUpdTotalSize(int i) {
            copyOnWrite();
            ((OTAProto$ReqUpdNegotiate) this.instance).setUpdTotalSize(i);
            return this;
        }

        public Builder setUpdVersion(String str) {
            copyOnWrite();
            ((OTAProto$ReqUpdNegotiate) this.instance).setUpdVersion(str);
            return this;
        }

        public Builder setUpdVersionBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((OTAProto$ReqUpdNegotiate) this.instance).setUpdVersionBytes(byteString);
            return this;
        }

        private Builder() {
            super(OTAProto$ReqUpdNegotiate.DEFAULT_INSTANCE);
        }
    }

    static {
        OTAProto$ReqUpdNegotiate oTAProto$ReqUpdNegotiate = new OTAProto$ReqUpdNegotiate();
        DEFAULT_INSTANCE = oTAProto$ReqUpdNegotiate;
        GeneratedMessageLite.registerDefaultInstance(OTAProto$ReqUpdNegotiate.class, oTAProto$ReqUpdNegotiate);
    }

    private OTAProto$ReqUpdNegotiate() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFd() {
        this.fd_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUpdOffset() {
        this.updOffset_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUpdTotalSize() {
        this.updTotalSize_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUpdVersion() {
        this.updVersion_ = getDefaultInstance().getUpdVersion();
    }

    public static OTAProto$ReqUpdNegotiate getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static OTAProto$ReqUpdNegotiate parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (OTAProto$ReqUpdNegotiate) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static OTAProto$ReqUpdNegotiate parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (OTAProto$ReqUpdNegotiate) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<OTAProto$ReqUpdNegotiate> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFd(int i) {
        this.fd_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUpdOffset(int i) {
        this.updOffset_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUpdTotalSize(int i) {
        this.updTotalSize_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUpdVersion(String str) {
        str.getClass();
        this.updVersion_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUpdVersionBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.updVersion_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = f7d.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new OTAProto$ReqUpdNegotiate();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u000b\u0002Ȉ\u0003\u000b\u0004\u000b", new Object[]{"fd_", "updVersion_", "updOffset_", "updTotalSize_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<OTAProto$ReqUpdNegotiate> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (OTAProto$ReqUpdNegotiate.class) {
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

    @Override // heytap.health.device.protocol.ota.OTAProto$ReqUpdNegotiateOrBuilder
    public int getFd() {
        return this.fd_;
    }

    @Override // heytap.health.device.protocol.ota.OTAProto$ReqUpdNegotiateOrBuilder
    public int getUpdOffset() {
        return this.updOffset_;
    }

    @Override // heytap.health.device.protocol.ota.OTAProto$ReqUpdNegotiateOrBuilder
    public int getUpdTotalSize() {
        return this.updTotalSize_;
    }

    @Override // heytap.health.device.protocol.ota.OTAProto$ReqUpdNegotiateOrBuilder
    public String getUpdVersion() {
        return this.updVersion_;
    }

    @Override // heytap.health.device.protocol.ota.OTAProto$ReqUpdNegotiateOrBuilder
    public ByteString getUpdVersionBytes() {
        return ByteString.copyFromUtf8(this.updVersion_);
    }

    public static Builder newBuilder(OTAProto$ReqUpdNegotiate oTAProto$ReqUpdNegotiate) {
        return DEFAULT_INSTANCE.createBuilder(oTAProto$ReqUpdNegotiate);
    }

    public static OTAProto$ReqUpdNegotiate parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OTAProto$ReqUpdNegotiate) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static OTAProto$ReqUpdNegotiate parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OTAProto$ReqUpdNegotiate) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static OTAProto$ReqUpdNegotiate parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (OTAProto$ReqUpdNegotiate) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static OTAProto$ReqUpdNegotiate parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OTAProto$ReqUpdNegotiate) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static OTAProto$ReqUpdNegotiate parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (OTAProto$ReqUpdNegotiate) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static OTAProto$ReqUpdNegotiate parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OTAProto$ReqUpdNegotiate) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static OTAProto$ReqUpdNegotiate parseFrom(InputStream inputStream) throws IOException {
        return (OTAProto$ReqUpdNegotiate) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static OTAProto$ReqUpdNegotiate parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OTAProto$ReqUpdNegotiate) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static OTAProto$ReqUpdNegotiate parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (OTAProto$ReqUpdNegotiate) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static OTAProto$ReqUpdNegotiate parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OTAProto$ReqUpdNegotiate) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
