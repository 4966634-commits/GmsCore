package com.heytap.health.protocol.menstrualcycle;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$PredictCycleData;
import com.oplus.aiunit.vision.evb;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class MenstrualCycle$AlgoCycleData extends GeneratedMessageLite<MenstrualCycle$AlgoCycleData, Builder> implements MenstrualCycle$AlgoCycleDataOrBuilder {
    public static final int ALGORCYCLEDUR_FIELD_NUMBER = 2;
    public static final int ALGORPERIODDUR_FIELD_NUMBER = 3;
    private static final MenstrualCycle$AlgoCycleData DEFAULT_INSTANCE;
    public static final int MODIFIEDTIME_FIELD_NUMBER = 8;
    public static final int OVULABEGINDATE_FIELD_NUMBER = 6;
    public static final int OVULADATE_FIELD_NUMBER = 5;
    public static final int OVULAENDDATE_FIELD_NUMBER = 7;
    public static final int OVULATIONPRETYPE_FIELD_NUMBER = 4;
    private static volatile Parser<MenstrualCycle$AlgoCycleData> PARSER = null;
    public static final int PREDICTCYCLELIST_FIELD_NUMBER = 1;
    private int algorCycleDur_;
    private int algorPeriodDur_;
    private int modifiedTime_;
    private int ovulaBeginDate_;
    private int ovulaDate_;
    private int ovulaEndDate_;
    private int ovulationPreType_;
    private Internal.ProtobufList<MenstrualCycle$PredictCycleData> predictCycleList_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<MenstrualCycle$AlgoCycleData, Builder> implements MenstrualCycle$AlgoCycleDataOrBuilder {
        public Builder addAllPredictCycleList(Iterable<? extends MenstrualCycle$PredictCycleData> iterable) {
            copyOnWrite();
            ((MenstrualCycle$AlgoCycleData) this.instance).addAllPredictCycleList(iterable);
            return this;
        }

        public Builder addPredictCycleList(MenstrualCycle$PredictCycleData menstrualCycle$PredictCycleData) {
            copyOnWrite();
            ((MenstrualCycle$AlgoCycleData) this.instance).addPredictCycleList(menstrualCycle$PredictCycleData);
            return this;
        }

        public Builder clearAlgorCycleDur() {
            copyOnWrite();
            ((MenstrualCycle$AlgoCycleData) this.instance).clearAlgorCycleDur();
            return this;
        }

        public Builder clearAlgorPeriodDur() {
            copyOnWrite();
            ((MenstrualCycle$AlgoCycleData) this.instance).clearAlgorPeriodDur();
            return this;
        }

        public Builder clearModifiedTime() {
            copyOnWrite();
            ((MenstrualCycle$AlgoCycleData) this.instance).clearModifiedTime();
            return this;
        }

        public Builder clearOvulaBeginDate() {
            copyOnWrite();
            ((MenstrualCycle$AlgoCycleData) this.instance).clearOvulaBeginDate();
            return this;
        }

        public Builder clearOvulaDate() {
            copyOnWrite();
            ((MenstrualCycle$AlgoCycleData) this.instance).clearOvulaDate();
            return this;
        }

        public Builder clearOvulaEndDate() {
            copyOnWrite();
            ((MenstrualCycle$AlgoCycleData) this.instance).clearOvulaEndDate();
            return this;
        }

        public Builder clearOvulationPreType() {
            copyOnWrite();
            ((MenstrualCycle$AlgoCycleData) this.instance).clearOvulationPreType();
            return this;
        }

        public Builder clearPredictCycleList() {
            copyOnWrite();
            ((MenstrualCycle$AlgoCycleData) this.instance).clearPredictCycleList();
            return this;
        }

        @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$AlgoCycleDataOrBuilder
        public int getAlgorCycleDur() {
            return ((MenstrualCycle$AlgoCycleData) this.instance).getAlgorCycleDur();
        }

        @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$AlgoCycleDataOrBuilder
        public int getAlgorPeriodDur() {
            return ((MenstrualCycle$AlgoCycleData) this.instance).getAlgorPeriodDur();
        }

        @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$AlgoCycleDataOrBuilder
        public int getModifiedTime() {
            return ((MenstrualCycle$AlgoCycleData) this.instance).getModifiedTime();
        }

        @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$AlgoCycleDataOrBuilder
        public int getOvulaBeginDate() {
            return ((MenstrualCycle$AlgoCycleData) this.instance).getOvulaBeginDate();
        }

        @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$AlgoCycleDataOrBuilder
        public int getOvulaDate() {
            return ((MenstrualCycle$AlgoCycleData) this.instance).getOvulaDate();
        }

        @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$AlgoCycleDataOrBuilder
        public int getOvulaEndDate() {
            return ((MenstrualCycle$AlgoCycleData) this.instance).getOvulaEndDate();
        }

        @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$AlgoCycleDataOrBuilder
        public int getOvulationPreType() {
            return ((MenstrualCycle$AlgoCycleData) this.instance).getOvulationPreType();
        }

        @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$AlgoCycleDataOrBuilder
        public MenstrualCycle$PredictCycleData getPredictCycleList(int i) {
            return ((MenstrualCycle$AlgoCycleData) this.instance).getPredictCycleList(i);
        }

        @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$AlgoCycleDataOrBuilder
        public int getPredictCycleListCount() {
            return ((MenstrualCycle$AlgoCycleData) this.instance).getPredictCycleListCount();
        }

        @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$AlgoCycleDataOrBuilder
        public List<MenstrualCycle$PredictCycleData> getPredictCycleListList() {
            return Collections.unmodifiableList(((MenstrualCycle$AlgoCycleData) this.instance).getPredictCycleListList());
        }

        public Builder removePredictCycleList(int i) {
            copyOnWrite();
            ((MenstrualCycle$AlgoCycleData) this.instance).removePredictCycleList(i);
            return this;
        }

        public Builder setAlgorCycleDur(int i) {
            copyOnWrite();
            ((MenstrualCycle$AlgoCycleData) this.instance).setAlgorCycleDur(i);
            return this;
        }

        public Builder setAlgorPeriodDur(int i) {
            copyOnWrite();
            ((MenstrualCycle$AlgoCycleData) this.instance).setAlgorPeriodDur(i);
            return this;
        }

        public Builder setModifiedTime(int i) {
            copyOnWrite();
            ((MenstrualCycle$AlgoCycleData) this.instance).setModifiedTime(i);
            return this;
        }

        public Builder setOvulaBeginDate(int i) {
            copyOnWrite();
            ((MenstrualCycle$AlgoCycleData) this.instance).setOvulaBeginDate(i);
            return this;
        }

        public Builder setOvulaDate(int i) {
            copyOnWrite();
            ((MenstrualCycle$AlgoCycleData) this.instance).setOvulaDate(i);
            return this;
        }

        public Builder setOvulaEndDate(int i) {
            copyOnWrite();
            ((MenstrualCycle$AlgoCycleData) this.instance).setOvulaEndDate(i);
            return this;
        }

        public Builder setOvulationPreType(int i) {
            copyOnWrite();
            ((MenstrualCycle$AlgoCycleData) this.instance).setOvulationPreType(i);
            return this;
        }

        public Builder setPredictCycleList(int i, MenstrualCycle$PredictCycleData menstrualCycle$PredictCycleData) {
            copyOnWrite();
            ((MenstrualCycle$AlgoCycleData) this.instance).setPredictCycleList(i, menstrualCycle$PredictCycleData);
            return this;
        }

        private Builder() {
            super(MenstrualCycle$AlgoCycleData.DEFAULT_INSTANCE);
        }

        public Builder addPredictCycleList(int i, MenstrualCycle$PredictCycleData menstrualCycle$PredictCycleData) {
            copyOnWrite();
            ((MenstrualCycle$AlgoCycleData) this.instance).addPredictCycleList(i, menstrualCycle$PredictCycleData);
            return this;
        }

        public Builder setPredictCycleList(int i, MenstrualCycle$PredictCycleData.Builder builder) {
            copyOnWrite();
            ((MenstrualCycle$AlgoCycleData) this.instance).setPredictCycleList(i, builder.build());
            return this;
        }

        public Builder addPredictCycleList(MenstrualCycle$PredictCycleData.Builder builder) {
            copyOnWrite();
            ((MenstrualCycle$AlgoCycleData) this.instance).addPredictCycleList(builder.build());
            return this;
        }

        public Builder addPredictCycleList(int i, MenstrualCycle$PredictCycleData.Builder builder) {
            copyOnWrite();
            ((MenstrualCycle$AlgoCycleData) this.instance).addPredictCycleList(i, builder.build());
            return this;
        }
    }

    static {
        MenstrualCycle$AlgoCycleData menstrualCycle$AlgoCycleData = new MenstrualCycle$AlgoCycleData();
        DEFAULT_INSTANCE = menstrualCycle$AlgoCycleData;
        GeneratedMessageLite.registerDefaultInstance(MenstrualCycle$AlgoCycleData.class, menstrualCycle$AlgoCycleData);
    }

    private MenstrualCycle$AlgoCycleData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllPredictCycleList(Iterable<? extends MenstrualCycle$PredictCycleData> iterable) {
        ensurePredictCycleListIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.predictCycleList_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addPredictCycleList(MenstrualCycle$PredictCycleData menstrualCycle$PredictCycleData) {
        menstrualCycle$PredictCycleData.getClass();
        ensurePredictCycleListIsMutable();
        this.predictCycleList_.add(menstrualCycle$PredictCycleData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAlgorCycleDur() {
        this.algorCycleDur_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAlgorPeriodDur() {
        this.algorPeriodDur_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearModifiedTime() {
        this.modifiedTime_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOvulaBeginDate() {
        this.ovulaBeginDate_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOvulaDate() {
        this.ovulaDate_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOvulaEndDate() {
        this.ovulaEndDate_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOvulationPreType() {
        this.ovulationPreType_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPredictCycleList() {
        this.predictCycleList_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensurePredictCycleListIsMutable() {
        Internal.ProtobufList<MenstrualCycle$PredictCycleData> protobufList = this.predictCycleList_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.predictCycleList_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static MenstrualCycle$AlgoCycleData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static MenstrualCycle$AlgoCycleData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (MenstrualCycle$AlgoCycleData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MenstrualCycle$AlgoCycleData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (MenstrualCycle$AlgoCycleData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<MenstrualCycle$AlgoCycleData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removePredictCycleList(int i) {
        ensurePredictCycleListIsMutable();
        this.predictCycleList_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAlgorCycleDur(int i) {
        this.algorCycleDur_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAlgorPeriodDur(int i) {
        this.algorPeriodDur_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setModifiedTime(int i) {
        this.modifiedTime_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOvulaBeginDate(int i) {
        this.ovulaBeginDate_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOvulaDate(int i) {
        this.ovulaDate_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOvulaEndDate(int i) {
        this.ovulaEndDate_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOvulationPreType(int i) {
        this.ovulationPreType_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPredictCycleList(int i, MenstrualCycle$PredictCycleData menstrualCycle$PredictCycleData) {
        menstrualCycle$PredictCycleData.getClass();
        ensurePredictCycleListIsMutable();
        this.predictCycleList_.set(i, menstrualCycle$PredictCycleData);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = evb.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new MenstrualCycle$AlgoCycleData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0000\u0000\u0001\b\b\u0000\u0001\u0000\u0001\u001b\u0002\u000b\u0003\u000b\u0004\u000b\u0005\u000b\u0006\u000b\u0007\u000b\b\u000b", new Object[]{"predictCycleList_", MenstrualCycle$PredictCycleData.class, "algorCycleDur_", "algorPeriodDur_", "ovulationPreType_", "ovulaDate_", "ovulaBeginDate_", "ovulaEndDate_", "modifiedTime_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<MenstrualCycle$AlgoCycleData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (MenstrualCycle$AlgoCycleData.class) {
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

    @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$AlgoCycleDataOrBuilder
    public int getAlgorCycleDur() {
        return this.algorCycleDur_;
    }

    @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$AlgoCycleDataOrBuilder
    public int getAlgorPeriodDur() {
        return this.algorPeriodDur_;
    }

    @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$AlgoCycleDataOrBuilder
    public int getModifiedTime() {
        return this.modifiedTime_;
    }

    @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$AlgoCycleDataOrBuilder
    public int getOvulaBeginDate() {
        return this.ovulaBeginDate_;
    }

    @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$AlgoCycleDataOrBuilder
    public int getOvulaDate() {
        return this.ovulaDate_;
    }

    @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$AlgoCycleDataOrBuilder
    public int getOvulaEndDate() {
        return this.ovulaEndDate_;
    }

    @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$AlgoCycleDataOrBuilder
    public int getOvulationPreType() {
        return this.ovulationPreType_;
    }

    @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$AlgoCycleDataOrBuilder
    public MenstrualCycle$PredictCycleData getPredictCycleList(int i) {
        return this.predictCycleList_.get(i);
    }

    @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$AlgoCycleDataOrBuilder
    public int getPredictCycleListCount() {
        return this.predictCycleList_.size();
    }

    @Override // com.heytap.health.protocol.menstrualcycle.MenstrualCycle$AlgoCycleDataOrBuilder
    public List<MenstrualCycle$PredictCycleData> getPredictCycleListList() {
        return this.predictCycleList_;
    }

    public MenstrualCycle$PredictCycleDataOrBuilder getPredictCycleListOrBuilder(int i) {
        return this.predictCycleList_.get(i);
    }

    public List<? extends MenstrualCycle$PredictCycleDataOrBuilder> getPredictCycleListOrBuilderList() {
        return this.predictCycleList_;
    }

    public static Builder newBuilder(MenstrualCycle$AlgoCycleData menstrualCycle$AlgoCycleData) {
        return DEFAULT_INSTANCE.createBuilder(menstrualCycle$AlgoCycleData);
    }

    public static MenstrualCycle$AlgoCycleData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (MenstrualCycle$AlgoCycleData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static MenstrualCycle$AlgoCycleData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MenstrualCycle$AlgoCycleData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static MenstrualCycle$AlgoCycleData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (MenstrualCycle$AlgoCycleData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addPredictCycleList(int i, MenstrualCycle$PredictCycleData menstrualCycle$PredictCycleData) {
        menstrualCycle$PredictCycleData.getClass();
        ensurePredictCycleListIsMutable();
        this.predictCycleList_.add(i, menstrualCycle$PredictCycleData);
    }

    public static MenstrualCycle$AlgoCycleData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MenstrualCycle$AlgoCycleData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static MenstrualCycle$AlgoCycleData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (MenstrualCycle$AlgoCycleData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MenstrualCycle$AlgoCycleData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MenstrualCycle$AlgoCycleData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static MenstrualCycle$AlgoCycleData parseFrom(InputStream inputStream) throws IOException {
        return (MenstrualCycle$AlgoCycleData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MenstrualCycle$AlgoCycleData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (MenstrualCycle$AlgoCycleData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static MenstrualCycle$AlgoCycleData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (MenstrualCycle$AlgoCycleData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static MenstrualCycle$AlgoCycleData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (MenstrualCycle$AlgoCycleData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
