package heytap.health.device.protocol.ota;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.f7d;
import heytap.health.device.protocol.ota.OTAProto$UpdFileInfo;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes12.dex */
public final class OTAProto$RspUpdInfo extends GeneratedMessageLite<OTAProto$RspUpdInfo, Builder> implements OTAProto$RspUpdInfoOrBuilder {
    private static final OTAProto$RspUpdInfo DEFAULT_INSTANCE;
    public static final int DEVICECMDTIMEOUT_FIELD_NUMBER = 6;
    public static final int FILEINFOS_FIELD_NUMBER = 5;
    public static final int FRAMEBUFFERSIZE_FIELD_NUMBER = 3;
    private static volatile Parser<OTAProto$RspUpdInfo> PARSER = null;
    public static final int PERMITTED_FIELD_NUMBER = 1;
    public static final int PKGVERSION_FIELD_NUMBER = 4;
    public static final int PROTOVERSION_FIELD_NUMBER = 2;
    public static final int STATUSTYPE_FIELD_NUMBER = 7;
    private int deviceCmdTimeout_;
    private int frameBufferSize_;
    private boolean permitted_;
    private int protoVersion_;
    private int statusType_;
    private String pkgVersion_ = "";
    private Internal.ProtobufList<OTAProto$UpdFileInfo> fileInfos_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<OTAProto$RspUpdInfo, Builder> implements OTAProto$RspUpdInfoOrBuilder {
        public Builder addAllFileInfos(Iterable<? extends OTAProto$UpdFileInfo> iterable) {
            copyOnWrite();
            ((OTAProto$RspUpdInfo) this.instance).addAllFileInfos(iterable);
            return this;
        }

        public Builder addFileInfos(OTAProto$UpdFileInfo oTAProto$UpdFileInfo) {
            copyOnWrite();
            ((OTAProto$RspUpdInfo) this.instance).addFileInfos(oTAProto$UpdFileInfo);
            return this;
        }

        public Builder clearDeviceCmdTimeout() {
            copyOnWrite();
            ((OTAProto$RspUpdInfo) this.instance).clearDeviceCmdTimeout();
            return this;
        }

        public Builder clearFileInfos() {
            copyOnWrite();
            ((OTAProto$RspUpdInfo) this.instance).clearFileInfos();
            return this;
        }

        public Builder clearFrameBufferSize() {
            copyOnWrite();
            ((OTAProto$RspUpdInfo) this.instance).clearFrameBufferSize();
            return this;
        }

        public Builder clearPermitted() {
            copyOnWrite();
            ((OTAProto$RspUpdInfo) this.instance).clearPermitted();
            return this;
        }

        public Builder clearPkgVersion() {
            copyOnWrite();
            ((OTAProto$RspUpdInfo) this.instance).clearPkgVersion();
            return this;
        }

        public Builder clearProtoVersion() {
            copyOnWrite();
            ((OTAProto$RspUpdInfo) this.instance).clearProtoVersion();
            return this;
        }

        public Builder clearStatusType() {
            copyOnWrite();
            ((OTAProto$RspUpdInfo) this.instance).clearStatusType();
            return this;
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$RspUpdInfoOrBuilder
        public int getDeviceCmdTimeout() {
            return ((OTAProto$RspUpdInfo) this.instance).getDeviceCmdTimeout();
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$RspUpdInfoOrBuilder
        public OTAProto$UpdFileInfo getFileInfos(int i) {
            return ((OTAProto$RspUpdInfo) this.instance).getFileInfos(i);
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$RspUpdInfoOrBuilder
        public int getFileInfosCount() {
            return ((OTAProto$RspUpdInfo) this.instance).getFileInfosCount();
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$RspUpdInfoOrBuilder
        public List<OTAProto$UpdFileInfo> getFileInfosList() {
            return Collections.unmodifiableList(((OTAProto$RspUpdInfo) this.instance).getFileInfosList());
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$RspUpdInfoOrBuilder
        public int getFrameBufferSize() {
            return ((OTAProto$RspUpdInfo) this.instance).getFrameBufferSize();
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$RspUpdInfoOrBuilder
        public boolean getPermitted() {
            return ((OTAProto$RspUpdInfo) this.instance).getPermitted();
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$RspUpdInfoOrBuilder
        public String getPkgVersion() {
            return ((OTAProto$RspUpdInfo) this.instance).getPkgVersion();
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$RspUpdInfoOrBuilder
        public ByteString getPkgVersionBytes() {
            return ((OTAProto$RspUpdInfo) this.instance).getPkgVersionBytes();
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$RspUpdInfoOrBuilder
        public int getProtoVersion() {
            return ((OTAProto$RspUpdInfo) this.instance).getProtoVersion();
        }

        @Override // heytap.health.device.protocol.ota.OTAProto$RspUpdInfoOrBuilder
        public int getStatusType() {
            return ((OTAProto$RspUpdInfo) this.instance).getStatusType();
        }

        public Builder removeFileInfos(int i) {
            copyOnWrite();
            ((OTAProto$RspUpdInfo) this.instance).removeFileInfos(i);
            return this;
        }

        public Builder setDeviceCmdTimeout(int i) {
            copyOnWrite();
            ((OTAProto$RspUpdInfo) this.instance).setDeviceCmdTimeout(i);
            return this;
        }

        public Builder setFileInfos(int i, OTAProto$UpdFileInfo oTAProto$UpdFileInfo) {
            copyOnWrite();
            ((OTAProto$RspUpdInfo) this.instance).setFileInfos(i, oTAProto$UpdFileInfo);
            return this;
        }

        public Builder setFrameBufferSize(int i) {
            copyOnWrite();
            ((OTAProto$RspUpdInfo) this.instance).setFrameBufferSize(i);
            return this;
        }

        public Builder setPermitted(boolean z) {
            copyOnWrite();
            ((OTAProto$RspUpdInfo) this.instance).setPermitted(z);
            return this;
        }

        public Builder setPkgVersion(String str) {
            copyOnWrite();
            ((OTAProto$RspUpdInfo) this.instance).setPkgVersion(str);
            return this;
        }

        public Builder setPkgVersionBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((OTAProto$RspUpdInfo) this.instance).setPkgVersionBytes(byteString);
            return this;
        }

        public Builder setProtoVersion(int i) {
            copyOnWrite();
            ((OTAProto$RspUpdInfo) this.instance).setProtoVersion(i);
            return this;
        }

        public Builder setStatusType(int i) {
            copyOnWrite();
            ((OTAProto$RspUpdInfo) this.instance).setStatusType(i);
            return this;
        }

        private Builder() {
            super(OTAProto$RspUpdInfo.DEFAULT_INSTANCE);
        }

        public Builder addFileInfos(int i, OTAProto$UpdFileInfo oTAProto$UpdFileInfo) {
            copyOnWrite();
            ((OTAProto$RspUpdInfo) this.instance).addFileInfos(i, oTAProto$UpdFileInfo);
            return this;
        }

        public Builder setFileInfos(int i, OTAProto$UpdFileInfo.Builder builder) {
            copyOnWrite();
            ((OTAProto$RspUpdInfo) this.instance).setFileInfos(i, builder.build());
            return this;
        }

        public Builder addFileInfos(OTAProto$UpdFileInfo.Builder builder) {
            copyOnWrite();
            ((OTAProto$RspUpdInfo) this.instance).addFileInfos(builder.build());
            return this;
        }

        public Builder addFileInfos(int i, OTAProto$UpdFileInfo.Builder builder) {
            copyOnWrite();
            ((OTAProto$RspUpdInfo) this.instance).addFileInfos(i, builder.build());
            return this;
        }
    }

    static {
        OTAProto$RspUpdInfo oTAProto$RspUpdInfo = new OTAProto$RspUpdInfo();
        DEFAULT_INSTANCE = oTAProto$RspUpdInfo;
        GeneratedMessageLite.registerDefaultInstance(OTAProto$RspUpdInfo.class, oTAProto$RspUpdInfo);
    }

    private OTAProto$RspUpdInfo() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllFileInfos(Iterable<? extends OTAProto$UpdFileInfo> iterable) {
        ensureFileInfosIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.fileInfos_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addFileInfos(OTAProto$UpdFileInfo oTAProto$UpdFileInfo) {
        oTAProto$UpdFileInfo.getClass();
        ensureFileInfosIsMutable();
        this.fileInfos_.add(oTAProto$UpdFileInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDeviceCmdTimeout() {
        this.deviceCmdTimeout_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFileInfos() {
        this.fileInfos_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFrameBufferSize() {
        this.frameBufferSize_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPermitted() {
        this.permitted_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPkgVersion() {
        this.pkgVersion_ = getDefaultInstance().getPkgVersion();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearProtoVersion() {
        this.protoVersion_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStatusType() {
        this.statusType_ = 0;
    }

    private void ensureFileInfosIsMutable() {
        Internal.ProtobufList<OTAProto$UpdFileInfo> protobufList = this.fileInfos_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.fileInfos_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static OTAProto$RspUpdInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static OTAProto$RspUpdInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (OTAProto$RspUpdInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static OTAProto$RspUpdInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (OTAProto$RspUpdInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<OTAProto$RspUpdInfo> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeFileInfos(int i) {
        ensureFileInfosIsMutable();
        this.fileInfos_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceCmdTimeout(int i) {
        this.deviceCmdTimeout_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFileInfos(int i, OTAProto$UpdFileInfo oTAProto$UpdFileInfo) {
        oTAProto$UpdFileInfo.getClass();
        ensureFileInfosIsMutable();
        this.fileInfos_.set(i, oTAProto$UpdFileInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFrameBufferSize(int i) {
        this.frameBufferSize_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPermitted(boolean z) {
        this.permitted_ = z;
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

    /* JADX INFO: Access modifiers changed from: private */
    public void setProtoVersion(int i) {
        this.protoVersion_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStatusType(int i) {
        this.statusType_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = f7d.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new OTAProto$RspUpdInfo();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0001\u0000\u0001\u0007\u0002\u000b\u0003\u000b\u0004Ȉ\u0005\u001b\u0006\u000b\u0007\u000b", new Object[]{"permitted_", "protoVersion_", "frameBufferSize_", "pkgVersion_", "fileInfos_", OTAProto$UpdFileInfo.class, "deviceCmdTimeout_", "statusType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<OTAProto$RspUpdInfo> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (OTAProto$RspUpdInfo.class) {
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

    @Override // heytap.health.device.protocol.ota.OTAProto$RspUpdInfoOrBuilder
    public int getDeviceCmdTimeout() {
        return this.deviceCmdTimeout_;
    }

    @Override // heytap.health.device.protocol.ota.OTAProto$RspUpdInfoOrBuilder
    public OTAProto$UpdFileInfo getFileInfos(int i) {
        return this.fileInfos_.get(i);
    }

    @Override // heytap.health.device.protocol.ota.OTAProto$RspUpdInfoOrBuilder
    public int getFileInfosCount() {
        return this.fileInfos_.size();
    }

    @Override // heytap.health.device.protocol.ota.OTAProto$RspUpdInfoOrBuilder
    public List<OTAProto$UpdFileInfo> getFileInfosList() {
        return this.fileInfos_;
    }

    public OTAProto$UpdFileInfoOrBuilder getFileInfosOrBuilder(int i) {
        return this.fileInfos_.get(i);
    }

    public List<? extends OTAProto$UpdFileInfoOrBuilder> getFileInfosOrBuilderList() {
        return this.fileInfos_;
    }

    @Override // heytap.health.device.protocol.ota.OTAProto$RspUpdInfoOrBuilder
    public int getFrameBufferSize() {
        return this.frameBufferSize_;
    }

    @Override // heytap.health.device.protocol.ota.OTAProto$RspUpdInfoOrBuilder
    public boolean getPermitted() {
        return this.permitted_;
    }

    @Override // heytap.health.device.protocol.ota.OTAProto$RspUpdInfoOrBuilder
    public String getPkgVersion() {
        return this.pkgVersion_;
    }

    @Override // heytap.health.device.protocol.ota.OTAProto$RspUpdInfoOrBuilder
    public ByteString getPkgVersionBytes() {
        return ByteString.copyFromUtf8(this.pkgVersion_);
    }

    @Override // heytap.health.device.protocol.ota.OTAProto$RspUpdInfoOrBuilder
    public int getProtoVersion() {
        return this.protoVersion_;
    }

    @Override // heytap.health.device.protocol.ota.OTAProto$RspUpdInfoOrBuilder
    public int getStatusType() {
        return this.statusType_;
    }

    public static Builder newBuilder(OTAProto$RspUpdInfo oTAProto$RspUpdInfo) {
        return DEFAULT_INSTANCE.createBuilder(oTAProto$RspUpdInfo);
    }

    public static OTAProto$RspUpdInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OTAProto$RspUpdInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static OTAProto$RspUpdInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OTAProto$RspUpdInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static OTAProto$RspUpdInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (OTAProto$RspUpdInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addFileInfos(int i, OTAProto$UpdFileInfo oTAProto$UpdFileInfo) {
        oTAProto$UpdFileInfo.getClass();
        ensureFileInfosIsMutable();
        this.fileInfos_.add(i, oTAProto$UpdFileInfo);
    }

    public static OTAProto$RspUpdInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OTAProto$RspUpdInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static OTAProto$RspUpdInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (OTAProto$RspUpdInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static OTAProto$RspUpdInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OTAProto$RspUpdInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static OTAProto$RspUpdInfo parseFrom(InputStream inputStream) throws IOException {
        return (OTAProto$RspUpdInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static OTAProto$RspUpdInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OTAProto$RspUpdInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static OTAProto$RspUpdInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (OTAProto$RspUpdInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static OTAProto$RspUpdInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OTAProto$RspUpdInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
