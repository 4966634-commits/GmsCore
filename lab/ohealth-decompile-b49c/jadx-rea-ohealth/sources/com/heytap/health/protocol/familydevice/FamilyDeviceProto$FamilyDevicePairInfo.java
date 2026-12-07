package com.heytap.health.protocol.familydevice;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.re7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class FamilyDeviceProto$FamilyDevicePairInfo extends GeneratedMessageLite<FamilyDeviceProto$FamilyDevicePairInfo, Builder> implements FamilyDeviceProto$FamilyDevicePairInfoOrBuilder {
    private static final FamilyDeviceProto$FamilyDevicePairInfo DEFAULT_INSTANCE;
    public static final int ID_FIELD_NUMBER = 2;
    private static volatile Parser<FamilyDeviceProto$FamilyDevicePairInfo> PARSER = null;
    public static final int TYPE_FIELD_NUMBER = 1;
    private String id_ = "";
    private int type_;

    public static final class Builder extends GeneratedMessageLite.Builder<FamilyDeviceProto$FamilyDevicePairInfo, Builder> implements FamilyDeviceProto$FamilyDevicePairInfoOrBuilder {
        public Builder clearId() {
            copyOnWrite();
            ((FamilyDeviceProto$FamilyDevicePairInfo) this.instance).clearId();
            return this;
        }

        public Builder clearType() {
            copyOnWrite();
            ((FamilyDeviceProto$FamilyDevicePairInfo) this.instance).clearType();
            return this;
        }

        @Override // com.heytap.health.protocol.familydevice.FamilyDeviceProto$FamilyDevicePairInfoOrBuilder
        public String getId() {
            return ((FamilyDeviceProto$FamilyDevicePairInfo) this.instance).getId();
        }

        @Override // com.heytap.health.protocol.familydevice.FamilyDeviceProto$FamilyDevicePairInfoOrBuilder
        public ByteString getIdBytes() {
            return ((FamilyDeviceProto$FamilyDevicePairInfo) this.instance).getIdBytes();
        }

        @Override // com.heytap.health.protocol.familydevice.FamilyDeviceProto$FamilyDevicePairInfoOrBuilder
        public int getType() {
            return ((FamilyDeviceProto$FamilyDevicePairInfo) this.instance).getType();
        }

        public Builder setId(String str) {
            copyOnWrite();
            ((FamilyDeviceProto$FamilyDevicePairInfo) this.instance).setId(str);
            return this;
        }

        public Builder setIdBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FamilyDeviceProto$FamilyDevicePairInfo) this.instance).setIdBytes(byteString);
            return this;
        }

        public Builder setType(int i) {
            copyOnWrite();
            ((FamilyDeviceProto$FamilyDevicePairInfo) this.instance).setType(i);
            return this;
        }

        private Builder() {
            super(FamilyDeviceProto$FamilyDevicePairInfo.DEFAULT_INSTANCE);
        }
    }

    static {
        FamilyDeviceProto$FamilyDevicePairInfo familyDeviceProto$FamilyDevicePairInfo = new FamilyDeviceProto$FamilyDevicePairInfo();
        DEFAULT_INSTANCE = familyDeviceProto$FamilyDevicePairInfo;
        GeneratedMessageLite.registerDefaultInstance(FamilyDeviceProto$FamilyDevicePairInfo.class, familyDeviceProto$FamilyDevicePairInfo);
    }

    private FamilyDeviceProto$FamilyDevicePairInfo() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearId() {
        this.id_ = getDefaultInstance().getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearType() {
        this.type_ = 0;
    }

    public static FamilyDeviceProto$FamilyDevicePairInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FamilyDeviceProto$FamilyDevicePairInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FamilyDeviceProto$FamilyDevicePairInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FamilyDeviceProto$FamilyDevicePairInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FamilyDeviceProto$FamilyDevicePairInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FamilyDeviceProto$FamilyDevicePairInfo> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setId(String str) {
        str.getClass();
        this.id_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIdBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.id_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setType(int i) {
        this.type_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = re7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FamilyDeviceProto$FamilyDevicePairInfo();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002Ȉ", new Object[]{"type_", "id_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FamilyDeviceProto$FamilyDevicePairInfo> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FamilyDeviceProto$FamilyDevicePairInfo.class) {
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

    @Override // com.heytap.health.protocol.familydevice.FamilyDeviceProto$FamilyDevicePairInfoOrBuilder
    public String getId() {
        return this.id_;
    }

    @Override // com.heytap.health.protocol.familydevice.FamilyDeviceProto$FamilyDevicePairInfoOrBuilder
    public ByteString getIdBytes() {
        return ByteString.copyFromUtf8(this.id_);
    }

    @Override // com.heytap.health.protocol.familydevice.FamilyDeviceProto$FamilyDevicePairInfoOrBuilder
    public int getType() {
        return this.type_;
    }

    public static Builder newBuilder(FamilyDeviceProto$FamilyDevicePairInfo familyDeviceProto$FamilyDevicePairInfo) {
        return DEFAULT_INSTANCE.createBuilder(familyDeviceProto$FamilyDevicePairInfo);
    }

    public static FamilyDeviceProto$FamilyDevicePairInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FamilyDeviceProto$FamilyDevicePairInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FamilyDeviceProto$FamilyDevicePairInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FamilyDeviceProto$FamilyDevicePairInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FamilyDeviceProto$FamilyDevicePairInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FamilyDeviceProto$FamilyDevicePairInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FamilyDeviceProto$FamilyDevicePairInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FamilyDeviceProto$FamilyDevicePairInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FamilyDeviceProto$FamilyDevicePairInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FamilyDeviceProto$FamilyDevicePairInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FamilyDeviceProto$FamilyDevicePairInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FamilyDeviceProto$FamilyDevicePairInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FamilyDeviceProto$FamilyDevicePairInfo parseFrom(InputStream inputStream) throws IOException {
        return (FamilyDeviceProto$FamilyDevicePairInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FamilyDeviceProto$FamilyDevicePairInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FamilyDeviceProto$FamilyDevicePairInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FamilyDeviceProto$FamilyDevicePairInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FamilyDeviceProto$FamilyDevicePairInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FamilyDeviceProto$FamilyDevicePairInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FamilyDeviceProto$FamilyDevicePairInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
