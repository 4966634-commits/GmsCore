package com.heytap.health.protocol.fitness;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.fitness.FitnessProtoV2$RecoveryHeartRateData;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SegmentData;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordDetailData;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordGpsData;
import com.heytap.health.protocol.fitness.FitnessProtoV2$StrengthCourseData;
import com.oplus.aiunit.vision.iv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class FitnessProtoV2$SportRecordFilePB extends GeneratedMessageLite<FitnessProtoV2$SportRecordFilePB, Builder> implements FitnessProtoV2$SportRecordFilePBOrBuilder {
    private static final FitnessProtoV2$SportRecordFilePB DEFAULT_INSTANCE;
    public static final int DETAILDATA_FIELD_NUMBER = 4;
    public static final int GPSDATA_FIELD_NUMBER = 3;
    public static final int OSTYPE_FIELD_NUMBER = 2;
    private static volatile Parser<FitnessProtoV2$SportRecordFilePB> PARSER = null;
    public static final int RECOVERYHEARTRATE_FIELD_NUMBER = 6;
    public static final int SEGMENTDATA_FIELD_NUMBER = 5;
    public static final int SPORTID_FIELD_NUMBER = 1;
    public static final int STRENGTHCOURSEDATA_FIELD_NUMBER = 7;
    private int bitField0_;
    private FitnessProtoV2$SportRecordDetailData detailData_;
    private FitnessProtoV2$SportRecordGpsData gpsData_;
    private int osType_;
    private FitnessProtoV2$RecoveryHeartRateData recoveryHeartRate_;
    private FitnessProtoV2$SegmentData segmentData_;
    private String sportId_ = "";
    private FitnessProtoV2$StrengthCourseData strengthCourseData_;

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProtoV2$SportRecordFilePB, Builder> implements FitnessProtoV2$SportRecordFilePBOrBuilder {
        public Builder clearDetailData() {
            copyOnWrite();
            ((FitnessProtoV2$SportRecordFilePB) this.instance).clearDetailData();
            return this;
        }

        public Builder clearGpsData() {
            copyOnWrite();
            ((FitnessProtoV2$SportRecordFilePB) this.instance).clearGpsData();
            return this;
        }

        public Builder clearOsType() {
            copyOnWrite();
            ((FitnessProtoV2$SportRecordFilePB) this.instance).clearOsType();
            return this;
        }

        public Builder clearRecoveryHeartRate() {
            copyOnWrite();
            ((FitnessProtoV2$SportRecordFilePB) this.instance).clearRecoveryHeartRate();
            return this;
        }

        public Builder clearSegmentData() {
            copyOnWrite();
            ((FitnessProtoV2$SportRecordFilePB) this.instance).clearSegmentData();
            return this;
        }

        public Builder clearSportId() {
            copyOnWrite();
            ((FitnessProtoV2$SportRecordFilePB) this.instance).clearSportId();
            return this;
        }

        public Builder clearStrengthCourseData() {
            copyOnWrite();
            ((FitnessProtoV2$SportRecordFilePB) this.instance).clearStrengthCourseData();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordFilePBOrBuilder
        public FitnessProtoV2$SportRecordDetailData getDetailData() {
            return ((FitnessProtoV2$SportRecordFilePB) this.instance).getDetailData();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordFilePBOrBuilder
        public FitnessProtoV2$SportRecordGpsData getGpsData() {
            return ((FitnessProtoV2$SportRecordFilePB) this.instance).getGpsData();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordFilePBOrBuilder
        public int getOsType() {
            return ((FitnessProtoV2$SportRecordFilePB) this.instance).getOsType();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordFilePBOrBuilder
        public FitnessProtoV2$RecoveryHeartRateData getRecoveryHeartRate() {
            return ((FitnessProtoV2$SportRecordFilePB) this.instance).getRecoveryHeartRate();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordFilePBOrBuilder
        public FitnessProtoV2$SegmentData getSegmentData() {
            return ((FitnessProtoV2$SportRecordFilePB) this.instance).getSegmentData();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordFilePBOrBuilder
        public String getSportId() {
            return ((FitnessProtoV2$SportRecordFilePB) this.instance).getSportId();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordFilePBOrBuilder
        public ByteString getSportIdBytes() {
            return ((FitnessProtoV2$SportRecordFilePB) this.instance).getSportIdBytes();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordFilePBOrBuilder
        public FitnessProtoV2$StrengthCourseData getStrengthCourseData() {
            return ((FitnessProtoV2$SportRecordFilePB) this.instance).getStrengthCourseData();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordFilePBOrBuilder
        public boolean hasDetailData() {
            return ((FitnessProtoV2$SportRecordFilePB) this.instance).hasDetailData();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordFilePBOrBuilder
        public boolean hasGpsData() {
            return ((FitnessProtoV2$SportRecordFilePB) this.instance).hasGpsData();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordFilePBOrBuilder
        public boolean hasRecoveryHeartRate() {
            return ((FitnessProtoV2$SportRecordFilePB) this.instance).hasRecoveryHeartRate();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordFilePBOrBuilder
        public boolean hasSegmentData() {
            return ((FitnessProtoV2$SportRecordFilePB) this.instance).hasSegmentData();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordFilePBOrBuilder
        public boolean hasStrengthCourseData() {
            return ((FitnessProtoV2$SportRecordFilePB) this.instance).hasStrengthCourseData();
        }

        public Builder mergeDetailData(FitnessProtoV2$SportRecordDetailData fitnessProtoV2$SportRecordDetailData) {
            copyOnWrite();
            ((FitnessProtoV2$SportRecordFilePB) this.instance).mergeDetailData(fitnessProtoV2$SportRecordDetailData);
            return this;
        }

        public Builder mergeGpsData(FitnessProtoV2$SportRecordGpsData fitnessProtoV2$SportRecordGpsData) {
            copyOnWrite();
            ((FitnessProtoV2$SportRecordFilePB) this.instance).mergeGpsData(fitnessProtoV2$SportRecordGpsData);
            return this;
        }

        public Builder mergeRecoveryHeartRate(FitnessProtoV2$RecoveryHeartRateData fitnessProtoV2$RecoveryHeartRateData) {
            copyOnWrite();
            ((FitnessProtoV2$SportRecordFilePB) this.instance).mergeRecoveryHeartRate(fitnessProtoV2$RecoveryHeartRateData);
            return this;
        }

        public Builder mergeSegmentData(FitnessProtoV2$SegmentData fitnessProtoV2$SegmentData) {
            copyOnWrite();
            ((FitnessProtoV2$SportRecordFilePB) this.instance).mergeSegmentData(fitnessProtoV2$SegmentData);
            return this;
        }

        public Builder mergeStrengthCourseData(FitnessProtoV2$StrengthCourseData fitnessProtoV2$StrengthCourseData) {
            copyOnWrite();
            ((FitnessProtoV2$SportRecordFilePB) this.instance).mergeStrengthCourseData(fitnessProtoV2$StrengthCourseData);
            return this;
        }

        public Builder setDetailData(FitnessProtoV2$SportRecordDetailData fitnessProtoV2$SportRecordDetailData) {
            copyOnWrite();
            ((FitnessProtoV2$SportRecordFilePB) this.instance).setDetailData(fitnessProtoV2$SportRecordDetailData);
            return this;
        }

        public Builder setGpsData(FitnessProtoV2$SportRecordGpsData fitnessProtoV2$SportRecordGpsData) {
            copyOnWrite();
            ((FitnessProtoV2$SportRecordFilePB) this.instance).setGpsData(fitnessProtoV2$SportRecordGpsData);
            return this;
        }

        public Builder setOsType(int i) {
            copyOnWrite();
            ((FitnessProtoV2$SportRecordFilePB) this.instance).setOsType(i);
            return this;
        }

        public Builder setRecoveryHeartRate(FitnessProtoV2$RecoveryHeartRateData fitnessProtoV2$RecoveryHeartRateData) {
            copyOnWrite();
            ((FitnessProtoV2$SportRecordFilePB) this.instance).setRecoveryHeartRate(fitnessProtoV2$RecoveryHeartRateData);
            return this;
        }

        public Builder setSegmentData(FitnessProtoV2$SegmentData fitnessProtoV2$SegmentData) {
            copyOnWrite();
            ((FitnessProtoV2$SportRecordFilePB) this.instance).setSegmentData(fitnessProtoV2$SegmentData);
            return this;
        }

        public Builder setSportId(String str) {
            copyOnWrite();
            ((FitnessProtoV2$SportRecordFilePB) this.instance).setSportId(str);
            return this;
        }

        public Builder setSportIdBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FitnessProtoV2$SportRecordFilePB) this.instance).setSportIdBytes(byteString);
            return this;
        }

        public Builder setStrengthCourseData(FitnessProtoV2$StrengthCourseData fitnessProtoV2$StrengthCourseData) {
            copyOnWrite();
            ((FitnessProtoV2$SportRecordFilePB) this.instance).setStrengthCourseData(fitnessProtoV2$StrengthCourseData);
            return this;
        }

        private Builder() {
            super(FitnessProtoV2$SportRecordFilePB.DEFAULT_INSTANCE);
        }

        public Builder setDetailData(FitnessProtoV2$SportRecordDetailData.Builder builder) {
            copyOnWrite();
            ((FitnessProtoV2$SportRecordFilePB) this.instance).setDetailData(builder.build());
            return this;
        }

        public Builder setGpsData(FitnessProtoV2$SportRecordGpsData.Builder builder) {
            copyOnWrite();
            ((FitnessProtoV2$SportRecordFilePB) this.instance).setGpsData(builder.build());
            return this;
        }

        public Builder setRecoveryHeartRate(FitnessProtoV2$RecoveryHeartRateData.Builder builder) {
            copyOnWrite();
            ((FitnessProtoV2$SportRecordFilePB) this.instance).setRecoveryHeartRate(builder.build());
            return this;
        }

        public Builder setSegmentData(FitnessProtoV2$SegmentData.Builder builder) {
            copyOnWrite();
            ((FitnessProtoV2$SportRecordFilePB) this.instance).setSegmentData(builder.build());
            return this;
        }

        public Builder setStrengthCourseData(FitnessProtoV2$StrengthCourseData.Builder builder) {
            copyOnWrite();
            ((FitnessProtoV2$SportRecordFilePB) this.instance).setStrengthCourseData(builder.build());
            return this;
        }
    }

    static {
        FitnessProtoV2$SportRecordFilePB fitnessProtoV2$SportRecordFilePB = new FitnessProtoV2$SportRecordFilePB();
        DEFAULT_INSTANCE = fitnessProtoV2$SportRecordFilePB;
        GeneratedMessageLite.registerDefaultInstance(FitnessProtoV2$SportRecordFilePB.class, fitnessProtoV2$SportRecordFilePB);
    }

    private FitnessProtoV2$SportRecordFilePB() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDetailData() {
        this.detailData_ = null;
        this.bitField0_ &= -3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearGpsData() {
        this.gpsData_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOsType() {
        this.osType_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRecoveryHeartRate() {
        this.recoveryHeartRate_ = null;
        this.bitField0_ &= -9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSegmentData() {
        this.segmentData_ = null;
        this.bitField0_ &= -5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSportId() {
        this.sportId_ = getDefaultInstance().getSportId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStrengthCourseData() {
        this.strengthCourseData_ = null;
        this.bitField0_ &= -17;
    }

    public static FitnessProtoV2$SportRecordFilePB getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeDetailData(FitnessProtoV2$SportRecordDetailData fitnessProtoV2$SportRecordDetailData) {
        fitnessProtoV2$SportRecordDetailData.getClass();
        FitnessProtoV2$SportRecordDetailData fitnessProtoV2$SportRecordDetailData2 = this.detailData_;
        if (fitnessProtoV2$SportRecordDetailData2 == null || fitnessProtoV2$SportRecordDetailData2 == FitnessProtoV2$SportRecordDetailData.getDefaultInstance()) {
            this.detailData_ = fitnessProtoV2$SportRecordDetailData;
        } else {
            this.detailData_ = FitnessProtoV2$SportRecordDetailData.newBuilder(this.detailData_).mergeFrom((FitnessProtoV2$SportRecordDetailData.Builder) fitnessProtoV2$SportRecordDetailData).buildPartial();
        }
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeGpsData(FitnessProtoV2$SportRecordGpsData fitnessProtoV2$SportRecordGpsData) {
        fitnessProtoV2$SportRecordGpsData.getClass();
        FitnessProtoV2$SportRecordGpsData fitnessProtoV2$SportRecordGpsData2 = this.gpsData_;
        if (fitnessProtoV2$SportRecordGpsData2 == null || fitnessProtoV2$SportRecordGpsData2 == FitnessProtoV2$SportRecordGpsData.getDefaultInstance()) {
            this.gpsData_ = fitnessProtoV2$SportRecordGpsData;
        } else {
            this.gpsData_ = FitnessProtoV2$SportRecordGpsData.newBuilder(this.gpsData_).mergeFrom((FitnessProtoV2$SportRecordGpsData.Builder) fitnessProtoV2$SportRecordGpsData).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeRecoveryHeartRate(FitnessProtoV2$RecoveryHeartRateData fitnessProtoV2$RecoveryHeartRateData) {
        fitnessProtoV2$RecoveryHeartRateData.getClass();
        FitnessProtoV2$RecoveryHeartRateData fitnessProtoV2$RecoveryHeartRateData2 = this.recoveryHeartRate_;
        if (fitnessProtoV2$RecoveryHeartRateData2 == null || fitnessProtoV2$RecoveryHeartRateData2 == FitnessProtoV2$RecoveryHeartRateData.getDefaultInstance()) {
            this.recoveryHeartRate_ = fitnessProtoV2$RecoveryHeartRateData;
        } else {
            this.recoveryHeartRate_ = FitnessProtoV2$RecoveryHeartRateData.newBuilder(this.recoveryHeartRate_).mergeFrom((FitnessProtoV2$RecoveryHeartRateData.Builder) fitnessProtoV2$RecoveryHeartRateData).buildPartial();
        }
        this.bitField0_ |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeSegmentData(FitnessProtoV2$SegmentData fitnessProtoV2$SegmentData) {
        fitnessProtoV2$SegmentData.getClass();
        FitnessProtoV2$SegmentData fitnessProtoV2$SegmentData2 = this.segmentData_;
        if (fitnessProtoV2$SegmentData2 == null || fitnessProtoV2$SegmentData2 == FitnessProtoV2$SegmentData.getDefaultInstance()) {
            this.segmentData_ = fitnessProtoV2$SegmentData;
        } else {
            this.segmentData_ = FitnessProtoV2$SegmentData.newBuilder(this.segmentData_).mergeFrom((FitnessProtoV2$SegmentData.Builder) fitnessProtoV2$SegmentData).buildPartial();
        }
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeStrengthCourseData(FitnessProtoV2$StrengthCourseData fitnessProtoV2$StrengthCourseData) {
        fitnessProtoV2$StrengthCourseData.getClass();
        FitnessProtoV2$StrengthCourseData fitnessProtoV2$StrengthCourseData2 = this.strengthCourseData_;
        if (fitnessProtoV2$StrengthCourseData2 == null || fitnessProtoV2$StrengthCourseData2 == FitnessProtoV2$StrengthCourseData.getDefaultInstance()) {
            this.strengthCourseData_ = fitnessProtoV2$StrengthCourseData;
        } else {
            this.strengthCourseData_ = FitnessProtoV2$StrengthCourseData.newBuilder(this.strengthCourseData_).mergeFrom((FitnessProtoV2$StrengthCourseData.Builder) fitnessProtoV2$StrengthCourseData).buildPartial();
        }
        this.bitField0_ |= 16;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProtoV2$SportRecordFilePB parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProtoV2$SportRecordFilePB) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProtoV2$SportRecordFilePB parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$SportRecordFilePB) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProtoV2$SportRecordFilePB> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDetailData(FitnessProtoV2$SportRecordDetailData fitnessProtoV2$SportRecordDetailData) {
        fitnessProtoV2$SportRecordDetailData.getClass();
        this.detailData_ = fitnessProtoV2$SportRecordDetailData;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGpsData(FitnessProtoV2$SportRecordGpsData fitnessProtoV2$SportRecordGpsData) {
        fitnessProtoV2$SportRecordGpsData.getClass();
        this.gpsData_ = fitnessProtoV2$SportRecordGpsData;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOsType(int i) {
        this.osType_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRecoveryHeartRate(FitnessProtoV2$RecoveryHeartRateData fitnessProtoV2$RecoveryHeartRateData) {
        fitnessProtoV2$RecoveryHeartRateData.getClass();
        this.recoveryHeartRate_ = fitnessProtoV2$RecoveryHeartRateData;
        this.bitField0_ |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSegmentData(FitnessProtoV2$SegmentData fitnessProtoV2$SegmentData) {
        fitnessProtoV2$SegmentData.getClass();
        this.segmentData_ = fitnessProtoV2$SegmentData;
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSportId(String str) {
        str.getClass();
        this.sportId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSportIdBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.sportId_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStrengthCourseData(FitnessProtoV2$StrengthCourseData fitnessProtoV2$StrengthCourseData) {
        fitnessProtoV2$StrengthCourseData.getClass();
        this.strengthCourseData_ = fitnessProtoV2$StrengthCourseData;
        this.bitField0_ |= 16;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = iv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProtoV2$SportRecordFilePB();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001Ȉ\u0002\u000b\u0003ဉ\u0000\u0004ဉ\u0001\u0005ဉ\u0002\u0006ဉ\u0003\u0007ဉ\u0004", new Object[]{"bitField0_", "sportId_", "osType_", "gpsData_", "detailData_", "segmentData_", "recoveryHeartRate_", "strengthCourseData_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProtoV2$SportRecordFilePB> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProtoV2$SportRecordFilePB.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordFilePBOrBuilder
    public FitnessProtoV2$SportRecordDetailData getDetailData() {
        FitnessProtoV2$SportRecordDetailData fitnessProtoV2$SportRecordDetailData = this.detailData_;
        return fitnessProtoV2$SportRecordDetailData == null ? FitnessProtoV2$SportRecordDetailData.getDefaultInstance() : fitnessProtoV2$SportRecordDetailData;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordFilePBOrBuilder
    public FitnessProtoV2$SportRecordGpsData getGpsData() {
        FitnessProtoV2$SportRecordGpsData fitnessProtoV2$SportRecordGpsData = this.gpsData_;
        return fitnessProtoV2$SportRecordGpsData == null ? FitnessProtoV2$SportRecordGpsData.getDefaultInstance() : fitnessProtoV2$SportRecordGpsData;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordFilePBOrBuilder
    public int getOsType() {
        return this.osType_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordFilePBOrBuilder
    public FitnessProtoV2$RecoveryHeartRateData getRecoveryHeartRate() {
        FitnessProtoV2$RecoveryHeartRateData fitnessProtoV2$RecoveryHeartRateData = this.recoveryHeartRate_;
        return fitnessProtoV2$RecoveryHeartRateData == null ? FitnessProtoV2$RecoveryHeartRateData.getDefaultInstance() : fitnessProtoV2$RecoveryHeartRateData;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordFilePBOrBuilder
    public FitnessProtoV2$SegmentData getSegmentData() {
        FitnessProtoV2$SegmentData fitnessProtoV2$SegmentData = this.segmentData_;
        return fitnessProtoV2$SegmentData == null ? FitnessProtoV2$SegmentData.getDefaultInstance() : fitnessProtoV2$SegmentData;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordFilePBOrBuilder
    public String getSportId() {
        return this.sportId_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordFilePBOrBuilder
    public ByteString getSportIdBytes() {
        return ByteString.copyFromUtf8(this.sportId_);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordFilePBOrBuilder
    public FitnessProtoV2$StrengthCourseData getStrengthCourseData() {
        FitnessProtoV2$StrengthCourseData fitnessProtoV2$StrengthCourseData = this.strengthCourseData_;
        return fitnessProtoV2$StrengthCourseData == null ? FitnessProtoV2$StrengthCourseData.getDefaultInstance() : fitnessProtoV2$StrengthCourseData;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordFilePBOrBuilder
    public boolean hasDetailData() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordFilePBOrBuilder
    public boolean hasGpsData() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordFilePBOrBuilder
    public boolean hasRecoveryHeartRate() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordFilePBOrBuilder
    public boolean hasSegmentData() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordFilePBOrBuilder
    public boolean hasStrengthCourseData() {
        return (this.bitField0_ & 16) != 0;
    }

    public static Builder newBuilder(FitnessProtoV2$SportRecordFilePB fitnessProtoV2$SportRecordFilePB) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProtoV2$SportRecordFilePB);
    }

    public static FitnessProtoV2$SportRecordFilePB parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProtoV2$SportRecordFilePB) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProtoV2$SportRecordFilePB parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$SportRecordFilePB) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProtoV2$SportRecordFilePB parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$SportRecordFilePB) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FitnessProtoV2$SportRecordFilePB parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$SportRecordFilePB) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProtoV2$SportRecordFilePB parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$SportRecordFilePB) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProtoV2$SportRecordFilePB parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$SportRecordFilePB) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProtoV2$SportRecordFilePB parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProtoV2$SportRecordFilePB) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProtoV2$SportRecordFilePB parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProtoV2$SportRecordFilePB) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProtoV2$SportRecordFilePB parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProtoV2$SportRecordFilePB) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProtoV2$SportRecordFilePB parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProtoV2$SportRecordFilePB) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
