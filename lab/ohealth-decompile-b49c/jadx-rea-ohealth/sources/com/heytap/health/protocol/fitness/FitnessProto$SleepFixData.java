package com.heytap.health.protocol.fitness;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.fitness.FitnessProto$SleepFixItem;
import com.oplus.aiunit.vision.gv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class FitnessProto$SleepFixData extends GeneratedMessageLite<FitnessProto$SleepFixData, Builder> implements FitnessProto$SleepFixDataOrBuilder {
    public static final int DATA_FIELD_NUMBER = 1;
    private static final FitnessProto$SleepFixData DEFAULT_INSTANCE;
    private static volatile Parser<FitnessProto$SleepFixData> PARSER;
    private Internal.ProtobufList<FitnessProto$SleepFixItem> data_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProto$SleepFixData, Builder> implements FitnessProto$SleepFixDataOrBuilder {
        public Builder addAllData(Iterable<? extends FitnessProto$SleepFixItem> iterable) {
            copyOnWrite();
            ((FitnessProto$SleepFixData) this.instance).addAllData(iterable);
            return this;
        }

        public Builder addData(FitnessProto$SleepFixItem fitnessProto$SleepFixItem) {
            copyOnWrite();
            ((FitnessProto$SleepFixData) this.instance).addData(fitnessProto$SleepFixItem);
            return this;
        }

        public Builder clearData() {
            copyOnWrite();
            ((FitnessProto$SleepFixData) this.instance).clearData();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$SleepFixDataOrBuilder
        public FitnessProto$SleepFixItem getData(int i) {
            return ((FitnessProto$SleepFixData) this.instance).getData(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$SleepFixDataOrBuilder
        public int getDataCount() {
            return ((FitnessProto$SleepFixData) this.instance).getDataCount();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$SleepFixDataOrBuilder
        public List<FitnessProto$SleepFixItem> getDataList() {
            return Collections.unmodifiableList(((FitnessProto$SleepFixData) this.instance).getDataList());
        }

        public Builder removeData(int i) {
            copyOnWrite();
            ((FitnessProto$SleepFixData) this.instance).removeData(i);
            return this;
        }

        public Builder setData(int i, FitnessProto$SleepFixItem fitnessProto$SleepFixItem) {
            copyOnWrite();
            ((FitnessProto$SleepFixData) this.instance).setData(i, fitnessProto$SleepFixItem);
            return this;
        }

        private Builder() {
            super(FitnessProto$SleepFixData.DEFAULT_INSTANCE);
        }

        public Builder addData(int i, FitnessProto$SleepFixItem fitnessProto$SleepFixItem) {
            copyOnWrite();
            ((FitnessProto$SleepFixData) this.instance).addData(i, fitnessProto$SleepFixItem);
            return this;
        }

        public Builder setData(int i, FitnessProto$SleepFixItem.Builder builder) {
            copyOnWrite();
            ((FitnessProto$SleepFixData) this.instance).setData(i, builder.build());
            return this;
        }

        public Builder addData(FitnessProto$SleepFixItem.Builder builder) {
            copyOnWrite();
            ((FitnessProto$SleepFixData) this.instance).addData(builder.build());
            return this;
        }

        public Builder addData(int i, FitnessProto$SleepFixItem.Builder builder) {
            copyOnWrite();
            ((FitnessProto$SleepFixData) this.instance).addData(i, builder.build());
            return this;
        }
    }

    static {
        FitnessProto$SleepFixData fitnessProto$SleepFixData = new FitnessProto$SleepFixData();
        DEFAULT_INSTANCE = fitnessProto$SleepFixData;
        GeneratedMessageLite.registerDefaultInstance(FitnessProto$SleepFixData.class, fitnessProto$SleepFixData);
    }

    private FitnessProto$SleepFixData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllData(Iterable<? extends FitnessProto$SleepFixItem> iterable) {
        ensureDataIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.data_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(FitnessProto$SleepFixItem fitnessProto$SleepFixItem) {
        fitnessProto$SleepFixItem.getClass();
        ensureDataIsMutable();
        this.data_.add(fitnessProto$SleepFixItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearData() {
        this.data_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureDataIsMutable() {
        Internal.ProtobufList<FitnessProto$SleepFixItem> protobufList = this.data_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.data_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static FitnessProto$SleepFixData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProto$SleepFixData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$SleepFixData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$SleepFixData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProto$SleepFixData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProto$SleepFixData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeData(int i) {
        ensureDataIsMutable();
        this.data_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setData(int i, FitnessProto$SleepFixItem fitnessProto$SleepFixItem) {
        fitnessProto$SleepFixItem.getClass();
        ensureDataIsMutable();
        this.data_.set(i, fitnessProto$SleepFixItem);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = gv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProto$SleepFixData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"data_", FitnessProto$SleepFixItem.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProto$SleepFixData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProto$SleepFixData.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProto$SleepFixDataOrBuilder
    public FitnessProto$SleepFixItem getData(int i) {
        return this.data_.get(i);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$SleepFixDataOrBuilder
    public int getDataCount() {
        return this.data_.size();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$SleepFixDataOrBuilder
    public List<FitnessProto$SleepFixItem> getDataList() {
        return this.data_;
    }

    public FitnessProto$SleepFixItemOrBuilder getDataOrBuilder(int i) {
        return this.data_.get(i);
    }

    public List<? extends FitnessProto$SleepFixItemOrBuilder> getDataOrBuilderList() {
        return this.data_;
    }

    public static Builder newBuilder(FitnessProto$SleepFixData fitnessProto$SleepFixData) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProto$SleepFixData);
    }

    public static FitnessProto$SleepFixData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$SleepFixData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$SleepFixData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$SleepFixData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProto$SleepFixData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProto$SleepFixData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(int i, FitnessProto$SleepFixItem fitnessProto$SleepFixItem) {
        fitnessProto$SleepFixItem.getClass();
        ensureDataIsMutable();
        this.data_.add(i, fitnessProto$SleepFixItem);
    }

    public static FitnessProto$SleepFixData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$SleepFixData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProto$SleepFixData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProto$SleepFixData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProto$SleepFixData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$SleepFixData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProto$SleepFixData parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$SleepFixData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$SleepFixData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$SleepFixData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$SleepFixData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProto$SleepFixData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProto$SleepFixData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$SleepFixData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
