package com.heytap.wearable.oaf.proto;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.wearable.oaf.proto.OafRecorder$DeviceEventStore;
import com.oplus.aiunit.vision.had;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes7.dex */
public final class OafRecorder$DeviceEventStoreInfo extends GeneratedMessageLite<OafRecorder$DeviceEventStoreInfo, Builder> implements OafRecorder$DeviceEventStoreInfoOrBuilder {
    private static final OafRecorder$DeviceEventStoreInfo DEFAULT_INSTANCE;
    private static volatile Parser<OafRecorder$DeviceEventStoreInfo> PARSER = null;
    public static final int STOREINFO_FIELD_NUMBER = 1;
    private Internal.ProtobufList<OafRecorder$DeviceEventStore> storeInfo_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<OafRecorder$DeviceEventStoreInfo, Builder> implements OafRecorder$DeviceEventStoreInfoOrBuilder {
        public Builder addAllStoreInfo(Iterable<? extends OafRecorder$DeviceEventStore> iterable) {
            copyOnWrite();
            ((OafRecorder$DeviceEventStoreInfo) this.instance).addAllStoreInfo(iterable);
            return this;
        }

        public Builder addStoreInfo(OafRecorder$DeviceEventStore oafRecorder$DeviceEventStore) {
            copyOnWrite();
            ((OafRecorder$DeviceEventStoreInfo) this.instance).addStoreInfo(oafRecorder$DeviceEventStore);
            return this;
        }

        public Builder clearStoreInfo() {
            copyOnWrite();
            ((OafRecorder$DeviceEventStoreInfo) this.instance).clearStoreInfo();
            return this;
        }

        @Override // com.heytap.wearable.oaf.proto.OafRecorder$DeviceEventStoreInfoOrBuilder
        public OafRecorder$DeviceEventStore getStoreInfo(int i) {
            return ((OafRecorder$DeviceEventStoreInfo) this.instance).getStoreInfo(i);
        }

        @Override // com.heytap.wearable.oaf.proto.OafRecorder$DeviceEventStoreInfoOrBuilder
        public int getStoreInfoCount() {
            return ((OafRecorder$DeviceEventStoreInfo) this.instance).getStoreInfoCount();
        }

        @Override // com.heytap.wearable.oaf.proto.OafRecorder$DeviceEventStoreInfoOrBuilder
        public List<OafRecorder$DeviceEventStore> getStoreInfoList() {
            return Collections.unmodifiableList(((OafRecorder$DeviceEventStoreInfo) this.instance).getStoreInfoList());
        }

        public Builder removeStoreInfo(int i) {
            copyOnWrite();
            ((OafRecorder$DeviceEventStoreInfo) this.instance).removeStoreInfo(i);
            return this;
        }

        public Builder setStoreInfo(int i, OafRecorder$DeviceEventStore oafRecorder$DeviceEventStore) {
            copyOnWrite();
            ((OafRecorder$DeviceEventStoreInfo) this.instance).setStoreInfo(i, oafRecorder$DeviceEventStore);
            return this;
        }

        private Builder() {
            super(OafRecorder$DeviceEventStoreInfo.DEFAULT_INSTANCE);
        }

        public Builder addStoreInfo(int i, OafRecorder$DeviceEventStore oafRecorder$DeviceEventStore) {
            copyOnWrite();
            ((OafRecorder$DeviceEventStoreInfo) this.instance).addStoreInfo(i, oafRecorder$DeviceEventStore);
            return this;
        }

        public Builder setStoreInfo(int i, OafRecorder$DeviceEventStore.Builder builder) {
            copyOnWrite();
            ((OafRecorder$DeviceEventStoreInfo) this.instance).setStoreInfo(i, builder.build());
            return this;
        }

        public Builder addStoreInfo(OafRecorder$DeviceEventStore.Builder builder) {
            copyOnWrite();
            ((OafRecorder$DeviceEventStoreInfo) this.instance).addStoreInfo(builder.build());
            return this;
        }

        public Builder addStoreInfo(int i, OafRecorder$DeviceEventStore.Builder builder) {
            copyOnWrite();
            ((OafRecorder$DeviceEventStoreInfo) this.instance).addStoreInfo(i, builder.build());
            return this;
        }
    }

    static {
        OafRecorder$DeviceEventStoreInfo oafRecorder$DeviceEventStoreInfo = new OafRecorder$DeviceEventStoreInfo();
        DEFAULT_INSTANCE = oafRecorder$DeviceEventStoreInfo;
        GeneratedMessageLite.registerDefaultInstance(OafRecorder$DeviceEventStoreInfo.class, oafRecorder$DeviceEventStoreInfo);
    }

