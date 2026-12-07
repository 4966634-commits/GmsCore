package com.heytap.health.protocol.dm;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.dm.DMProto$ControlItem;
import com.oplus.aiunit.vision.hq4;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class DMProto$ControlCenterData extends GeneratedMessageLite<DMProto$ControlCenterData, Builder> implements DMProto$ControlCenterDataOrBuilder {
    public static final int DATA_FIELD_NUMBER = 1;
    private static final DMProto$ControlCenterData DEFAULT_INSTANCE;
    private static volatile Parser<DMProto$ControlCenterData> PARSER;
    private Internal.ProtobufList<DMProto$ControlItem> data_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<DMProto$ControlCenterData, Builder> implements DMProto$ControlCenterDataOrBuilder {
        public Builder addAllData(Iterable<? extends DMProto$ControlItem> iterable) {
            copyOnWrite();
            ((DMProto$ControlCenterData) this.instance).addAllData(iterable);
            return this;
        }

        public Builder addData(DMProto$ControlItem dMProto$ControlItem) {
            copyOnWrite();
            ((DMProto$ControlCenterData) this.instance).addData(dMProto$ControlItem);
            return this;
        }

        public Builder clearData() {
            copyOnWrite();
            ((DMProto$ControlCenterData) this.instance).clearData();
            return this;
        }

        @Override // com.heytap.health.protocol.dm.DMProto$ControlCenterDataOrBuilder
        public DMProto$ControlItem getData(int i) {
            return ((DMProto$ControlCenterData) this.instance).getData(i);
        }

        @Override // com.heytap.health.protocol.dm.DMProto$ControlCenterDataOrBuilder
        public int getDataCount() {
            return ((DMProto$ControlCenterData) this.instance).getDataCount();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$ControlCenterDataOrBuilder
        public List<DMProto$ControlItem> getDataList() {
            return Collections.unmodifiableList(((DMProto$ControlCenterData) this.instance).getDataList());
        }

        public Builder removeData(int i) {
            copyOnWrite();
            ((DMProto$ControlCenterData) this.instance).removeData(i);
            return this;
        }

        public Builder setData(int i, DMProto$ControlItem dMProto$ControlItem) {
            copyOnWrite();
            ((DMProto$ControlCenterData) this.instance).setData(i, dMProto$ControlItem);
            return this;
        }

        private Builder() {
            super(DMProto$ControlCenterData.DEFAULT_INSTANCE);
        }

        public Builder addData(int i, DMProto$ControlItem dMProto$ControlItem) {
            copyOnWrite();
            ((DMProto$ControlCenterData) this.instance).addData(i, dMProto$ControlItem);
            return this;
        }

        public Builder setData(int i, DMProto$ControlItem.Builder builder) {
            copyOnWrite();
            ((DMProto$ControlCenterData) this.instance).setData(i, builder.build());
            return this;
        }

        public Builder addData(DMProto$ControlItem.Builder builder) {
            copyOnWrite();
            ((DMProto$ControlCenterData) this.instance).addData(builder.build());
            return this;
        }

        public Builder addData(int i, DMProto$ControlItem.Builder builder) {
            copyOnWrite();
            ((DMProto$ControlCenterData) this.instance).addData(i, builder.build());
            return this;
        }
    }

    static {
        DMProto$ControlCenterData dMProto$ControlCenterData = new DMProto$ControlCenterData();
        DEFAULT_INSTANCE = dMProto$ControlCenterData;
        GeneratedMessageLite.registerDefaultInstance(DMProto$ControlCenterData.class, dMProto$ControlCenterData);
    }

    private DMProto$ControlCenterData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllData(Iterable<? extends DMProto$ControlItem> iterable) {
        ensureDataIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.data_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(DMProto$ControlItem dMProto$ControlItem) {
        dMProto$ControlItem.getClass();
        ensureDataIsMutable();
        this.data_.add(dMProto$ControlItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearData() {
        this.data_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureDataIsMutable() {
        Internal.ProtobufList<DMProto$ControlItem> protobufList = this.data_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.data_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static DMProto$ControlCenterData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static DMProto$ControlCenterData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DMProto$ControlCenterData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$ControlCenterData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DMProto$ControlCenterData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<DMProto$ControlCenterData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeData(int i) {
        ensureDataIsMutable();
        this.data_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setData(int i, DMProto$ControlItem dMProto$ControlItem) {
        dMProto$ControlItem.getClass();
        ensureDataIsMutable();
        this.data_.set(i, dMProto$ControlItem);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = hq4.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new DMProto$ControlCenterData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"data_", DMProto$ControlItem.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DMProto$ControlCenterData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DMProto$ControlCenterData.class) {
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

    @Override // com.heytap.health.protocol.dm.DMProto$ControlCenterDataOrBuilder
    public DMProto$ControlItem getData(int i) {
        return this.data_.get(i);
    }

    @Override // com.heytap.health.protocol.dm.DMProto$ControlCenterDataOrBuilder
    public int getDataCount() {
        return this.data_.size();
    }

    @Override // com.heytap.health.protocol.dm.DMProto$ControlCenterDataOrBuilder
    public List<DMProto$ControlItem> getDataList() {
        return this.data_;
    }

    public DMProto$ControlItemOrBuilder getDataOrBuilder(int i) {
        return this.data_.get(i);
    }

    public List<? extends DMProto$ControlItemOrBuilder> getDataOrBuilderList() {
        return this.data_;
    }

    public static Builder newBuilder(DMProto$ControlCenterData dMProto$ControlCenterData) {
        return DEFAULT_INSTANCE.createBuilder(dMProto$ControlCenterData);
    }

    public static DMProto$ControlCenterData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$ControlCenterData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$ControlCenterData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$ControlCenterData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DMProto$ControlCenterData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DMProto$ControlCenterData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(int i, DMProto$ControlItem dMProto$ControlItem) {
        dMProto$ControlItem.getClass();
        ensureDataIsMutable();
        this.data_.add(i, dMProto$ControlItem);
    }

    public static DMProto$ControlCenterData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$ControlCenterData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DMProto$ControlCenterData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DMProto$ControlCenterData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DMProto$ControlCenterData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$ControlCenterData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DMProto$ControlCenterData parseFrom(InputStream inputStream) throws IOException {
        return (DMProto$ControlCenterData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$ControlCenterData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$ControlCenterData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$ControlCenterData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DMProto$ControlCenterData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DMProto$ControlCenterData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$ControlCenterData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
