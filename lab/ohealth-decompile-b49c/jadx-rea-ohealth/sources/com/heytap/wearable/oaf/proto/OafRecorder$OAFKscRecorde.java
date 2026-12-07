package com.heytap.wearable.oaf.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.had;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes7.dex */
public final class OafRecorder$OAFKscRecorde extends GeneratedMessageLite<OafRecorder$OAFKscRecorde, Builder> implements OafRecorder$OAFKscRecordeOrBuilder {
    private static final OafRecorder$OAFKscRecorde DEFAULT_INSTANCE;
    public static final int KSCALIAS_FIELD_NUMBER = 3;
    public static final int KSC_FIELD_NUMBER = 4;
    public static final int LOCALDEVICEID_FIELD_NUMBER = 2;
    private static volatile Parser<OafRecorder$OAFKscRecorde> PARSER = null;
    public static final int REMOTEDEVICEID_FIELD_NUMBER = 1;
    private ByteString kscAlias_;
    private ByteString ksc_;
    private ByteString localDeviceId_;
    private ByteString remoteDeviceId_;

    public static final class Builder extends GeneratedMessageLite.Builder<OafRecorder$OAFKscRecorde, Builder> implements OafRecorder$OAFKscRecordeOrBuilder {
        public Builder clearKsc() {
            copyOnWrite();
            ((OafRecorder$OAFKscRecorde) this.instance).clearKsc();
            return this;
        }

        public Builder clearKscAlias() {
            copyOnWrite();
            ((OafRecorder$OAFKscRecorde) this.instance).clearKscAlias();
            return this;
        }

        public Builder clearLocalDeviceId() {
            copyOnWrite();
            ((OafRecorder$OAFKscRecorde) this.instance).clearLocalDeviceId();
            return this;
        }

        public Builder clearRemoteDeviceId() {
            copyOnWrite();
            ((OafRecorder$OAFKscRecorde) this.instance).clearRemoteDeviceId();
            return this;
        }

        @Override // com.heytap.wearable.oaf.proto.OafRecorder$OAFKscRecordeOrBuilder
        public ByteString getKsc() {
            return ((OafRecorder$OAFKscRecorde) this.instance).getKsc();
        }

        @Override // com.heytap.wearable.oaf.proto.OafRecorder$OAFKscRecordeOrBuilder
        public ByteString getKscAlias() {
            return ((OafRecorder$OAFKscRecorde) this.instance).getKscAlias();
        }

        @Override // com.heytap.wearable.oaf.proto.OafRecorder$OAFKscRecordeOrBuilder
        public ByteString getLocalDeviceId() {
            return ((OafRecorder$OAFKscRecorde) this.instance).getLocalDeviceId();
        }

        @Override // com.heytap.wearable.oaf.proto.OafRecorder$OAFKscRecordeOrBuilder
        public ByteString getRemoteDeviceId() {
            return ((OafRecorder$OAFKscRecorde) this.instance).getRemoteDeviceId();
        }

        public Builder setKsc(ByteString byteString) {
            copyOnWrite();
            ((OafRecorder$OAFKscRecorde) this.instance).setKsc(byteString);
            return this;
        }

        public Builder setKscAlias(ByteString byteString) {
            copyOnWrite();
            ((OafRecorder$OAFKscRecorde) this.instance).setKscAlias(byteString);
            return this;
        }

        public Builder setLocalDeviceId(ByteString byteString) {
            copyOnWrite();
            ((OafRecorder$OAFKscRecorde) this.instance).setLocalDeviceId(byteString);
            return this;
        }

        public Builder setRemoteDeviceId(ByteString byteString) {
            copyOnWrite();
            ((OafRecorder$OAFKscRecorde) this.instance).setRemoteDeviceId(byteString);
            return this;
        }

        private Builder() {
            super(OafRecorder$OAFKscRecorde.DEFAULT_INSTANCE);
        }
    }

