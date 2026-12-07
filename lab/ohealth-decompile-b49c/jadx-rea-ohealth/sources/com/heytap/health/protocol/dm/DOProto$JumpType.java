package com.heytap.health.protocol.dm;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.rq4;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class DOProto$JumpType extends GeneratedMessageLite<DOProto$JumpType, Builder> implements DOProto$JumpTypeOrBuilder {
    private static final DOProto$JumpType DEFAULT_INSTANCE;
    private static volatile Parser<DOProto$JumpType> PARSER = null;
    public static final int TYPE_FIELD_NUMBER = 1;
    private int type_;

    public static final class Builder extends GeneratedMessageLite.Builder<DOProto$JumpType, Builder> implements DOProto$JumpTypeOrBuilder {
        public Builder clearType() {
            copyOnWrite();
            ((DOProto$JumpType) this.instance).clearType();
            return this;
        }

        @Override // com.heytap.health.protocol.dm.DOProto$JumpTypeOrBuilder
        public DOProto$OOBE_JUMP_TYPE getType() {
            return ((DOProto$JumpType) this.instance).getType();
        }

        @Override // com.heytap.health.protocol.dm.DOProto$JumpTypeOrBuilder
        public int getTypeValue() {
            return ((DOProto$JumpType) this.instance).getTypeValue();
        }

        public Builder setType(DOProto$OOBE_JUMP_TYPE dOProto$OOBE_JUMP_TYPE) {
            copyOnWrite();
            ((DOProto$JumpType) this.instance).setType(dOProto$OOBE_JUMP_TYPE);
            return this;
        }

        public Builder setTypeValue(int i) {
            copyOnWrite();
            ((DOProto$JumpType) this.instance).setTypeValue(i);
            return this;
        }

        private Builder() {
            super(DOProto$JumpType.DEFAULT_INSTANCE);
        }
    }

    static {
        DOProto$JumpType dOProto$JumpType = new DOProto$JumpType();
        DEFAULT_INSTANCE = dOProto$JumpType;
        GeneratedMessageLite.registerDefaultInstance(DOProto$JumpType.class, dOProto$JumpType);
    }

    private DOProto$JumpType() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearType() {
        this.type_ = 0;
    }

    public static DOProto$JumpType getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static DOProto$JumpType parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DOProto$JumpType) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DOProto$JumpType parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DOProto$JumpType) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<DOProto$JumpType> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setType(DOProto$OOBE_JUMP_TYPE dOProto$OOBE_JUMP_TYPE) {
        this.type_ = dOProto$OOBE_JUMP_TYPE.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTypeValue(int i) {
        this.type_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = rq4.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new DOProto$JumpType();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f", new Object[]{"type_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DOProto$JumpType> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DOProto$JumpType.class) {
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

    @Override // com.heytap.health.protocol.dm.DOProto$JumpTypeOrBuilder
    public DOProto$OOBE_JUMP_TYPE getType() {
        DOProto$OOBE_JUMP_TYPE dOProto$OOBE_JUMP_TYPEForNumber = DOProto$OOBE_JUMP_TYPE.forNumber(this.type_);
        return dOProto$OOBE_JUMP_TYPEForNumber == null ? DOProto$OOBE_JUMP_TYPE.UNRECOGNIZED : dOProto$OOBE_JUMP_TYPEForNumber;
    }

    @Override // com.heytap.health.protocol.dm.DOProto$JumpTypeOrBuilder
    public int getTypeValue() {
        return this.type_;
    }

    public static Builder newBuilder(DOProto$JumpType dOProto$JumpType) {
        return DEFAULT_INSTANCE.createBuilder(dOProto$JumpType);
    }

    public static DOProto$JumpType parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DOProto$JumpType) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DOProto$JumpType parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DOProto$JumpType) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DOProto$JumpType parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DOProto$JumpType) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static DOProto$JumpType parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DOProto$JumpType) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DOProto$JumpType parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DOProto$JumpType) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DOProto$JumpType parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DOProto$JumpType) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DOProto$JumpType parseFrom(InputStream inputStream) throws IOException {
        return (DOProto$JumpType) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DOProto$JumpType parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DOProto$JumpType) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DOProto$JumpType parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DOProto$JumpType) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DOProto$JumpType parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DOProto$JumpType) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
