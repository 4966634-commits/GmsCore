package com.heytap.health.protocol.dm;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.dm.DMProto$AreaInfo;
import com.oplus.aiunit.vision.hq4;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class DMProto$MarketModeAreaInfos extends GeneratedMessageLite<DMProto$MarketModeAreaInfos, Builder> implements DMProto$MarketModeAreaInfosOrBuilder {
    public static final int CODE_FIELD_NUMBER = 1;
    public static final int DATA_FIELD_NUMBER = 2;
    private static final DMProto$MarketModeAreaInfos DEFAULT_INSTANCE;
    private static volatile Parser<DMProto$MarketModeAreaInfos> PARSER;
    private int code_;
    private Internal.ProtobufList<DMProto$AreaInfo> data_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<DMProto$MarketModeAreaInfos, Builder> implements DMProto$MarketModeAreaInfosOrBuilder {
        public Builder addAllData(Iterable<? extends DMProto$AreaInfo> iterable) {
            copyOnWrite();
            ((DMProto$MarketModeAreaInfos) this.instance).addAllData(iterable);
            return this;
        }

        public Builder addData(DMProto$AreaInfo dMProto$AreaInfo) {
            copyOnWrite();
            ((DMProto$MarketModeAreaInfos) this.instance).addData(dMProto$AreaInfo);
            return this;
        }

        public Builder clearCode() {
            copyOnWrite();
            ((DMProto$MarketModeAreaInfos) this.instance).clearCode();
            return this;
        }

        public Builder clearData() {
            copyOnWrite();
            ((DMProto$MarketModeAreaInfos) this.instance).clearData();
            return this;
        }

        @Override // com.heytap.health.protocol.dm.DMProto$MarketModeAreaInfosOrBuilder
        public int getCode() {
            return ((DMProto$MarketModeAreaInfos) this.instance).getCode();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$MarketModeAreaInfosOrBuilder
        public DMProto$AreaInfo getData(int i) {
            return ((DMProto$MarketModeAreaInfos) this.instance).getData(i);
        }

        @Override // com.heytap.health.protocol.dm.DMProto$MarketModeAreaInfosOrBuilder
        public int getDataCount() {
            return ((DMProto$MarketModeAreaInfos) this.instance).getDataCount();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$MarketModeAreaInfosOrBuilder
        public List<DMProto$AreaInfo> getDataList() {
            return Collections.unmodifiableList(((DMProto$MarketModeAreaInfos) this.instance).getDataList());
        }

        public Builder removeData(int i) {
            copyOnWrite();
            ((DMProto$MarketModeAreaInfos) this.instance).removeData(i);
            return this;
        }

        public Builder setCode(int i) {
            copyOnWrite();
            ((DMProto$MarketModeAreaInfos) this.instance).setCode(i);
            return this;
        }

        public Builder setData(int i, DMProto$AreaInfo dMProto$AreaInfo) {
            copyOnWrite();
            ((DMProto$MarketModeAreaInfos) this.instance).setData(i, dMProto$AreaInfo);
            return this;
        }

        private Builder() {
            super(DMProto$MarketModeAreaInfos.DEFAULT_INSTANCE);
        }

        public Builder addData(int i, DMProto$AreaInfo dMProto$AreaInfo) {
            copyOnWrite();
            ((DMProto$MarketModeAreaInfos) this.instance).addData(i, dMProto$AreaInfo);
            return this;
        }

        public Builder setData(int i, DMProto$AreaInfo.Builder builder) {
            copyOnWrite();
            ((DMProto$MarketModeAreaInfos) this.instance).setData(i, builder.build());
            return this;
        }

        public Builder addData(DMProto$AreaInfo.Builder builder) {
            copyOnWrite();
            ((DMProto$MarketModeAreaInfos) this.instance).addData(builder.build());
            return this;
        }

        public Builder addData(int i, DMProto$AreaInfo.Builder builder) {
            copyOnWrite();
            ((DMProto$MarketModeAreaInfos) this.instance).addData(i, builder.build());
            return this;
        }
    }

    static {
        DMProto$MarketModeAreaInfos dMProto$MarketModeAreaInfos = new DMProto$MarketModeAreaInfos();
        DEFAULT_INSTANCE = dMProto$MarketModeAreaInfos;
        GeneratedMessageLite.registerDefaultInstance(DMProto$MarketModeAreaInfos.class, dMProto$MarketModeAreaInfos);
    }

    private DMProto$MarketModeAreaInfos() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllData(Iterable<? extends DMProto$AreaInfo> iterable) {
        ensureDataIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.data_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(DMProto$AreaInfo dMProto$AreaInfo) {
        dMProto$AreaInfo.getClass();
        ensureDataIsMutable();
        this.data_.add(dMProto$AreaInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCode() {
        this.code_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearData() {
        this.data_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureDataIsMutable() {
        Internal.ProtobufList<DMProto$AreaInfo> protobufList = this.data_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.data_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static DMProto$MarketModeAreaInfos getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static DMProto$MarketModeAreaInfos parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DMProto$MarketModeAreaInfos) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$MarketModeAreaInfos parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DMProto$MarketModeAreaInfos) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<DMProto$MarketModeAreaInfos> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeData(int i) {
        ensureDataIsMutable();
        this.data_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCode(int i) {
        this.code_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setData(int i, DMProto$AreaInfo dMProto$AreaInfo) {
        dMProto$AreaInfo.getClass();
        ensureDataIsMutable();
        this.data_.set(i, dMProto$AreaInfo);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = hq4.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new DMProto$MarketModeAreaInfos();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u0004\u0002\u001b", new Object[]{"code_", "data_", DMProto$AreaInfo.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DMProto$MarketModeAreaInfos> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DMProto$MarketModeAreaInfos.class) {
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

    @Override // com.heytap.health.protocol.dm.DMProto$MarketModeAreaInfosOrBuilder
    public int getCode() {
        return this.code_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$MarketModeAreaInfosOrBuilder
    public DMProto$AreaInfo getData(int i) {
        return this.data_.get(i);
    }

    @Override // com.heytap.health.protocol.dm.DMProto$MarketModeAreaInfosOrBuilder
    public int getDataCount() {
        return this.data_.size();
    }

    @Override // com.heytap.health.protocol.dm.DMProto$MarketModeAreaInfosOrBuilder
    public List<DMProto$AreaInfo> getDataList() {
        return this.data_;
    }

    public DMProto$AreaInfoOrBuilder getDataOrBuilder(int i) {
        return this.data_.get(i);
    }

    public List<? extends DMProto$AreaInfoOrBuilder> getDataOrBuilderList() {
        return this.data_;
    }

    public static Builder newBuilder(DMProto$MarketModeAreaInfos dMProto$MarketModeAreaInfos) {
        return DEFAULT_INSTANCE.createBuilder(dMProto$MarketModeAreaInfos);
    }

    public static DMProto$MarketModeAreaInfos parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$MarketModeAreaInfos) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$MarketModeAreaInfos parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$MarketModeAreaInfos) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DMProto$MarketModeAreaInfos parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DMProto$MarketModeAreaInfos) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(int i, DMProto$AreaInfo dMProto$AreaInfo) {
        dMProto$AreaInfo.getClass();
        ensureDataIsMutable();
        this.data_.add(i, dMProto$AreaInfo);
    }

    public static DMProto$MarketModeAreaInfos parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$MarketModeAreaInfos) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DMProto$MarketModeAreaInfos parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DMProto$MarketModeAreaInfos) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DMProto$MarketModeAreaInfos parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$MarketModeAreaInfos) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DMProto$MarketModeAreaInfos parseFrom(InputStream inputStream) throws IOException {
        return (DMProto$MarketModeAreaInfos) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$MarketModeAreaInfos parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$MarketModeAreaInfos) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$MarketModeAreaInfos parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DMProto$MarketModeAreaInfos) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DMProto$MarketModeAreaInfos parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$MarketModeAreaInfos) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
