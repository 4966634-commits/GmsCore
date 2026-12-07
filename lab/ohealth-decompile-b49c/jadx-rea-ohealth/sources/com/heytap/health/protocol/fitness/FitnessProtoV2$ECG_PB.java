package com.heytap.health.protocol.fitness;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.iv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class FitnessProtoV2$ECG_PB extends GeneratedMessageLite<FitnessProtoV2$ECG_PB, Builder> implements FitnessProtoV2$ECG_PBOrBuilder {
    public static final int APP_VERSION_FIELD_NUMBER = 2;
    public static final int DATA_FIELD_NUMBER = 14;
    private static final FitnessProtoV2$ECG_PB DEFAULT_INSTANCE;
    public static final int DURATION_FIELD_NUMBER = 6;
    public static final int ECG_HEART_RATE_FIELD_NUMBER = 9;
    public static final int ECG_ID_FIELD_NUMBER = 1;
    public static final int ECG_RESULT_ID_FIELD_NUMBER = 10;
    public static final int ECG_RESULT_NAME_FIELD_NUMBER = 11;
    public static final int FREQUENCY_FIELD_NUMBER = 4;
    public static final int HAND_FIELD_NUMBER = 3;
    public static final int HEART_RATE_FIELD_NUMBER = 13;
    private static volatile Parser<FitnessProtoV2$ECG_PB> PARSER = null;
    public static final int SOURCE_FIELD_NUMBER = 5;
    public static final int SYMPTOMS_FIELD_NUMBER = 12;
    public static final int TIME_BEGIN_FIELD_NUMBER = 7;
    public static final int TIME_END_FIELD_NUMBER = 8;
    private int duration_;
    private int ecgHeartRate_;
    private int ecgResultId_;
    private int frequency_;
    private int hand_;
    private int source_;
    private int timeBegin_;
    private int timeEnd_;
    private int heartRateMemoizedSerializedSize = -1;
    private int dataMemoizedSerializedSize = -1;
    private String ecgId_ = "";
    private String appVersion_ = "";
    private String ecgResultName_ = "";
    private String symptoms_ = "";
    private Internal.IntList heartRate_ = GeneratedMessageLite.emptyIntList();
    private Internal.IntList data_ = GeneratedMessageLite.emptyIntList();

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProtoV2$ECG_PB, Builder> implements FitnessProtoV2$ECG_PBOrBuilder {
        public Builder addAllData(Iterable<? extends Integer> iterable) {
            copyOnWrite();
            ((FitnessProtoV2$ECG_PB) this.instance).addAllData(iterable);
            return this;
        }

        public Builder addAllHeartRate(Iterable<? extends Integer> iterable) {
            copyOnWrite();
            ((FitnessProtoV2$ECG_PB) this.instance).addAllHeartRate(iterable);
            return this;
        }

        public Builder addData(int i) {
            copyOnWrite();
            ((FitnessProtoV2$ECG_PB) this.instance).addData(i);
            return this;
        }

        public Builder addHeartRate(int i) {
            copyOnWrite();
            ((FitnessProtoV2$ECG_PB) this.instance).addHeartRate(i);
            return this;
        }

        public Builder clearAppVersion() {
            copyOnWrite();
            ((FitnessProtoV2$ECG_PB) this.instance).clearAppVersion();
            return this;
        }

        public Builder clearData() {
            copyOnWrite();
            ((FitnessProtoV2$ECG_PB) this.instance).clearData();
            return this;
        }

        public Builder clearDuration() {
            copyOnWrite();
            ((FitnessProtoV2$ECG_PB) this.instance).clearDuration();
            return this;
        }

        public Builder clearEcgHeartRate() {
            copyOnWrite();
            ((FitnessProtoV2$ECG_PB) this.instance).clearEcgHeartRate();
            return this;
        }

        public Builder clearEcgId() {
            copyOnWrite();
            ((FitnessProtoV2$ECG_PB) this.instance).clearEcgId();
            return this;
        }

        public Builder clearEcgResultId() {
            copyOnWrite();
            ((FitnessProtoV2$ECG_PB) this.instance).clearEcgResultId();
            return this;
        }

        public Builder clearEcgResultName() {
            copyOnWrite();
            ((FitnessProtoV2$ECG_PB) this.instance).clearEcgResultName();
            return this;
        }

        public Builder clearFrequency() {
            copyOnWrite();
            ((FitnessProtoV2$ECG_PB) this.instance).clearFrequency();
            return this;
        }

        public Builder clearHand() {
            copyOnWrite();
            ((FitnessProtoV2$ECG_PB) this.instance).clearHand();
            return this;
        }

        public Builder clearHeartRate() {
            copyOnWrite();
            ((FitnessProtoV2$ECG_PB) this.instance).clearHeartRate();
            return this;
        }

        public Builder clearSource() {
            copyOnWrite();
            ((FitnessProtoV2$ECG_PB) this.instance).clearSource();
            return this;
        }

        public Builder clearSymptoms() {
            copyOnWrite();
            ((FitnessProtoV2$ECG_PB) this.instance).clearSymptoms();
            return this;
        }

        public Builder clearTimeBegin() {
            copyOnWrite();
            ((FitnessProtoV2$ECG_PB) this.instance).clearTimeBegin();
            return this;
        }

        public Builder clearTimeEnd() {
            copyOnWrite();
            ((FitnessProtoV2$ECG_PB) this.instance).clearTimeEnd();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
        public String getAppVersion() {
            return ((FitnessProtoV2$ECG_PB) this.instance).getAppVersion();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
        public ByteString getAppVersionBytes() {
            return ((FitnessProtoV2$ECG_PB) this.instance).getAppVersionBytes();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
        public int getData(int i) {
            return ((FitnessProtoV2$ECG_PB) this.instance).getData(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
        public int getDataCount() {
            return ((FitnessProtoV2$ECG_PB) this.instance).getDataCount();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
        public List<Integer> getDataList() {
            return Collections.unmodifiableList(((FitnessProtoV2$ECG_PB) this.instance).getDataList());
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
        public int getDuration() {
            return ((FitnessProtoV2$ECG_PB) this.instance).getDuration();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
        public int getEcgHeartRate() {
            return ((FitnessProtoV2$ECG_PB) this.instance).getEcgHeartRate();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
        public String getEcgId() {
            return ((FitnessProtoV2$ECG_PB) this.instance).getEcgId();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
        public ByteString getEcgIdBytes() {
            return ((FitnessProtoV2$ECG_PB) this.instance).getEcgIdBytes();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
        public int getEcgResultId() {
            return ((FitnessProtoV2$ECG_PB) this.instance).getEcgResultId();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
        public String getEcgResultName() {
            return ((FitnessProtoV2$ECG_PB) this.instance).getEcgResultName();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
        public ByteString getEcgResultNameBytes() {
            return ((FitnessProtoV2$ECG_PB) this.instance).getEcgResultNameBytes();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
        public int getFrequency() {
            return ((FitnessProtoV2$ECG_PB) this.instance).getFrequency();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
        public int getHand() {
            return ((FitnessProtoV2$ECG_PB) this.instance).getHand();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
        public int getHeartRate(int i) {
            return ((FitnessProtoV2$ECG_PB) this.instance).getHeartRate(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
        public int getHeartRateCount() {
            return ((FitnessProtoV2$ECG_PB) this.instance).getHeartRateCount();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
        public List<Integer> getHeartRateList() {
            return Collections.unmodifiableList(((FitnessProtoV2$ECG_PB) this.instance).getHeartRateList());
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
        public int getSource() {
            return ((FitnessProtoV2$ECG_PB) this.instance).getSource();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
        public String getSymptoms() {
            return ((FitnessProtoV2$ECG_PB) this.instance).getSymptoms();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
        public ByteString getSymptomsBytes() {
            return ((FitnessProtoV2$ECG_PB) this.instance).getSymptomsBytes();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
        public int getTimeBegin() {
            return ((FitnessProtoV2$ECG_PB) this.instance).getTimeBegin();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
        public int getTimeEnd() {
            return ((FitnessProtoV2$ECG_PB) this.instance).getTimeEnd();
        }

        public Builder setAppVersion(String str) {
            copyOnWrite();
            ((FitnessProtoV2$ECG_PB) this.instance).setAppVersion(str);
            return this;
        }

        public Builder setAppVersionBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FitnessProtoV2$ECG_PB) this.instance).setAppVersionBytes(byteString);
            return this;
        }

        public Builder setData(int i, int i2) {
            copyOnWrite();
            ((FitnessProtoV2$ECG_PB) this.instance).setData(i, i2);
            return this;
        }

        public Builder setDuration(int i) {
            copyOnWrite();
            ((FitnessProtoV2$ECG_PB) this.instance).setDuration(i);
            return this;
        }

        public Builder setEcgHeartRate(int i) {
            copyOnWrite();
            ((FitnessProtoV2$ECG_PB) this.instance).setEcgHeartRate(i);
            return this;
        }

        public Builder setEcgId(String str) {
            copyOnWrite();
            ((FitnessProtoV2$ECG_PB) this.instance).setEcgId(str);
            return this;
        }

        public Builder setEcgIdBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FitnessProtoV2$ECG_PB) this.instance).setEcgIdBytes(byteString);
            return this;
        }

        public Builder setEcgResultId(int i) {
            copyOnWrite();
            ((FitnessProtoV2$ECG_PB) this.instance).setEcgResultId(i);
            return this;
        }

        public Builder setEcgResultName(String str) {
            copyOnWrite();
            ((FitnessProtoV2$ECG_PB) this.instance).setEcgResultName(str);
            return this;
        }

        public Builder setEcgResultNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FitnessProtoV2$ECG_PB) this.instance).setEcgResultNameBytes(byteString);
            return this;
        }

        public Builder setFrequency(int i) {
            copyOnWrite();
            ((FitnessProtoV2$ECG_PB) this.instance).setFrequency(i);
            return this;
        }

        public Builder setHand(int i) {
            copyOnWrite();
            ((FitnessProtoV2$ECG_PB) this.instance).setHand(i);
            return this;
        }

        public Builder setHeartRate(int i, int i2) {
            copyOnWrite();
            ((FitnessProtoV2$ECG_PB) this.instance).setHeartRate(i, i2);
            return this;
        }

        public Builder setSource(int i) {
            copyOnWrite();
            ((FitnessProtoV2$ECG_PB) this.instance).setSource(i);
            return this;
        }

        public Builder setSymptoms(String str) {
            copyOnWrite();
            ((FitnessProtoV2$ECG_PB) this.instance).setSymptoms(str);
            return this;
        }

        public Builder setSymptomsBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FitnessProtoV2$ECG_PB) this.instance).setSymptomsBytes(byteString);
            return this;
        }

        public Builder setTimeBegin(int i) {
            copyOnWrite();
            ((FitnessProtoV2$ECG_PB) this.instance).setTimeBegin(i);
            return this;
        }

        public Builder setTimeEnd(int i) {
            copyOnWrite();
            ((FitnessProtoV2$ECG_PB) this.instance).setTimeEnd(i);
            return this;
        }

        private Builder() {
            super(FitnessProtoV2$ECG_PB.DEFAULT_INSTANCE);
        }
    }

    static {
        FitnessProtoV2$ECG_PB fitnessProtoV2$ECG_PB = new FitnessProtoV2$ECG_PB();
        DEFAULT_INSTANCE = fitnessProtoV2$ECG_PB;
        GeneratedMessageLite.registerDefaultInstance(FitnessProtoV2$ECG_PB.class, fitnessProtoV2$ECG_PB);
    }

    private FitnessProtoV2$ECG_PB() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllData(Iterable<? extends Integer> iterable) {
        ensureDataIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.data_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllHeartRate(Iterable<? extends Integer> iterable) {
        ensureHeartRateIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.heartRate_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(int i) {
        ensureDataIsMutable();
        this.data_.addInt(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addHeartRate(int i) {
        ensureHeartRateIsMutable();
        this.heartRate_.addInt(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAppVersion() {
        this.appVersion_ = getDefaultInstance().getAppVersion();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearData() {
        this.data_ = GeneratedMessageLite.emptyIntList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDuration() {
        this.duration_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEcgHeartRate() {
        this.ecgHeartRate_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEcgId() {
        this.ecgId_ = getDefaultInstance().getEcgId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEcgResultId() {
        this.ecgResultId_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEcgResultName() {
        this.ecgResultName_ = getDefaultInstance().getEcgResultName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFrequency() {
        this.frequency_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHand() {
        this.hand_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHeartRate() {
        this.heartRate_ = GeneratedMessageLite.emptyIntList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSource() {
        this.source_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSymptoms() {
        this.symptoms_ = getDefaultInstance().getSymptoms();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTimeBegin() {
        this.timeBegin_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTimeEnd() {
        this.timeEnd_ = 0;
    }

    private void ensureDataIsMutable() {
        Internal.IntList intList = this.data_;
        if (intList.isModifiable()) {
            return;
        }
        this.data_ = GeneratedMessageLite.mutableCopy(intList);
    }

    private void ensureHeartRateIsMutable() {
        Internal.IntList intList = this.heartRate_;
        if (intList.isModifiable()) {
            return;
        }
        this.heartRate_ = GeneratedMessageLite.mutableCopy(intList);
    }

    public static FitnessProtoV2$ECG_PB getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProtoV2$ECG_PB parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProtoV2$ECG_PB) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProtoV2$ECG_PB parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$ECG_PB) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProtoV2$ECG_PB> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAppVersion(String str) {
        str.getClass();
        this.appVersion_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAppVersionBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.appVersion_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setData(int i, int i2) {
        ensureDataIsMutable();
        this.data_.setInt(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDuration(int i) {
        this.duration_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEcgHeartRate(int i) {
        this.ecgHeartRate_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEcgId(String str) {
        str.getClass();
        this.ecgId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEcgIdBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.ecgId_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEcgResultId(int i) {
        this.ecgResultId_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEcgResultName(String str) {
        str.getClass();
        this.ecgResultName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEcgResultNameBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.ecgResultName_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFrequency(int i) {
        this.frequency_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHand(int i) {
        this.hand_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHeartRate(int i, int i2) {
        ensureHeartRateIsMutable();
        this.heartRate_.setInt(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSource(int i) {
        this.source_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSymptoms(String str) {
        str.getClass();
        this.symptoms_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSymptomsBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.symptoms_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTimeBegin(int i) {
        this.timeBegin_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTimeEnd(int i) {
        this.timeEnd_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (iv7.a[methodToInvoke.ordinal()]) {
            case 1:
                return new FitnessProtoV2$ECG_PB();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u000e\u0000\u0000\u0001\u000e\u000e\u0000\u0002\u0000\u0001Ȉ\u0002Ȉ\u0003\u000b\u0004\u000b\u0005\u000b\u0006\u000b\u0007\u000b\b\u000b\t\u000b\n\u000b\u000bȈ\fȈ\r+\u000e/", new Object[]{"ecgId_", "appVersion_", "hand_", "frequency_", "source_", "duration_", "timeBegin_", "timeEnd_", "ecgHeartRate_", "ecgResultId_", "ecgResultName_", "symptoms_", "heartRate_", "data_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProtoV2$ECG_PB> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProtoV2$ECG_PB.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
    public String getAppVersion() {
        return this.appVersion_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
    public ByteString getAppVersionBytes() {
        return ByteString.copyFromUtf8(this.appVersion_);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
    public int getData(int i) {
        return this.data_.getInt(i);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
    public int getDataCount() {
        return this.data_.size();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
    public List<Integer> getDataList() {
        return this.data_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
    public int getDuration() {
        return this.duration_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
    public int getEcgHeartRate() {
        return this.ecgHeartRate_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
    public String getEcgId() {
        return this.ecgId_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
    public ByteString getEcgIdBytes() {
        return ByteString.copyFromUtf8(this.ecgId_);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
    public int getEcgResultId() {
        return this.ecgResultId_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
    public String getEcgResultName() {
        return this.ecgResultName_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
    public ByteString getEcgResultNameBytes() {
        return ByteString.copyFromUtf8(this.ecgResultName_);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
    public int getFrequency() {
        return this.frequency_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
    public int getHand() {
        return this.hand_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
    public int getHeartRate(int i) {
        return this.heartRate_.getInt(i);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
    public int getHeartRateCount() {
        return this.heartRate_.size();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
    public List<Integer> getHeartRateList() {
        return this.heartRate_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
    public int getSource() {
        return this.source_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
    public String getSymptoms() {
        return this.symptoms_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
    public ByteString getSymptomsBytes() {
        return ByteString.copyFromUtf8(this.symptoms_);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
    public int getTimeBegin() {
        return this.timeBegin_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PBOrBuilder
    public int getTimeEnd() {
        return this.timeEnd_;
    }

    public static Builder newBuilder(FitnessProtoV2$ECG_PB fitnessProtoV2$ECG_PB) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProtoV2$ECG_PB);
    }

    public static FitnessProtoV2$ECG_PB parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProtoV2$ECG_PB) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProtoV2$ECG_PB parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$ECG_PB) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProtoV2$ECG_PB parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$ECG_PB) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FitnessProtoV2$ECG_PB parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$ECG_PB) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProtoV2$ECG_PB parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$ECG_PB) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProtoV2$ECG_PB parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$ECG_PB) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProtoV2$ECG_PB parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProtoV2$ECG_PB) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProtoV2$ECG_PB parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProtoV2$ECG_PB) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProtoV2$ECG_PB parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProtoV2$ECG_PB) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProtoV2$ECG_PB parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProtoV2$ECG_PB) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
