package com.heytap.health.protocol.dm;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.dm.DMProto$OpenSourceAppInfo;
import com.oplus.aiunit.vision.hq4;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class DMProto$OpenSourceAppListInfo extends GeneratedMessageLite<DMProto$OpenSourceAppListInfo, Builder> implements DMProto$OpenSourceAppListInfoOrBuilder {
    public static final int DATA_FIELD_NUMBER = 1;
    private static final DMProto$OpenSourceAppListInfo DEFAULT_INSTANCE;
    private static volatile Parser<DMProto$OpenSourceAppListInfo> PARSER;
    private Internal.ProtobufList<DMProto$OpenSourceAppInfo> data_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<DMProto$OpenSourceAppListInfo, Builder> implements DMProto$OpenSourceAppListInfoOrBuilder {
        public Builder addAllData(Iterable<? extends DMProto$OpenSourceAppInfo> iterable) {
            copyOnWrite();
            ((DMProto$OpenSourceAppListInfo) this.instance).addAllData(iterable);
            return this;
        }

        public Builder addData(DMProto$OpenSourceAppInfo dMProto$OpenSourceAppInfo) {
            copyOnWrite();
            ((DMProto$OpenSourceAppListInfo) this.instance).addData(dMProto$OpenSourceAppInfo);
            return this;
        }

        public Builder clearData() {
            copyOnWrite();
            ((DMProto$OpenSourceAppListInfo) this.instance).clearData();
            return this;
        }

        @Override // com.heytap.health.protocol.dm.DMProto$OpenSourceAppListInfoOrBuilder
        public DMProto$OpenSourceAppInfo getData(int i) {
            return ((DMProto$OpenSourceAppListInfo) this.instance).getData(i);
        }

        @Override // com.heytap.health.protocol.dm.DMProto$OpenSourceAppListInfoOrBuilder
        public int getDataCount() {
            return ((DMProto$OpenSourceAppListInfo) this.instance).getDataCount();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$OpenSourceAppListInfoOrBuilder
        public List<DMProto$OpenSourceAppInfo> getDataList() {
            return Collections.unmodifiableList(((DMProto$OpenSourceAppListInfo) this.instance).getDataList());
        }

        public Builder removeData(int i) {
            copyOnWrite();
            ((DMProto$OpenSourceAppListInfo) this.instance).removeData(i);
            return this;
        }

        public Builder setData(int i, DMProto$OpenSourceAppInfo dMProto$OpenSourceAppInfo) {
            copyOnWrite();
            ((DMProto$OpenSourceAppListInfo) this.instance).setData(i, dMProto$OpenSourceAppInfo);
            return this;
        }

        private Builder() {
            super(DMProto$OpenSourceAppListInfo.DEFAULT_INSTANCE);
        }

        public Builder addData(int i, DMProto$OpenSourceAppInfo dMProto$OpenSourceAppInfo) {
            copyOnWrite();
            ((DMProto$OpenSourceAppListInfo) this.instance).addData(i, dMProto$OpenSourceAppInfo);
            return this;
        }

        public Builder setData(int i, DMProto$OpenSourceAppInfo.Builder builder) {
            copyOnWrite();
            ((DMProto$OpenSourceAppListInfo) this.instance).setData(i, builder.build());
            return this;
        }

        public Builder addData(DMProto$OpenSourceAppInfo.Builder builder) {
            copyOnWrite();
            ((DMProto$OpenSourceAppListInfo) this.instance).addData(builder.build());
            return this;
        }

        public Builder addData(int i, DMProto$OpenSourceAppInfo.Builder builder) {
            copyOnWrite();
            ((DMProto$OpenSourceAppListInfo) this.instance).addData(i, builder.build());
            return this;
        }
    }

    static {
        DMProto$OpenSourceAppListInfo dMProto$OpenSourceAppListInfo = new DMProto$OpenSourceAppListInfo();
        DEFAULT_INSTANCE = dMProto$OpenSourceAppListInfo;
        GeneratedMessageLite.registerDefaultInstance(DMProto$OpenSourceAppListInfo.class, dMProto$OpenSourceAppListInfo);
    }

    private DMProto$OpenSourceAppListInfo() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllData(Iterable<? extends DMProto$OpenSourceAppInfo> iterable) {
        ensureDataIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.data_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(DMProto$OpenSourceAppInfo dMProto$OpenSourceAppInfo) {
        dMProto$OpenSourceAppInfo.getClass();
        ensureDataIsMutable();
        this.data_.add(dMProto$OpenSourceAppInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearData() {
        this.data_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureDataIsMutable() {
        Internal.ProtobufList<DMProto$OpenSourceAppInfo> protobufList = this.data_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.data_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static DMProto$OpenSourceAppListInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static DMProto$OpenSourceAppListInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DMProto$OpenSourceAppListInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$OpenSourceAppListInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DMProto$OpenSourceAppListInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<DMProto$OpenSourceAppListInfo> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeData(int i) {
        ensureDataIsMutable();
        this.data_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setData(int i, DMProto$OpenSourceAppInfo dMProto$OpenSourceAppInfo) {
        dMProto$OpenSourceAppInfo.getClass();
        ensureDataIsMutable();
        this.data_.set(i, dMProto$OpenSourceAppInfo);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = hq4.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new DMProto$OpenSourceAppListInfo();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"data_", DMProto$OpenSourceAppInfo.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DMProto$OpenSourceAppListInfo> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DMProto$OpenSourceAppListInfo.class) {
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

    @Override // com.heytap.health.protocol.dm.DMProto$OpenSourceAppListInfoOrBuilder
    public DMProto$OpenSourceAppInfo getData(int i) {
        return this.data_.get(i);
    }

    @Override // com.heytap.health.protocol.dm.DMProto$OpenSourceAppListInfoOrBuilder
    public int getDataCount() {
        return this.data_.size();
    }

    @Override // com.heytap.health.protocol.dm.DMProto$OpenSourceAppListInfoOrBuilder
    public List<DMProto$OpenSourceAppInfo> getDataList() {
        return this.data_;
    }

    public DMProto$OpenSourceAppInfoOrBuilder getDataOrBuilder(int i) {
        return this.data_.get(i);
    }

    public List<? extends DMProto$OpenSourceAppInfoOrBuilder> getDataOrBuilderList() {
        return this.data_;
    }

    public static Builder newBuilder(DMProto$OpenSourceAppListInfo dMProto$OpenSourceAppListInfo) {
        return DEFAULT_INSTANCE.createBuilder(dMProto$OpenSourceAppListInfo);
    }

    public static DMProto$OpenSourceAppListInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$OpenSourceAppListInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$OpenSourceAppListInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$OpenSourceAppListInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DMProto$OpenSourceAppListInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DMProto$OpenSourceAppListInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(int i, DMProto$OpenSourceAppInfo dMProto$OpenSourceAppInfo) {
        dMProto$OpenSourceAppInfo.getClass();
        ensureDataIsMutable();
        this.data_.add(i, dMProto$OpenSourceAppInfo);
    }

    public static DMProto$OpenSourceAppListInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$OpenSourceAppListInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DMProto$OpenSourceAppListInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DMProto$OpenSourceAppListInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DMProto$OpenSourceAppListInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$OpenSourceAppListInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DMProto$OpenSourceAppListInfo parseFrom(InputStream inputStream) throws IOException {
        return (DMProto$OpenSourceAppListInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$OpenSourceAppListInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$OpenSourceAppListInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$OpenSourceAppListInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DMProto$OpenSourceAppListInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DMProto$OpenSourceAppListInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$OpenSourceAppListInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