    private OafRecorder$DeviceEventStoreInfo() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllStoreInfo(Iterable<? extends OafRecorder$DeviceEventStore> iterable) {
        ensureStoreInfoIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.storeInfo_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addStoreInfo(OafRecorder$DeviceEventStore oafRecorder$DeviceEventStore) {
        oafRecorder$DeviceEventStore.getClass();
        ensureStoreInfoIsMutable();
        this.storeInfo_.add(oafRecorder$DeviceEventStore);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStoreInfo() {
        this.storeInfo_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureStoreInfoIsMutable() {
        Internal.ProtobufList<OafRecorder$DeviceEventStore> protobufList = this.storeInfo_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.storeInfo_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static OafRecorder$DeviceEventStoreInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static OafRecorder$DeviceEventStoreInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (OafRecorder$DeviceEventStoreInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static OafRecorder$DeviceEventStoreInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (OafRecorder$DeviceEventStoreInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<OafRecorder$DeviceEventStoreInfo> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeStoreInfo(int i) {
        ensureStoreInfoIsMutable();
        this.storeInfo_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStoreInfo(int i, OafRecorder$DeviceEventStore oafRecorder$DeviceEventStore) {
        oafRecorder$DeviceEventStore.getClass();
        ensureStoreInfoIsMutable();
        this.storeInfo_.set(i, oafRecorder$DeviceEventStore);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = had.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new OafRecorder$DeviceEventStoreInfo();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"storeInfo_", OafRecorder$DeviceEventStore.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<OafRecorder$DeviceEventStoreInfo> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (OafRecorder$DeviceEventStoreInfo.class) {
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

    @Override // com.heytap.wearable.oaf.proto.OafRecorder$DeviceEventStoreInfoOrBuilder
    public OafRecorder$DeviceEventStore getStoreInfo(int i) {
        return this.storeInfo_.get(i);
    }

    @Override // com.heytap.wearable.oaf.proto.OafRecorder$DeviceEventStoreInfoOrBuilder
    public int getStoreInfoCount() {
        return this.storeInfo_.size();
    }

    @Override // com.heytap.wearable.oaf.proto.OafRecorder$DeviceEventStoreInfoOrBuilder
    public List<OafRecorder$DeviceEventStore> getStoreInfoList() {
        return this.storeInfo_;
    }

    public OafRecorder$DeviceEventStoreOrBuilder getStoreInfoOrBuilder(int i) {
        return this.storeInfo_.get(i);
    }

    public List<? extends OafRecorder$DeviceEventStoreOrBuilder> getStoreInfoOrBuilderList() {
        return this.storeInfo_;
    }

    public static Builder newBuilder(OafRecorder$DeviceEventStoreInfo oafRecorder$DeviceEventStoreInfo) {
        return DEFAULT_INSTANCE.createBuilder(oafRecorder$DeviceEventStoreInfo);
    }

    public static OafRecorder$DeviceEventStoreInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OafRecorder$DeviceEventStoreInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static OafRecorder$DeviceEventStoreInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OafRecorder$DeviceEventStoreInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static OafRecorder$DeviceEventStoreInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (OafRecorder$DeviceEventStoreInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addStoreInfo(int i, OafRecorder$DeviceEventStore oafRecorder$DeviceEventStore) {
        oafRecorder$DeviceEventStore.getClass();
        ensureStoreInfoIsMutable();
        this.storeInfo_.add(i, oafRecorder$DeviceEventStore);
    }

    public static OafRecorder$DeviceEventStoreInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OafRecorder$DeviceEventStoreInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static OafRecorder$DeviceEventStoreInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (OafRecorder$DeviceEventStoreInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static OafRecorder$DeviceEventStoreInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OafRecorder$DeviceEventStoreInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static OafRecorder$DeviceEventStoreInfo parseFrom(InputStream inputStream) throws IOException {
        return (OafRecorder$DeviceEventStoreInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static OafRecorder$DeviceEventStoreInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OafRecorder$DeviceEventStoreInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static OafRecorder$DeviceEventStoreInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (OafRecorder$DeviceEventStoreInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static OafRecorder$DeviceEventStoreInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OafRecorder$DeviceEventStoreInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
