package com.heytap.health.protocol.menstrualcycle;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$CycleV2;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$PeriodV2;
import com.oplus.aiunit.vision.evb;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class MenstrualCycle$CycleDataV2 extends GeneratedMessageLite<MenstrualCycle$CycleDataV2, Builder> implements MenstrualCycle$CycleDataV2OrBuilder {
    public static final int CYCLELIST_FIELD_NUMBER = 1;
    private static final MenstrualCycle$CycleDataV2 DEFAULT_INSTANCE;
    public static final int DELPERIOD_FIELD_NUMBER = 2;
    private static volatile Parser<MenstrualCycle$CycleDataV2> PARSER;
    private Internal.ProtobufList<MenstrualCycle$CycleV2> cycleList_ = GeneratedMessageLite.emptyProtobufList();
    private Internal.ProtobufList<MenstrualCycle$PeriodV2> delPeriod_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<MenstrualCycle$CycleDataV2, Builder> implements MenstrualCycle$CycleDataV2OrBuilder {
        public Builder addAllCycleList(Iterable<? extends MenstrualCycle$CycleV2> iterable) {
            copyOnWrite();
            ((MenstrualCycle$CycleDataV2) this.instance).addAllCycleList(iterable);
            return this;
        }

        public Builder addAllDelPeriod(Iterable<? extends MenstrualCycle$PeriodV2> iterable) {
            copyOnWrite();
            ((MenstrualCycle$CycleDataV2) this.instance).addAllDelPeriod(iterable);
            return this;
        }

        public Builder addCycleList(MenstrualCycle$CycleV2 menstrualCycle$CycleV2) {
            copyOnWrite();
            ((MenstrualCycle$CycleDataV2) this.instance).addCycleList(menstrualCycle$CycleV2);
            return this;
        }

        public Builder addDelPeriod(MenstrualCycle$PeriodV2 menstrualCycle$PeriodV2) {
            copyOnWrite();
            ((MenstrualCycle$CycleDataV2) this.instance).addDelPeriod(menstrualCycle$PeriodV2);
            return this;
        }

        public Builder clearCycleList() {
            copyOnWrite();
            ((MenstrualCycle$CycleDataV2) this.instance).clearCycleList();
            return this;
        }

        public Builder clearDelPeriod() {
            copyOnWrite();
            ((MenstrualCycle$CycleDataV2) this.instance).clearDelPeriod();
            return this;
        }

        @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$CycleDataV2OrBuilder
        public MenstrualCycle$CycleV2 getCycleList(int i) {
            return ((MenstrualCycle$CycleDataV2) this.instance).getCycleList(i);
        }

        @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$CycleDataV2OrBuilder
        public int getCycleListCount() {
            return ((MenstrualCycle$CycleDataV2) this.instance).getCycleListCount();
        }

        @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$CycleDataV2OrBuilder
        public List<MenstrualCycle$CycleV2> getCycleListList() {
            return Collections.unmodifiableList(((MenstrualCycle$CycleDataV2) this.instance).getCycleListList());
        }

        @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$CycleDataV2OrBuilder
        public MenstrualCycle$PeriodV2 getDelPeriod(int i) {
            return ((MenstrualCycle$CycleDataV2) this.instance).getDelPeriod(i);
        }

        @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$CycleDataV2OrBuilder
        public int getDelPeriodCount() {
            return ((MenstrualCycle$CycleDataV2) this.instance).getDelPeriodCount();
        }

        @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$CycleDataV2OrBuilder
        public List<MenstrualCycle$PeriodV2> getDelPeriodList() {
            return Collections.unmodifiableList(((MenstrualCycle$CycleDataV2) this.instance).getDelPeriodList());
        }

        public Builder removeCycleList(int i) {
            copyOnWrite();
            ((MenstrualCycle$CycleDataV2) this.instance).removeCycleList(i);
            return this;
        }

        public Builder removeDelPeriod(int i) {
            copyOnWrite();
            ((MenstrualCycle$CycleDataV2) this.instance).removeDelPeriod(i);
            return this;
        }

        public Builder setCycleList(int i, MenstrualCycle$CycleV2 menstrualCycle$CycleV2) {
            copyOnWrite();
            ((MenstrualCycle$CycleDataV2) this.instance).setCycleList(i, menstrualCycle$CycleV2);
            return this;
        }

        public Builder setDelPeriod(int i, MenstrualCycle$PeriodV2 menstrualCycle$PeriodV2) {
            copyOnWrite();
            ((MenstrualCycle$CycleDataV2) this.instance).setDelPeriod(i, menstrualCycle$PeriodV2);
            return this;
        }

        private Builder() {
            super(MenstrualCycle$CycleDataV2.DEFAULT_INSTANCE);
        }

        public Builder addCycleList(int i, MenstrualCycle$CycleV2 menstrualCycle$CycleV2) {
            copyOnWrite();
            ((MenstrualCycle$CycleDataV2) this.instance).addCycleList(i, menstrualCycle$CycleV2);
            return this;
        }

        public Builder addDelPeriod(int i, MenstrualCycle$PeriodV2 menstrualCycle$PeriodV2) {
            copyOnWrite();
            ((MenstrualCycle$CycleDataV2) this.instance).addDelPeriod(i, menstrualCycle$PeriodV2);
            return this;
        }

        public Builder setCycleList(int i, MenstrualCycle$CycleV2.Builder builder) {
            copyOnWrite();
            ((MenstrualCycle$CycleDataV2) this.instance).setCycleList(i, builder.build());
            return this;
        }

        public Builder setDelPeriod(int i, MenstrualCycle$PeriodV2.Builder builder) {
            copyOnWrite();
            ((MenstrualCycle$CycleDataV2) this.instance).setDelPeriod(i, builder.build());
            return this;
        }

        public Builder addCycleList(MenstrualCycle$CycleV2.Builder builder) {
            copyOnWrite();
            ((MenstrualCycle$CycleDataV2) this.instance).addCycleList(builder.build());
            return this;
        }

        public Builder addDelPeriod(MenstrualCycle$PeriodV2.Builder builder) {
            copyOnWrite();
            ((MenstrualCycle$CycleDataV2) this.instance).addDelPeriod(builder.build());
            return this;
        }

        public Builder addCycleList(int i, MenstrualCycle$CycleV2.Builder builder) {
            copyOnWrite();
            ((MenstrualCycle$CycleDataV2) this.instance).addCycleList(i, builder.build());
            return this;
        }

        public Builder addDelPeriod(int i, MenstrualCycle$PeriodV2.Builder builder) {
            copyOnWrite();
            ((MenstrualCycle$CycleDataV2) this.instance).addDelPeriod(i, builder.build());
            return this;
        }
    }

    static {
        MenstrualCycle$CycleDataV2 menstrualCycle$CycleDataV2 = new MenstrualCycle$CycleDataV2();
        DEFAULT_INSTANCE = menstrualCycle$CycleDataV2;
        GeneratedMessageLite.registerDefaultInstance(MenstrualCycle$CycleDataV2.class, menstrualCycle$CycleDataV2);
    }

    private MenstrualCycle$CycleDataV2() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllCycleList(Iterable<? extends MenstrualCycle$CycleV2> iterable) {
        ensureCycleListIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.cycleList_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllDelPeriod(Iterable<? extends MenstrualCycle$PeriodV2> iterable) {
        ensureDelPeriodIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.delPeriod_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addCycleList(MenstrualCycle$CycleV2 menstrualCycle$CycleV2) {
        menstrualCycle$CycleV2.getClass();
        ensureCycleListIsMutable();
        this.cycleList_.add(menstrualCycle$CycleV2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addDelPeriod(MenstrualCycle$PeriodV2 menstrualCycle$PeriodV2) {
        menstrualCycle$PeriodV2.getClass();
        ensureDelPeriodIsMutable();
        this.delPeriod_.add(menstrualCycle$PeriodV2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCycleList() {
        this.cycleList_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDelPeriod() {
        this.delPeriod_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureCycleListIsMutable() {
        Internal.ProtobufList<MenstrualCycle$CycleV2> protobufList = this.cycleList_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.cycleList_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    private void ensureDelPeriodIsMutable() {
        Internal.ProtobufList<MenstrualCycle$PeriodV2> protobufList = this.delPeriod_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.delPeriod_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static MenstrualCycle$CycleDataV2 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static MenstrualCycle$CycleDataV2 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (MenstrualCycle$CycleDataV2) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MenstrualCycle$CycleDataV2 parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (MenstrualCycle$CycleDataV2) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<MenstrualCycle$CycleDataV2> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeCycleList(int i) {
        ensureCycleListIsMutable();
        this.cycleList_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeDelPeriod(int i) {
        ensureDelPeriodIsMutable();
        this.delPeriod_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCycleList(int i, MenstrualCycle$CycleV2 menstrualCycle$CycleV2) {
        menstrualCycle$CycleV2.getClass();
        ensureCycleListIsMutable();
        this.cycleList_.set(i, menstrualCycle$CycleV2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDelPeriod(int i, MenstrualCycle$PeriodV2 menstrualCycle$PeriodV2) {
        menstrualCycle$PeriodV2.getClass();
        ensureDelPeriodIsMutable();
        this.delPeriod_.set(i, menstrualCycle$PeriodV2);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = evb.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new MenstrualCycle$CycleDataV2();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001b\u0002\u001b", new Object[]{"cycleList_", MenstrualCycle$CycleV2.class, "delPeriod_", MenstrualCycle$PeriodV2.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<MenstrualCycle$CycleDataV2> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (MenstrualCycle$CycleDataV2.class) {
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

    @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$CycleDataV2OrBuilder
    public MenstrualCycle$CycleV2 getCycleList(int i) {
        return this.cycleList_.get(i);
    }

    @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$CycleDataV2OrBuilder
    public int getCycleListCount() {
        return this.cycleList_.size();
    }

    @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$CycleDataV2OrBuilder
    public List<MenstrualCycle$CycleV2> getCycleListList() {
        return this.cycleList_;
    }

    public MenstrualCycle$CycleV2OrBuilder getCycleListOrBuilder(int i) {
        return this.cycleList_.get(i);
    }

    public List<? extends MenstrualCycle$CycleV2OrBuilder> getCycleListOrBuilderList() {
        return this.cycleList_;
    }

    @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$CycleDataV2OrBuilder
    public MenstrualCycle$PeriodV2 getDelPeriod(int i) {
        return this.delPeriod_.get(i);
    }

    @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$CycleDataV2OrBuilder
    public int getDelPeriodCount() {
        return this.delPeriod_.size();
    }

    @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$CycleDataV2OrBuilder
    public List<MenstrualCycle$PeriodV2> getDelPeriodList() {
        return this.delPeriod_;
    }

    public MenstrualCycle$PeriodV2OrBuilder getDelPeriodOrBuilder(int i) {
        return this.delPeriod_.get(i);
    }

    public List<? extends MenstrualCycle$PeriodV2OrBuilder> getDelPeriodOrBuilderList() {
        return this.delPeriod_;
    }

    public static Builder newBuilder(MenstrualCycle$CycleDataV2 menstrualCycle$CycleDataV2) {
        return DEFAULT_INSTANCE.createBuilder(menstrualCycle$CycleDataV2);
    }

    public static MenstrualCycle$CycleDataV2 parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (MenstrualCycle$CycleDataV2) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static MenstrualCycle$CycleDataV2 parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MenstrualCycle$CycleDataV2) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static MenstrualCycle$CycleDataV2 parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (MenstrualCycle$CycleDataV2) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addCycleList(int i, MenstrualCycle$CycleV2 menstrualCycle$CycleV2) {
        menstrualCycle$CycleV2.getClass();
        ensureCycleListIsMutable();
        this.cycleList_.add(i, menstrualCycle$CycleV2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addDelPeriod(int i, MenstrualCycle$PeriodV2 menstrualCycle$PeriodV2) {
        menstrualCycle$PeriodV2.getClass();
        ensureDelPeriodIsMutable();
        this.delPeriod_.add(i, menstrualCycle$PeriodV2);
    }

    public static MenstrualCycle$CycleDataV2 parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MenstrualCycle$CycleDataV2) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static MenstrualCycle$CycleDataV2 parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (MenstrualCycle$CycleDataV2) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MenstrualCycle$CycleDataV2 parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MenstrualCycle$CycleDataV2) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static MenstrualCycle$CycleDataV2 parseFrom(InputStream inputStream) throws IOException {
        return (MenstrualCycle$CycleDataV2) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MenstrualCycle$CycleDataV2 parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (MenstrualCycle$CycleDataV2) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static MenstrualCycle$CycleDataV2 parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (MenstrualCycle$CycleDataV2) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static MenstrualCycle$CycleDataV2 parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (MenstrualCycle$CycleDataV2) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
