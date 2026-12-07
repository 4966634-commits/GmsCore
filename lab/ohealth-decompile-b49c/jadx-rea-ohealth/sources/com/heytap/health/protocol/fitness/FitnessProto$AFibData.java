package com.heytap.health.protocol.fitness;

import androidx.room.util.TableInfo;
import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.fitness.FitnessProto$AFibItem;
import com.oplus.aiunit.vision.gv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class FitnessProto$AFibData extends GeneratedMessageLite<FitnessProto$AFibData, Builder> implements FitnessProto$AFibDataOrBuilder {
    public static final int DATA_FIELD_NUMBER = 3;
    private static final FitnessProto$AFibData DEFAULT_INSTANCE;
    public static final int INDEX_FIELD_NUMBER = 1;
    private static volatile Parser<FitnessProto$AFibData> PARSER = null;
    public static final int START_TIME_FIELD_NUMBER = 2;
    private Internal.ProtobufList<FitnessProto$AFibItem> data_ = GeneratedMessageLite.emptyProtobufList();
    private int index_;
    private int startTime_;

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProto$AFibData, Builder> implements FitnessProto$AFibDataOrBuilder {
        public Builder addAllData(Iterable<? extends FitnessProto$AFibItem> iterable) {
            copyOnWrite();
            ((FitnessProto$AFibData) this.instance).addAllData(iterable);
            return this;
        }

        public Builder addData(FitnessProto$AFibItem fitnessProto$AFibItem) {
            copyOnWrite();
            ((FitnessProto$AFibData) this.instance).addData(fitnessProto$AFibItem);
            return this;
        }

        public Builder clearData() {
            copyOnWrite();
            ((FitnessProto$AFibData) this.instance).clearData();
            return this;
        }

        public Builder clearIndex() {
            copyOnWrite();
            ((FitnessProto$AFibData) this.instance).clearIndex();
            return this;
        }

        public Builder clearStartTime() {
            copyOnWrite();
            ((FitnessProto$AFibData) this.instance).clearStartTime();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$AFibDataOrBuilder
        public FitnessProto$AFibItem getData(int i) {
            return ((FitnessProto$AFibData) this.instance).getData(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$AFibDataOrBuilder
        public int getDataCount() {
            return ((FitnessProto$AFibData) this.instance).getDataCount();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$AFibDataOrBuilder
        public List<FitnessProto$AFibItem> getDataList() {
            return Collections.unmodifiableList(((FitnessProto$AFibData) this.instance).getDataList());
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$AFibDataOrBuilder
        public int getIndex() {
            return ((FitnessProto$AFibData) this.instance).getIndex();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$AFibDataOrBuilder
        public int getStartTime() {
            return ((FitnessProto$AFibData) this.instance).getStartTime();
        }

        public Builder removeData(int i) {
            copyOnWrite();
            ((FitnessProto$AFibData) this.instance).removeData(i);
            return this;
        }

        public Builder setData(int i, FitnessProto$AFibItem fitnessProto$AFibItem) {
            copyOnWrite();
            ((FitnessProto$AFibData) this.instance).setData(i, fitnessProto$AFibItem);
            return this;
        }

        public Builder setIndex(int i) {
            copyOnWrite();
            ((FitnessProto$AFibData) this.instance).setIndex(i);
            return this;
        }

        public Builder setStartTime(int i) {
            copyOnWrite();
            ((FitnessProto$AFibData) this.instance).setStartTime(i);
            return this;
        }

        private Builder() {
            super(FitnessProto$AFibData.DEFAULT_INSTANCE);
        }

        public Builder addData(int i, FitnessProto$AFibItem fitnessProto$AFibItem) {
            copyOnWrite();
            ((FitnessProto$AFibData) this.instance).addData(i, fitnessProto$AFibItem);
            return this;
        }

        public Builder setData(int i, FitnessProto$AFibItem.Builder builder) {
            copyOnWrite();
            ((FitnessProto$AFibData) this.instance).setData(i, builder.build());
            return this;
        }

        public Builder addData(FitnessProto$AFibItem.Builder builder) {
            copyOnWrite();
            ((FitnessProto$AFibData) this.instance).addData(builder.build());
            return this;
        }

        public Builder addData(int i, FitnessProto$AFibItem.Builder builder) {
            copyOnWrite();
            ((FitnessProto$AFibData) this.instance).addData(i, builder.build());
            return this;
        }
    }

    static {
        FitnessProto$AFibData fitnessProto$AFibData = new FitnessProto$AFibData();
        DEFAULT_INSTANCE = fitnessProto$AFibData;
        GeneratedMessageLite.registerDefaultInstance(FitnessProto$AFibData.class, fitnessProto$AFibData);
    }

    private FitnessProto$AFibData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllData(Iterable<? extends FitnessProto$AFibItem> iterable) {
        ensureDataIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.data_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(FitnessProto$AFibItem fitnessProto$AFibItem) {
        fitnessProto$AFibItem.getClass();
        ensureDataIsMutable();
        this.data_.add(fitnessProto$AFibItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearData() {
        this.data_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIndex() {
        this.index_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStartTime() {
        this.startTime_ = 0;
    }

    private void ensureDataIsMutable() {
        Internal.ProtobufList<FitnessProto$AFibItem> protobufList = this.data_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.data_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static FitnessProto$AFibData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProto$AFibData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$AFibData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$AFibData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProto$AFibData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProto$AFibData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeData(int i) {
        ensureDataIsMutable();
        this.data_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setData(int i, FitnessProto$AFibItem fitnessProto$AFibItem) {
        fitnessProto$AFibItem.getClass();
        ensureDataIsMutable();
        this.data_.set(i, fitnessProto$AFibItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIndex(int i) {
        this.index_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStartTime(int i) {
        this.startTime_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = gv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProto$AFibData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u000b\u0002\u000b\u0003\u001b", new Object[]{TableInfo.Index.DEFAULT_PREFIX, "startTime_", "data_", FitnessProto$AFibItem.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProto$AFibData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProto$AFibData.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProto$AFibDataOrBuilder
    public FitnessProto$AFibItem getData(int i) {
        return this.data_.get(i);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$AFibDataOrBuilder
    public int getDataCount() {
        return this.data_.size();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$AFibDataOrBuilder
    public List<FitnessProto$AFibItem> getDataList() {
        return this.data_;
    }

    public FitnessProto$AFibItemOrBuilder getDataOrBuilder(int i) {
        return this.data_.get(i);
    }

    public List<? extends FitnessProto$AFibItemOrBuilder> getDataOrBuilderList() {
        return this.data_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$AFibDataOrBuilder
    public int getIndex() {
        return this.index_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$AFibDataOrBuilder
    public int getStartTime() {
        return this.startTime_;
    }

    public static Builder newBuilder(FitnessProto$AFibData fitnessProto$AFibData) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProto$AFibData);
    }

    public static FitnessProto$AFibData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$AFibData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$AFibData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$AFibData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProto$AFibData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProto$AFibData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(int i, FitnessProto$AFibItem fitnessProto$AFibItem) {
        fitnessProto$AFibItem.getClass();
        ensureDataIsMutable();
        this.data_.add(i, fitnessProto$AFibItem);
    }

    public static FitnessProto$AFibData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$AFibData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProto$AFibData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProto$AFibData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProto$AFibData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$AFibData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProto$AFibData parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$AFibData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$AFibData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$AFibData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$AFibData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProto$AFibData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProto$AFibData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$AFibData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
