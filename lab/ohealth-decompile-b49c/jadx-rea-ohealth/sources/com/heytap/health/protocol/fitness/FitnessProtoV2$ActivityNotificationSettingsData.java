package com.heytap.health.protocol.fitness;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SettingsEnableData;
import com.oplus.aiunit.vision.iv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class FitnessProtoV2$ActivityNotificationSettingsData extends GeneratedMessageLite<FitnessProtoV2$ActivityNotificationSettingsData, Builder> implements FitnessProtoV2$ActivityNotificationSettingsDataOrBuilder {
    public static final int ACTIVITYGOALCOMPLETE_FIELD_NUMBER = 1;
    private static final FitnessProtoV2$ActivityNotificationSettingsData DEFAULT_INSTANCE;
    public static final int HEALTHDAILYREPORT_FIELD_NUMBER = 2;
    public static final int HEALTHWEEKREPORT_FIELD_NUMBER = 3;
    private static volatile Parser<FitnessProtoV2$ActivityNotificationSettingsData> PARSER;
    private FitnessProtoV2$SettingsEnableData activityGoalComplete_;
    private int bitField0_;
    private FitnessProtoV2$SettingsEnableData healthDailyReport_;
    private FitnessProtoV2$SettingsEnableData healthWeekReport_;

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProtoV2$ActivityNotificationSettingsData, Builder> implements FitnessProtoV2$ActivityNotificationSettingsDataOrBuilder {
        public Builder clearActivityGoalComplete() {
            copyOnWrite();
            ((FitnessProtoV2$ActivityNotificationSettingsData) this.instance).clearActivityGoalComplete();
            return this;
        }

        public Builder clearHealthDailyReport() {
            copyOnWrite();
            ((FitnessProtoV2$ActivityNotificationSettingsData) this.instance).clearHealthDailyReport();
            return this;
        }

        public Builder clearHealthWeekReport() {
            copyOnWrite();
            ((FitnessProtoV2$ActivityNotificationSettingsData) this.instance).clearHealthWeekReport();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ActivityNotificationSettingsDataOrBuilder
        public FitnessProtoV2$SettingsEnableData getActivityGoalComplete() {
            return ((FitnessProtoV2$ActivityNotificationSettingsData) this.instance).getActivityGoalComplete();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ActivityNotificationSettingsDataOrBuilder
        public FitnessProtoV2$SettingsEnableData getHealthDailyReport() {
            return ((FitnessProtoV2$ActivityNotificationSettingsData) this.instance).getHealthDailyReport();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ActivityNotificationSettingsDataOrBuilder
        public FitnessProtoV2$SettingsEnableData getHealthWeekReport() {
            return ((FitnessProtoV2$ActivityNotificationSettingsData) this.instance).getHealthWeekReport();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ActivityNotificationSettingsDataOrBuilder
        public boolean hasActivityGoalComplete() {
            return ((FitnessProtoV2$ActivityNotificationSettingsData) this.instance).hasActivityGoalComplete();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ActivityNotificationSettingsDataOrBuilder
        public boolean hasHealthDailyReport() {
            return ((FitnessProtoV2$ActivityNotificationSettingsData) this.instance).hasHealthDailyReport();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ActivityNotificationSettingsDataOrBuilder
        public boolean hasHealthWeekReport() {
            return ((FitnessProtoV2$ActivityNotificationSettingsData) this.instance).hasHealthWeekReport();
        }

        public Builder mergeActivityGoalComplete(FitnessProtoV2$SettingsEnableData fitnessProtoV2$SettingsEnableData) {
            copyOnWrite();
            ((FitnessProtoV2$ActivityNotificationSettingsData) this.instance).mergeActivityGoalComplete(fitnessProtoV2$SettingsEnableData);
            return this;
        }

        public Builder mergeHealthDailyReport(FitnessProtoV2$SettingsEnableData fitnessProtoV2$SettingsEnableData) {
            copyOnWrite();
            ((FitnessProtoV2$ActivityNotificationSettingsData) this.instance).mergeHealthDailyReport(fitnessProtoV2$SettingsEnableData);
            return this;
        }

        public Builder mergeHealthWeekReport(FitnessProtoV2$SettingsEnableData fitnessProtoV2$SettingsEnableData) {
            copyOnWrite();
            ((FitnessProtoV2$ActivityNotificationSettingsData) this.instance).mergeHealthWeekReport(fitnessProtoV2$SettingsEnableData);
            return this;
        }

        public Builder setActivityGoalComplete(FitnessProtoV2$SettingsEnableData fitnessProtoV2$SettingsEnableData) {
            copyOnWrite();
            ((FitnessProtoV2$ActivityNotificationSettingsData) this.instance).setActivityGoalComplete(fitnessProtoV2$SettingsEnableData);
            return this;
        }

        public Builder setHealthDailyReport(FitnessProtoV2$SettingsEnableData fitnessProtoV2$SettingsEnableData) {
            copyOnWrite();
            ((FitnessProtoV2$ActivityNotificationSettingsData) this.instance).setHealthDailyReport(fitnessProtoV2$SettingsEnableData);
            return this;
        }

        public Builder setHealthWeekReport(FitnessProtoV2$SettingsEnableData fitnessProtoV2$SettingsEnableData) {
            copyOnWrite();
            ((FitnessProtoV2$ActivityNotificationSettingsData) this.instance).setHealthWeekReport(fitnessProtoV2$SettingsEnableData);
            return this;
        }

        private Builder() {
            super(FitnessProtoV2$ActivityNotificationSettingsData.DEFAULT_INSTANCE);
        }

        public Builder setActivityGoalComplete(FitnessProtoV2$SettingsEnableData.Builder builder) {
            copyOnWrite();
            ((FitnessProtoV2$ActivityNotificationSettingsData) this.instance).setActivityGoalComplete(builder.build());
            return this;
        }

        public Builder setHealthDailyReport(FitnessProtoV2$SettingsEnableData.Builder builder) {
            copyOnWrite();
            ((FitnessProtoV2$ActivityNotificationSettingsData) this.instance).setHealthDailyReport(builder.build());
            return this;
        }

        public Builder setHealthWeekReport(FitnessProtoV2$SettingsEnableData.Builder builder) {
            copyOnWrite();
            ((FitnessProtoV2$ActivityNotificationSettingsData) this.instance).setHealthWeekReport(builder.build());
            return this;
        }
    }

    static {
        FitnessProtoV2$ActivityNotificationSettingsData fitnessProtoV2$ActivityNotificationSettingsData = new FitnessProtoV2$ActivityNotificationSettingsData();
        DEFAULT_INSTANCE = fitnessProtoV2$ActivityNotificationSettingsData;
        GeneratedMessageLite.registerDefaultInstance(FitnessProtoV2$ActivityNotificationSettingsData.class, fitnessProtoV2$ActivityNotificationSettingsData);
    }

    private FitnessProtoV2$ActivityNotificationSettingsData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearActivityGoalComplete() {
        this.activityGoalComplete_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHealthDailyReport() {
        this.healthDailyReport_ = null;
        this.bitField0_ &= -3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHealthWeekReport() {
        this.healthWeekReport_ = null;
        this.bitField0_ &= -5;
    }

    public static FitnessProtoV2$ActivityNotificationSettingsData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeActivityGoalComplete(FitnessProtoV2$SettingsEnableData fitnessProtoV2$SettingsEnableData) {
        fitnessProtoV2$SettingsEnableData.getClass();
        FitnessProtoV2$SettingsEnableData fitnessProtoV2$SettingsEnableData2 = this.activityGoalComplete_;
        if (fitnessProtoV2$SettingsEnableData2 == null || fitnessProtoV2$SettingsEnableData2 == FitnessProtoV2$SettingsEnableData.getDefaultInstance()) {
            this.activityGoalComplete_ = fitnessProtoV2$SettingsEnableData;
        } else {
            this.activityGoalComplete_ = FitnessProtoV2$SettingsEnableData.newBuilder(this.activityGoalComplete_).mergeFrom((FitnessProtoV2$SettingsEnableData.Builder) fitnessProtoV2$SettingsEnableData).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeHealthDailyReport(FitnessProtoV2$SettingsEnableData fitnessProtoV2$SettingsEnableData) {
        fitnessProtoV2$SettingsEnableData.getClass();
        FitnessProtoV2$SettingsEnableData fitnessProtoV2$SettingsEnableData2 = this.healthDailyReport_;
        if (fitnessProtoV2$SettingsEnableData2 == null || fitnessProtoV2$SettingsEnableData2 == FitnessProtoV2$SettingsEnableData.getDefaultInstance()) {
            this.healthDailyReport_ = fitnessProtoV2$SettingsEnableData;
        } else {
            this.healthDailyReport_ = FitnessProtoV2$SettingsEnableData.newBuilder(this.healthDailyReport_).mergeFrom((FitnessProtoV2$SettingsEnableData.Builder) fitnessProtoV2$SettingsEnableData).buildPartial();
        }
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeHealthWeekReport(FitnessProtoV2$SettingsEnableData fitnessProtoV2$SettingsEnableData) {
        fitnessProtoV2$SettingsEnableData.getClass();
        FitnessProtoV2$SettingsEnableData fitnessProtoV2$SettingsEnableData2 = this.healthWeekReport_;
        if (fitnessProtoV2$SettingsEnableData2 == null || fitnessProtoV2$SettingsEnableData2 == FitnessProtoV2$SettingsEnableData.getDefaultInstance()) {
            this.healthWeekReport_ = fitnessProtoV2$SettingsEnableData;
        } else {
            this.healthWeekReport_ = FitnessProtoV2$SettingsEnableData.newBuilder(this.healthWeekReport_).mergeFrom((FitnessProtoV2$SettingsEnableData.Builder) fitnessProtoV2$SettingsEnableData).buildPartial();
        }
        this.bitField0_ |= 4;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProtoV2$ActivityNotificationSettingsData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProtoV2$ActivityNotificationSettingsData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProtoV2$ActivityNotificationSettingsData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$ActivityNotificationSettingsData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProtoV2$ActivityNotificationSettingsData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setActivityGoalComplete(FitnessProtoV2$SettingsEnableData fitnessProtoV2$SettingsEnableData) {
        fitnessProtoV2$SettingsEnableData.getClass();
        this.activityGoalComplete_ = fitnessProtoV2$SettingsEnableData;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHealthDailyReport(FitnessProtoV2$SettingsEnableData fitnessProtoV2$SettingsEnableData) {
        fitnessProtoV2$SettingsEnableData.getClass();
        this.healthDailyReport_ = fitnessProtoV2$SettingsEnableData;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHealthWeekReport(FitnessProtoV2$SettingsEnableData fitnessProtoV2$SettingsEnableData) {
        fitnessProtoV2$SettingsEnableData.getClass();
        this.healthWeekReport_ = fitnessProtoV2$SettingsEnableData;
        this.bitField0_ |= 4;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = iv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProtoV2$ActivityNotificationSettingsData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"bitField0_", "activityGoalComplete_", "healthDailyReport_", "healthWeekReport_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProtoV2$ActivityNotificationSettingsData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProtoV2$ActivityNotificationSettingsData.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ActivityNotificationSettingsDataOrBuilder
    public FitnessProtoV2$SettingsEnableData getActivityGoalComplete() {
        FitnessProtoV2$SettingsEnableData fitnessProtoV2$SettingsEnableData = this.activityGoalComplete_;
        return fitnessProtoV2$SettingsEnableData == null ? FitnessProtoV2$SettingsEnableData.getDefaultInstance() : fitnessProtoV2$SettingsEnableData;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ActivityNotificationSettingsDataOrBuilder
    public FitnessProtoV2$SettingsEnableData getHealthDailyReport() {
        FitnessProtoV2$SettingsEnableData fitnessProtoV2$SettingsEnableData = this.healthDailyReport_;
        return fitnessProtoV2$SettingsEnableData == null ? FitnessProtoV2$SettingsEnableData.getDefaultInstance() : fitnessProtoV2$SettingsEnableData;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ActivityNotificationSettingsDataOrBuilder
    public FitnessProtoV2$SettingsEnableData getHealthWeekReport() {
        FitnessProtoV2$SettingsEnableData fitnessProtoV2$SettingsEnableData = this.healthWeekReport_;
        return fitnessProtoV2$SettingsEnableData == null ? FitnessProtoV2$SettingsEnableData.getDefaultInstance() : fitnessProtoV2$SettingsEnableData;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ActivityNotificationSettingsDataOrBuilder
    public boolean hasActivityGoalComplete() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ActivityNotificationSettingsDataOrBuilder
    public boolean hasHealthDailyReport() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$ActivityNotificationSettingsDataOrBuilder
    public boolean hasHealthWeekReport() {
        return (this.bitField0_ & 4) != 0;
    }

    public static Builder newBuilder(FitnessProtoV2$ActivityNotificationSettingsData fitnessProtoV2$ActivityNotificationSettingsData) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProtoV2$ActivityNotificationSettingsData);
    }

    public static FitnessProtoV2$ActivityNotificationSettingsData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProtoV2$ActivityNotificationSettingsData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProtoV2$ActivityNotificationSettingsData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$ActivityNotificationSettingsData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProtoV2$ActivityNotificationSettingsData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$ActivityNotificationSettingsData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FitnessProtoV2$ActivityNotificationSettingsData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$ActivityNotificationSettingsData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProtoV2$ActivityNotificationSettingsData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$ActivityNotificationSettingsData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProtoV2$ActivityNotificationSettingsData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$ActivityNotificationSettingsData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProtoV2$ActivityNotificationSettingsData parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProtoV2$ActivityNotificationSettingsData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProtoV2$ActivityNotificationSettingsData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProtoV2$ActivityNotificationSettingsData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProtoV2$ActivityNotificationSettingsData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProtoV2$ActivityNotificationSettingsData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProtoV2$ActivityNotificationSettingsData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProtoV2$ActivityNotificationSettingsData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
