package com.heytap.health.protocol.fitness;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SportStatToDeviceItem;
import com.oplus.aiunit.vision.iv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class FitnessProtoV2$SportStatListToDevice extends GeneratedMessageLite<FitnessProtoV2$SportStatListToDevice, Builder> implements FitnessProtoV2$SportStatListToDeviceOrBuilder {
    public static final int DATA_FIELD_NUMBER = 1;
    private static final FitnessProtoV2$SportStatListToDevice DEFAULT_INSTANCE;
    private static volatile Parser<FitnessProtoV2$SportStatListToDevice> PARSER;
    private Internal.ProtobufList<FitnessProtoV2$SportStatToDeviceItem> data_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProtoV2$SportStatListToDevice, Builder> implements FitnessProtoV2$SportStatListToDeviceOrBuilder {
        public Builder addAllData(Iterable<? extends FitnessProtoV2$SportStatToDeviceItem> iterable) {
            copyOnWrite();
            ((FitnessProtoV2$SportStatListToDevice) this.instance).addAllData(iterable);
            return this;
        }

        public Builder addData(FitnessProtoV2$SportStatToDeviceItem fitnessProtoV2$SportStatToDeviceItem) {
            copyOnWrite();
            ((FitnessProtoV2$SportStatListToDevice) this.instance).addData(fitnessProtoV2$SportStatToDeviceItem);
            return this;
        }

        public Builder clearData() {
            copyOnWrite();
            ((FitnessProtoV2$SportStatListToDevice) this.instance).clearData();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportStatListToDeviceOrBuilder
        public FitnessProtoV2$SportStatToDeviceItem getData(int i) {
            return ((FitnessProtoV2$SportStatListToDevice) this.instance).getData(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportStatListToDeviceOrBuilder
        public int getDataCount() {
            return ((FitnessProtoV2$SportStatListToDevice) this.instance).getDataCount();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportStatListToDeviceOrBuilder
        public List<FitnessProtoV2$SportStatToDeviceItem> getDataList() {
            return Collections.unmodifiableList(((FitnessProtoV2$SportStatListToDevice) this.instance).getDataList());
        }

        public Builder removeData(int i) {
            copyOnWrite();
            ((FitnessProtoV2$SportStatListToDevice) this.instance).removeData(i);
            return this;
        }

        public Builder setData(int i, FitnessProtoV2$SportStatToDeviceItem fitnessProtoV2$SportStatToDeviceItem) {
            copyOnWrite();
            ((FitnessProtoV2$SportStatListToDevice) this.instance).setData(i, fitnessProtoV2$SportStatToDeviceItem);
            return this;
        }

        private Builder() {
            super(FitnessProtoV2$SportStatListToDevice.DEFAULT_INSTANCE);
        }

        public Builder addData(int i, FitnessProtoV2$SportStatToDeviceItem fitnessProtoV2$SportStatToDeviceItem) {
            copyOnWrite();
            ((FitnessProtoV2$SportStatListToDevice) this.instance).addData(i, fitnessProtoV2$SportStatToDeviceItem);
            return this;
        }

        public Builder setData(int i, FitnessProtoV2$SportStatToDeviceItem.Builder builder) {
            copyOnWrite();
            ((FitnessProtoV2$SportStatListToDevice) this.instance).setData(i, builder.build());
            return this;
        }

        public Builder addData(FitnessProtoV2$SportStatToDeviceItem.Builder builder) {
            copyOnWrite();
            ((FitnessProtoV2$SportStatListToDevice) this.instance).addData(builder.build());
            return this;
        }

        public Builder addData(int i, FitnessProtoV2$SportStatToDeviceItem.Builder builder) {
            copyOnWrite();
            ((FitnessProtoV2$SportStatListToDevice) this.instance).addData(i, builder.build());
            return this;
        }
    }

    static {
        FitnessProtoV2$SportStatListToDevice fitnessProtoV2$SportStatListToDevice = new FitnessProtoV2$SportStatListToDevice();
        DEFAULT_INSTANCE = fitnessProtoV2$SportStatListToDevice;
        GeneratedMessageLite.registerDefaultInstance(FitnessProtoV2$SportStatListToDevice.class, fitnessProtoV2$SportStatListToDevice);
    }

    private FitnessProtoV2$SportStatListToDevice() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllData(Iterable<? extends FitnessProtoV2$SportStatToDeviceItem> iterable) {
        ensureDataIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.data_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(FitnessProtoV2$SportStatToDeviceItem fitnessProtoV2$SportStatToDeviceItem) {
        fitnessProtoV2$SportStatToDeviceItem.getClass();
        ensureDataIsMutable();
        this.data_.add(fitnessProtoV2$SportStatToDeviceItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearData() {
        this.data_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureDataIsMutable() {
        Internal.ProtobufList<FitnessProtoV2$SportStatToDeviceItem> protobufList = this.data_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.data_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static FitnessProtoV2$SportStatListToDevice getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProtoV2$SportStatListToDevice parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProtoV2$SportStatListToDevice) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProtoV2$SportStatListToDevice parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$SportStatListToDevice) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProtoV2$SportStatListToDevice> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeData(int i) {
        ensureDataIsMutable();
        this.data_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setData(int i, FitnessProtoV2$SportStatToDeviceItem fitnessProtoV2$SportStatToDeviceItem) {
        fitnessProtoV2$SportStatToDeviceItem.getClass();
        ensureDataIsMutable();
        this.data_.set(i, fitnessProtoV2$SportStatToDeviceItem);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = iv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProtoV2$SportStatListToDevice();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"data_", FitnessProtoV2$SportStatToDeviceItem.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProtoV2$SportStatListToDevice> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProtoV2$SportStatListToDevice.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportStatListToDeviceOrBuilder
    public FitnessProtoV2$SportStatToDeviceItem getData(int i) {
        return this.data_.get(i);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportStatListToDeviceOrBuilder
    public int getDataCount() {
        return this.data_.size();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportStatListToDeviceOrBuilder
    public List<FitnessProtoV2$SportStatToDeviceItem> getDataList() {
        return this.data_;
    }

    public FitnessProtoV2$SportStatToDeviceItemOrBuilder getDataOrBuilder(int i) {
        return this.data_.get(i);
    }

    public List<? extends FitnessProtoV2$SportStatToDeviceItemOrBuilder> getDataOrBuilderList() {
        return this.data_;
    }

    public static Builder newBuilder(FitnessProtoV2$SportStatListToDevice fitnessProtoV2$SportStatListToDevice) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProtoV2$SportStatListToDevice);
    }

    public static FitnessProtoV2$SportStatListToDevice parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProtoV2$SportStatListToDevice) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProtoV2$SportStatListToDevice parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$SportStatListToDevice) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProtoV2$SportStatListToDevice parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$SportStatListToDevice) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(int i, FitnessProtoV2$SportStatToDeviceItem fitnessProtoV2$SportStatToDeviceItem) {
        fitnessProtoV2$SportStatToDeviceItem.getClass();
        ensureDataIsMutable();
        this.data_.add(i, fitnessProtoV2$SportStatToDeviceItem);
    }

    public static FitnessProtoV2$SportStatListToDevice parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$SportStatListToDevice) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProtoV2$SportStatListToDevice parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$SportStatListToDevice) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProtoV2$SportStatListToDevice parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$SportStatListToDevice) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProtoV2$SportStatListToDevice parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProtoV2$SportStatListToDevice) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProtoV2$SportStatListToDevice parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProtoV2$SportStatListToDevice) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProtoV2$SportStatListToDevice parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProtoV2$SportStatListToDevice) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProtoV2$SportStatListToDevice parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProtoV2$SportStatListToDevice) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
