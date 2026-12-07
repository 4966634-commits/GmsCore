package com.heytap.health.protocol.relax;

import androidx.room.util.TableInfo;
import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.relax.RelaxProto$RelaxItem;
import com.oplus.aiunit.vision.vtg;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class RelaxProto$RelaxDetailData extends GeneratedMessageLite<RelaxProto$RelaxDetailData, Builder> implements RelaxProto$RelaxDetailDataOrBuilder {
    public static final int DATA_FIELD_NUMBER = 3;
    private static final RelaxProto$RelaxDetailData DEFAULT_INSTANCE;
    public static final int INDEX_FIELD_NUMBER = 1;
    private static volatile Parser<RelaxProto$RelaxDetailData> PARSER = null;
    public static final int SESSION_ID_FIELD_NUMBER = 2;
    private int index_;
    private String sessionId_ = "";
    private Internal.ProtobufList<RelaxProto$RelaxItem> data_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<RelaxProto$RelaxDetailData, Builder> implements RelaxProto$RelaxDetailDataOrBuilder {
        public Builder addAllData(Iterable<? extends RelaxProto$RelaxItem> iterable) {
            copyOnWrite();
            ((RelaxProto$RelaxDetailData) this.instance).addAllData(iterable);
            return this;
        }

        public Builder addData(RelaxProto$RelaxItem relaxProto$RelaxItem) {
            copyOnWrite();
            ((RelaxProto$RelaxDetailData) this.instance).addData(relaxProto$RelaxItem);
            return this;
        }

        public Builder clearData() {
            copyOnWrite();
            ((RelaxProto$RelaxDetailData) this.instance).clearData();
            return this;
        }

        public Builder clearIndex() {
            copyOnWrite();
            ((RelaxProto$RelaxDetailData) this.instance).clearIndex();
            return this;
        }

        public Builder clearSessionId() {
            copyOnWrite();
            ((RelaxProto$RelaxDetailData) this.instance).clearSessionId();
            return this;
        }

        @Override // com.heytap.health.protocol.relax.RelaxProto$RelaxDetailDataOrBuilder
        public RelaxProto$RelaxItem getData(int i) {
            return ((RelaxProto$RelaxDetailData) this.instance).getData(i);
        }

        @Override // com.heytap.health.protocol.relax.RelaxProto$RelaxDetailDataOrBuilder
        public int getDataCount() {
            return ((RelaxProto$RelaxDetailData) this.instance).getDataCount();
        }

        @Override // com.heytap.health.protocol.relax.RelaxProto$RelaxDetailDataOrBuilder
        public List<RelaxProto$RelaxItem> getDataList() {
            return Collections.unmodifiableList(((RelaxProto$RelaxDetailData) this.instance).getDataList());
        }

        @Override // com.heytap.health.protocol.relax.RelaxProto$RelaxDetailDataOrBuilder
        public int getIndex() {
            return ((RelaxProto$RelaxDetailData) this.instance).getIndex();
        }

        @Override // com.heytap.health.protocol.relax.RelaxProto$RelaxDetailDataOrBuilder
        public String getSessionId() {
            return ((RelaxProto$RelaxDetailData) this.instance).getSessionId();
        }

        @Override // com.heytap.health.protocol.relax.RelaxProto$RelaxDetailDataOrBuilder
        public ByteString getSessionIdBytes() {
            return ((RelaxProto$RelaxDetailData) this.instance).getSessionIdBytes();
        }

        public Builder removeData(int i) {
            copyOnWrite();
            ((RelaxProto$RelaxDetailData) this.instance).removeData(i);
            return this;
        }

        public Builder setData(int i, RelaxProto$RelaxItem relaxProto$RelaxItem) {
            copyOnWrite();
            ((RelaxProto$RelaxDetailData) this.instance).setData(i, relaxProto$RelaxItem);
            return this;
        }

        public Builder setIndex(int i) {
            copyOnWrite();
            ((RelaxProto$RelaxDetailData) this.instance).setIndex(i);
            return this;
        }

        public Builder setSessionId(String str) {
            copyOnWrite();
            ((RelaxProto$RelaxDetailData) this.instance).setSessionId(str);
            return this;
        }

        public Builder setSessionIdBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((RelaxProto$RelaxDetailData) this.instance).setSessionIdBytes(byteString);
            return this;
        }

        private Builder() {
            super(RelaxProto$RelaxDetailData.DEFAULT_INSTANCE);
        }

        public Builder addData(int i, RelaxProto$RelaxItem relaxProto$RelaxItem) {
            copyOnWrite();
            ((RelaxProto$RelaxDetailData) this.instance).addData(i, relaxProto$RelaxItem);
            return this;
        }

        public Builder setData(int i, RelaxProto$RelaxItem.Builder builder) {
            copyOnWrite();
            ((RelaxProto$RelaxDetailData) this.instance).setData(i, builder.build());
            return this;
        }

        public Builder addData(RelaxProto$RelaxItem.Builder builder) {
            copyOnWrite();
            ((RelaxProto$RelaxDetailData) this.instance).addData(builder.build());
            return this;
        }

        public Builder addData(int i, RelaxProto$RelaxItem.Builder builder) {
            copyOnWrite();
            ((RelaxProto$RelaxDetailData) this.instance).addData(i, builder.build());
            return this;
        }
    }

    static {
        RelaxProto$RelaxDetailData relaxProto$RelaxDetailData = new RelaxProto$RelaxDetailData();
        DEFAULT_INSTANCE = relaxProto$RelaxDetailData;
        GeneratedMessageLite.registerDefaultInstance(RelaxProto$RelaxDetailData.class, relaxProto$RelaxDetailData);
    }

    private RelaxProto$RelaxDetailData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllData(Iterable<? extends RelaxProto$RelaxItem> iterable) {
        ensureDataIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.data_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(RelaxProto$RelaxItem relaxProto$RelaxItem) {
        relaxProto$RelaxItem.getClass();
        ensureDataIsMutable();
        this.data_.add(relaxProto$RelaxItem);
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
    public void clearSessionId() {
        this.sessionId_ = getDefaultInstance().getSessionId();
    }

    private void ensureDataIsMutable() {
        Internal.ProtobufList<RelaxProto$RelaxItem> protobufList = this.data_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.data_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static RelaxProto$RelaxDetailData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static RelaxProto$RelaxDetailData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (RelaxProto$RelaxDetailData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static RelaxProto$RelaxDetailData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (RelaxProto$RelaxDetailData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<RelaxProto$RelaxDetailData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeData(int i) {
        ensureDataIsMutable();
        this.data_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setData(int i, RelaxProto$RelaxItem relaxProto$RelaxItem) {
        relaxProto$RelaxItem.getClass();
        ensureDataIsMutable();
        this.data_.set(i, relaxProto$RelaxItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIndex(int i) {
        this.index_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSessionId(String str) {
        str.getClass();
        this.sessionId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSessionIdBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.sessionId_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = vtg.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new RelaxProto$RelaxDetailData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u0004\u0002Ȉ\u0003\u001b", new Object[]{TableInfo.Index.DEFAULT_PREFIX, "sessionId_", "data_", RelaxProto$RelaxItem.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<RelaxProto$RelaxDetailData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (RelaxProto$RelaxDetailData.class) {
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

    @Override // com.heytap.health.protocol.relax.RelaxProto$RelaxDetailDataOrBuilder
    public RelaxProto$RelaxItem getData(int i) {
        return this.data_.get(i);
    }

    @Override // com.heytap.health.protocol.relax.RelaxProto$RelaxDetailDataOrBuilder
    public int getDataCount() {
        return this.data_.size();
    }

    @Override // com.heytap.health.protocol.relax.RelaxProto$RelaxDetailDataOrBuilder
    public List<RelaxProto$RelaxItem> getDataList() {
        return this.data_;
    }

    public RelaxProto$RelaxItemOrBuilder getDataOrBuilder(int i) {
        return this.data_.get(i);
    }

    public List<? extends RelaxProto$RelaxItemOrBuilder> getDataOrBuilderList() {
        return this.data_;
    }

    @Override // com.heytap.health.protocol.relax.RelaxProto$RelaxDetailDataOrBuilder
    public int getIndex() {
        return this.index_;
    }

    @Override // com.heytap.health.protocol.relax.RelaxProto$RelaxDetailDataOrBuilder
    public String getSessionId() {
        return this.sessionId_;
    }

    @Override // com.heytap.health.protocol.relax.RelaxProto$RelaxDetailDataOrBuilder
    public ByteString getSessionIdBytes() {
        return ByteString.copyFromUtf8(this.sessionId_);
    }

    public static Builder newBuilder(RelaxProto$RelaxDetailData relaxProto$RelaxDetailData) {
        return DEFAULT_INSTANCE.createBuilder(relaxProto$RelaxDetailData);
    }

    public static RelaxProto$RelaxDetailData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (RelaxProto$RelaxDetailData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static RelaxProto$RelaxDetailData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (RelaxProto$RelaxDetailData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static RelaxProto$RelaxDetailData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (RelaxProto$RelaxDetailData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(int i, RelaxProto$RelaxItem relaxProto$RelaxItem) {
        relaxProto$RelaxItem.getClass();
        ensureDataIsMutable();
        this.data_.add(i, relaxProto$RelaxItem);
    }

    public static RelaxProto$RelaxDetailData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (RelaxProto$RelaxDetailData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static RelaxProto$RelaxDetailData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (RelaxProto$RelaxDetailData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static RelaxProto$RelaxDetailData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (RelaxProto$RelaxDetailData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static RelaxProto$RelaxDetailData parseFrom(InputStream inputStream) throws IOException {
        return (RelaxProto$RelaxDetailData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static RelaxProto$RelaxDetailData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (RelaxProto$RelaxDetailData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static RelaxProto$RelaxDetailData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (RelaxProto$RelaxDetailData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static RelaxProto$RelaxDetailData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (RelaxProto$RelaxDetailData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
