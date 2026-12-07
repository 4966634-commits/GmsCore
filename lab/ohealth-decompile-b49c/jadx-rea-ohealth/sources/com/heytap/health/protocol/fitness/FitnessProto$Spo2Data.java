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
import com.heytap.health.protocol.fitness.FitnessProto$SPO2NormalData;
import com.heytap.health.protocol.fitness.FitnessProto$SPO2SleepData;
import com.oplus.aiunit.vision.gv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class FitnessProto$Spo2Data extends GeneratedMessageLite<FitnessProto$Spo2Data, Builder> implements FitnessProto$Spo2DataOrBuilder {
    private static final FitnessProto$Spo2Data DEFAULT_INSTANCE;
    public static final int INDEX_FIELD_NUMBER = 1;
    public static final int NORMAL_DATA_FIELD_NUMBER = 3;
    private static volatile Parser<FitnessProto$Spo2Data> PARSER = null;
    public static final int SLEEP_DATA_FIELD_NUMBER = 4;
    public static final int START_TIME_FIELD_NUMBER = 2;
    public static final int TYPE_FIELD_NUMBER = 5;
    private int bitField0_;
    private int index_;
    private FitnessProto$SPO2NormalData normalData_;
    private Internal.ProtobufList<FitnessProto$SPO2SleepData> sleepData_ = GeneratedMessageLite.emptyProtobufList();
    private int startTime_;
    private int type_;

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProto$Spo2Data, Builder> implements FitnessProto$Spo2DataOrBuilder {
        public Builder addAllSleepData(Iterable<? extends FitnessProto$SPO2SleepData> iterable) {
            copyOnWrite();
            ((FitnessProto$Spo2Data) this.instance).addAllSleepData(iterable);
            return this;
        }

        public Builder addSleepData(FitnessProto$SPO2SleepData fitnessProto$SPO2SleepData) {
            copyOnWrite();
            ((FitnessProto$Spo2Data) this.instance).addSleepData(fitnessProto$SPO2SleepData);
            return this;
        }

        public Builder clearIndex() {
            copyOnWrite();
            ((FitnessProto$Spo2Data) this.instance).clearIndex();
            return this;
        }

        public Builder clearNormalData() {
            copyOnWrite();
            ((FitnessProto$Spo2Data) this.instance).clearNormalData();
            return this;
        }

        public Builder clearSleepData() {
            copyOnWrite();
            ((FitnessProto$Spo2Data) this.instance).clearSleepData();
            return this;
        }

        public Builder clearStartTime() {
            copyOnWrite();
            ((FitnessProto$Spo2Data) this.instance).clearStartTime();
            return this;
        }

        public Builder clearType() {
            copyOnWrite();
            ((FitnessProto$Spo2Data) this.instance).clearType();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$Spo2DataOrBuilder
        public int getIndex() {
            return ((FitnessProto$Spo2Data) this.instance).getIndex();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$Spo2DataOrBuilder
        public FitnessProto$SPO2NormalData getNormalData() {
            return ((FitnessProto$Spo2Data) this.instance).getNormalData();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$Spo2DataOrBuilder
        public FitnessProto$SPO2SleepData getSleepData(int i) {
            return ((FitnessProto$Spo2Data) this.instance).getSleepData(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$Spo2DataOrBuilder
        public int getSleepDataCount() {
            return ((FitnessProto$Spo2Data) this.instance).getSleepDataCount();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$Spo2DataOrBuilder
        public List<FitnessProto$SPO2SleepData> getSleepDataList() {
            return Collections.unmodifiableList(((FitnessProto$Spo2Data) this.instance).getSleepDataList());
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$Spo2DataOrBuilder
        public int getStartTime() {
            return ((FitnessProto$Spo2Data) this.instance).getStartTime();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$Spo2DataOrBuilder
        public int getType() {
            return ((FitnessProto$Spo2Data) this.instance).getType();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$Spo2DataOrBuilder
        public boolean hasNormalData() {
            return ((FitnessProto$Spo2Data) this.instance).hasNormalData();
        }

        public Builder mergeNormalData(FitnessProto$SPO2NormalData fitnessProto$SPO2NormalData) {
            copyOnWrite();
            ((FitnessProto$Spo2Data) this.instance).mergeNormalData(fitnessProto$SPO2NormalData);
            return this;
        }

        public Builder removeSleepData(int i) {
            copyOnWrite();
            ((FitnessProto$Spo2Data) this.instance).removeSleepData(i);
            return this;
        }

        public Builder setIndex(int i) {
            copyOnWrite();
            ((FitnessProto$Spo2Data) this.instance).setIndex(i);
            return this;
        }

        public Builder setNormalData(FitnessProto$SPO2NormalData fitnessProto$SPO2NormalData) {
            copyOnWrite();
            ((FitnessProto$Spo2Data) this.instance).setNormalData(fitnessProto$SPO2NormalData);
            return this;
        }

        public Builder setSleepData(int i, FitnessProto$SPO2SleepData fitnessProto$SPO2SleepData) {
            copyOnWrite();
            ((FitnessProto$Spo2Data) this.instance).setSleepData(i, fitnessProto$SPO2SleepData);
            return this;
        }

        public Builder setStartTime(int i) {
            copyOnWrite();
            ((FitnessProto$Spo2Data) this.instance).setStartTime(i);
            return this;
        }

        public Builder setType(int i) {
            copyOnWrite();
            ((FitnessProto$Spo2Data) this.instance).setType(i);
            return this;
        }

        private Builder() {
            super(FitnessProto$Spo2Data.DEFAULT_INSTANCE);
        }

        public Builder addSleepData(int i, FitnessProto$SPO2SleepData fitnessProto$SPO2SleepData) {
            copyOnWrite();
            ((FitnessProto$Spo2Data) this.instance).addSleepData(i, fitnessProto$SPO2SleepData);
            return this;
        }

        public Builder setNormalData(FitnessProto$SPO2NormalData.Builder builder) {
            copyOnWrite();
            ((FitnessProto$Spo2Data) this.instance).setNormalData(builder.build());
            return this;
        }

        public Builder setSleepData(int i, FitnessProto$SPO2SleepData.Builder builder) {
            copyOnWrite();
            ((FitnessProto$Spo2Data) this.instance).setSleepData(i, builder.build());
            return this;
        }

        public Builder addSleepData(FitnessProto$SPO2SleepData.Builder builder) {
            copyOnWrite();
            ((FitnessProto$Spo2Data) this.instance).addSleepData(builder.build());
            return this;
        }

        public Builder addSleepData(int i, FitnessProto$SPO2SleepData.Builder builder) {
            copyOnWrite();
            ((FitnessProto$Spo2Data) this.instance).addSleepData(i, builder.build());
            return this;
        }
    }

    static {
        FitnessProto$Spo2Data fitnessProto$Spo2Data = new FitnessProto$Spo2Data();
        DEFAULT_INSTANCE = fitnessProto$Spo2Data;
        GeneratedMessageLite.registerDefaultInstance(FitnessProto$Spo2Data.class, fitnessProto$Spo2Data);
    }

    private FitnessProto$Spo2Data() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllSleepData(Iterable<? extends FitnessProto$SPO2SleepData> iterable) {
        ensureSleepDataIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.sleepData_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addSleepData(FitnessProto$SPO2SleepData fitnessProto$SPO2SleepData) {
        fitnessProto$SPO2SleepData.getClass();
        ensureSleepDataIsMutable();
        this.sleepData_.add(fitnessProto$SPO2SleepData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIndex() {
        this.index_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNormalData() {
        this.normalData_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSleepData() {
        this.sleepData_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStartTime() {
        this.startTime_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearType() {
        this.type_ = 0;
    }

    private void ensureSleepDataIsMutable() {
        Internal.ProtobufList<FitnessProto$SPO2SleepData> protobufList = this.sleepData_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.sleepData_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static FitnessProto$Spo2Data getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeNormalData(FitnessProto$SPO2NormalData fitnessProto$SPO2NormalData) {
        fitnessProto$SPO2NormalData.getClass();
        FitnessProto$SPO2NormalData fitnessProto$SPO2NormalData2 = this.normalData_;
        if (fitnessProto$SPO2NormalData2 == null || fitnessProto$SPO2NormalData2 == FitnessProto$SPO2NormalData.getDefaultInstance()) {
            this.normalData_ = fitnessProto$SPO2NormalData;
        } else {
            this.normalData_ = FitnessProto$SPO2NormalData.newBuilder(this.normalData_).mergeFrom((FitnessProto$SPO2NormalData.Builder) fitnessProto$SPO2NormalData).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProto$Spo2Data parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$Spo2Data) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$Spo2Data parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProto$Spo2Data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProto$Spo2Data> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeSleepData(int i) {
        ensureSleepDataIsMutable();
        this.sleepData_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIndex(int i) {
        this.index_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNormalData(FitnessProto$SPO2NormalData fitnessProto$SPO2NormalData) {
        fitnessProto$SPO2NormalData.getClass();
        this.normalData_ = fitnessProto$SPO2NormalData;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSleepData(int i, FitnessProto$SPO2SleepData fitnessProto$SPO2SleepData) {
        fitnessProto$SPO2SleepData.getClass();
        ensureSleepDataIsMutable();
        this.sleepData_.set(i, fitnessProto$SPO2SleepData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStartTime(int i) {
        this.startTime_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setType(int i) {
        this.type_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = gv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProto$Spo2Data();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u000b\u0002\u000b\u0003ဉ\u0000\u0004\u001b\u0005\u000b", new Object[]{"bitField0_", TableInfo.Index.DEFAULT_PREFIX, "startTime_", "normalData_", "sleepData_", FitnessProto$SPO2SleepData.class, "type_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProto$Spo2Data> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProto$Spo2Data.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProto$Spo2DataOrBuilder
    public int getIndex() {
        return this.index_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$Spo2DataOrBuilder
    public FitnessProto$SPO2NormalData getNormalData() {
        FitnessProto$SPO2NormalData fitnessProto$SPO2NormalData = this.normalData_;
        return fitnessProto$SPO2NormalData == null ? FitnessProto$SPO2NormalData.getDefaultInstance() : fitnessProto$SPO2NormalData;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$Spo2DataOrBuilder
    public FitnessProto$SPO2SleepData getSleepData(int i) {
        return this.sleepData_.get(i);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$Spo2DataOrBuilder
    public int getSleepDataCount() {
        return this.sleepData_.size();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$Spo2DataOrBuilder
    public List<FitnessProto$SPO2SleepData> getSleepDataList() {
        return this.sleepData_;
    }

    public FitnessProto$SPO2SleepDataOrBuilder getSleepDataOrBuilder(int i) {
        return this.sleepData_.get(i);
    }

    public List<? extends FitnessProto$SPO2SleepDataOrBuilder> getSleepDataOrBuilderList() {
        return this.sleepData_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$Spo2DataOrBuilder
    public int getStartTime() {
        return this.startTime_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$Spo2DataOrBuilder
    public int getType() {
        return this.type_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$Spo2DataOrBuilder
    public boolean hasNormalData() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(FitnessProto$Spo2Data fitnessProto$Spo2Data) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProto$Spo2Data);
    }

    public static FitnessProto$Spo2Data parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$Spo2Data) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$Spo2Data parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$Spo2Data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProto$Spo2Data parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProto$Spo2Data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addSleepData(int i, FitnessProto$SPO2SleepData fitnessProto$SPO2SleepData) {
        fitnessProto$SPO2SleepData.getClass();
        ensureSleepDataIsMutable();
        this.sleepData_.add(i, fitnessProto$SPO2SleepData);
    }

    public static FitnessProto$Spo2Data parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$Spo2Data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProto$Spo2Data parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProto$Spo2Data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProto$Spo2Data parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$Spo2Data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProto$Spo2Data parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$Spo2Data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$Spo2Data parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$Spo2Data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$Spo2Data parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProto$Spo2Data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProto$Spo2Data parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$Spo2Data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
