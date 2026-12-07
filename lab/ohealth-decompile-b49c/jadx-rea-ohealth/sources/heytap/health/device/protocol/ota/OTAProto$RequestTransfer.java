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
public final class OTAProto$RequestTransfer extends GeneratedMessageLite<OTAProto$RequestTransfer, Builder> implements OTAProto$RequestTransferOrBuilder {
    public static final int CHECKNETWORK_FIELD_NUMBER = 3;
    private static final OTAProto$RequestTransfer DEFAULT_INSTANCE;
    public static final int NEWVERSION_FIELD_NUMBER = 2;
    private static volatile Parser<OTAProto$RequestTransfer> PARSER = null;
    public static final int REQUESTCODE_FIELD_NUMBER = 1;
    private boolean checkNetwork_;
    private String newVersion_ = "";
    private int requestCode_;

    public static final class Builder extends GeneratedMessageLite.Builder<OTAProto$RequestTransfer, Builder> implements OTAProto$RequestTransferOrBuilder {
        public Builder clearCheckNetwork() {
            copyOnWrite();
            ((OTAProto$RequestTransfer) this.instance).clearCheckNetwork();
            return this;
        }

        public Builder clearNewVersion() {
            copyOnWrite();
            ((OTAProto$RequestTransfer) this.instance).clearNewVersion();
            return this;
        }

        public Builder clearRequestCode() {
            copyOnWrite();
            ((OTAProto$RequestTransfer) this.instance).clearRequestCode();
            return this;
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$RequestTransferOrBuilder
        public boolean getCheckNetwork() {
            return ((OTAProto$RequestTransfer) this.instance).getCheckNetwork();
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$RequestTransferOrBuilder
        public String getNewVersion() {
            return ((OTAProto$RequestTransfer) this.instance).getNewVersion();
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$RequestTransferOrBuilder
        public ByteString getNewVersionBytes() {
            return ((OTAProto$RequestTransfer) this.instance).getNewVersionBytes();
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$RequestTransferOrBuilder
        public int getRequestCode() {
            return ((OTAProto$RequestTransfer) this.instance).getRequestCode();
        }

        public Builder setCheckNetwork(boolean z) {
            copyOnWrite();
            ((OTAProto$RequestTransfer) this.instance).setCheckNetwork(z);
            return this;
        }

        public Builder setNewVersion(String str) {
            copyOnWrite();
            ((OTAProto$RequestTransfer) this.instance).setNewVersion(str);
            return this;
        }

        public Builder setNewVersionBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((OTAProto$RequestTransfer) this.instance).setNewVersionBytes(byteString);
            return this;
        }

        public Builder setRequestCode(int i) {
            copyOnWrite();
            ((OTAProto$RequestTransfer) this.instance).setRequestCode(i);
            return this;
        }

        private Builder() {
            super(OTAProto$RequestTransfer.DEFAULT_INSTANCE);
        }
    }

    static {
        OTAProto$RequestTransfer oTAProto$RequestTransfer = new OTAProto$RequestTransfer();
        DEFAULT_INSTANCE = oTAProto$RequestTransfer;
        GeneratedMessageLite.registerDefaultInstance(OTAProto$RequestTransfer.class, oTAProto$RequestTransfer);
    }

    private OTAProto$RequestTransfer() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCheckNetwork() {
        this.checkNetwork_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNewVersion() {
        this.newVersion_ = getDefaultInstance().getNewVersion();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRequestCode() {
        this.requestCode_ = 0;
    }

    public static OTAProto$RequestTransfer getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static OTAProto$RequestTransfer parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (OTAProto$RequestTransfer) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static OTAProto$RequestTransfer parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (OTAProto$RequestTransfer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<OTAProto$RequestTransfer> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCheckNetwork(boolean z) {
        this.checkNetwork_ = z;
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
    public void setRequestCode(int i) {
        this.requestCode_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = f7d.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new OTAProto$RequestTransfer();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002Ȉ\u0003\u0007", new Object[]{"requestCode_", "newVersion_", "checkNetwork_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<OTAProto$RequestTransfer> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (OTAProto$RequestTransfer.class) {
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

    @Override // heytap.health.device.protocol.ota.OTAProto$RequestTransferOrBuilder
    public boolean getCheckNetwork() {
        return this.checkNetwork_;
    }

    @Override // heytap.health.device.protocol.ota.OTAProto$RequestTransferOrBuilder
    public String getNewVersion() {
        return this.newVersion_;
    }

    @Override // heytap.health.device.protocol.ota.OTAProto$RequestTransferOrBuilder
    public ByteString getNewVersionBytes() {
        return ByteString.copyFromUtf8(this.newVersion_);
    }

    @Override // heytap.health.device.protocol.ota.OTAProto$RequestTransferOrBuilder
    public int getRequestCode() {
        return this.requestCode_;
    }

    public static Builder newBuilder(OTAProto$RequestTransfer oTAProto$RequestTransfer) {
        return DEFAULT_INSTANCE.createBuilder(oTAProto$RequestTransfer);
    }

    public static OTAProto$RequestTransfer parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OTAProto$RequestTransfer) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static OTAProto$RequestTransfer parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OTAProto$RequestTransfer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static OTAProto$RequestTransfer parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (OTAProto$RequestTransfer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static OTAProto$RequestTransfer parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OTAProto$RequestTransfer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static OTAProto$RequestTransfer parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (OTAProto$RequestTransfer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static OTAProto$RequestTransfer parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OTAProto$RequestTransfer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static OTAProto$RequestTransfer parseFrom(InputStream inputStream) throws IOException {
        return (OTAProto$RequestTransfer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static OTAProto$RequestTransfer parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OTAProto$RequestTransfer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static OTAProto$RequestTransfer parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (OTAProto$RequestTransfer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static OTAProto$RequestTransfer parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OTAProto$RequestTransfer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
