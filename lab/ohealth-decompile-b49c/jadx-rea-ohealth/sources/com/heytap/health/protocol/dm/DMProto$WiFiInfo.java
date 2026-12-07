package com.heytap.health.protocol.dm;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.dm.DMProto$WiFiConfig;
import com.oplus.aiunit.vision.hq4;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class DMProto$WiFiInfo extends GeneratedMessageLite<DMProto$WiFiInfo, Builder> implements DMProto$WiFiInfoOrBuilder {
    public static final int CONFIGS_FIELD_NUMBER = 2;
    private static final DMProto$WiFiInfo DEFAULT_INSTANCE;
    public static final int KEY_FIELD_NUMBER = 1;
    private static volatile Parser<DMProto$WiFiInfo> PARSER;
    private String key_ = "";
    private Internal.ProtobufList<DMProto$WiFiConfig> configs_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<DMProto$WiFiInfo, Builder> implements DMProto$WiFiInfoOrBuilder {
        public Builder addAllConfigs(Iterable<? extends DMProto$WiFiConfig> iterable) {
            copyOnWrite();
            ((DMProto$WiFiInfo) this.instance).addAllConfigs(iterable);
            return this;
        }

        public Builder addConfigs(DMProto$WiFiConfig dMProto$WiFiConfig) {
            copyOnWrite();
            ((DMProto$WiFiInfo) this.instance).addConfigs(dMProto$WiFiConfig);
            return this;
        }

        public Builder clearConfigs() {
            copyOnWrite();
            ((DMProto$WiFiInfo) this.instance).clearConfigs();
            return this;
        }

        public Builder clearKey() {
            copyOnWrite();
            ((DMProto$WiFiInfo) this.instance).clearKey();
            return this;
        }

        @Override // com.heytap.health.protocol.dm.DMProto$WiFiInfoOrBuilder
        public DMProto$WiFiConfig getConfigs(int i) {
            return ((DMProto$WiFiInfo) this.instance).getConfigs(i);
        }

        @Override // com.heytap.health.protocol.dm.DMProto$WiFiInfoOrBuilder
        public int getConfigsCount() {
            return ((DMProto$WiFiInfo) this.instance).getConfigsCount();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$WiFiInfoOrBuilder
        public List<DMProto$WiFiConfig> getConfigsList() {
            return Collections.unmodifiableList(((DMProto$WiFiInfo) this.instance).getConfigsList());
        }

        @Override // com.heytap.health.protocol.dm.DMProto$WiFiInfoOrBuilder
        public String getKey() {
            return ((DMProto$WiFiInfo) this.instance).getKey();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$WiFiInfoOrBuilder
        public ByteString getKeyBytes() {
            return ((DMProto$WiFiInfo) this.instance).getKeyBytes();
        }

        public Builder removeConfigs(int i) {
            copyOnWrite();
            ((DMProto$WiFiInfo) this.instance).removeConfigs(i);
            return this;
        }

        public Builder setConfigs(int i, DMProto$WiFiConfig dMProto$WiFiConfig) {
            copyOnWrite();
            ((DMProto$WiFiInfo) this.instance).setConfigs(i, dMProto$WiFiConfig);
            return this;
        }

        public Builder setKey(String str) {
            copyOnWrite();
            ((DMProto$WiFiInfo) this.instance).setKey(str);
            return this;
        }

        public Builder setKeyBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DMProto$WiFiInfo) this.instance).setKeyBytes(byteString);
            return this;
        }

        private Builder() {
            super(DMProto$WiFiInfo.DEFAULT_INSTANCE);
        }

        public Builder addConfigs(int i, DMProto$WiFiConfig dMProto$WiFiConfig) {
            copyOnWrite();
            ((DMProto$WiFiInfo) this.instance).addConfigs(i, dMProto$WiFiConfig);
            return this;
        }

        public Builder setConfigs(int i, DMProto$WiFiConfig.Builder builder) {
            copyOnWrite();
            ((DMProto$WiFiInfo) this.instance).setConfigs(i, builder.build());
            return this;
        }

        public Builder addConfigs(DMProto$WiFiConfig.Builder builder) {
            copyOnWrite();
            ((DMProto$WiFiInfo) this.instance).addConfigs(builder.build());
            return this;
        }

        public Builder addConfigs(int i, DMProto$WiFiConfig.Builder builder) {
            copyOnWrite();
            ((DMProto$WiFiInfo) this.instance).addConfigs(i, builder.build());
            return this;
        }
    }

    static {
        DMProto$WiFiInfo dMProto$WiFiInfo = new DMProto$WiFiInfo();
        DEFAULT_INSTANCE = dMProto$WiFiInfo;
        GeneratedMessageLite.registerDefaultInstance(DMProto$WiFiInfo.class, dMProto$WiFiInfo);
    }

    private DMProto$WiFiInfo() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllConfigs(Iterable<? extends DMProto$WiFiConfig> iterable) {
        ensureConfigsIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.configs_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addConfigs(DMProto$WiFiConfig dMProto$WiFiConfig) {
        dMProto$WiFiConfig.getClass();
        ensureConfigsIsMutable();
        this.configs_.add(dMProto$WiFiConfig);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearConfigs() {
        this.configs_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearKey() {
        this.key_ = getDefaultInstance().getKey();
    }

    private void ensureConfigsIsMutable() {
        Internal.ProtobufList<DMProto$WiFiConfig> protobufList = this.configs_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.configs_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static DMProto$WiFiInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static DMProto$WiFiInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DMProto$WiFiInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$WiFiInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DMProto$WiFiInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<DMProto$WiFiInfo> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeConfigs(int i) {
        ensureConfigsIsMutable();
        this.configs_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setConfigs(int i, DMProto$WiFiConfig dMProto$WiFiConfig) {
        dMProto$WiFiConfig.getClass();
        ensureConfigsIsMutable();
        this.configs_.set(i, dMProto$WiFiConfig);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setKey(String str) {
        str.getClass();
        this.key_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setKeyBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.key_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = hq4.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new DMProto$WiFiInfo();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002\u001b", new Object[]{"key_", "configs_", DMProto$WiFiConfig.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DMProto$WiFiInfo> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DMProto$WiFiInfo.class) {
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

    @Override // com.heytap.health.protocol.dm.DMProto$WiFiInfoOrBuilder
    public DMProto$WiFiConfig getConfigs(int i) {
        return this.configs_.get(i);
    }

    @Override // com.heytap.health.protocol.dm.DMProto$WiFiInfoOrBuilder
    public int getConfigsCount() {
        return this.configs_.size();
    }

    @Override // com.heytap.health.protocol.dm.DMProto$WiFiInfoOrBuilder
    public List<DMProto$WiFiConfig> getConfigsList() {
        return this.configs_;
    }

    public DMProto$WiFiConfigOrBuilder getConfigsOrBuilder(int i) {
        return this.configs_.get(i);
    }

    public List<? extends DMProto$WiFiConfigOrBuilder> getConfigsOrBuilderList() {
        return this.configs_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$WiFiInfoOrBuilder
    public String getKey() {
        return this.key_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$WiFiInfoOrBuilder
    public ByteString getKeyBytes() {
        return ByteString.copyFromUtf8(this.key_);
    }

    public static Builder newBuilder(DMProto$WiFiInfo dMProto$WiFiInfo) {
        return DEFAULT_INSTANCE.createBuilder(dMProto$WiFiInfo);
    }

    public static DMProto$WiFiInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$WiFiInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$WiFiInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$WiFiInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DMProto$WiFiInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DMProto$WiFiInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addConfigs(int i, DMProto$WiFiConfig dMProto$WiFiConfig) {
        dMProto$WiFiConfig.getClass();
        ensureConfigsIsMutable();
        this.configs_.add(i, dMProto$WiFiConfig);
    }

    public static DMProto$WiFiInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$WiFiInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DMProto$WiFiInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DMProto$WiFiInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DMProto$WiFiInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$WiFiInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DMProto$WiFiInfo parseFrom(InputStream inputStream) throws IOException {
        return (DMProto$WiFiInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$WiFiInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$WiFiInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$WiFiInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DMProto$WiFiInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DMProto$WiFiInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$WiFiInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
