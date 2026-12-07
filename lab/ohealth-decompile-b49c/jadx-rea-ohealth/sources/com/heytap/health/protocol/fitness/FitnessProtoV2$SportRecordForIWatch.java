package com.heytap.health.protocol.fitness;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.fitness.FitnessProto$SportRecordReport;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordDetailData;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordGpsData;
import com.oplus.aiunit.vision.iv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class FitnessProtoV2$SportRecordForIWatch extends GeneratedMessageLite<FitnessProtoV2$SportRecordForIWatch, Builder> implements FitnessProtoV2$SportRecordForIWatchOrBuilder {
    private static final FitnessProtoV2$SportRecordForIWatch DEFAULT_INSTANCE;
    public static final int DETAILDATA_FIELD_NUMBER = 2;
    public static final int GPSDATA_FIELD_NUMBER = 3;
    private static volatile Parser<FitnessProtoV2$SportRecordForIWatch> PARSER = null;
    public static final int REPORT_FIELD_NUMBER = 1;
    private int bitField0_;
    private FitnessProtoV2$SportRecordDetailData detailData_;
    private FitnessProtoV2$SportRecordGpsData gpsData_;
    private FitnessProto$SportRecordReport report_;

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProtoV2$SportRecordForIWatch, Builder> implements FitnessProtoV2$SportRecordForIWatchOrBuilder {
        public Builder clearDetailData() {
            copyOnWrite();
            ((FitnessProtoV2$SportRecordForIWatch) this.instance).clearDetailData();
            return this;
        }

        public Builder clearGpsData() {
            copyOnWrite();
            ((FitnessProtoV2$SportRecordForIWatch) this.instance).clearGpsData();
            return this;
        }

        public Builder clearReport() {
            copyOnWrite();
            ((FitnessProtoV2$SportRecordForIWatch) this.instance).clearReport();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordForIWatchOrBuilder
        public FitnessProtoV2$SportRecordDetailData getDetailData() {
            return ((FitnessProtoV2$SportRecordForIWatch) this.instance).getDetailData();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordForIWatchOrBuilder
        public FitnessProtoV2$SportRecordGpsData getGpsData() {
            return ((FitnessProtoV2$SportRecordForIWatch) this.instance).getGpsData();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordForIWatchOrBuilder
        public FitnessProto$SportRecordReport getReport() {
            return ((FitnessProtoV2$SportRecordForIWatch) this.instance).getReport();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordForIWatchOrBuilder
        public boolean hasDetailData() {
            return ((FitnessProtoV2$SportRecordForIWatch) this.instance).hasDetailData();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordForIWatchOrBuilder
        public boolean hasGpsData() {
            return ((FitnessProtoV2$SportRecordForIWatch) this.instance).hasGpsData();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordForIWatchOrBuilder
        public boolean hasReport() {
            return ((FitnessProtoV2$SportRecordForIWatch) this.instance).hasReport();
        }

        public Builder mergeDetailData(FitnessProtoV2$SportRecordDetailData fitnessProtoV2$SportRecordDetailData) {
            copyOnWrite();
            ((FitnessProtoV2$SportRecordForIWatch) this.instance).mergeDetailData(fitnessProtoV2$SportRecordDetailData);
            return this;
        }

        public Builder mergeGpsData(FitnessProtoV2$SportRecordGpsData fitnessProtoV2$SportRecordGpsData) {
            copyOnWrite();
            ((FitnessProtoV2$SportRecordForIWatch) this.instance).mergeGpsData(fitnessProtoV2$SportRecordGpsData);
            return this;
        }

        public Builder mergeReport(FitnessProto$SportRecordReport fitnessProto$SportRecordReport) {
            copyOnWrite();
            ((FitnessProtoV2$SportRecordForIWatch) this.instance).mergeReport(fitnessProto$SportRecordReport);
            return this;
        }

        public Builder setDetailData(FitnessProtoV2$SportRecordDetailData fitnessProtoV2$SportRecordDetailData) {
            copyOnWrite();
            ((FitnessProtoV2$SportRecordForIWatch) this.instance).setDetailData(fitnessProtoV2$SportRecordDetailData);
            return this;
        }

        public Builder setGpsData(FitnessProtoV2$SportRecordGpsData fitnessProtoV2$SportRecordGpsData) {
            copyOnWrite();
            ((FitnessProtoV2$SportRecordForIWatch) this.instance).setGpsData(fitnessProtoV2$SportRecordGpsData);
            return this;
        }

        public Builder setReport(FitnessProto$SportRecordReport fitnessProto$SportRecordReport) {
            copyOnWrite();
            ((FitnessProtoV2$SportRecordForIWatch) this.instance).setReport(fitnessProto$SportRecordReport);
            return this;
        }

        private Builder() {
            super(FitnessProtoV2$SportRecordForIWatch.DEFAULT_INSTANCE);
        }

        public Builder setDetailData(FitnessProtoV2$SportRecordDetailData.Builder builder) {
            copyOnWrite();
            ((FitnessProtoV2$SportRecordForIWatch) this.instance).setDetailData(builder.build());
            return this;
        }

        public Builder setGpsData(FitnessProtoV2$SportRecordGpsData.Builder builder) {
            copyOnWrite();
            ((FitnessProtoV2$SportRecordForIWatch) this.instance).setGpsData(builder.build());
            return this;
        }

        public Builder setReport(FitnessProto$SportRecordReport.Builder builder) {
            copyOnWrite();
            ((FitnessProtoV2$SportRecordForIWatch) this.instance).setReport(builder.build());
            return this;
        }
    }

    static {
        FitnessProtoV2$SportRecordForIWatch fitnessProtoV2$SportRecordForIWatch = new FitnessProtoV2$SportRecordForIWatch();
        DEFAULT_INSTANCE = fitnessProtoV2$SportRecordForIWatch;
        GeneratedMessageLite.registerDefaultInstance(FitnessProtoV2$SportRecordForIWatch.class, fitnessProtoV2$SportRecordForIWatch);
    }

    private FitnessProtoV2$SportRecordForIWatch() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDetailData() {
        this.detailData_ = null;
        this.bitField0_ &= -3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearGpsData() {
        this.gpsData_ = null;
        this.bitField0_ &= -5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReport() {
        this.report_ = null;
        this.bitField0_ &= -2;
    }

    public static FitnessProtoV2$SportRecordForIWatch getDefaultInstance() {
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
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeReport(FitnessProto$SportRecordReport fitnessProto$SportRecordReport) {
        fitnessProto$SportRecordReport.getClass();
        FitnessProto$SportRecordReport fitnessProto$SportRecordReport2 = this.report_;
        if (fitnessProto$SportRecordReport2 == null || fitnessProto$SportRecordReport2 == FitnessProto$SportRecordReport.getDefaultInstance()) {
            this.report_ = fitnessProto$SportRecordReport;
        } else {
            this.report_ = FitnessProto$SportRecordReport.newBuilder(this.report_).mergeFrom((FitnessProto$SportRecordReport.Builder) fitnessProto$SportRecordReport).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProtoV2$SportRecordForIWatch parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProtoV2$SportRecordForIWatch) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProtoV2$SportRecordForIWatch parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$SportRecordForIWatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProtoV2$SportRecordForIWatch> parser() {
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
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReport(FitnessProto$SportRecordReport fitnessProto$SportRecordReport) {
        fitnessProto$SportRecordReport.getClass();
        this.report_ = fitnessProto$SportRecordReport;
        this.bitField0_ |= 1;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = iv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProtoV2$SportRecordForIWatch();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"bitField0_", "report_", "detailData_", "gpsData_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProtoV2$SportRecordForIWatch> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProtoV2$SportRecordForIWatch.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordForIWatchOrBuilder
    public FitnessProtoV2$SportRecordDetailData getDetailData() {
        FitnessProtoV2$SportRecordDetailData fitnessProtoV2$SportRecordDetailData = this.detailData_;
        return fitnessProtoV2$SportRecordDetailData == null ? FitnessProtoV2$SportRecordDetailData.getDefaultInstance() : fitnessProtoV2$SportRecordDetailData;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordForIWatchOrBuilder
    public FitnessProtoV2$SportRecordGpsData getGpsData() {
        FitnessProtoV2$SportRecordGpsData fitnessProtoV2$SportRecordGpsData = this.gpsData_;
        return fitnessProtoV2$SportRecordGpsData == null ? FitnessProtoV2$SportRecordGpsData.getDefaultInstance() : fitnessProtoV2$SportRecordGpsData;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordForIWatchOrBuilder
    public FitnessProto$SportRecordReport getReport() {
        FitnessProto$SportRecordReport fitnessProto$SportRecordReport = this.report_;
        return fitnessProto$SportRecordReport == null ? FitnessProto$SportRecordReport.getDefaultInstance() : fitnessProto$SportRecordReport;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordForIWatchOrBuilder
    public boolean hasDetailData() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordForIWatchOrBuilder
    public boolean hasGpsData() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordForIWatchOrBuilder
    public boolean hasReport() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(FitnessProtoV2$SportRecordForIWatch fitnessProtoV2$SportRecordForIWatch) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProtoV2$SportRecordForIWatch);
    }

    public static FitnessProtoV2$SportRecordForIWatch parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProtoV2$SportRecordForIWatch) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProtoV2$SportRecordForIWatch parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$SportRecordForIWatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProtoV2$SportRecordForIWatch parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$SportRecordForIWatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FitnessProtoV2$SportRecordForIWatch parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$SportRecordForIWatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProtoV2$SportRecordForIWatch parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$SportRecordForIWatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProtoV2$SportRecordForIWatch parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$SportRecordForIWatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProtoV2$SportRecordForIWatch parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProtoV2$SportRecordForIWatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProtoV2$SportRecordForIWatch parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProtoV2$SportRecordForIWatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProtoV2$SportRecordForIWatch parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProtoV2$SportRecordForIWatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProtoV2$SportRecordForIWatch parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProtoV2$SportRecordForIWatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
