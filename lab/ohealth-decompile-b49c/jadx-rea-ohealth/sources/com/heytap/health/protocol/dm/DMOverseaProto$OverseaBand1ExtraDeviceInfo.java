package com.heytap.health.protocol.dm;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.fq4;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class DMOverseaProto$OverseaBand1ExtraDeviceInfo extends GeneratedMessageLite<DMOverseaProto$OverseaBand1ExtraDeviceInfo, Builder> implements DMOverseaProto$OverseaBand1ExtraDeviceInfoOrBuilder {
    public static final int BOARD_ID_FIELD_NUMBER = 19;
    private static final DMOverseaProto$OverseaBand1ExtraDeviceInfo DEFAULT_INSTANCE;
    private static volatile Parser<DMOverseaProto$OverseaBand1ExtraDeviceInfo> PARSER = null;
    public static final int PROJECT_ID_FIELD_NUMBER = 18;
    private String projectId_ = "";
    private String boardId_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<DMOverseaProto$OverseaBand1ExtraDeviceInfo, Builder> implements DMOverseaProto$OverseaBand1ExtraDeviceInfoOrBuilder {
        public Builder clearBoardId() {
            copyOnWrite();
            ((DMOverseaProto$OverseaBand1ExtraDeviceInfo) this.instance).clearBoardId();
            return this;
        }

        public Builder clearProjectId() {
            copyOnWrite();
            ((DMOverseaProto$OverseaBand1ExtraDeviceInfo) this.instance).clearProjectId();
            return this;
        }

        @Override // com.heytap.health.protocol.dm.DMOverseaProto$OverseaBand1ExtraDeviceInfoOrBuilder
        public String getBoardId() {
            return ((DMOverseaProto$OverseaBand1ExtraDeviceInfo) this.instance).getBoardId();
        }

        @Override // com.heytap.health.protocol.dm.DMOverseaProto$OverseaBand1ExtraDeviceInfoOrBuilder
        public ByteString getBoardIdBytes() {
            return ((DMOverseaProto$OverseaBand1ExtraDeviceInfo) this.instance).getBoardIdBytes();
        }

        @Override // com.heytap.health.protocol.dm.DMOverseaProto$OverseaBand1ExtraDeviceInfoOrBuilder
        public String getProjectId() {
            return ((DMOverseaProto$OverseaBand1ExtraDeviceInfo) this.instance).getProjectId();
        }

        @Override // com.heytap.health.protocol.dm.DMOverseaProto$OverseaBand1ExtraDeviceInfoOrBuilder
        public ByteString getProjectIdBytes() {
            return ((DMOverseaProto$OverseaBand1ExtraDeviceInfo) this.instance).getProjectIdBytes();
        }

        public Builder setBoardId(String str) {
            copyOnWrite();
            ((DMOverseaProto$OverseaBand1ExtraDeviceInfo) this.instance).setBoardId(str);
            return this;
        }

        public Builder setBoardIdBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DMOverseaProto$OverseaBand1ExtraDeviceInfo) this.instance).setBoardIdBytes(byteString);
            return this;
        }

        public Builder setProjectId(String str) {
            copyOnWrite();
            ((DMOverseaProto$OverseaBand1ExtraDeviceInfo) this.instance).setProjectId(str);
            return this;
        }

        public Builder setProjectIdBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DMOverseaProto$OverseaBand1ExtraDeviceInfo) this.instance).setProjectIdBytes(byteString);
            return this;
        }

        private Builder() {
            super(DMOverseaProto$OverseaBand1ExtraDeviceInfo.DEFAULT_INSTANCE);
        }
    }

    static {
        DMOverseaProto$OverseaBand1ExtraDeviceInfo dMOverseaProto$OverseaBand1ExtraDeviceInfo = new DMOverseaProto$OverseaBand1ExtraDeviceInfo();
        DEFAULT_INSTANCE = dMOverseaProto$OverseaBand1ExtraDeviceInfo;
        GeneratedMessageLite.registerDefaultInstance(DMOverseaProto$OverseaBand1ExtraDeviceInfo.class, dMOverseaProto$OverseaBand1ExtraDeviceInfo);
    }

    private DMOverseaProto$OverseaBand1ExtraDeviceInfo() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBoardId() {
        this.boardId_ = getDefaultInstance().getBoardId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearProjectId() {
        this.projectId_ = getDefaultInstance().getProjectId();
    }

    public static DMOverseaProto$OverseaBand1ExtraDeviceInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static DMOverseaProto$OverseaBand1ExtraDeviceInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DMOverseaProto$OverseaBand1ExtraDeviceInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMOverseaProto$OverseaBand1ExtraDeviceInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DMOverseaProto$OverseaBand1ExtraDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<DMOverseaProto$OverseaBand1ExtraDeviceInfo> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBoardId(String str) {
        str.getClass();
        this.boardId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBoardIdBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.boardId_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProjectId(String str) {
        str.getClass();
        this.projectId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProjectIdBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.projectId_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = fq4.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new DMOverseaProto$OverseaBand1ExtraDeviceInfo();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0012\u0013\u0002\u0000\u0000\u0000\u0012Ȉ\u0013Ȉ", new Object[]{"projectId_", "boardId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DMOverseaProto$OverseaBand1ExtraDeviceInfo> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DMOverseaProto$OverseaBand1ExtraDeviceInfo.class) {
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

    @Override // com.heytap.health.protocol.dm.DMOverseaProto$OverseaBand1ExtraDeviceInfoOrBuilder
    public String getBoardId() {
        return this.boardId_;
    }

    @Override // com.heytap.health.protocol.dm.DMOverseaProto$OverseaBand1ExtraDeviceInfoOrBuilder
    public ByteString getBoardIdBytes() {
        return ByteString.copyFromUtf8(this.boardId_);
    }

    @Override // com.heytap.health.protocol.dm.DMOverseaProto$OverseaBand1ExtraDeviceInfoOrBuilder
    public String getProjectId() {
        return this.projectId_;
    }

    @Override // com.heytap.health.protocol.dm.DMOverseaProto$OverseaBand1ExtraDeviceInfoOrBuilder
    public ByteString getProjectIdBytes() {
        return ByteString.copyFromUtf8(this.projectId_);
    }

    public static Builder newBuilder(DMOverseaProto$OverseaBand1ExtraDeviceInfo dMOverseaProto$OverseaBand1ExtraDeviceInfo) {
        return DEFAULT_INSTANCE.createBuilder(dMOverseaProto$OverseaBand1ExtraDeviceInfo);
    }

    public static DMOverseaProto$OverseaBand1ExtraDeviceInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMOverseaProto$OverseaBand1ExtraDeviceInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMOverseaProto$OverseaBand1ExtraDeviceInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMOverseaProto$OverseaBand1ExtraDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DMOverseaProto$OverseaBand1ExtraDeviceInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DMOverseaProto$OverseaBand1ExtraDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static DMOverseaProto$OverseaBand1ExtraDeviceInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMOverseaProto$OverseaBand1ExtraDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DMOverseaProto$OverseaBand1ExtraDeviceInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DMOverseaProto$OverseaBand1ExtraDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DMOverseaProto$OverseaBand1ExtraDeviceInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMOverseaProto$OverseaBand1ExtraDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DMOverseaProto$OverseaBand1ExtraDeviceInfo parseFrom(InputStream inputStream) throws IOException {
        return (DMOverseaProto$OverseaBand1ExtraDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMOverseaProto$OverseaBand1ExtraDeviceInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMOverseaProto$OverseaBand1ExtraDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMOverseaProto$OverseaBand1ExtraDeviceInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DMOverseaProto$OverseaBand1ExtraDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DMOverseaProto$OverseaBand1ExtraDeviceInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMOverseaProto$OverseaBand1ExtraDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
