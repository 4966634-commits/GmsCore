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
public final class OTAProto$ReqUpdFinish extends GeneratedMessageLite<OTAProto$ReqUpdFinish, Builder> implements OTAProto$ReqUpdFinishOrBuilder {
    private static final OTAProto$ReqUpdFinish DEFAULT_INSTANCE;
    private static volatile Parser<OTAProto$ReqUpdFinish> PARSER = null;
    public static final int PKGVERSION_FIELD_NUMBER = 1;
    private String pkgVersion_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<OTAProto$ReqUpdFinish, Builder> implements OTAProto$ReqUpdFinishOrBuilder {
        public Builder clearPkgVersion() {
            copyOnWrite();
            ((OTAProto$ReqUpdFinish) this.instance).clearPkgVersion();
            return this;
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$ReqUpdFinishOrBuilder
        public String getPkgVersion() {
            return ((OTAProto$ReqUpdFinish) this.instance).getPkgVersion();
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$ReqUpdFinishOrBuilder
        public ByteString getPkgVersionBytes() {
            return ((OTAProto$ReqUpdFinish) this.instance).getPkgVersionBytes();
        }

        public Builder setPkgVersion(String str) {
            copyOnWrite();
            ((OTAProto$ReqUpdFinish) this.instance).setPkgVersion(str);
            return this;
        }

        public Builder setPkgVersionBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((OTAProto$ReqUpdFinish) this.instance).setPkgVersionBytes(byteString);
            return this;
        }

        private Builder() {
            super(OTAProto$ReqUpdFinish.DEFAULT_INSTANCE);
        }
    }

    static {
        OTAProto$ReqUpdFinish oTAProto$ReqUpdFinish = new OTAProto$ReqUpdFinish();
        DEFAULT_INSTANCE = oTAProto$ReqUpdFinish;
        GeneratedMessageLite.registerDefaultInstance(OTAProto$ReqUpdFinish.class, oTAProto$ReqUpdFinish);
    }

    private OTAProto$ReqUpdFinish() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPkgVersion() {
        this.pkgVersion_ = getDefaultInstance().getPkgVersion();
    }

    public static OTAProto$ReqUpdFinish getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static OTAProto$ReqUpdFinish parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (OTAProto$ReqUpdFinish) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static OTAProto$ReqUpdFinish parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (OTAProto$ReqUpdFinish) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<OTAProto$ReqUpdFinish> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPkgVersion(String str) {
        str.getClass();
        this.pkgVersion_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPkgVersionBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.pkgVersion_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = f7d.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new OTAProto$ReqUpdFinish();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"pkgVersion_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<OTAProto$ReqUpdFinish> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (OTAProto$ReqUpdFinish.class) {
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

    @Override // heytap.health.device.protocol.ota.OTAProto$ReqUpdFinishOrBuilder
    public String getPkgVersion() {
        return this.pkgVersion_;
    }

    @Override // heytap.health.device.protocol.ota.OTAProto$ReqUpdFinishOrBuilder
    public ByteString getPkgVersionBytes() {
        return ByteString.copyFromUtf8(this.pkgVersion_);
    }

    public static Builder newBuilder(OTAProto$ReqUpdFinish oTAProto$ReqUpdFinish) {
        return DEFAULT_INSTANCE.createBuilder(oTAProto$ReqUpdFinish);
    }

    public static OTAProto$ReqUpdFinish parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OTAProto$ReqUpdFinish) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static OTAProto$ReqUpdFinish parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OTAProto$ReqUpdFinish) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static OTAProto$ReqUpdFinish parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (OTAProto$ReqUpdFinish) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static OTAProto$ReqUpdFinish parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OTAProto$ReqUpdFinish) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static OTAProto$ReqUpdFinish parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (OTAProto$ReqUpdFinish) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static OTAProto$ReqUpdFinish parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OTAProto$ReqUpdFinish) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static OTAProto$ReqUpdFinish parseFrom(InputStream inputStream) throws IOException {
        return (OTAProto$ReqUpdFinish) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static OTAProto$ReqUpdFinish parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OTAProto$ReqUpdFinish) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static OTAProto$ReqUpdFinish parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (OTAProto$ReqUpdFinish) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static OTAProto$ReqUpdFinish parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OTAProto$ReqUpdFinish) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
