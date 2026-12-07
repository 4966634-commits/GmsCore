package com.heytap.health.protocol.fitness;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.fitness.FitnessProto$StressResultItem;
import com.oplus.aiunit.vision.gv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class FitnessProto$StressInvestigationData extends GeneratedMessageLite<FitnessProto$StressInvestigationData, Builder> implements FitnessProto$StressInvestigationDataOrBuilder {
    public static final int DATA_FIELD_NUMBER = 2;
    private static final FitnessProto$StressInvestigationData DEFAULT_INSTANCE;
    public static final int EVENT_FIELD_NUMBER = 1;
    private static volatile Parser<FitnessProto$StressInvestigationData> PARSER;
    private Internal.ProtobufList<FitnessProto$StressResultItem> data_ = GeneratedMessageLite.emptyProtobufList();
    private int event_;

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProto$StressInvestigationData, Builder> implements FitnessProto$StressInvestigationDataOrBuilder {
        public Builder addAllData(Iterable<? extends FitnessProto$StressResultItem> iterable) {
            copyOnWrite();
            ((FitnessProto$StressInvestigationData) this.instance).addAllData(iterable);
            return this;
        }

        public Builder addData(FitnessProto$StressResultItem fitnessProto$StressResultItem) {
            copyOnWrite();
            ((FitnessProto$StressInvestigationData) this.instance).addData(fitnessProto$StressResultItem);
            return this;
        }

        public Builder clearData() {
            copyOnWrite();
            ((FitnessProto$StressInvestigationData) this.instance).clearData();
            return this;
        }

        public Builder clearEvent() {
            copyOnWrite();
            ((FitnessProto$StressInvestigationData) this.instance).clearEvent();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$StressInvestigationDataOrBuilder
        public FitnessProto$StressResultItem getData(int i) {
            return ((FitnessProto$StressInvestigationData) this.instance).getData(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$StressInvestigationDataOrBuilder
        public int getDataCount() {
            return ((FitnessProto$StressInvestigationData) this.instance).getDataCount();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$StressInvestigationDataOrBuilder
        public List<FitnessProto$StressResultItem> getDataList() {
            return Collections.unmodifiableList(((FitnessProto$StressInvestigationData) this.instance).getDataList());
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$StressInvestigationDataOrBuilder
        public int getEvent() {
            return ((FitnessProto$StressInvestigationData) this.instance).getEvent();
        }

        public Builder removeData(int i) {
            copyOnWrite();
            ((FitnessProto$StressInvestigationData) this.instance).removeData(i);
            return this;
        }

        public Builder setData(int i, FitnessProto$StressResultItem fitnessProto$StressResultItem) {
            copyOnWrite();
            ((FitnessProto$StressInvestigationData) this.instance).setData(i, fitnessProto$StressResultItem);
            return this;
        }

        public Builder setEvent(int i) {
            copyOnWrite();
            ((FitnessProto$StressInvestigationData) this.instance).setEvent(i);
            return this;
        }

        private Builder() {
            super(FitnessProto$StressInvestigationData.DEFAULT_INSTANCE);
        }

        public Builder addData(int i, FitnessProto$StressResultItem fitnessProto$StressResultItem) {
            copyOnWrite();
            ((FitnessProto$StressInvestigationData) this.instance).addData(i, fitnessProto$StressResultItem);
            return this;
        }

        public Builder setData(int i, FitnessProto$StressResultItem.Builder builder) {
            copyOnWrite();
            ((FitnessProto$StressInvestigationData) this.instance).setData(i, builder.build());
            return this;
        }

        public Builder addData(FitnessProto$StressResultItem.Builder builder) {
            copyOnWrite();
            ((FitnessProto$StressInvestigationData) this.instance).addData(builder.build());
            return this;
        }

        public Builder addData(int i, FitnessProto$StressResultItem.Builder builder) {
            copyOnWrite();
            ((FitnessProto$StressInvestigationData) this.instance).addData(i, builder.build());
            return this;
        }
    }

    static {
        FitnessProto$StressInvestigationData fitnessProto$StressInvestigationData = new FitnessProto$StressInvestigationData();
        DEFAULT_INSTANCE = fitnessProto$StressInvestigationData;
        GeneratedMessageLite.registerDefaultInstance(FitnessProto$StressInvestigationData.class, fitnessProto$StressInvestigationData);
    }

    private FitnessProto$StressInvestigationData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllData(Iterable<? extends FitnessProto$StressResultItem> iterable) {
        ensureDataIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.data_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(FitnessProto$StressResultItem fitnessProto$StressResultItem) {
        fitnessProto$StressResultItem.getClass();
        ensureDataIsMutable();
        this.data_.add(fitnessProto$StressResultItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearData() {
        this.data_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEvent() {
        this.event_ = 0;
    }

    private void ensureDataIsMutable() {
        Internal.ProtobufList<FitnessProto$StressResultItem> protobufList = this.data_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.data_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static FitnessProto$StressInvestigationData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProto$StressInvestigationData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$StressInvestigationData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$StressInvestigationData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProto$StressInvestigationData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProto$StressInvestigationData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeData(int i) {
        ensureDataIsMutable();
        this.data_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setData(int i, FitnessProto$StressResultItem fitnessProto$StressResultItem) {
        fitnessProto$StressResultItem.getClass();
        ensureDataIsMutable();
        this.data_.set(i, fitnessProto$StressResultItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEvent(int i) {
        this.event_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = gv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProto$StressInvestigationData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"event_", "data_", FitnessProto$StressResultItem.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProto$StressInvestigationData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProto$StressInvestigationData.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProto$StressInvestigationDataOrBuilder
    public FitnessProto$StressResultItem getData(int i) {
        return this.data_.get(i);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$StressInvestigationDataOrBuilder
    public int getDataCount() {
        return this.data_.size();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$StressInvestigationDataOrBuilder
    public List<FitnessProto$StressResultItem> getDataList() {
        return this.data_;
    }

    public FitnessProto$StressResultItemOrBuilder getDataOrBuilder(int i) {
        return this.data_.get(i);
    }

    public List<? extends FitnessProto$StressResultItemOrBuilder> getDataOrBuilderList() {
        return this.data_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$StressInvestigationDataOrBuilder
    public int getEvent() {
        return this.event_;
    }

    public static Builder newBuilder(FitnessProto$StressInvestigationData fitnessProto$StressInvestigationData) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProto$StressInvestigationData);
    }

    public static FitnessProto$StressInvestigationData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$StressInvestigationData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$StressInvestigationData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$StressInvestigationData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProto$StressInvestigationData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProto$StressInvestigationData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(int i, FitnessProto$StressResultItem fitnessProto$StressResultItem) {
        fitnessProto$StressResultItem.getClass();
        ensureDataIsMutable();
        this.data_.add(i, fitnessProto$StressResultItem);
    }

    public static FitnessProto$StressInvestigationData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$StressInvestigationData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProto$StressInvestigationData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProto$StressInvestigationData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProto$StressInvestigationData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$StressInvestigationData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProto$StressInvestigationData parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$StressInvestigationData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$StressInvestigationData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$StressInvestigationData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$StressInvestigationData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProto$StressInvestigationData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProto$StressInvestigationData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$StressInvestigationData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
