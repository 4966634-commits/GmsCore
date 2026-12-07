package com.heytap.health.protocol.fitness;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.fitness.FitnessProto$WristTempPhoneCount;
import com.oplus.aiunit.vision.gv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class FitnessProto$WristTempPhoneCounts extends GeneratedMessageLite<FitnessProto$WristTempPhoneCounts, Builder> implements FitnessProto$WristTempPhoneCountsOrBuilder {
    public static final int DATA_FIELD_NUMBER = 1;
    private static final FitnessProto$WristTempPhoneCounts DEFAULT_INSTANCE;
    private static volatile Parser<FitnessProto$WristTempPhoneCounts> PARSER;
    private Internal.ProtobufList<FitnessProto$WristTempPhoneCount> data_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProto$WristTempPhoneCounts, Builder> implements FitnessProto$WristTempPhoneCountsOrBuilder {
        private Builder() {
            super(FitnessProto$WristTempPhoneCounts.DEFAULT_INSTANCE);
        }

        public Builder addAllData(Iterable<? extends FitnessProto$WristTempPhoneCount> iterable) {
            copyOnWrite();
            ((FitnessProto$WristTempPhoneCounts) this.instance).addAllData(iterable);
            return this;
        }

        public Builder addData(int i, FitnessProto$WristTempPhoneCount.Builder builder) {
            copyOnWrite();
            ((FitnessProto$WristTempPhoneCounts) this.instance).addData(i, builder.build());
            return this;
        }

        public Builder clearData() {
            copyOnWrite();
            ((FitnessProto$WristTempPhoneCounts) this.instance).clearData();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$WristTempPhoneCountsOrBuilder
        public FitnessProto$WristTempPhoneCount getData(int i) {
            return ((FitnessProto$WristTempPhoneCounts) this.instance).getData(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$WristTempPhoneCountsOrBuilder
        public int getDataCount() {
            return ((FitnessProto$WristTempPhoneCounts) this.instance).getDataCount();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$WristTempPhoneCountsOrBuilder
        public List<FitnessProto$WristTempPhoneCount> getDataList() {
            return Collections.unmodifiableList(((FitnessProto$WristTempPhoneCounts) this.instance).getDataList());
        }

        public Builder removeData(int i) {
            copyOnWrite();
            ((FitnessProto$WristTempPhoneCounts) this.instance).removeData(i);
            return this;
        }

        public Builder setData(int i, FitnessProto$WristTempPhoneCount.Builder builder) {
            copyOnWrite();
            ((FitnessProto$WristTempPhoneCounts) this.instance).setData(i, builder.build());
            return this;
        }

        public Builder addData(int i, FitnessProto$WristTempPhoneCount fitnessProto$WristTempPhoneCount) {
            copyOnWrite();
            ((FitnessProto$WristTempPhoneCounts) this.instance).addData(i, fitnessProto$WristTempPhoneCount);
            return this;
        }

        public Builder setData(int i, FitnessProto$WristTempPhoneCount fitnessProto$WristTempPhoneCount) {
            copyOnWrite();
            ((FitnessProto$WristTempPhoneCounts) this.instance).setData(i, fitnessProto$WristTempPhoneCount);
            return this;
        }

        public Builder addData(FitnessProto$WristTempPhoneCount.Builder builder) {
            copyOnWrite();
            ((FitnessProto$WristTempPhoneCounts) this.instance).addData(builder.build());
            return this;
        }

        public Builder addData(FitnessProto$WristTempPhoneCount fitnessProto$WristTempPhoneCount) {
            copyOnWrite();
            ((FitnessProto$WristTempPhoneCounts) this.instance).addData(fitnessProto$WristTempPhoneCount);
            return this;
        }
    }

    static {
        FitnessProto$WristTempPhoneCounts fitnessProto$WristTempPhoneCounts = new FitnessProto$WristTempPhoneCounts();
        DEFAULT_INSTANCE = fitnessProto$WristTempPhoneCounts;
        GeneratedMessageLite.registerDefaultInstance(FitnessProto$WristTempPhoneCounts.class, fitnessProto$WristTempPhoneCounts);
    }

    private FitnessProto$WristTempPhoneCounts() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllData(Iterable<? extends FitnessProto$WristTempPhoneCount> iterable) {
        ensureDataIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.data_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(int i, FitnessProto$WristTempPhoneCount fitnessProto$WristTempPhoneCount) {
        fitnessProto$WristTempPhoneCount.getClass();
        ensureDataIsMutable();
        this.data_.add(i, fitnessProto$WristTempPhoneCount);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearData() {
        this.data_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureDataIsMutable() {
        Internal.ProtobufList<FitnessProto$WristTempPhoneCount> protobufList = this.data_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.data_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static FitnessProto$WristTempPhoneCounts getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProto$WristTempPhoneCounts parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$WristTempPhoneCounts) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$WristTempPhoneCounts parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProto$WristTempPhoneCounts) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Parser<FitnessProto$WristTempPhoneCounts> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeData(int i) {
        ensureDataIsMutable();
        this.data_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setData(int i, FitnessProto$WristTempPhoneCount fitnessProto$WristTempPhoneCount) {
        fitnessProto$WristTempPhoneCount.getClass();
        ensureDataIsMutable();
        this.data_.set(i, fitnessProto$WristTempPhoneCount);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = gv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProto$WristTempPhoneCounts();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"data_", FitnessProto$WristTempPhoneCount.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProto$WristTempPhoneCounts> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProto$WristTempPhoneCounts.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProto$WristTempPhoneCountsOrBuilder
    public FitnessProto$WristTempPhoneCount getData(int i) {
        return this.data_.get(i);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$WristTempPhoneCountsOrBuilder
    public int getDataCount() {
        return this.data_.size();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$WristTempPhoneCountsOrBuilder
    public List<FitnessProto$WristTempPhoneCount> getDataList() {
        return this.data_;
    }

    public FitnessProto$WristTempPhoneCountOrBuilder getDataOrBuilder(int i) {
        return this.data_.get(i);
    }

    public List<? extends FitnessProto$WristTempPhoneCountOrBuilder> getDataOrBuilderList() {
        return this.data_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(FitnessProto$WristTempPhoneCount fitnessProto$WristTempPhoneCount) {
        fitnessProto$WristTempPhoneCount.getClass();
        ensureDataIsMutable();
        this.data_.add(fitnessProto$WristTempPhoneCount);
    }

    public static Builder newBuilder(FitnessProto$WristTempPhoneCounts fitnessProto$WristTempPhoneCounts) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProto$WristTempPhoneCounts);
    }

    public static FitnessProto$WristTempPhoneCounts parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$WristTempPhoneCounts) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$WristTempPhoneCounts parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$WristTempPhoneCounts) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProto$WristTempPhoneCounts parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProto$WristTempPhoneCounts) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProto$WristTempPhoneCounts parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$WristTempPhoneCounts) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static FitnessProto$WristTempPhoneCounts parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$WristTempPhoneCounts) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$WristTempPhoneCounts parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$WristTempPhoneCounts) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$WristTempPhoneCounts parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProto$WristTempPhoneCounts) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static FitnessProto$WristTempPhoneCounts parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$WristTempPhoneCounts) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProto$WristTempPhoneCounts parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProto$WristTempPhoneCounts) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProto$WristTempPhoneCounts parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$WristTempPhoneCounts) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }
}
