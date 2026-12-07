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
import com.heytap.health.protocol.fitness.FitnessProto$Spo2Content;
import com.oplus.aiunit.vision.gv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class FitnessProto$Spo2NoticeData extends GeneratedMessageLite<FitnessProto$Spo2NoticeData, Builder> implements FitnessProto$Spo2NoticeDataOrBuilder {
    public static final int DATA_FIELD_NUMBER = 2;
    private static final FitnessProto$Spo2NoticeData DEFAULT_INSTANCE;
    public static final int INDEX_FIELD_NUMBER = 1;
    private static volatile Parser<FitnessProto$Spo2NoticeData> PARSER;
    private Internal.ProtobufList<FitnessProto$Spo2Content> data_ = GeneratedMessageLite.emptyProtobufList();
    private int index_;

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProto$Spo2NoticeData, Builder> implements FitnessProto$Spo2NoticeDataOrBuilder {
        public Builder addAllData(Iterable<? extends FitnessProto$Spo2Content> iterable) {
            copyOnWrite();
            ((FitnessProto$Spo2NoticeData) this.instance).addAllData(iterable);
            return this;
        }

        public Builder addData(FitnessProto$Spo2Content fitnessProto$Spo2Content) {
            copyOnWrite();
            ((FitnessProto$Spo2NoticeData) this.instance).addData(fitnessProto$Spo2Content);
            return this;
        }

        public Builder clearData() {
            copyOnWrite();
            ((FitnessProto$Spo2NoticeData) this.instance).clearData();
            return this;
        }

        public Builder clearIndex() {
            copyOnWrite();
            ((FitnessProto$Spo2NoticeData) this.instance).clearIndex();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$Spo2NoticeDataOrBuilder
        public FitnessProto$Spo2Content getData(int i) {
            return ((FitnessProto$Spo2NoticeData) this.instance).getData(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$Spo2NoticeDataOrBuilder
        public int getDataCount() {
            return ((FitnessProto$Spo2NoticeData) this.instance).getDataCount();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$Spo2NoticeDataOrBuilder
        public List<FitnessProto$Spo2Content> getDataList() {
            return Collections.unmodifiableList(((FitnessProto$Spo2NoticeData) this.instance).getDataList());
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$Spo2NoticeDataOrBuilder
        public int getIndex() {
            return ((FitnessProto$Spo2NoticeData) this.instance).getIndex();
        }

        public Builder removeData(int i) {
            copyOnWrite();
            ((FitnessProto$Spo2NoticeData) this.instance).removeData(i);
            return this;
        }

        public Builder setData(int i, FitnessProto$Spo2Content fitnessProto$Spo2Content) {
            copyOnWrite();
            ((FitnessProto$Spo2NoticeData) this.instance).setData(i, fitnessProto$Spo2Content);
            return this;
        }

        public Builder setIndex(int i) {
            copyOnWrite();
            ((FitnessProto$Spo2NoticeData) this.instance).setIndex(i);
            return this;
        }

        private Builder() {
            super(FitnessProto$Spo2NoticeData.DEFAULT_INSTANCE);
        }

        public Builder addData(int i, FitnessProto$Spo2Content fitnessProto$Spo2Content) {
            copyOnWrite();
            ((FitnessProto$Spo2NoticeData) this.instance).addData(i, fitnessProto$Spo2Content);
            return this;
        }

        public Builder setData(int i, FitnessProto$Spo2Content.Builder builder) {
            copyOnWrite();
            ((FitnessProto$Spo2NoticeData) this.instance).setData(i, builder.build());
            return this;
        }

        public Builder addData(FitnessProto$Spo2Content.Builder builder) {
            copyOnWrite();
            ((FitnessProto$Spo2NoticeData) this.instance).addData(builder.build());
            return this;
        }

        public Builder addData(int i, FitnessProto$Spo2Content.Builder builder) {
            copyOnWrite();
            ((FitnessProto$Spo2NoticeData) this.instance).addData(i, builder.build());
            return this;
        }
    }

    static {
        FitnessProto$Spo2NoticeData fitnessProto$Spo2NoticeData = new FitnessProto$Spo2NoticeData();
        DEFAULT_INSTANCE = fitnessProto$Spo2NoticeData;
        GeneratedMessageLite.registerDefaultInstance(FitnessProto$Spo2NoticeData.class, fitnessProto$Spo2NoticeData);
    }

    private FitnessProto$Spo2NoticeData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllData(Iterable<? extends FitnessProto$Spo2Content> iterable) {
        ensureDataIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.data_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(FitnessProto$Spo2Content fitnessProto$Spo2Content) {
        fitnessProto$Spo2Content.getClass();
        ensureDataIsMutable();
        this.data_.add(fitnessProto$Spo2Content);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearData() {
        this.data_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIndex() {
        this.index_ = 0;
    }

    private void ensureDataIsMutable() {
        Internal.ProtobufList<FitnessProto$Spo2Content> protobufList = this.data_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.data_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static FitnessProto$Spo2NoticeData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProto$Spo2NoticeData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$Spo2NoticeData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$Spo2NoticeData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProto$Spo2NoticeData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProto$Spo2NoticeData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeData(int i) {
        ensureDataIsMutable();
        this.data_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setData(int i, FitnessProto$Spo2Content fitnessProto$Spo2Content) {
        fitnessProto$Spo2Content.getClass();
        ensureDataIsMutable();
        this.data_.set(i, fitnessProto$Spo2Content);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIndex(int i) {
        this.index_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = gv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProto$Spo2NoticeData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{TableInfo.Index.DEFAULT_PREFIX, "data_", FitnessProto$Spo2Content.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProto$Spo2NoticeData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProto$Spo2NoticeData.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProto$Spo2NoticeDataOrBuilder
    public FitnessProto$Spo2Content getData(int i) {
        return this.data_.get(i);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$Spo2NoticeDataOrBuilder
    public int getDataCount() {
        return this.data_.size();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$Spo2NoticeDataOrBuilder
    public List<FitnessProto$Spo2Content> getDataList() {
        return this.data_;
    }

    public FitnessProto$Spo2ContentOrBuilder getDataOrBuilder(int i) {
        return this.data_.get(i);
    }

    public List<? extends FitnessProto$Spo2ContentOrBuilder> getDataOrBuilderList() {
        return this.data_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$Spo2NoticeDataOrBuilder
    public int getIndex() {
        return this.index_;
    }

    public static Builder newBuilder(FitnessProto$Spo2NoticeData fitnessProto$Spo2NoticeData) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProto$Spo2NoticeData);
    }

    public static FitnessProto$Spo2NoticeData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$Spo2NoticeData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$Spo2NoticeData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$Spo2NoticeData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProto$Spo2NoticeData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProto$Spo2NoticeData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(int i, FitnessProto$Spo2Content fitnessProto$Spo2Content) {
        fitnessProto$Spo2Content.getClass();
        ensureDataIsMutable();
        this.data_.add(i, fitnessProto$Spo2Content);
    }

    public static FitnessProto$Spo2NoticeData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$Spo2NoticeData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProto$Spo2NoticeData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProto$Spo2NoticeData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProto$Spo2NoticeData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$Spo2NoticeData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProto$Spo2NoticeData parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$Spo2NoticeData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$Spo2NoticeData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$Spo2NoticeData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$Spo2NoticeData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProto$Spo2NoticeData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProto$Spo2NoticeData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$Spo2NoticeData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
