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
public final class OTAProto$ReqUpdInfo extends GeneratedMessageLite<OTAProto$ReqUpdInfo, Builder> implements OTAProto$ReqUpdInfoOrBuilder {
    public static final int CMDTIMEOUT_FIELD_NUMBER = 4;
    private static final OTAProto$ReqUpdInfo DEFAULT_INSTANCE;
    public static final int HWID_FIELD_NUMBER = 2;
    public static final int ISAUTO_FIELD_NUMBER = 5;
    public static final int MODEL_FIELD_NUMBER = 1;
    private static volatile Parser<OTAProto$ReqUpdInfo> PARSER = null;
    public static final int PKGVERSION_FIELD_NUMBER = 3;
    private int cmdTimeout_;
    private boolean isAuto_;
    private String model_ = "";
    private String hwID_ = "";
    private String pkgVersion_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<OTAProto$ReqUpdInfo, Builder> implements OTAProto$ReqUpdInfoOrBuilder {
        public Builder clearCmdTimeout() {
            copyOnWrite();
            ((OTAProto$ReqUpdInfo) this.instance).clearCmdTimeout();
            return this;
        }

        public Builder clearHwID() {
            copyOnWrite();
            ((OTAProto$ReqUpdInfo) this.instance).clearHwID();
            return this;
        }

        public Builder clearIsAuto() {
            copyOnWrite();
            ((OTAProto$ReqUpdInfo) this.instance).clearIsAuto();
            return this;
        }

        public Builder clearModel() {
            copyOnWrite();
            ((OTAProto$ReqUpdInfo) this.instance).clearModel();
            return this;
        }

        public Builder clearPkgVersion() {
            copyOnWrite();
            ((OTAProto$ReqUpdInfo) this.instance).clearPkgVersion();
            return this;
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$ReqUpdInfoOrBuilder
        public int getCmdTimeout() {
            return ((OTAProto$ReqUpdInfo) this.instance).getCmdTimeout();
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$ReqUpdInfoOrBuilder
        public String getHwID() {
            return ((OTAProto$ReqUpdInfo) this.instance).getHwID();
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$ReqUpdInfoOrBuilder
        public ByteString getHwIDBytes() {
            return ((OTAProto$ReqUpdInfo) this.instance).getHwIDBytes();
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$ReqUpdInfoOrBuilder
        public boolean getIsAuto() {
            return ((OTAProto$ReqUpdInfo) this.instance).getIsAuto();
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$ReqUpdInfoOrBuilder
        public String getModel() {
            return ((OTAProto$ReqUpdInfo) this.instance).getModel();
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$ReqUpdInfoOrBuilder
        public ByteString getModelBytes() {
            return ((OTAProto$ReqUpdInfo) this.instance).getModelBytes();
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$ReqUpdInfoOrBuilder
        public String getPkgVersion() {
            return ((OTAProto$ReqUpdInfo) this.instance).getPkgVersion();
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$ReqUpdInfoOrBuilder
        public ByteString getPkgVersionBytes() {
            return ((OTAProto$ReqUpdInfo) this.instance).getPkgVersionBytes();
        }

        public Builder setCmdTimeout(int i) {
            copyOnWrite();
            ((OTAProto$ReqUpdInfo) this.instance).setCmdTimeout(i);
            return this;
        }

        public Builder setHwID(String str) {
            copyOnWrite();
            ((OTAProto$ReqUpdInfo) this.instance).setHwID(str);
            return this;
        }

        public Builder setHwIDBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((OTAProto$ReqUpdInfo) this.instance).setHwIDBytes(byteString);
            return this;
        }

        public Builder setIsAuto(boolean z) {
            copyOnWrite();
            ((OTAProto$ReqUpdInfo) this.instance).setIsAuto(z);
            return this;
        }

        public Builder setModel(String str) {
            copyOnWrite();
            ((OTAProto$ReqUpdInfo) this.instance).setModel(str);
            return this;
        }

        public Builder setModelBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((OTAProto$ReqUpdInfo) this.instance).setModelBytes(byteString);
            return this;
        }

        public Builder setPkgVersion(String str) {
            copyOnWrite();
            ((OTAProto$ReqUpdInfo) this.instance).setPkgVersion(str);
            return this;
        }

        public Builder setPkgVersionBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((OTAProto$ReqUpdInfo) this.instance).setPkgVersionBytes(byteString);
            return this;
        }

        private Builder() {
            super(OTAProto$ReqUpdInfo.DEFAULT_INSTANCE);
        }
    }

    static {
        OTAProto$ReqUpdInfo oTAProto$ReqUpdInfo = new OTAProto$ReqUpdInfo();
        DEFAULT_INSTANCE = oTAProto$ReqUpdInfo;
        GeneratedMessageLite.registerDefaultInstance(OTAProto$ReqUpdInfo.class, oTAProto$ReqUpdInfo);
    }

    private OTAProto$ReqUpdInfo() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCmdTimeout() {
        this.cmdTimeout_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHwID() {
        this.hwID_ = getDefaultInstance().getHwID();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIsAuto() {
        this.isAuto_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearModel() {
        this.model_ = getDefaultInstance().getModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPkgVersion() {
        this.pkgVersion_ = getDefaultInstance().getPkgVersion();
    }

    public static OTAProto$ReqUpdInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static OTAProto$ReqUpdInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (OTAProto$ReqUpdInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static OTAProto$ReqUpdInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (OTAProto$ReqUpdInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<OTAProto$ReqUpdInfo> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCmdTimeout(int i) {
        this.cmdTimeout_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHwID(String str) {
        str.getClass();
        this.hwID_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHwIDBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.hwID_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIsAuto(boolean z) {
        this.isAuto_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setModel(String str) {
        str.getClass();
        this.model_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setModelBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.model_ = byteString.toStringUtf8();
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
                return new OTAProto$ReqUpdInfo();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004\u000b\u0005\u0007", new Object[]{"model_", "hwID_", "pkgVersion_", "cmdTimeout_", "isAuto_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<OTAProto$ReqUpdInfo> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (OTAProto$ReqUpdInfo.class) {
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

    @Override // heytap.health.device.protocol.ota.OTAProto$ReqUpdInfoOrBuilder
    public int getCmdTimeout() {
        return this.cmdTimeout_;
    }

    @Override // heytap.health.device.protocol.ota.OTAProto$ReqUpdInfoOrBuilder
    public String getHwID() {
        return this.hwID_;
    }

    @Override // heytap.health.device.protocol.ota.OTAProto$ReqUpdInfoOrBuilder
    public ByteString getHwIDBytes() {
        return ByteString.copyFromUtf8(this.hwID_);
    }

    @Override // heytap.health.device.protocol.ota.OTAProto$ReqUpdInfoOrBuilder
    public boolean getIsAuto() {
        return this.isAuto_;
    }

    @Override // heytap.health.device.protocol.ota.OTAProto$ReqUpdInfoOrBuilder
    public String getModel() {
        return this.model_;
    }

    @Override // heytap.health.device.protocol.ota.OTAProto$ReqUpdInfoOrBuilder
    public ByteString getModelBytes() {
        return ByteString.copyFromUtf8(this.model_);
    }

    @Override // heytap.health.device.protocol.ota.OTAProto$ReqUpdInfoOrBuilder
    public String getPkgVersion() {
        return this.pkgVersion_;
    }

    @Override // heytap.health.device.protocol.ota.OTAProto$ReqUpdInfoOrBuilder
    public ByteString getPkgVersionBytes() {
        return ByteString.copyFromUtf8(this.pkgVersion_);
    }

    public static Builder newBuilder(OTAProto$ReqUpdInfo oTAProto$ReqUpdInfo) {
        return DEFAULT_INSTANCE.createBuilder(oTAProto$ReqUpdInfo);
    }

    public static OTAProto$ReqUpdInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OTAProto$ReqUpdInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static OTAProto$ReqUpdInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OTAProto$ReqUpdInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static OTAProto$ReqUpdInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (OTAProto$ReqUpdInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static OTAProto$ReqUpdInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OTAProto$ReqUpdInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static OTAProto$ReqUpdInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (OTAProto$ReqUpdInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static OTAProto$ReqUpdInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OTAProto$ReqUpdInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static OTAProto$ReqUpdInfo parseFrom(InputStream inputStream) throws IOException {
        return (OTAProto$ReqUpdInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static OTAProto$ReqUpdInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OTAProto$ReqUpdInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static OTAProto$ReqUpdInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (OTAProto$ReqUpdInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static OTAProto$ReqUpdInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OTAProto$ReqUpdInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
