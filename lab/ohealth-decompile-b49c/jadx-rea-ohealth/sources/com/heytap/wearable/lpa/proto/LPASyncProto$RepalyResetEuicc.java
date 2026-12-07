package com.heytap.wearable.lpa.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.rpa;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes7.dex */
public final class LPASyncProto$RepalyResetEuicc extends GeneratedMessageLite<LPASyncProto$RepalyResetEuicc, Builder> implements LPASyncProto$RepalyResetEuiccOrBuilder {
    private static final LPASyncProto$RepalyResetEuicc DEFAULT_INSTANCE;
    private static volatile Parser<LPASyncProto$RepalyResetEuicc> PARSER = null;
    public static final int RESULTCODE_FIELD_NUMBER = 1;
    private int resultCode_;

    public static final class Builder extends GeneratedMessageLite.Builder<LPASyncProto$RepalyResetEuicc, Builder> implements LPASyncProto$RepalyResetEuiccOrBuilder {
        public Builder clearResultCode() {
            copyOnWrite();
            ((LPASyncProto$RepalyResetEuicc) this.instance).clearResultCode();
            return this;
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$RepalyResetEuiccOrBuilder
        public int getResultCode() {
            return ((LPASyncProto$RepalyResetEuicc) this.instance).getResultCode();
        }

        public Builder setResultCode(int i) {
            copyOnWrite();
            ((LPASyncProto$RepalyResetEuicc) this.instance).setResultCode(i);
            return this;
        }

        private Builder() {
            super(LPASyncProto$RepalyResetEuicc.DEFAULT_INSTANCE);
        }
    }

    static {
        LPASyncProto$RepalyResetEuicc lPASyncProto$RepalyResetEuicc = new LPASyncProto$RepalyResetEuicc();
        DEFAULT_INSTANCE = lPASyncProto$RepalyResetEuicc;
        GeneratedMessageLite.registerDefaultInstance(LPASyncProto$RepalyResetEuicc.class, lPASyncProto$RepalyResetEuicc);
    }

    private LPASyncProto$RepalyResetEuicc() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResultCode() {
        this.resultCode_ = 0;
    }

    public static LPASyncProto$RepalyResetEuicc getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static LPASyncProto$RepalyResetEuicc parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (LPASyncProto$RepalyResetEuicc) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LPASyncProto$RepalyResetEuicc parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (LPASyncProto$RepalyResetEuicc) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<LPASyncProto$RepalyResetEuicc> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResultCode(int i) {
        this.resultCode_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = rpa.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new LPASyncProto$RepalyResetEuicc();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0004", new Object[]{"resultCode_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<LPASyncProto$RepalyResetEuicc> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (LPASyncProto$RepalyResetEuicc.class) {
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

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$RepalyResetEuiccOrBuilder
    public int getResultCode() {
        return this.resultCode_;
    }

    public static Builder newBuilder(LPASyncProto$RepalyResetEuicc lPASyncProto$RepalyResetEuicc) {
        return DEFAULT_INSTANCE.createBuilder(lPASyncProto$RepalyResetEuicc);
    }

    public static LPASyncProto$RepalyResetEuicc parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LPASyncProto$RepalyResetEuicc) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LPASyncProto$RepalyResetEuicc parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LPASyncProto$RepalyResetEuicc) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static LPASyncProto$RepalyResetEuicc parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (LPASyncProto$RepalyResetEuicc) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static LPASyncProto$RepalyResetEuicc parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LPASyncProto$RepalyResetEuicc) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static LPASyncProto$RepalyResetEuicc parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (LPASyncProto$RepalyResetEuicc) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static LPASyncProto$RepalyResetEuicc parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LPASyncProto$RepalyResetEuicc) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static LPASyncProto$RepalyResetEuicc parseFrom(InputStream inputStream) throws IOException {
        return (LPASyncProto$RepalyResetEuicc) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LPASyncProto$RepalyResetEuicc parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LPASyncProto$RepalyResetEuicc) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LPASyncProto$RepalyResetEuicc parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (LPASyncProto$RepalyResetEuicc) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static LPASyncProto$RepalyResetEuicc parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LPASyncProto$RepalyResetEuicc) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
