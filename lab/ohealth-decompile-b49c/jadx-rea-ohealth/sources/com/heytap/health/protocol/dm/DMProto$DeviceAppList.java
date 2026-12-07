package com.heytap.health.protocol.dm;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.dm.DMProto$AppItemData;
import com.oplus.aiunit.vision.hq4;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class DMProto$DeviceAppList extends GeneratedMessageLite<DMProto$DeviceAppList, Builder> implements DMProto$DeviceAppListOrBuilder {
    public static final int DATA_FIELD_NUMBER = 1;
    private static final DMProto$DeviceAppList DEFAULT_INSTANCE;
    private static volatile Parser<DMProto$DeviceAppList> PARSER;
    private Internal.ProtobufList<DMProto$AppItemData> data_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<DMProto$DeviceAppList, Builder> implements DMProto$DeviceAppListOrBuilder {
        public Builder addAllData(Iterable<? extends DMProto$AppItemData> iterable) {
            copyOnWrite();
            ((DMProto$DeviceAppList) this.instance).addAllData(iterable);
            return this;
        }

        public Builder addData(DMProto$AppItemData dMProto$AppItemData) {
            copyOnWrite();
            ((DMProto$DeviceAppList) this.instance).addData(dMProto$AppItemData);
            return this;
        }

        public Builder clearData() {
            copyOnWrite();
            ((DMProto$DeviceAppList) this.instance).clearData();
            return this;
        }

        @Override // com.heytap.health.protocol.dm.DMProto$DeviceAppListOrBuilder
        public DMProto$AppItemData getData(int i) {
            return ((DMProto$DeviceAppList) this.instance).getData(i);
        }

        @Override // com.heytap.health.protocol.dm.DMProto$DeviceAppListOrBuilder
        public int getDataCount() {
            return ((DMProto$DeviceAppList) this.instance).getDataCount();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$DeviceAppListOrBuilder
        public List<DMProto$AppItemData> getDataList() {
            return Collections.unmodifiableList(((DMProto$DeviceAppList) this.instance).getDataList());
        }

        public Builder removeData(int i) {
            copyOnWrite();
            ((DMProto$DeviceAppList) this.instance).removeData(i);
            return this;
        }

        public Builder setData(int i, DMProto$AppItemData dMProto$AppItemData) {
            copyOnWrite();
            ((DMProto$DeviceAppList) this.instance).setData(i, dMProto$AppItemData);
            return this;
        }

        private Builder() {
            super(DMProto$DeviceAppList.DEFAULT_INSTANCE);
        }

        public Builder addData(int i, DMProto$AppItemData dMProto$AppItemData) {
            copyOnWrite();
            ((DMProto$DeviceAppList) this.instance).addData(i, dMProto$AppItemData);
            return this;
        }

        public Builder setData(int i, DMProto$AppItemData.Builder builder) {
            copyOnWrite();
            ((DMProto$DeviceAppList) this.instance).setData(i, builder.build());
            return this;
        }

        public Builder addData(DMProto$AppItemData.Builder builder) {
            copyOnWrite();
            ((DMProto$DeviceAppList) this.instance).addData(builder.build());
            return this;
        }

        public Builder addData(int i, DMProto$AppItemData.Builder builder) {
            copyOnWrite();
            ((DMProto$DeviceAppList) this.instance).addData(i, builder.build());
            return this;
        }
    }

    static {
        DMProto$DeviceAppList dMProto$DeviceAppList = new DMProto$DeviceAppList();
        DEFAULT_INSTANCE = dMProto$DeviceAppList;
        GeneratedMessageLite.registerDefaultInstance(DMProto$DeviceAppList.class, dMProto$DeviceAppList);
    }

    private DMProto$DeviceAppList() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllData(Iterable<? extends DMProto$AppItemData> iterable) {
        ensureDataIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.data_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(DMProto$AppItemData dMProto$AppItemData) {
        dMProto$AppItemData.getClass();
        ensureDataIsMutable();
        this.data_.add(dMProto$AppItemData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearData() {
        this.data_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureDataIsMutable() {
        Internal.ProtobufList<DMProto$AppItemData> protobufList = this.data_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.data_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static DMProto$DeviceAppList getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static DMProto$DeviceAppList parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DMProto$DeviceAppList) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$DeviceAppList parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DMProto$DeviceAppList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<DMProto$DeviceAppList> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeData(int i) {
        ensureDataIsMutable();
        this.data_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setData(int i, DMProto$AppItemData dMProto$AppItemData) {
        dMProto$AppItemData.getClass();
        ensureDataIsMutable();
        this.data_.set(i, dMProto$AppItemData);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = hq4.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new DMProto$DeviceAppList();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"data_", DMProto$AppItemData.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DMProto$DeviceAppList> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DMProto$DeviceAppList.class) {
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

    @Override // com.heytap.health.protocol.dm.DMProto$DeviceAppListOrBuilder
    public DMProto$AppItemData getData(int i) {
        return this.data_.get(i);
    }

    @Override // com.heytap.health.protocol.dm.DMProto$DeviceAppListOrBuilder
    public int getDataCount() {
        return this.data_.size();
    }

    @Override // com.heytap.health.protocol.dm.DMProto$DeviceAppListOrBuilder
    public List<DMProto$AppItemData> getDataList() {
        return this.data_;
    }

    public DMProto$AppItemDataOrBuilder getDataOrBuilder(int i) {
        return this.data_.get(i);
    }

    public List<? extends DMProto$AppItemDataOrBuilder> getDataOrBuilderList() {
        return this.data_;
    }

    public static Builder newBuilder(DMProto$DeviceAppList dMProto$DeviceAppList) {
        return DEFAULT_INSTANCE.createBuilder(dMProto$DeviceAppList);
    }

    public static DMProto$DeviceAppList parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$DeviceAppList) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$DeviceAppList parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$DeviceAppList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DMProto$DeviceAppList parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DMProto$DeviceAppList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(int i, DMProto$AppItemData dMProto$AppItemData) {
        dMProto$AppItemData.getClass();
        ensureDataIsMutable();
        this.data_.add(i, dMProto$AppItemData);
    }

    public static DMProto$DeviceAppList parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$DeviceAppList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DMProto$DeviceAppList parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DMProto$DeviceAppList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DMProto$DeviceAppList parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$DeviceAppList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DMProto$DeviceAppList parseFrom(InputStream inputStream) throws IOException {
        return (DMProto$DeviceAppList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$DeviceAppList parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$DeviceAppList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$DeviceAppList parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DMProto$DeviceAppList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DMProto$DeviceAppList parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$DeviceAppList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
