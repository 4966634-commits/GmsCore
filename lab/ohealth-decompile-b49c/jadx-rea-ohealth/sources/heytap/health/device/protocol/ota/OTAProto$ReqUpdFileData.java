package heytap.health.device.protocol.ota;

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
public final class OTAProto$ReqUpdFileData extends GeneratedMessageLite<OTAProto$ReqUpdFileData, Builder> implements OTAProto$ReqUpdFileDataOrBuilder {
    private static final OTAProto$ReqUpdFileData DEFAULT_INSTANCE;
    public static final int FD_FIELD_NUMBER = 1;
    public static final int FILEDATA_FIELD_NUMBER = 3;
    public static final int FILEOFFSET_FIELD_NUMBER = 2;
    private static volatile Parser<OTAProto$ReqUpdFileData> PARSER;
    private int fd_;
    private ByteString fileData_ = ByteString.EMPTY;
    private int fileOffset_;

    public static final class Builder extends GeneratedMessageLite.Builder<OTAProto$ReqUpdFileData, Builder> implements OTAProto$ReqUpdFileDataOrBuilder {
        public Builder clearFd() {
            copyOnWrite();
            ((OTAProto$ReqUpdFileData) this.instance).clearFd();
            return this;
        }

        public Builder clearFileData() {
            copyOnWrite();
            ((OTAProto$ReqUpdFileData) this.instance).clearFileData();
            return this;
        }

        public Builder clearFileOffset() {
            copyOnWrite();
            ((OTAProto$ReqUpdFileData) this.instance).clearFileOffset();
            return this;
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$ReqUpdFileDataOrBuilder
        public int getFd() {
            return ((OTAProto$ReqUpdFileData) this.instance).getFd();
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$ReqUpdFileDataOrBuilder
        public ByteString getFileData() {
            return ((OTAProto$ReqUpdFileData) this.instance).getFileData();
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$ReqUpdFileDataOrBuilder
        public int getFileOffset() {
            return ((OTAProto$ReqUpdFileData) this.instance).getFileOffset();
        }

        public Builder setFd(int i) {
            copyOnWrite();
            ((OTAProto$ReqUpdFileData) this.instance).setFd(i);
            return this;
        }

        public Builder setFileData(ByteString byteString) {
            copyOnWrite();
            ((OTAProto$ReqUpdFileData) this.instance).setFileData(byteString);
            return this;
        }

        public Builder setFileOffset(int i) {
            copyOnWrite();
            ((OTAProto$ReqUpdFileData) this.instance).setFileOffset(i);
            return this;
        }

        private Builder() {
            super(OTAProto$ReqUpdFileData.DEFAULT_INSTANCE);
        }
    }

    static {
        OTAProto$ReqUpdFileData oTAProto$ReqUpdFileData = new OTAProto$ReqUpdFileData();
        DEFAULT_INSTANCE = oTAProto$ReqUpdFileData;
        GeneratedMessageLite.registerDefaultInstance(OTAProto$ReqUpdFileData.class, oTAProto$ReqUpdFileData);
    }

    private OTAProto$ReqUpdFileData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFd() {
        this.fd_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFileData() {
        this.fileData_ = getDefaultInstance().getFileData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFileOffset() {
        this.fileOffset_ = 0;
    }

    public static OTAProto$ReqUpdFileData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static OTAProto$ReqUpdFileData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (OTAProto$ReqUpdFileData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static OTAProto$ReqUpdFileData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (OTAProto$ReqUpdFileData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<OTAProto$ReqUpdFileData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFd(int i) {
        this.fd_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFileData(ByteString byteString) {
        byteString.getClass();
        this.fileData_ = byteString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFileOffset(int i) {
        this.fileOffset_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = f7d.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new OTAProto$ReqUpdFileData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\u000b\u0003\n", new Object[]{"fd_", "fileOffset_", "fileData_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<OTAProto$ReqUpdFileData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (OTAProto$ReqUpdFileData.class) {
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

    @Override // heytap.health.device.protocol.ota.OTAProto$ReqUpdFileDataOrBuilder
    public int getFd() {
        return this.fd_;
    }

    @Override // heytap.health.device.protocol.ota.OTAProto$ReqUpdFileDataOrBuilder
    public ByteString getFileData() {
        return this.fileData_;
    }

    @Override // heytap.health.device.protocol.ota.OTAProto$ReqUpdFileDataOrBuilder
    public int getFileOffset() {
        return this.fileOffset_;
    }

    public static Builder newBuilder(OTAProto$ReqUpdFileData oTAProto$ReqUpdFileData) {
        return DEFAULT_INSTANCE.createBuilder(oTAProto$ReqUpdFileData);
    }

    public static OTAProto$ReqUpdFileData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OTAProto$ReqUpdFileData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static OTAProto$ReqUpdFileData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OTAProto$ReqUpdFileData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static OTAProto$ReqUpdFileData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (OTAProto$ReqUpdFileData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static OTAProto$ReqUpdFileData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OTAProto$ReqUpdFileData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static OTAProto$ReqUpdFileData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (OTAProto$ReqUpdFileData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static OTAProto$ReqUpdFileData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OTAProto$ReqUpdFileData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static OTAProto$ReqUpdFileData parseFrom(InputStream inputStream) throws IOException {
        return (OTAProto$ReqUpdFileData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static OTAProto$ReqUpdFileData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OTAProto$ReqUpdFileData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static OTAProto$ReqUpdFileData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (OTAProto$ReqUpdFileData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static OTAProto$ReqUpdFileData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OTAProto$ReqUpdFileData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
