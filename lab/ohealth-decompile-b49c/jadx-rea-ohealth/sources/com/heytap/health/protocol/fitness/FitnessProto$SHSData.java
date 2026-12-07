package com.heytap.health.protocol.fitness;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.gv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class FitnessProto$SHSData extends GeneratedMessageLite<FitnessProto$SHSData, Builder> implements FitnessProto$SHSDataOrBuilder {
    public static final int DATA_FIELD_NUMBER = 2;
    private static final FitnessProto$SHSData DEFAULT_INSTANCE;
    private static volatile Parser<FitnessProto$SHSData> PARSER = null;
    public static final int TYPE_FIELD_NUMBER = 1;
    private String data_ = "";
    private int type_;

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProto$SHSData, Builder> implements FitnessProto$SHSDataOrBuilder {
        public Builder clearData() {
            copyOnWrite();
            ((FitnessProto$SHSData) this.instance).clearData();
            return this;
        }

        public Builder clearType() {
            copyOnWrite();
            ((FitnessProto$SHSData) this.instance).clearType();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$SHSDataOrBuilder
        public String getData() {
            return ((FitnessProto$SHSData) this.instance).getData();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$SHSDataOrBuilder
        public ByteString getDataBytes() {
            return ((FitnessProto$SHSData) this.instance).getDataBytes();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$SHSDataOrBuilder
        public int getType() {
            return ((FitnessProto$SHSData) this.instance).getType();
        }

        public Builder setData(String str) {
            copyOnWrite();
            ((FitnessProto$SHSData) this.instance).setData(str);
            return this;
        }

        public Builder setDataBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FitnessProto$SHSData) this.instance).setDataBytes(byteString);
            return this;
        }

        public Builder setType(int i) {
            copyOnWrite();
            ((FitnessProto$SHSData) this.instance).setType(i);
            return this;
        }

        private Builder() {
            super(FitnessProto$SHSData.DEFAULT_INSTANCE);
        }
    }

    static {
        FitnessProto$SHSData fitnessProto$SHSData = new FitnessProto$SHSData();
        DEFAULT_INSTANCE = fitnessProto$SHSData;
        GeneratedMessageLite.registerDefaultInstance(FitnessProto$SHSData.class, fitnessProto$SHSData);
    }

    private FitnessProto$SHSData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearData() {
        this.data_ = getDefaultInstance().getData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearType() {
        this.type_ = 0;
    }

    public static FitnessProto$SHSData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProto$SHSData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$SHSData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$SHSData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProto$SHSData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProto$SHSData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setData(String str) {
        str.getClass();
        this.data_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDataBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.data_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setType(int i) {
        this.type_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = gv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProto$SHSData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0004\u0002Ȉ", new Object[]{"type_", "data_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProto$SHSData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProto$SHSData.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProto$SHSDataOrBuilder
    public String getData() {
        return this.data_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$SHSDataOrBuilder
    public ByteString getDataBytes() {
        return ByteString.copyFromUtf8(this.data_);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$SHSDataOrBuilder
    public int getType() {
        return this.type_;
    }

    public static Builder newBuilder(FitnessProto$SHSData fitnessProto$SHSData) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProto$SHSData);
    }

    public static FitnessProto$SHSData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$SHSData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$SHSData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$SHSData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProto$SHSData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProto$SHSData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FitnessProto$SHSData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$SHSData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProto$SHSData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProto$SHSData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProto$SHSData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$SHSData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProto$SHSData parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$SHSData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$SHSData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$SHSData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$SHSData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProto$SHSData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProto$SHSData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$SHSData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
