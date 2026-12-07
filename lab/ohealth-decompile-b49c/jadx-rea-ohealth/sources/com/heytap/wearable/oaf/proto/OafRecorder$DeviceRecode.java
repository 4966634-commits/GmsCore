package com.heytap.wearable.oaf.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.wearable.oaf.proto.OafRecorder$NodeRecode;
import com.oplus.aiunit.vision.had;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes7.dex */
public final class OafRecorder$DeviceRecode extends GeneratedMessageLite<OafRecorder$DeviceRecode, Builder> implements OafRecorder$DeviceRecodeOrBuilder {
    private static final OafRecorder$DeviceRecode DEFAULT_INSTANCE;
    public static final int NODERECODE_FIELD_NUMBER = 18;
    private static volatile Parser<OafRecorder$DeviceRecode> PARSER;
    private int bitField0_;
    private OafRecorder$NodeRecode nodeRecode_;

    public static final class Builder extends GeneratedMessageLite.Builder<OafRecorder$DeviceRecode, Builder> implements OafRecorder$DeviceRecodeOrBuilder {
        public Builder clearNodeRecode() {
            copyOnWrite();
            ((OafRecorder$DeviceRecode) this.instance).clearNodeRecode();
            return this;
        }

        @Override // com.heytap.wearable.oaf.proto.OafRecorder$DeviceRecodeOrBuilder
        public OafRecorder$NodeRecode getNodeRecode() {
            return ((OafRecorder$DeviceRecode) this.instance).getNodeRecode();
        }

        @Override // com.heytap.wearable.oaf.proto.OafRecorder$DeviceRecodeOrBuilder
        public boolean hasNodeRecode() {
            return ((OafRecorder$DeviceRecode) this.instance).hasNodeRecode();
        }

        public Builder mergeNodeRecode(OafRecorder$NodeRecode oafRecorder$NodeRecode) {
            copyOnWrite();
            ((OafRecorder$DeviceRecode) this.instance).mergeNodeRecode(oafRecorder$NodeRecode);
            return this;
        }

        public Builder setNodeRecode(OafRecorder$NodeRecode oafRecorder$NodeRecode) {
            copyOnWrite();
            ((OafRecorder$DeviceRecode) this.instance).setNodeRecode(oafRecorder$NodeRecode);
            return this;
        }

        private Builder() {
            super(OafRecorder$DeviceRecode.DEFAULT_INSTANCE);
        }

        public Builder setNodeRecode(OafRecorder$NodeRecode.Builder builder) {
            copyOnWrite();
            ((OafRecorder$DeviceRecode) this.instance).setNodeRecode(builder.build());
            return this;
        }
    }

    static {
        OafRecorder$DeviceRecode oafRecorder$DeviceRecode = new OafRecorder$DeviceRecode();
        DEFAULT_INSTANCE = oafRecorder$DeviceRecode;
        GeneratedMessageLite.registerDefaultInstance(OafRecorder$DeviceRecode.class, oafRecorder$DeviceRecode);
    }

    private OafRecorder$DeviceRecode() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNodeRecode() {
        this.nodeRecode_ = null;
        this.bitField0_ &= -2;
    }

    public static OafRecorder$DeviceRecode getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeNodeRecode(OafRecorder$NodeRecode oafRecorder$NodeRecode) {
        oafRecorder$NodeRecode.getClass();
        OafRecorder$NodeRecode oafRecorder$NodeRecode2 = this.nodeRecode_;
        if (oafRecorder$NodeRecode2 == null || oafRecorder$NodeRecode2 == OafRecorder$NodeRecode.getDefaultInstance()) {
            this.nodeRecode_ = oafRecorder$NodeRecode;
        } else {
            this.nodeRecode_ = OafRecorder$NodeRecode.newBuilder(this.nodeRecode_).mergeFrom((OafRecorder$NodeRecode.Builder) oafRecorder$NodeRecode).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static OafRecorder$DeviceRecode parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (OafRecorder$DeviceRecode) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static OafRecorder$DeviceRecode parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (OafRecorder$DeviceRecode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<OafRecorder$DeviceRecode> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNodeRecode(OafRecorder$NodeRecode oafRecorder$NodeRecode) {
        oafRecorder$NodeRecode.getClass();
        this.nodeRecode_ = oafRecorder$NodeRecode;
        this.bitField0_ |= 1;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = had.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new OafRecorder$DeviceRecode();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0001\u0012\u0012\u0001\u0000\u0000\u0000\u0012ဉ\u0000", new Object[]{"bitField0_", "nodeRecode_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<OafRecorder$DeviceRecode> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (OafRecorder$DeviceRecode.class) {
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

    @Override // com.heytap.wearable.oaf.proto.OafRecorder$DeviceRecodeOrBuilder
    public OafRecorder$NodeRecode getNodeRecode() {
        OafRecorder$NodeRecode oafRecorder$NodeRecode = this.nodeRecode_;
        return oafRecorder$NodeRecode == null ? OafRecorder$NodeRecode.getDefaultInstance() : oafRecorder$NodeRecode;
    }

    @Override // com.heytap.wearable.oaf.proto.OafRecorder$DeviceRecodeOrBuilder
    public boolean hasNodeRecode() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(OafRecorder$DeviceRecode oafRecorder$DeviceRecode) {
        return DEFAULT_INSTANCE.createBuilder(oafRecorder$DeviceRecode);
    }

    public static OafRecorder$DeviceRecode parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OafRecorder$DeviceRecode) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static OafRecorder$DeviceRecode parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OafRecorder$DeviceRecode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static OafRecorder$DeviceRecode parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (OafRecorder$DeviceRecode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static OafRecorder$DeviceRecode parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OafRecorder$DeviceRecode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static OafRecorder$DeviceRecode parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (OafRecorder$DeviceRecode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static OafRecorder$DeviceRecode parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OafRecorder$DeviceRecode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static OafRecorder$DeviceRecode parseFrom(InputStream inputStream) throws IOException {
        return (OafRecorder$DeviceRecode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static OafRecorder$DeviceRecode parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OafRecorder$DeviceRecode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static OafRecorder$DeviceRecode parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (OafRecorder$DeviceRecode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static OafRecorder$DeviceRecode parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OafRecorder$DeviceRecode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
