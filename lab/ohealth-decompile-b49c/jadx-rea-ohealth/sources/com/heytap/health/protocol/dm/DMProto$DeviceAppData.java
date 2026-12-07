package com.heytap.health.protocol.dm;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.dm.DMProto$AppItem;
import com.oplus.aiunit.vision.hq4;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class DMProto$DeviceAppData extends GeneratedMessageLite<DMProto$DeviceAppData, Builder> implements DMProto$DeviceAppDataOrBuilder {
    public static final int DATA_FIELD_NUMBER = 1;
    private static final DMProto$DeviceAppData DEFAULT_INSTANCE;
    private static volatile Parser<DMProto$DeviceAppData> PARSER;
    private Internal.ProtobufList<DMProto$AppItem> data_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<DMProto$DeviceAppData, Builder> implements DMProto$DeviceAppDataOrBuilder {
        public Builder addAllData(Iterable<? extends DMProto$AppItem> iterable) {
            copyOnWrite();
            ((DMProto$DeviceAppData) this.instance).addAllData(iterable);
            return this;
        }

        public Builder addData(DMProto$AppItem dMProto$AppItem) {
            copyOnWrite();
            ((DMProto$DeviceAppData) this.instance).addData(dMProto$AppItem);
            return this;
        }

        public Builder clearData() {
            copyOnWrite();
            ((DMProto$DeviceAppData) this.instance).clearData();
            return this;
        }

        @Override // com.heytap.health.protocol.dm.DMProto$DeviceAppDataOrBuilder
        public DMProto$AppItem getData(int i) {
            return ((DMProto$DeviceAppData) this.instance).getData(i);
        }

        @Override // com.heytap.health.protocol.dm.DMProto$DeviceAppDataOrBuilder
        public int getDataCount() {
            return ((DMProto$DeviceAppData) this.instance).getDataCount();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$DeviceAppDataOrBuilder
        public List<DMProto$AppItem> getDataList() {
            return Collections.unmodifiableList(((DMProto$DeviceAppData) this.instance).getDataList());
        }

        public Builder removeData(int i) {
            copyOnWrite();
            ((DMProto$DeviceAppData) this.instance).removeData(i);
            return this;
        }

        public Builder setData(int i, DMProto$AppItem dMProto$AppItem) {
            copyOnWrite();
            ((DMProto$DeviceAppData) this.instance).setData(i, dMProto$AppItem);
            return this;
        }

        private Builder() {
            super(DMProto$DeviceAppData.DEFAULT_INSTANCE);
        }

        public Builder addData(int i, DMProto$AppItem dMProto$AppItem) {
            copyOnWrite();
            ((DMProto$DeviceAppData) this.instance).addData(i, dMProto$AppItem);
            return this;
        }

        public Builder setData(int i, DMProto$AppItem.Builder builder) {
            copyOnWrite();
            ((DMProto$DeviceAppData) this.instance).setData(i, builder.build());
            return this;
        }

        public Builder addData(DMProto$AppItem.Builder builder) {
            copyOnWrite();
            ((DMProto$DeviceAppData) this.instance).addData(builder.build());
            return this;
        }

        public Builder addData(int i, DMProto$AppItem.Builder builder) {
            copyOnWrite();
            ((DMProto$DeviceAppData) this.instance).addData(i, builder.build());
            return this;
        }
    }

    static {
        DMProto$DeviceAppData dMProto$DeviceAppData = new DMProto$DeviceAppData();
        DEFAULT_INSTANCE = dMProto$DeviceAppData;
        GeneratedMessageLite.registerDefaultInstance(DMProto$DeviceAppData.class, dMProto$DeviceAppData);
    }

    private DMProto$DeviceAppData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllData(Iterable<? extends DMProto$AppItem> iterable) {
        ensureDataIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.data_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(DMProto$AppItem dMProto$AppItem) {
        dMProto$AppItem.getClass();
        ensureDataIsMutable();
        this.data_.add(dMProto$AppItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearData() {
        this.data_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureDataIsMutable() {
        Internal.ProtobufList<DMProto$AppItem> protobufList = this.data_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.data_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static DMProto$DeviceAppData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static DMProto$DeviceAppData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DMProto$DeviceAppData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$DeviceAppData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DMProto$DeviceAppData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<DMProto$DeviceAppData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeData(int i) {
        ensureDataIsMutable();
        this.data_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setData(int i, DMProto$AppItem dMProto$AppItem) {
        dMProto$AppItem.getClass();
        ensureDataIsMutable();
        this.data_.set(i, dMProto$AppItem);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = hq4.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new DMProto$DeviceAppData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"data_", DMProto$AppItem.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DMProto$DeviceAppData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DMProto$DeviceAppData.class) {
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

    @Override // com.heytap.health.protocol.dm.DMProto$DeviceAppDataOrBuilder
    public DMProto$AppItem getData(int i) {
        return this.data_.get(i);
    }

    @Override // com.heytap.health.protocol.dm.DMProto$DeviceAppDataOrBuilder
    public int getDataCount() {
        return this.data_.size();
    }

    @Override // com.heytap.health.protocol.dm.DMProto$DeviceAppDataOrBuilder
    public List<DMProto$AppItem> getDataList() {
        return this.data_;
    }

    public DMProto$AppItemOrBuilder getDataOrBuilder(int i) {
        return this.data_.get(i);
    }

    public List<? extends DMProto$AppItemOrBuilder> getDataOrBuilderList() {
        return this.data_;
    }

    public static Builder newBuilder(DMProto$DeviceAppData dMProto$DeviceAppData) {
        return DEFAULT_INSTANCE.createBuilder(dMProto$DeviceAppData);
    }

    public static DMProto$DeviceAppData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$DeviceAppData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$DeviceAppData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$DeviceAppData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DMProto$DeviceAppData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DMProto$DeviceAppData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(int i, DMProto$AppItem dMProto$AppItem) {
        dMProto$AppItem.getClass();
        ensureDataIsMutable();
        this.data_.add(i, dMProto$AppItem);
    }

    public static DMProto$DeviceAppData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$DeviceAppData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DMProto$DeviceAppData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DMProto$DeviceAppData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DMProto$DeviceAppData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$DeviceAppData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DMProto$DeviceAppData parseFrom(InputStream inputStream) throws IOException {
        return (DMProto$DeviceAppData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$DeviceAppData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$DeviceAppData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$DeviceAppData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DMProto$DeviceAppData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DMProto$DeviceAppData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$DeviceAppData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
