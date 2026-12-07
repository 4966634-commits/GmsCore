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
public final class OTAProto$QueryResult extends GeneratedMessageLite<OTAProto$QueryResult, Builder> implements OTAProto$QueryResultOrBuilder {
    private static final OTAProto$QueryResult DEFAULT_INSTANCE;
    public static final int NEWVERSION_FIELD_NUMBER = 2;
    private static volatile Parser<OTAProto$QueryResult> PARSER = null;
    public static final int RESULTCODE_FIELD_NUMBER = 1;
    public static final int SIZE_FIELD_NUMBER = 4;
    public static final int SUMMARY_FIELD_NUMBER = 3;
    public static final int URL_FIELD_NUMBER = 5;
    private int resultCode_;
    private String newVersion_ = "";
    private String summary_ = "";
    private String size_ = "";
    private String url_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<OTAProto$QueryResult, Builder> implements OTAProto$QueryResultOrBuilder {
        public Builder clearNewVersion() {
            copyOnWrite();
            ((OTAProto$QueryResult) this.instance).clearNewVersion();
            return this;
        }

        public Builder clearResultCode() {
            copyOnWrite();
            ((OTAProto$QueryResult) this.instance).clearResultCode();
            return this;
        }

        public Builder clearSize() {
            copyOnWrite();
            ((OTAProto$QueryResult) this.instance).clearSize();
            return this;
        }

        public Builder clearSummary() {
            copyOnWrite();
            ((OTAProto$QueryResult) this.instance).clearSummary();
            return this;
        }

        public Builder clearUrl() {
            copyOnWrite();
            ((OTAProto$QueryResult) this.instance).clearUrl();
            return this;
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$QueryResultOrBuilder
        public String getNewVersion() {
            return ((OTAProto$QueryResult) this.instance).getNewVersion();
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$QueryResultOrBuilder
        public ByteString getNewVersionBytes() {
            return ((OTAProto$QueryResult) this.instance).getNewVersionBytes();
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$QueryResultOrBuilder
        public int getResultCode() {
            return ((OTAProto$QueryResult) this.instance).getResultCode();
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$QueryResultOrBuilder
        public String getSize() {
            return ((OTAProto$QueryResult) this.instance).getSize();
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$QueryResultOrBuilder
        public ByteString getSizeBytes() {
            return ((OTAProto$QueryResult) this.instance).getSizeBytes();
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$QueryResultOrBuilder
        public String getSummary() {
            return ((OTAProto$QueryResult) this.instance).getSummary();
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$QueryResultOrBuilder
        public ByteString getSummaryBytes() {
            return ((OTAProto$QueryResult) this.instance).getSummaryBytes();
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$QueryResultOrBuilder
        public String getUrl() {
            return ((OTAProto$QueryResult) this.instance).getUrl();
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$QueryResultOrBuilder
        public ByteString getUrlBytes() {
            return ((OTAProto$QueryResult) this.instance).getUrlBytes();
        }

        public Builder setNewVersion(String str) {
            copyOnWrite();
            ((OTAProto$QueryResult) this.instance).setNewVersion(str);
            return this;
        }

        public Builder setNewVersionBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((OTAProto$QueryResult) this.instance).setNewVersionBytes(byteString);
            return this;
        }

        public Builder setResultCode(int i) {
            copyOnWrite();
            ((OTAProto$QueryResult) this.instance).setResultCode(i);
            return this;
        }

        public Builder setSize(String str) {
            copyOnWrite();
            ((OTAProto$QueryResult) this.instance).setSize(str);
            return this;
        }

        public Builder setSizeBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((OTAProto$QueryResult) this.instance).setSizeBytes(byteString);
            return this;
        }

        public Builder setSummary(String str) {
            copyOnWrite();
            ((OTAProto$QueryResult) this.instance).setSummary(str);
            return this;
        }

        public Builder setSummaryBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((OTAProto$QueryResult) this.instance).setSummaryBytes(byteString);
            return this;
        }

        public Builder setUrl(String str) {
            copyOnWrite();
            ((OTAProto$QueryResult) this.instance).setUrl(str);
            return this;
        }

        public Builder setUrlBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((OTAProto$QueryResult) this.instance).setUrlBytes(byteString);
            return this;
        }

        private Builder() {
            super(OTAProto$QueryResult.DEFAULT_INSTANCE);
        }
    }

    static {
        OTAProto$QueryResult oTAProto$QueryResult = new OTAProto$QueryResult();
        DEFAULT_INSTANCE = oTAProto$QueryResult;
        GeneratedMessageLite.registerDefaultInstance(OTAProto$QueryResult.class, oTAProto$QueryResult);
    }

    private OTAProto$QueryResult() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNewVersion() {
        this.newVersion_ = getDefaultInstance().getNewVersion();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResultCode() {
        this.resultCode_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSize() {
        this.size_ = getDefaultInstance().getSize();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSummary() {
        this.summary_ = getDefaultInstance().getSummary();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUrl() {
        this.url_ = getDefaultInstance().getUrl();
    }

    public static OTAProto$QueryResult getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static OTAProto$QueryResult parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (OTAProto$QueryResult) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static OTAProto$QueryResult parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (OTAProto$QueryResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<OTAProto$QueryResult> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNewVersion(String str) {
        str.getClass();
        this.newVersion_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNewVersionBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.newVersion_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResultCode(int i) {
        this.resultCode_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSize(String str) {
        str.getClass();
        this.size_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSizeBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.size_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSummary(String str) {
        str.getClass();
        this.summary_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSummaryBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.summary_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUrl(String str) {
        str.getClass();
        this.url_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUrlBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.url_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = f7d.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new OTAProto$QueryResult();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001\u000b\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ", new Object[]{"resultCode_", "newVersion_", "summary_", "size_", "url_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<OTAProto$QueryResult> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (OTAProto$QueryResult.class) {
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

    @Override // heytap.health.device.protocol.ota.OTAProto$QueryResultOrBuilder
    public String getNewVersion() {
        return this.newVersion_;
    }

    @Override // heytap.health.device.protocol.ota.OTAProto$QueryResultOrBuilder
    public ByteString getNewVersionBytes() {
        return ByteString.copyFromUtf8(this.newVersion_);
    }

    @Override // heytap.health.device.protocol.ota.OTAProto$QueryResultOrBuilder
    public int getResultCode() {
        return this.resultCode_;
    }

    @Override // heytap.health.device.protocol.ota.OTAProto$QueryResultOrBuilder
    public String getSize() {
        return this.size_;
    }

    @Override // heytap.health.device.protocol.ota.OTAProto$QueryResultOrBuilder
    public ByteString getSizeBytes() {
        return ByteString.copyFromUtf8(this.size_);
    }

    @Override // heytap.health.device.protocol.ota.OTAProto$QueryResultOrBuilder
    public String getSummary() {
        return this.summary_;
    }

    @Override // heytap.health.device.protocol.ota.OTAProto$QueryResultOrBuilder
    public ByteString getSummaryBytes() {
        return ByteString.copyFromUtf8(this.summary_);
    }

    @Override // heytap.health.device.protocol.ota.OTAProto$QueryResultOrBuilder
    public String getUrl() {
        return this.url_;
    }

    @Override // heytap.health.device.protocol.ota.OTAProto$QueryResultOrBuilder
    public ByteString getUrlBytes() {
        return ByteString.copyFromUtf8(this.url_);
    }

    public static Builder newBuilder(OTAProto$QueryResult oTAProto$QueryResult) {
        return DEFAULT_INSTANCE.createBuilder(oTAProto$QueryResult);
    }

    public static OTAProto$QueryResult parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OTAProto$QueryResult) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static OTAProto$QueryResult parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OTAProto$QueryResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static OTAProto$QueryResult parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (OTAProto$QueryResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static OTAProto$QueryResult parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OTAProto$QueryResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static OTAProto$QueryResult parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (OTAProto$QueryResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static OTAProto$QueryResult parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OTAProto$QueryResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static OTAProto$QueryResult parseFrom(InputStream inputStream) throws IOException {
        return (OTAProto$QueryResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static OTAProto$QueryResult parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OTAProto$QueryResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static OTAProto$QueryResult parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (OTAProto$QueryResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static OTAProto$QueryResult parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OTAProto$QueryResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
