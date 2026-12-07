package com.heytap.health.protocol.fitness;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.fitness.FitnessProto$EcgRecord;
import com.oplus.aiunit.vision.gv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class FitnessProto$EcgData extends GeneratedMessageLite<FitnessProto$EcgData, Builder> implements FitnessProto$EcgDataOrBuilder {
    private static final FitnessProto$EcgData DEFAULT_INSTANCE;
    public static final int ECG_IDS_FIELD_NUMBER = 1;
    private static volatile Parser<FitnessProto$EcgData> PARSER = null;
    public static final int RECORD_FIELD_NUMBER = 2;
    private int bitField0_;
    private String ecgIds_ = "";
    private FitnessProto$EcgRecord record_;

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProto$EcgData, Builder> implements FitnessProto$EcgDataOrBuilder {
        public Builder clearEcgIds() {
            copyOnWrite();
            ((FitnessProto$EcgData) this.instance).clearEcgIds();
            return this;
        }

        public Builder clearRecord() {
            copyOnWrite();
            ((FitnessProto$EcgData) this.instance).clearRecord();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgDataOrBuilder
        public String getEcgIds() {
            return ((FitnessProto$EcgData) this.instance).getEcgIds();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgDataOrBuilder
        public ByteString getEcgIdsBytes() {
            return ((FitnessProto$EcgData) this.instance).getEcgIdsBytes();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgDataOrBuilder
        public FitnessProto$EcgRecord getRecord() {
            return ((FitnessProto$EcgData) this.instance).getRecord();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgDataOrBuilder
        public boolean hasRecord() {
            return ((FitnessProto$EcgData) this.instance).hasRecord();
        }

        public Builder mergeRecord(FitnessProto$EcgRecord fitnessProto$EcgRecord) {
            copyOnWrite();
            ((FitnessProto$EcgData) this.instance).mergeRecord(fitnessProto$EcgRecord);
            return this;
        }

        public Builder setEcgIds(String str) {
            copyOnWrite();
            ((FitnessProto$EcgData) this.instance).setEcgIds(str);
            return this;
        }

        public Builder setEcgIdsBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FitnessProto$EcgData) this.instance).setEcgIdsBytes(byteString);
            return this;
        }

        public Builder setRecord(FitnessProto$EcgRecord fitnessProto$EcgRecord) {
            copyOnWrite();
            ((FitnessProto$EcgData) this.instance).setRecord(fitnessProto$EcgRecord);
            return this;
        }

        private Builder() {
            super(FitnessProto$EcgData.DEFAULT_INSTANCE);
        }

        public Builder setRecord(FitnessProto$EcgRecord.Builder builder) {
            copyOnWrite();
            ((FitnessProto$EcgData) this.instance).setRecord(builder.build());
            return this;
        }
    }

    static {
        FitnessProto$EcgData fitnessProto$EcgData = new FitnessProto$EcgData();
        DEFAULT_INSTANCE = fitnessProto$EcgData;
        GeneratedMessageLite.registerDefaultInstance(FitnessProto$EcgData.class, fitnessProto$EcgData);
    }

    private FitnessProto$EcgData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEcgIds() {
        this.ecgIds_ = getDefaultInstance().getEcgIds();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRecord() {
        this.record_ = null;
        this.bitField0_ &= -2;
    }

    public static FitnessProto$EcgData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeRecord(FitnessProto$EcgRecord fitnessProto$EcgRecord) {
        fitnessProto$EcgRecord.getClass();
        FitnessProto$EcgRecord fitnessProto$EcgRecord2 = this.record_;
        if (fitnessProto$EcgRecord2 == null || fitnessProto$EcgRecord2 == FitnessProto$EcgRecord.getDefaultInstance()) {
            this.record_ = fitnessProto$EcgRecord;
        } else {
            this.record_ = FitnessProto$EcgRecord.newBuilder(this.record_).mergeFrom((FitnessProto$EcgRecord.Builder) fitnessProto$EcgRecord).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProto$EcgData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$EcgData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$EcgData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProto$EcgData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProto$EcgData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEcgIds(String str) {
        str.getClass();
        this.ecgIds_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEcgIdsBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.ecgIds_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRecord(FitnessProto$EcgRecord fitnessProto$EcgRecord) {
        fitnessProto$EcgRecord.getClass();
        this.record_ = fitnessProto$EcgRecord;
        this.bitField0_ |= 1;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = gv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProto$EcgData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000", new Object[]{"bitField0_", "ecgIds_", "record_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProto$EcgData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProto$EcgData.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgDataOrBuilder
    public String getEcgIds() {
        return this.ecgIds_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgDataOrBuilder
    public ByteString getEcgIdsBytes() {
        return ByteString.copyFromUtf8(this.ecgIds_);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgDataOrBuilder
    public FitnessProto$EcgRecord getRecord() {
        FitnessProto$EcgRecord fitnessProto$EcgRecord = this.record_;
        return fitnessProto$EcgRecord == null ? FitnessProto$EcgRecord.getDefaultInstance() : fitnessProto$EcgRecord;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$EcgDataOrBuilder
    public boolean hasRecord() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(FitnessProto$EcgData fitnessProto$EcgData) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProto$EcgData);
    }

    public static FitnessProto$EcgData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$EcgData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$EcgData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$EcgData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProto$EcgData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProto$EcgData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FitnessProto$EcgData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$EcgData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProto$EcgData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProto$EcgData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProto$EcgData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$EcgData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProto$EcgData parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$EcgData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$EcgData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$EcgData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$EcgData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProto$EcgData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProto$EcgData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$EcgData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
