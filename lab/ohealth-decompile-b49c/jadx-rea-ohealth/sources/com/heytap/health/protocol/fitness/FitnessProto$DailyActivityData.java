package com.heytap.health.protocol.fitness;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.fitness.FitnessProto$DailyActivityItem;
import com.oplus.aiunit.vision.gv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class FitnessProto$DailyActivityData extends GeneratedMessageLite<FitnessProto$DailyActivityData, Builder> implements FitnessProto$DailyActivityDataOrBuilder {
    public static final int DATA_FIELD_NUMBER = 1;
    private static final FitnessProto$DailyActivityData DEFAULT_INSTANCE;
    private static volatile Parser<FitnessProto$DailyActivityData> PARSER;
    private Internal.ProtobufList<FitnessProto$DailyActivityItem> data_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProto$DailyActivityData, Builder> implements FitnessProto$DailyActivityDataOrBuilder {
        public Builder addAllData(Iterable<? extends FitnessProto$DailyActivityItem> iterable) {
            copyOnWrite();
            ((FitnessProto$DailyActivityData) this.instance).addAllData(iterable);
            return this;
        }

        public Builder addData(FitnessProto$DailyActivityItem fitnessProto$DailyActivityItem) {
            copyOnWrite();
            ((FitnessProto$DailyActivityData) this.instance).addData(fitnessProto$DailyActivityItem);
            return this;
        }

        public Builder clearData() {
            copyOnWrite();
            ((FitnessProto$DailyActivityData) this.instance).clearData();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$DailyActivityDataOrBuilder
        public FitnessProto$DailyActivityItem getData(int i) {
            return ((FitnessProto$DailyActivityData) this.instance).getData(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$DailyActivityDataOrBuilder
        public int getDataCount() {
            return ((FitnessProto$DailyActivityData) this.instance).getDataCount();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$DailyActivityDataOrBuilder
        public List<FitnessProto$DailyActivityItem> getDataList() {
            return Collections.unmodifiableList(((FitnessProto$DailyActivityData) this.instance).getDataList());
        }

        public Builder removeData(int i) {
            copyOnWrite();
            ((FitnessProto$DailyActivityData) this.instance).removeData(i);
            return this;
        }

        public Builder setData(int i, FitnessProto$DailyActivityItem fitnessProto$DailyActivityItem) {
            copyOnWrite();
            ((FitnessProto$DailyActivityData) this.instance).setData(i, fitnessProto$DailyActivityItem);
            return this;
        }

        private Builder() {
            super(FitnessProto$DailyActivityData.DEFAULT_INSTANCE);
        }

        public Builder addData(int i, FitnessProto$DailyActivityItem fitnessProto$DailyActivityItem) {
            copyOnWrite();
            ((FitnessProto$DailyActivityData) this.instance).addData(i, fitnessProto$DailyActivityItem);
            return this;
        }

        public Builder setData(int i, FitnessProto$DailyActivityItem.Builder builder) {
            copyOnWrite();
            ((FitnessProto$DailyActivityData) this.instance).setData(i, builder.build());
            return this;
        }

        public Builder addData(FitnessProto$DailyActivityItem.Builder builder) {
            copyOnWrite();
            ((FitnessProto$DailyActivityData) this.instance).addData(builder.build());
            return this;
        }

        public Builder addData(int i, FitnessProto$DailyActivityItem.Builder builder) {
            copyOnWrite();
            ((FitnessProto$DailyActivityData) this.instance).addData(i, builder.build());
            return this;
        }
    }

    static {
        FitnessProto$DailyActivityData fitnessProto$DailyActivityData = new FitnessProto$DailyActivityData();
        DEFAULT_INSTANCE = fitnessProto$DailyActivityData;
        GeneratedMessageLite.registerDefaultInstance(FitnessProto$DailyActivityData.class, fitnessProto$DailyActivityData);
    }

    private FitnessProto$DailyActivityData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllData(Iterable<? extends FitnessProto$DailyActivityItem> iterable) {
        ensureDataIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.data_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(FitnessProto$DailyActivityItem fitnessProto$DailyActivityItem) {
        fitnessProto$DailyActivityItem.getClass();
        ensureDataIsMutable();
        this.data_.add(fitnessProto$DailyActivityItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearData() {
        this.data_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureDataIsMutable() {
        Internal.ProtobufList<FitnessProto$DailyActivityItem> protobufList = this.data_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.data_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static FitnessProto$DailyActivityData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProto$DailyActivityData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$DailyActivityData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$DailyActivityData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProto$DailyActivityData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProto$DailyActivityData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeData(int i) {
        ensureDataIsMutable();
        this.data_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setData(int i, FitnessProto$DailyActivityItem fitnessProto$DailyActivityItem) {
        fitnessProto$DailyActivityItem.getClass();
        ensureDataIsMutable();
        this.data_.set(i, fitnessProto$DailyActivityItem);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = gv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProto$DailyActivityData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"data_", FitnessProto$DailyActivityItem.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProto$DailyActivityData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProto$DailyActivityData.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProto$DailyActivityDataOrBuilder
    public FitnessProto$DailyActivityItem getData(int i) {
        return this.data_.get(i);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$DailyActivityDataOrBuilder
    public int getDataCount() {
        return this.data_.size();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$DailyActivityDataOrBuilder
    public List<FitnessProto$DailyActivityItem> getDataList() {
        return this.data_;
    }

    public FitnessProto$DailyActivityItemOrBuilder getDataOrBuilder(int i) {
        return this.data_.get(i);
    }

    public List<? extends FitnessProto$DailyActivityItemOrBuilder> getDataOrBuilderList() {
        return this.data_;
    }

    public static Builder newBuilder(FitnessProto$DailyActivityData fitnessProto$DailyActivityData) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProto$DailyActivityData);
    }

    public static FitnessProto$DailyActivityData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$DailyActivityData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$DailyActivityData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$DailyActivityData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProto$DailyActivityData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProto$DailyActivityData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(int i, FitnessProto$DailyActivityItem fitnessProto$DailyActivityItem) {
        fitnessProto$DailyActivityItem.getClass();
        ensureDataIsMutable();
        this.data_.add(i, fitnessProto$DailyActivityItem);
    }

    public static FitnessProto$DailyActivityData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$DailyActivityData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProto$DailyActivityData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProto$DailyActivityData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProto$DailyActivityData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$DailyActivityData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProto$DailyActivityData parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$DailyActivityData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$DailyActivityData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$DailyActivityData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$DailyActivityData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProto$DailyActivityData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProto$DailyActivityData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$DailyActivityData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
