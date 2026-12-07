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
import com.heytap.health.protocol.fitness.FitnessProto$ScreenStateItem;
import com.oplus.aiunit.vision.gv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class FitnessProto$ScreenStateData extends GeneratedMessageLite<FitnessProto$ScreenStateData, Builder> implements FitnessProto$ScreenStateDataOrBuilder {
    public static final int DATA_FIELD_NUMBER = 2;
    private static final FitnessProto$ScreenStateData DEFAULT_INSTANCE;
    public static final int INDEX_FIELD_NUMBER = 1;
    private static volatile Parser<FitnessProto$ScreenStateData> PARSER = null;
    public static final int REQUEST_ID_FIELD_NUMBER = 3;
    private int index_;
    private Internal.ProtobufList<FitnessProto$ScreenStateItem> data_ = GeneratedMessageLite.emptyProtobufList();
    private String requestId_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProto$ScreenStateData, Builder> implements FitnessProto$ScreenStateDataOrBuilder {
        public Builder addAllData(Iterable<? extends FitnessProto$ScreenStateItem> iterable) {
            copyOnWrite();
            ((FitnessProto$ScreenStateData) this.instance).addAllData(iterable);
            return this;
        }

        public Builder addData(FitnessProto$ScreenStateItem fitnessProto$ScreenStateItem) {
            copyOnWrite();
            ((FitnessProto$ScreenStateData) this.instance).addData(fitnessProto$ScreenStateItem);
            return this;
        }

        public Builder clearData() {
            copyOnWrite();
            ((FitnessProto$ScreenStateData) this.instance).clearData();
            return this;
        }

        public Builder clearIndex() {
            copyOnWrite();
            ((FitnessProto$ScreenStateData) this.instance).clearIndex();
            return this;
        }

        public Builder clearRequestId() {
            copyOnWrite();
            ((FitnessProto$ScreenStateData) this.instance).clearRequestId();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$ScreenStateDataOrBuilder
        public FitnessProto$ScreenStateItem getData(int i) {
            return ((FitnessProto$ScreenStateData) this.instance).getData(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$ScreenStateDataOrBuilder
        public int getDataCount() {
            return ((FitnessProto$ScreenStateData) this.instance).getDataCount();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$ScreenStateDataOrBuilder
        public List<FitnessProto$ScreenStateItem> getDataList() {
            return Collections.unmodifiableList(((FitnessProto$ScreenStateData) this.instance).getDataList());
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$ScreenStateDataOrBuilder
        public int getIndex() {
            return ((FitnessProto$ScreenStateData) this.instance).getIndex();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$ScreenStateDataOrBuilder
        public String getRequestId() {
            return ((FitnessProto$ScreenStateData) this.instance).getRequestId();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$ScreenStateDataOrBuilder
        public ByteString getRequestIdBytes() {
            return ((FitnessProto$ScreenStateData) this.instance).getRequestIdBytes();
        }

        public Builder removeData(int i) {
            copyOnWrite();
            ((FitnessProto$ScreenStateData) this.instance).removeData(i);
            return this;
        }

        public Builder setData(int i, FitnessProto$ScreenStateItem fitnessProto$ScreenStateItem) {
            copyOnWrite();
            ((FitnessProto$ScreenStateData) this.instance).setData(i, fitnessProto$ScreenStateItem);
            return this;
        }

        public Builder setIndex(int i) {
            copyOnWrite();
            ((FitnessProto$ScreenStateData) this.instance).setIndex(i);
            return this;
        }

        public Builder setRequestId(String str) {
            copyOnWrite();
            ((FitnessProto$ScreenStateData) this.instance).setRequestId(str);
            return this;
        }

        public Builder setRequestIdBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FitnessProto$ScreenStateData) this.instance).setRequestIdBytes(byteString);
            return this;
        }

        private Builder() {
            super(FitnessProto$ScreenStateData.DEFAULT_INSTANCE);
        }

        public Builder addData(int i, FitnessProto$ScreenStateItem fitnessProto$ScreenStateItem) {
            copyOnWrite();
            ((FitnessProto$ScreenStateData) this.instance).addData(i, fitnessProto$ScreenStateItem);
            return this;
        }

        public Builder setData(int i, FitnessProto$ScreenStateItem.Builder builder) {
            copyOnWrite();
            ((FitnessProto$ScreenStateData) this.instance).setData(i, builder.build());
            return this;
        }

        public Builder addData(FitnessProto$ScreenStateItem.Builder builder) {
            copyOnWrite();
            ((FitnessProto$ScreenStateData) this.instance).addData(builder.build());
            return this;
        }

        public Builder addData(int i, FitnessProto$ScreenStateItem.Builder builder) {
            copyOnWrite();
            ((FitnessProto$ScreenStateData) this.instance).addData(i, builder.build());
            return this;
        }
    }

    static {
        FitnessProto$ScreenStateData fitnessProto$ScreenStateData = new FitnessProto$ScreenStateData();
        DEFAULT_INSTANCE = fitnessProto$ScreenStateData;
        GeneratedMessageLite.registerDefaultInstance(FitnessProto$ScreenStateData.class, fitnessProto$ScreenStateData);
    }

    private FitnessProto$ScreenStateData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllData(Iterable<? extends FitnessProto$ScreenStateItem> iterable) {
        ensureDataIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.data_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(FitnessProto$ScreenStateItem fitnessProto$ScreenStateItem) {
        fitnessProto$ScreenStateItem.getClass();
        ensureDataIsMutable();
        this.data_.add(fitnessProto$ScreenStateItem);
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
    public void clearRequestId() {
        this.requestId_ = getDefaultInstance().getRequestId();
    }

    private void ensureDataIsMutable() {
        Internal.ProtobufList<FitnessProto$ScreenStateItem> protobufList = this.data_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.data_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static FitnessProto$ScreenStateData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProto$ScreenStateData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$ScreenStateData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$ScreenStateData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProto$ScreenStateData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProto$ScreenStateData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeData(int i) {
        ensureDataIsMutable();
        this.data_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setData(int i, FitnessProto$ScreenStateItem fitnessProto$ScreenStateItem) {
        fitnessProto$ScreenStateItem.getClass();
        ensureDataIsMutable();
        this.data_.set(i, fitnessProto$ScreenStateItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIndex(int i) {
        this.index_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRequestId(String str) {
        str.getClass();
        this.requestId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRequestIdBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.requestId_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = gv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProto$ScreenStateData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u000b\u0002\u001b\u0003Ȉ", new Object[]{TableInfo.Index.DEFAULT_PREFIX, "data_", FitnessProto$ScreenStateItem.class, "requestId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProto$ScreenStateData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProto$ScreenStateData.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProto$ScreenStateDataOrBuilder
    public FitnessProto$ScreenStateItem getData(int i) {
        return this.data_.get(i);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$ScreenStateDataOrBuilder
    public int getDataCount() {
        return this.data_.size();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$ScreenStateDataOrBuilder
    public List<FitnessProto$ScreenStateItem> getDataList() {
        return this.data_;
    }

    public FitnessProto$ScreenStateItemOrBuilder getDataOrBuilder(int i) {
        return this.data_.get(i);
    }

    public List<? extends FitnessProto$ScreenStateItemOrBuilder> getDataOrBuilderList() {
        return this.data_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$ScreenStateDataOrBuilder
    public int getIndex() {
        return this.index_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$ScreenStateDataOrBuilder
    public String getRequestId() {
        return this.requestId_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$ScreenStateDataOrBuilder
    public ByteString getRequestIdBytes() {
        return ByteString.copyFromUtf8(this.requestId_);
    }

    public static Builder newBuilder(FitnessProto$ScreenStateData fitnessProto$ScreenStateData) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProto$ScreenStateData);
    }

    public static FitnessProto$ScreenStateData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$ScreenStateData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$ScreenStateData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$ScreenStateData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProto$ScreenStateData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProto$ScreenStateData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(int i, FitnessProto$ScreenStateItem fitnessProto$ScreenStateItem) {
        fitnessProto$ScreenStateItem.getClass();
        ensureDataIsMutable();
        this.data_.add(i, fitnessProto$ScreenStateItem);
    }

    public static FitnessProto$ScreenStateData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$ScreenStateData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProto$ScreenStateData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProto$ScreenStateData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProto$ScreenStateData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$ScreenStateData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProto$ScreenStateData parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$ScreenStateData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$ScreenStateData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$ScreenStateData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$ScreenStateData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProto$ScreenStateData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProto$ScreenStateData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$ScreenStateData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
