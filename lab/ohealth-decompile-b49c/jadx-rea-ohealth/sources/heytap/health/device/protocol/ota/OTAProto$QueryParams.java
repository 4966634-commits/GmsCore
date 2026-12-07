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
public final class OTAProto$QueryParams extends GeneratedMessageLite<OTAProto$QueryParams, Builder> implements OTAProto$QueryParamsOrBuilder {
    private static final OTAProto$QueryParams DEFAULT_INSTANCE;
    public static final int LANGUAGE_FIELD_NUMBER = 1;
    private static volatile Parser<OTAProto$QueryParams> PARSER;
    private String language_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<OTAProto$QueryParams, Builder> implements OTAProto$QueryParamsOrBuilder {
        public Builder clearLanguage() {
            copyOnWrite();
            ((OTAProto$QueryParams) this.instance).clearLanguage();
            return this;
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$QueryParamsOrBuilder
        public String getLanguage() {
            return ((OTAProto$QueryParams) this.instance).getLanguage();
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$QueryParamsOrBuilder
        public ByteString getLanguageBytes() {
            return ((OTAProto$QueryParams) this.instance).getLanguageBytes();
        }

        public Builder setLanguage(String str) {
            copyOnWrite();
            ((OTAProto$QueryParams) this.instance).setLanguage(str);
            return this;
        }

        public Builder setLanguageBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((OTAProto$QueryParams) this.instance).setLanguageBytes(byteString);
            return this;
        }

        private Builder() {
            super(OTAProto$QueryParams.DEFAULT_INSTANCE);
        }
    }

    static {
        OTAProto$QueryParams oTAProto$QueryParams = new OTAProto$QueryParams();
        DEFAULT_INSTANCE = oTAProto$QueryParams;
        GeneratedMessageLite.registerDefaultInstance(OTAProto$QueryParams.class, oTAProto$QueryParams);
    }

    private OTAProto$QueryParams() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLanguage() {
        this.language_ = getDefaultInstance().getLanguage();
    }

    public static OTAProto$QueryParams getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static OTAProto$QueryParams parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (OTAProto$QueryParams) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static OTAProto$QueryParams parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (OTAProto$QueryParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<OTAProto$QueryParams> parser() {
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

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = f7d.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new OTAProto$QueryParams();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"language_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<OTAProto$QueryParams> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (OTAProto$QueryParams.class) {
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

    @Override // heytap.health.device.protocol.ota.OTAProto$QueryParamsOrBuilder
    public String getLanguage() {
        return this.language_;
    }

    @Override // heytap.health.device.protocol.ota.OTAProto$QueryParamsOrBuilder
    public ByteString getLanguageBytes() {
        return ByteString.copyFromUtf8(this.language_);
    }

    public static Builder newBuilder(OTAProto$QueryParams oTAProto$QueryParams) {
        return DEFAULT_INSTANCE.createBuilder(oTAProto$QueryParams);
    }

    public static OTAProto$QueryParams parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OTAProto$QueryParams) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static OTAProto$QueryParams parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OTAProto$QueryParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static OTAProto$QueryParams parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (OTAProto$QueryParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static OTAProto$QueryParams parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OTAProto$QueryParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static OTAProto$QueryParams parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (OTAProto$QueryParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static OTAProto$QueryParams parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OTAProto$QueryParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static OTAProto$QueryParams parseFrom(InputStream inputStream) throws IOException {
        return (OTAProto$QueryParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static OTAProto$QueryParams parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OTAProto$QueryParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static OTAProto$QueryParams parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (OTAProto$QueryParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static OTAProto$QueryParams parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OTAProto$QueryParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
