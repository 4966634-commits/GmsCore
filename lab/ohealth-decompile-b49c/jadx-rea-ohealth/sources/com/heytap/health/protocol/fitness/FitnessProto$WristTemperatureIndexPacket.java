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
import com.heytap.health.protocol.fitness.FitnessProto$WristTemperatureIndex;
import com.oplus.aiunit.vision.gv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class FitnessProto$WristTemperatureIndexPacket extends GeneratedMessageLite<FitnessProto$WristTemperatureIndexPacket, Builder> implements FitnessProto$WristTemperatureIndexPacketOrBuilder {
    private static final FitnessProto$WristTemperatureIndexPacket DEFAULT_INSTANCE;
    public static final int INDEX_FIELD_NUMBER = 1;
    private static volatile Parser<FitnessProto$WristTemperatureIndexPacket> PARSER = null;
    public static final int RECORDS_FIELD_NUMBER = 2;
    private int index_;
    private Internal.ProtobufList<FitnessProto$WristTemperatureIndex> records_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProto$WristTemperatureIndexPacket, Builder> implements FitnessProto$WristTemperatureIndexPacketOrBuilder {
        public Builder addAllRecords(Iterable<? extends FitnessProto$WristTemperatureIndex> iterable) {
            copyOnWrite();
            ((FitnessProto$WristTemperatureIndexPacket) this.instance).addAllRecords(iterable);
            return this;
        }

        public Builder addRecords(FitnessProto$WristTemperatureIndex fitnessProto$WristTemperatureIndex) {
            copyOnWrite();
            ((FitnessProto$WristTemperatureIndexPacket) this.instance).addRecords(fitnessProto$WristTemperatureIndex);
            return this;
        }

        public Builder clearIndex() {
            copyOnWrite();
            ((FitnessProto$WristTemperatureIndexPacket) this.instance).clearIndex();
            return this;
        }

        public Builder clearRecords() {
            copyOnWrite();
            ((FitnessProto$WristTemperatureIndexPacket) this.instance).clearRecords();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$WristTemperatureIndexPacketOrBuilder
        public int getIndex() {
            return ((FitnessProto$WristTemperatureIndexPacket) this.instance).getIndex();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$WristTemperatureIndexPacketOrBuilder
        public FitnessProto$WristTemperatureIndex getRecords(int i) {
            return ((FitnessProto$WristTemperatureIndexPacket) this.instance).getRecords(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$WristTemperatureIndexPacketOrBuilder
        public int getRecordsCount() {
            return ((FitnessProto$WristTemperatureIndexPacket) this.instance).getRecordsCount();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$WristTemperatureIndexPacketOrBuilder
        public List<FitnessProto$WristTemperatureIndex> getRecordsList() {
            return Collections.unmodifiableList(((FitnessProto$WristTemperatureIndexPacket) this.instance).getRecordsList());
        }

        public Builder removeRecords(int i) {
            copyOnWrite();
            ((FitnessProto$WristTemperatureIndexPacket) this.instance).removeRecords(i);
            return this;
        }

        public Builder setIndex(int i) {
            copyOnWrite();
            ((FitnessProto$WristTemperatureIndexPacket) this.instance).setIndex(i);
            return this;
        }

        public Builder setRecords(int i, FitnessProto$WristTemperatureIndex fitnessProto$WristTemperatureIndex) {
            copyOnWrite();
            ((FitnessProto$WristTemperatureIndexPacket) this.instance).setRecords(i, fitnessProto$WristTemperatureIndex);
            return this;
        }

        private Builder() {
            super(FitnessProto$WristTemperatureIndexPacket.DEFAULT_INSTANCE);
        }

        public Builder addRecords(int i, FitnessProto$WristTemperatureIndex fitnessProto$WristTemperatureIndex) {
            copyOnWrite();
            ((FitnessProto$WristTemperatureIndexPacket) this.instance).addRecords(i, fitnessProto$WristTemperatureIndex);
            return this;
        }

        public Builder setRecords(int i, FitnessProto$WristTemperatureIndex.Builder builder) {
            copyOnWrite();
            ((FitnessProto$WristTemperatureIndexPacket) this.instance).setRecords(i, builder.build());
            return this;
        }

        public Builder addRecords(FitnessProto$WristTemperatureIndex.Builder builder) {
            copyOnWrite();
            ((FitnessProto$WristTemperatureIndexPacket) this.instance).addRecords(builder.build());
            return this;
        }

        public Builder addRecords(int i, FitnessProto$WristTemperatureIndex.Builder builder) {
            copyOnWrite();
            ((FitnessProto$WristTemperatureIndexPacket) this.instance).addRecords(i, builder.build());
            return this;
        }
    }

    static {
        FitnessProto$WristTemperatureIndexPacket fitnessProto$WristTemperatureIndexPacket = new FitnessProto$WristTemperatureIndexPacket();
        DEFAULT_INSTANCE = fitnessProto$WristTemperatureIndexPacket;
        GeneratedMessageLite.registerDefaultInstance(FitnessProto$WristTemperatureIndexPacket.class, fitnessProto$WristTemperatureIndexPacket);
    }

    private FitnessProto$WristTemperatureIndexPacket() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllRecords(Iterable<? extends FitnessProto$WristTemperatureIndex> iterable) {
        ensureRecordsIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.records_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRecords(FitnessProto$WristTemperatureIndex fitnessProto$WristTemperatureIndex) {
        fitnessProto$WristTemperatureIndex.getClass();
        ensureRecordsIsMutable();
        this.records_.add(fitnessProto$WristTemperatureIndex);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIndex() {
        this.index_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRecords() {
        this.records_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureRecordsIsMutable() {
        Internal.ProtobufList<FitnessProto$WristTemperatureIndex> protobufList = this.records_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.records_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static FitnessProto$WristTemperatureIndexPacket getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProto$WristTemperatureIndexPacket parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$WristTemperatureIndexPacket) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$WristTemperatureIndexPacket parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProto$WristTemperatureIndexPacket) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProto$WristTemperatureIndexPacket> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeRecords(int i) {
        ensureRecordsIsMutable();
        this.records_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIndex(int i) {
        this.index_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRecords(int i, FitnessProto$WristTemperatureIndex fitnessProto$WristTemperatureIndex) {
        fitnessProto$WristTemperatureIndex.getClass();
        ensureRecordsIsMutable();
        this.records_.set(i, fitnessProto$WristTemperatureIndex);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = gv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProto$WristTemperatureIndexPacket();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{TableInfo.Index.DEFAULT_PREFIX, "records_", FitnessProto$WristTemperatureIndex.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProto$WristTemperatureIndexPacket> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProto$WristTemperatureIndexPacket.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProto$WristTemperatureIndexPacketOrBuilder
    public int getIndex() {
        return this.index_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$WristTemperatureIndexPacketOrBuilder
    public FitnessProto$WristTemperatureIndex getRecords(int i) {
        return this.records_.get(i);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$WristTemperatureIndexPacketOrBuilder
    public int getRecordsCount() {
        return this.records_.size();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$WristTemperatureIndexPacketOrBuilder
    public List<FitnessProto$WristTemperatureIndex> getRecordsList() {
        return this.records_;
    }

    public FitnessProto$WristTemperatureIndexOrBuilder getRecordsOrBuilder(int i) {
        return this.records_.get(i);
    }

    public List<? extends FitnessProto$WristTemperatureIndexOrBuilder> getRecordsOrBuilderList() {
        return this.records_;
    }

    public static Builder newBuilder(FitnessProto$WristTemperatureIndexPacket fitnessProto$WristTemperatureIndexPacket) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProto$WristTemperatureIndexPacket);
    }

    public static FitnessProto$WristTemperatureIndexPacket parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$WristTemperatureIndexPacket) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$WristTemperatureIndexPacket parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$WristTemperatureIndexPacket) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProto$WristTemperatureIndexPacket parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProto$WristTemperatureIndexPacket) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRecords(int i, FitnessProto$WristTemperatureIndex fitnessProto$WristTemperatureIndex) {
        fitnessProto$WristTemperatureIndex.getClass();
        ensureRecordsIsMutable();
        this.records_.add(i, fitnessProto$WristTemperatureIndex);
    }

    public static FitnessProto$WristTemperatureIndexPacket parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$WristTemperatureIndexPacket) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProto$WristTemperatureIndexPacket parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProto$WristTemperatureIndexPacket) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProto$WristTemperatureIndexPacket parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$WristTemperatureIndexPacket) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProto$WristTemperatureIndexPacket parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$WristTemperatureIndexPacket) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$WristTemperatureIndexPacket parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$WristTemperatureIndexPacket) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$WristTemperatureIndexPacket parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProto$WristTemperatureIndexPacket) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProto$WristTemperatureIndexPacket parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$WristTemperatureIndexPacket) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