    static {
        OafRecorder$OAFKscRecorde oafRecorder$OAFKscRecorde = new OafRecorder$OAFKscRecorde();
        DEFAULT_INSTANCE = oafRecorder$OAFKscRecorde;
        GeneratedMessageLite.registerDefaultInstance(OafRecorder$OAFKscRecorde.class, oafRecorder$OAFKscRecorde);
    }

    private OafRecorder$OAFKscRecorde() {
        ByteString byteString = ByteString.EMPTY;
        this.remoteDeviceId_ = byteString;
        this.localDeviceId_ = byteString;
        this.kscAlias_ = byteString;
        this.ksc_ = byteString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearKsc() {
        this.ksc_ = getDefaultInstance().getKsc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearKscAlias() {
        this.kscAlias_ = getDefaultInstance().getKscAlias();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLocalDeviceId() {
        this.localDeviceId_ = getDefaultInstance().getLocalDeviceId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRemoteDeviceId() {
        this.remoteDeviceId_ = getDefaultInstance().getRemoteDeviceId();
    }

    public static OafRecorder$OAFKscRecorde getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static OafRecorder$OAFKscRecorde parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (OafRecorder$OAFKscRecorde) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static OafRecorder$OAFKscRecorde parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (OafRecorder$OAFKscRecorde) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<OafRecorder$OAFKscRecorde> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setKsc(ByteString byteString) {
        byteString.getClass();
        this.ksc_ = byteString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setKscAlias(ByteString byteString) {
        byteString.getClass();
        this.kscAlias_ = byteString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLocalDeviceId(ByteString byteString) {
        byteString.getClass();
        this.localDeviceId_ = byteString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRemoteDeviceId(ByteString byteString) {
        byteString.getClass();
        this.remoteDeviceId_ = byteString;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = had.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new OafRecorder$OAFKscRecorde();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\n\u0002\n\u0003\n\u0004\n", new Object[]{"remoteDeviceId_", "localDeviceId_", "kscAlias_", "ksc_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<OafRecorder$OAFKscRecorde> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (OafRecorder$OAFKscRecorde.class) {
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

    @Override // com.heytap.wearable.oaf.proto.OafRecorder$OAFKscRecordeOrBuilder
    public ByteString getKsc() {
        return this.ksc_;
    }

    @Override // com.heytap.wearable.oaf.proto.OafRecorder$OAFKscRecordeOrBuilder
    public ByteString getKscAlias() {
        return this.kscAlias_;
    }

    @Override // com.heytap.wearable.oaf.proto.OafRecorder$OAFKscRecordeOrBuilder
    public ByteString getLocalDeviceId() {
        return this.localDeviceId_;
    }

    @Override // com.heytap.wearable.oaf.proto.OafRecorder$OAFKscRecordeOrBuilder
    public ByteString getRemoteDeviceId() {
        return this.remoteDeviceId_;
    }

    public static Builder newBuilder(OafRecorder$OAFKscRecorde oafRecorder$OAFKscRecorde) {
        return DEFAULT_INSTANCE.createBuilder(oafRecorder$OAFKscRecorde);
    }

    public static OafRecorder$OAFKscRecorde parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OafRecorder$OAFKscRecorde) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static OafRecorder$OAFKscRecorde parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OafRecorder$OAFKscRecorde) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static OafRecorder$OAFKscRecorde parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (OafRecorder$OAFKscRecorde) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static OafRecorder$OAFKscRecorde parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OafRecorder$OAFKscRecorde) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static OafRecorder$OAFKscRecorde parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (OafRecorder$OAFKscRecorde) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static OafRecorder$OAFKscRecorde parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OafRecorder$OAFKscRecorde) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static OafRecorder$OAFKscRecorde parseFrom(InputStream inputStream) throws IOException {
        return (OafRecorder$OAFKscRecorde) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static OafRecorder$OAFKscRecorde parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OafRecorder$OAFKscRecorde) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static OafRecorder$OAFKscRecorde parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (OafRecorder$OAFKscRecorde) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static OafRecorder$OAFKscRecorde parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OafRecorder$OAFKscRecorde) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
