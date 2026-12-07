package com.heytap.health.protocol.menstrualcycle;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$Cycle;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$DelCycle;
import com.oplus.aiunit.vision.evb;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class MenstrualCycle$CycleData extends GeneratedMessageLite<MenstrualCycle$CycleData, Builder> implements MenstrualCycle$CycleDataOrBuilder {
    public static final int CYCLELIST_FIELD_NUMBER = 1;
    private static final MenstrualCycle$CycleData DEFAULT_INSTANCE;
    public static final int DELCYCLE_FIELD_NUMBER = 2;
    private static volatile Parser<MenstrualCycle$CycleData> PARSER;
    private Internal.ProtobufList<MenstrualCycle$Cycle> cycleList_ = GeneratedMessageLite.emptyProtobufList();
    private Internal.ProtobufList<MenstrualCycle$DelCycle> delCycle_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<MenstrualCycle$CycleData, Builder> implements MenstrualCycle$CycleDataOrBuilder {
        public Builder addAllCycleList(Iterable<? extends MenstrualCycle$Cycle> iterable) {
            copyOnWrite();
            ((MenstrualCycle$CycleData) this.instance).addAllCycleList(iterable);
            return this;
        }

        public Builder addAllDelCycle(Iterable<? extends MenstrualCycle$DelCycle> iterable) {
            copyOnWrite();
            ((MenstrualCycle$CycleData) this.instance).addAllDelCycle(iterable);
            return this;
        }

        public Builder addCycleList(MenstrualCycle$Cycle menstrualCycle$Cycle) {
            copyOnWrite();
            ((MenstrualCycle$CycleData) this.instance).addCycleList(menstrualCycle$Cycle);
            return this;
        }

        public Builder addDelCycle(MenstrualCycle$DelCycle menstrualCycle$DelCycle) {
            copyOnWrite();
            ((MenstrualCycle$CycleData) this.instance).addDelCycle(menstrualCycle$DelCycle);
            return this;
        }

        public Builder clearCycleList() {
            copyOnWrite();
            ((MenstrualCycle$CycleData) this.instance).clearCycleList();
            return this;
        }

        public Builder clearDelCycle() {
            copyOnWrite();
            ((MenstrualCycle$CycleData) this.instance).clearDelCycle();
            return this;
        }

        @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$CycleDataOrBuilder
        public MenstrualCycle$Cycle getCycleList(int i) {
            return ((MenstrualCycle$CycleData) this.instance).getCycleList(i);
        }

        @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$CycleDataOrBuilder
        public int getCycleListCount() {
            return ((MenstrualCycle$CycleData) this.instance).getCycleListCount();
        }

        @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$CycleDataOrBuilder
        public List<MenstrualCycle$Cycle> getCycleListList() {
            return Collections.unmodifiableList(((MenstrualCycle$CycleData) this.instance).getCycleListList());
        }

        @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$CycleDataOrBuilder
        public MenstrualCycle$DelCycle getDelCycle(int i) {
            return ((MenstrualCycle$CycleData) this.instance).getDelCycle(i);
        }

        @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$CycleDataOrBuilder
        public int getDelCycleCount() {
            return ((MenstrualCycle$CycleData) this.instance).getDelCycleCount();
        }

        @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$CycleDataOrBuilder
        public List<MenstrualCycle$DelCycle> getDelCycleList() {
            return Collections.unmodifiableList(((MenstrualCycle$CycleData) this.instance).getDelCycleList());
        }

        public Builder removeCycleList(int i) {
            copyOnWrite();
            ((MenstrualCycle$CycleData) this.instance).removeCycleList(i);
            return this;
        }

        public Builder removeDelCycle(int i) {
            copyOnWrite();
            ((MenstrualCycle$CycleData) this.instance).removeDelCycle(i);
            return this;
        }

        public Builder setCycleList(int i, MenstrualCycle$Cycle menstrualCycle$Cycle) {
            copyOnWrite();
            ((MenstrualCycle$CycleData) this.instance).setCycleList(i, menstrualCycle$Cycle);
            return this;
        }

        public Builder setDelCycle(int i, MenstrualCycle$DelCycle menstrualCycle$DelCycle) {
            copyOnWrite();
            ((MenstrualCycle$CycleData) this.instance).setDelCycle(i, menstrualCycle$DelCycle);
            return this;
        }

        private Builder() {
            super(MenstrualCycle$CycleData.DEFAULT_INSTANCE);
        }

        public Builder addCycleList(int i, MenstrualCycle$Cycle menstrualCycle$Cycle) {
            copyOnWrite();
            ((MenstrualCycle$CycleData) this.instance).addCycleList(i, menstrualCycle$Cycle);
            return this;
        }

        public Builder addDelCycle(int i, MenstrualCycle$DelCycle menstrualCycle$DelCycle) {
            copyOnWrite();
            ((MenstrualCycle$CycleData) this.instance).addDelCycle(i, menstrualCycle$DelCycle);
            return this;
        }

        public Builder setCycleList(int i, MenstrualCycle$Cycle.Builder builder) {
            copyOnWrite();
            ((MenstrualCycle$CycleData) this.instance).setCycleList(i, builder.build());
            return this;
        }

        public Builder setDelCycle(int i, MenstrualCycle$DelCycle.Builder builder) {
            copyOnWrite();
            ((MenstrualCycle$CycleData) this.instance).setDelCycle(i, builder.build());
            return this;
        }

        public Builder addCycleList(MenstrualCycle$Cycle.Builder builder) {
            copyOnWrite();
            ((MenstrualCycle$CycleData) this.instance).addCycleList(builder.build());
            return this;
        }

        public Builder addDelCycle(MenstrualCycle$DelCycle.Builder builder) {
            copyOnWrite();
            ((MenstrualCycle$CycleData) this.instance).addDelCycle(builder.build());
            return this;
        }

        public Builder addCycleList(int i, MenstrualCycle$Cycle.Builder builder) {
            copyOnWrite();
            ((MenstrualCycle$CycleData) this.instance).addCycleList(i, builder.build());
            return this;
        }

        public Builder addDelCycle(int i, MenstrualCycle$DelCycle.Builder builder) {
            copyOnWrite();
            ((MenstrualCycle$CycleData) this.instance).addDelCycle(i, builder.build());
            return this;
        }
    }

    static {
        MenstrualCycle$CycleData menstrualCycle$CycleData = new MenstrualCycle$CycleData();
        DEFAULT_INSTANCE = menstrualCycle$CycleData;
        GeneratedMessageLite.registerDefaultInstance(MenstrualCycle$CycleData.class, menstrualCycle$CycleData);
    }

    private MenstrualCycle$CycleData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllCycleList(Iterable<? extends MenstrualCycle$Cycle> iterable) {
        ensureCycleListIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.cycleList_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllDelCycle(Iterable<? extends MenstrualCycle$DelCycle> iterable) {
        ensureDelCycleIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.delCycle_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addCycleList(MenstrualCycle$Cycle menstrualCycle$Cycle) {
        menstrualCycle$Cycle.getClass();
        ensureCycleListIsMutable();
        this.cycleList_.add(menstrualCycle$Cycle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addDelCycle(MenstrualCycle$DelCycle menstrualCycle$DelCycle) {
        menstrualCycle$DelCycle.getClass();
        ensureDelCycleIsMutable();
        this.delCycle_.add(menstrualCycle$DelCycle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCycleList() {
        this.cycleList_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDelCycle() {
        this.delCycle_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureCycleListIsMutable() {
        Internal.ProtobufList<MenstrualCycle$Cycle> protobufList = this.cycleList_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.cycleList_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    private void ensureDelCycleIsMutable() {
        Internal.ProtobufList<MenstrualCycle$DelCycle> protobufList = this.delCycle_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.delCycle_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static MenstrualCycle$CycleData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static MenstrualCycle$CycleData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (MenstrualCycle$CycleData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MenstrualCycle$CycleData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (MenstrualCycle$CycleData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<MenstrualCycle$CycleData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeCycleList(int i) {
        ensureCycleListIsMutable();
        this.cycleList_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeDelCycle(int i) {
        ensureDelCycleIsMutable();
        this.delCycle_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCycleList(int i, MenstrualCycle$Cycle menstrualCycle$Cycle) {
        menstrualCycle$Cycle.getClass();
        ensureCycleListIsMutable();
        this.cycleList_.set(i, menstrualCycle$Cycle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDelCycle(int i, MenstrualCycle$DelCycle menstrualCycle$DelCycle) {
        menstrualCycle$DelCycle.getClass();
        ensureDelCycleIsMutable();
        this.delCycle_.set(i, menstrualCycle$DelCycle);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = evb.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new MenstrualCycle$CycleData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001b\u0002\u001b", new Object[]{"cycleList_", MenstrualCycle$Cycle.class, "delCycle_", MenstrualCycle$DelCycle.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<MenstrualCycle$CycleData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (MenstrualCycle$CycleData.class) {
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

    @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$CycleDataOrBuilder
    public MenstrualCycle$Cycle getCycleList(int i) {
        return this.cycleList_.get(i);
    }

    @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$CycleDataOrBuilder
    public int getCycleListCount() {
        return this.cycleList_.size();
    }

    @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$CycleDataOrBuilder
    public List<MenstrualCycle$Cycle> getCycleListList() {
        return this.cycleList_;
    }

    public MenstrualCycle$CycleOrBuilder getCycleListOrBuilder(int i) {
        return this.cycleList_.get(i);
    }

    public List<? extends MenstrualCycle$CycleOrBuilder> getCycleListOrBuilderList() {
        return this.cycleList_;
    }

    @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$CycleDataOrBuilder
    public MenstrualCycle$DelCycle getDelCycle(int i) {
        return this.delCycle_.get(i);
    }

    @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$CycleDataOrBuilder
    public int getDelCycleCount() {
        return this.delCycle_.size();
    }

    @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$CycleDataOrBuilder
    public List<MenstrualCycle$DelCycle> getDelCycleList() {
        return this.delCycle_;
    }

    public MenstrualCycle$DelCycleOrBuilder getDelCycleOrBuilder(int i) {
        return this.delCycle_.get(i);
    }

    public List<? extends MenstrualCycle$DelCycleOrBuilder> getDelCycleOrBuilderList() {
        return this.delCycle_;
    }

    public static Builder newBuilder(MenstrualCycle$CycleData menstrualCycle$CycleData) {
        return DEFAULT_INSTANCE.createBuilder(menstrualCycle$CycleData);
    }

    public static MenstrualCycle$CycleData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (MenstrualCycle$CycleData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static MenstrualCycle$CycleData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MenstrualCycle$CycleData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static MenstrualCycle$CycleData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (MenstrualCycle$CycleData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addCycleList(int i, MenstrualCycle$Cycle menstrualCycle$Cycle) {
        menstrualCycle$Cycle.getClass();
        ensureCycleListIsMutable();
        this.cycleList_.add(i, menstrualCycle$Cycle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addDelCycle(int i, MenstrualCycle$DelCycle menstrualCycle$DelCycle) {
        menstrualCycle$DelCycle.getClass();
        ensureDelCycleIsMutable();
        this.delCycle_.add(i, menstrualCycle$DelCycle);
    }

    public static MenstrualCycle$CycleData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MenstrualCycle$CycleData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static MenstrualCycle$CycleData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (MenstrualCycle$CycleData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MenstrualCycle$CycleData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MenstrualCycle$CycleData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static MenstrualCycle$CycleData parseFrom(InputStream inputStream) throws IOException {
        return (MenstrualCycle$CycleData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MenstrualCycle$CycleData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (MenstrualCycle$CycleData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static MenstrualCycle$CycleData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (MenstrualCycle$CycleData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static MenstrualCycle$CycleData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (MenstrualCycle$CycleData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
