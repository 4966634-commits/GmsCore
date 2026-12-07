package com.heytap.health.protocol.fitness;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SettingsEnableData;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SettingsEnableRecordTypeData;
import com.oplus.aiunit.vision.iv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class FitnessProtoV2$SportsAutoRecognizeSettingsData extends GeneratedMessageLite<FitnessProtoV2$SportsAutoRecognizeSettingsData, Builder> implements FitnessProtoV2$SportsAutoRecognizeSettingsDataOrBuilder {
    private static final FitnessProtoV2$SportsAutoRecognizeSettingsData DEFAULT_INSTANCE;
    public static final int ELLIPTICAL_FIELD_NUMBER = 5;
    private static volatile Parser<FitnessProtoV2$SportsAutoRecognizeSettingsData> PARSER = null;
    public static final int RIDE_FIELD_NUMBER = 6;
    public static final int ROWING_FIELD_NUMBER = 4;
    public static final int RUN_FIELD_NUMBER = 2;
    public static final int SPORTSRECOGNIZESWITCH_FIELD_NUMBER = 1;
    public static final int SWIM_FIELD_NUMBER = 7;
    public static final int WALK_FIELD_NUMBER = 3;
    private int bitField0_;
    private FitnessProtoV2$SettingsEnableRecordTypeData elliptical_;
    private FitnessProtoV2$SettingsEnableRecordTypeData ride_;
    private FitnessProtoV2$SettingsEnableRecordTypeData rowing_;
    private FitnessProtoV2$SettingsEnableRecordTypeData run_;
    private FitnessProtoV2$SettingsEnableData sportsRecognizeSwitch_;
    private FitnessProtoV2$SettingsEnableRecordTypeData swim_;
    private FitnessProtoV2$SettingsEnableRecordTypeData walk_;

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProtoV2$SportsAutoRecognizeSettingsData, Builder> implements FitnessProtoV2$SportsAutoRecognizeSettingsDataOrBuilder {
        public Builder clearElliptical() {
            copyOnWrite();
            ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).clearElliptical();
            return this;
        }

        public Builder clearRide() {
            copyOnWrite();
            ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).clearRide();
            return this;
        }

        public Builder clearRowing() {
            copyOnWrite();
            ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).clearRowing();
            return this;
        }

        public Builder clearRun() {
            copyOnWrite();
            ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).clearRun();
            return this;
        }

        public Builder clearSportsRecognizeSwitch() {
            copyOnWrite();
            ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).clearSportsRecognizeSwitch();
            return this;
        }

        public Builder clearSwim() {
            copyOnWrite();
            ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).clearSwim();
            return this;
        }

        public Builder clearWalk() {
            copyOnWrite();
            ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).clearWalk();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportsAutoRecognizeSettingsDataOrBuilder
        public FitnessProtoV2$SettingsEnableRecordTypeData getElliptical() {
            return ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).getElliptical();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportsAutoRecognizeSettingsDataOrBuilder
        public FitnessProtoV2$SettingsEnableRecordTypeData getRide() {
            return ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).getRide();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportsAutoRecognizeSettingsDataOrBuilder
        public FitnessProtoV2$SettingsEnableRecordTypeData getRowing() {
            return ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).getRowing();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportsAutoRecognizeSettingsDataOrBuilder
        public FitnessProtoV2$SettingsEnableRecordTypeData getRun() {
            return ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).getRun();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportsAutoRecognizeSettingsDataOrBuilder
        public FitnessProtoV2$SettingsEnableData getSportsRecognizeSwitch() {
            return ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).getSportsRecognizeSwitch();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportsAutoRecognizeSettingsDataOrBuilder
        public FitnessProtoV2$SettingsEnableRecordTypeData getSwim() {
            return ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).getSwim();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportsAutoRecognizeSettingsDataOrBuilder
        public FitnessProtoV2$SettingsEnableRecordTypeData getWalk() {
            return ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).getWalk();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportsAutoRecognizeSettingsDataOrBuilder
        public boolean hasElliptical() {
            return ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).hasElliptical();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportsAutoRecognizeSettingsDataOrBuilder
        public boolean hasRide() {
            return ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).hasRide();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportsAutoRecognizeSettingsDataOrBuilder
        public boolean hasRowing() {
            return ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).hasRowing();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportsAutoRecognizeSettingsDataOrBuilder
        public boolean hasRun() {
            return ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).hasRun();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportsAutoRecognizeSettingsDataOrBuilder
        public boolean hasSportsRecognizeSwitch() {
            return ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).hasSportsRecognizeSwitch();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportsAutoRecognizeSettingsDataOrBuilder
        public boolean hasSwim() {
            return ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).hasSwim();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportsAutoRecognizeSettingsDataOrBuilder
        public boolean hasWalk() {
            return ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).hasWalk();
        }

        public Builder mergeElliptical(FitnessProtoV2$SettingsEnableRecordTypeData fitnessProtoV2$SettingsEnableRecordTypeData) {
            copyOnWrite();
            ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).mergeElliptical(fitnessProtoV2$SettingsEnableRecordTypeData);
            return this;
        }

        public Builder mergeRide(FitnessProtoV2$SettingsEnableRecordTypeData fitnessProtoV2$SettingsEnableRecordTypeData) {
            copyOnWrite();
            ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).mergeRide(fitnessProtoV2$SettingsEnableRecordTypeData);
            return this;
        }

        public Builder mergeRowing(FitnessProtoV2$SettingsEnableRecordTypeData fitnessProtoV2$SettingsEnableRecordTypeData) {
            copyOnWrite();
            ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).mergeRowing(fitnessProtoV2$SettingsEnableRecordTypeData);
            return this;
        }

        public Builder mergeRun(FitnessProtoV2$SettingsEnableRecordTypeData fitnessProtoV2$SettingsEnableRecordTypeData) {
            copyOnWrite();
            ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).mergeRun(fitnessProtoV2$SettingsEnableRecordTypeData);
            return this;
        }

        public Builder mergeSportsRecognizeSwitch(FitnessProtoV2$SettingsEnableData fitnessProtoV2$SettingsEnableData) {
            copyOnWrite();
            ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).mergeSportsRecognizeSwitch(fitnessProtoV2$SettingsEnableData);
            return this;
        }

        public Builder mergeSwim(FitnessProtoV2$SettingsEnableRecordTypeData fitnessProtoV2$SettingsEnableRecordTypeData) {
            copyOnWrite();
            ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).mergeSwim(fitnessProtoV2$SettingsEnableRecordTypeData);
            return this;
        }

        public Builder mergeWalk(FitnessProtoV2$SettingsEnableRecordTypeData fitnessProtoV2$SettingsEnableRecordTypeData) {
            copyOnWrite();
            ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).mergeWalk(fitnessProtoV2$SettingsEnableRecordTypeData);
            return this;
        }

        public Builder setElliptical(FitnessProtoV2$SettingsEnableRecordTypeData fitnessProtoV2$SettingsEnableRecordTypeData) {
            copyOnWrite();
            ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).setElliptical(fitnessProtoV2$SettingsEnableRecordTypeData);
            return this;
        }

        public Builder setRide(FitnessProtoV2$SettingsEnableRecordTypeData fitnessProtoV2$SettingsEnableRecordTypeData) {
            copyOnWrite();
            ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).setRide(fitnessProtoV2$SettingsEnableRecordTypeData);
            return this;
        }

        public Builder setRowing(FitnessProtoV2$SettingsEnableRecordTypeData fitnessProtoV2$SettingsEnableRecordTypeData) {
            copyOnWrite();
            ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).setRowing(fitnessProtoV2$SettingsEnableRecordTypeData);
            return this;
        }

        public Builder setRun(FitnessProtoV2$SettingsEnableRecordTypeData fitnessProtoV2$SettingsEnableRecordTypeData) {
            copyOnWrite();
            ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).setRun(fitnessProtoV2$SettingsEnableRecordTypeData);
            return this;
        }

        public Builder setSportsRecognizeSwitch(FitnessProtoV2$SettingsEnableData fitnessProtoV2$SettingsEnableData) {
            copyOnWrite();
            ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).setSportsRecognizeSwitch(fitnessProtoV2$SettingsEnableData);
            return this;
        }

        public Builder setSwim(FitnessProtoV2$SettingsEnableRecordTypeData fitnessProtoV2$SettingsEnableRecordTypeData) {
            copyOnWrite();
            ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).setSwim(fitnessProtoV2$SettingsEnableRecordTypeData);
            return this;
        }

        public Builder setWalk(FitnessProtoV2$SettingsEnableRecordTypeData fitnessProtoV2$SettingsEnableRecordTypeData) {
            copyOnWrite();
            ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).setWalk(fitnessProtoV2$SettingsEnableRecordTypeData);
            return this;
        }

        private Builder() {
            super(FitnessProtoV2$SportsAutoRecognizeSettingsData.DEFAULT_INSTANCE);
        }

        public Builder setElliptical(FitnessProtoV2$SettingsEnableRecordTypeData.Builder builder) {
            copyOnWrite();
            ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).setElliptical(builder.build());
            return this;
        }

        public Builder setRide(FitnessProtoV2$SettingsEnableRecordTypeData.Builder builder) {
            copyOnWrite();
            ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).setRide(builder.build());
            return this;
        }

        public Builder setRowing(FitnessProtoV2$SettingsEnableRecordTypeData.Builder builder) {
            copyOnWrite();
            ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).setRowing(builder.build());
            return this;
        }

        public Builder setRun(FitnessProtoV2$SettingsEnableRecordTypeData.Builder builder) {
            copyOnWrite();
            ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).setRun(builder.build());
            return this;
        }

        public Builder setSportsRecognizeSwitch(FitnessProtoV2$SettingsEnableData.Builder builder) {
            copyOnWrite();
            ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).setSportsRecognizeSwitch(builder.build());
            return this;
        }

        public Builder setSwim(FitnessProtoV2$SettingsEnableRecordTypeData.Builder builder) {
            copyOnWrite();
            ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).setSwim(builder.build());
            return this;
        }

        public Builder setWalk(FitnessProtoV2$SettingsEnableRecordTypeData.Builder builder) {
            copyOnWrite();
            ((FitnessProtoV2$SportsAutoRecognizeSettingsData) this.instance).setWalk(builder.build());
            return this;
        }
    }

    static {
        FitnessProtoV2$SportsAutoRecognizeSettingsData fitnessProtoV2$SportsAutoRecognizeSettingsData = new FitnessProtoV2$SportsAutoRecognizeSettingsData();
        DEFAULT_INSTANCE = fitnessProtoV2$SportsAutoRecognizeSettingsData;
        GeneratedMessageLite.registerDefaultInstance(FitnessProtoV2$SportsAutoRecognizeSettingsData.class, fitnessProtoV2$SportsAutoRecognizeSettingsData);
    }

    private FitnessProtoV2$SportsAutoRecognizeSettingsData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearElliptical() {
        this.elliptical_ = null;
        this.bitField0_ &= -17;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRide() {
        this.ride_ = null;
        this.bitField0_ &= -33;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRowing() {
        this.rowing_ = null;
        this.bitField0_ &= -9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRun() {
        this.run_ = null;
        this.bitField0_ &= -3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSportsRecognizeSwitch() {
        this.sportsRecognizeSwitch_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSwim() {
        this.swim_ = null;
        this.bitField0_ &= -65;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearWalk() {
        this.walk_ = null;
        this.bitField0_ &= -5;
    }

    public static FitnessProtoV2$SportsAutoRecognizeSettingsData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeElliptical(FitnessProtoV2$SettingsEnableRecordTypeData fitnessProtoV2$SettingsEnableRecordTypeData) {
        fitnessProtoV2$SettingsEnableRecordTypeData.getClass();
        FitnessProtoV2$SettingsEnableRecordTypeData fitnessProtoV2$SettingsEnableRecordTypeData2 = this.elliptical_;
        if (fitnessProtoV2$SettingsEnableRecordTypeData2 == null || fitnessProtoV2$SettingsEnableRecordTypeData2 == FitnessProtoV2$SettingsEnableRecordTypeData.getDefaultInstance()) {
            this.elliptical_ = fitnessProtoV2$SettingsEnableRecordTypeData;
        } else {
            this.elliptical_ = FitnessProtoV2$SettingsEnableRecordTypeData.newBuilder(this.elliptical_).mergeFrom((FitnessProtoV2$SettingsEnableRecordTypeData.Builder) fitnessProtoV2$SettingsEnableRecordTypeData).buildPartial();
        }
        this.bitField0_ |= 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeRide(FitnessProtoV2$SettingsEnableRecordTypeData fitnessProtoV2$SettingsEnableRecordTypeData) {
        fitnessProtoV2$SettingsEnableRecordTypeData.getClass();
        FitnessProtoV2$SettingsEnableRecordTypeData fitnessProtoV2$SettingsEnableRecordTypeData2 = this.ride_;
        if (fitnessProtoV2$SettingsEnableRecordTypeData2 == null || fitnessProtoV2$SettingsEnableRecordTypeData2 == FitnessProtoV2$SettingsEnableRecordTypeData.getDefaultInstance()) {
            this.ride_ = fitnessProtoV2$SettingsEnableRecordTypeData;
        } else {
            this.ride_ = FitnessProtoV2$SettingsEnableRecordTypeData.newBuilder(this.ride_).mergeFrom((FitnessProtoV2$SettingsEnableRecordTypeData.Builder) fitnessProtoV2$SettingsEnableRecordTypeData).buildPartial();
        }
        this.bitField0_ |= 32;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeRowing(FitnessProtoV2$SettingsEnableRecordTypeData fitnessProtoV2$SettingsEnableRecordTypeData) {
        fitnessProtoV2$SettingsEnableRecordTypeData.getClass();
        FitnessProtoV2$SettingsEnableRecordTypeData fitnessProtoV2$SettingsEnableRecordTypeData2 = this.rowing_;
        if (fitnessProtoV2$SettingsEnableRecordTypeData2 == null || fitnessProtoV2$SettingsEnableRecordTypeData2 == FitnessProtoV2$SettingsEnableRecordTypeData.getDefaultInstance()) {
            this.rowing_ = fitnessProtoV2$SettingsEnableRecordTypeData;
        } else {
            this.rowing_ = FitnessProtoV2$SettingsEnableRecordTypeData.newBuilder(this.rowing_).mergeFrom((FitnessProtoV2$SettingsEnableRecordTypeData.Builder) fitnessProtoV2$SettingsEnableRecordTypeData).buildPartial();
        }
        this.bitField0_ |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeRun(FitnessProtoV2$SettingsEnableRecordTypeData fitnessProtoV2$SettingsEnableRecordTypeData) {
        fitnessProtoV2$SettingsEnableRecordTypeData.getClass();
        FitnessProtoV2$SettingsEnableRecordTypeData fitnessProtoV2$SettingsEnableRecordTypeData2 = this.run_;
        if (fitnessProtoV2$SettingsEnableRecordTypeData2 == null || fitnessProtoV2$SettingsEnableRecordTypeData2 == FitnessProtoV2$SettingsEnableRecordTypeData.getDefaultInstance()) {
            this.run_ = fitnessProtoV2$SettingsEnableRecordTypeData;
        } else {
            this.run_ = FitnessProtoV2$SettingsEnableRecordTypeData.newBuilder(this.run_).mergeFrom((FitnessProtoV2$SettingsEnableRecordTypeData.Builder) fitnessProtoV2$SettingsEnableRecordTypeData).buildPartial();
        }
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeSportsRecognizeSwitch(FitnessProtoV2$SettingsEnableData fitnessProtoV2$SettingsEnableData) {
        fitnessProtoV2$SettingsEnableData.getClass();
        FitnessProtoV2$SettingsEnableData fitnessProtoV2$SettingsEnableData2 = this.sportsRecognizeSwitch_;
        if (fitnessProtoV2$SettingsEnableData2 == null || fitnessProtoV2$SettingsEnableData2 == FitnessProtoV2$SettingsEnableData.getDefaultInstance()) {
            this.sportsRecognizeSwitch_ = fitnessProtoV2$SettingsEnableData;
        } else {
            this.sportsRecognizeSwitch_ = FitnessProtoV2$SettingsEnableData.newBuilder(this.sportsRecognizeSwitch_).mergeFrom((FitnessProtoV2$SettingsEnableData.Builder) fitnessProtoV2$SettingsEnableData).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeSwim(FitnessProtoV2$SettingsEnableRecordTypeData fitnessProtoV2$SettingsEnableRecordTypeData) {
        fitnessProtoV2$SettingsEnableRecordTypeData.getClass();
        FitnessProtoV2$SettingsEnableRecordTypeData fitnessProtoV2$SettingsEnableRecordTypeData2 = this.swim_;
        if (fitnessProtoV2$SettingsEnableRecordTypeData2 == null || fitnessProtoV2$SettingsEnableRecordTypeData2 == FitnessProtoV2$SettingsEnableRecordTypeData.getDefaultInstance()) {
            this.swim_ = fitnessProtoV2$SettingsEnableRecordTypeData;
        } else {
            this.swim_ = FitnessProtoV2$SettingsEnableRecordTypeData.newBuilder(this.swim_).mergeFrom((FitnessProtoV2$SettingsEnableRecordTypeData.Builder) fitnessProtoV2$SettingsEnableRecordTypeData).buildPartial();
        }
        this.bitField0_ |= 64;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeWalk(FitnessProtoV2$SettingsEnableRecordTypeData fitnessProtoV2$SettingsEnableRecordTypeData) {
        fitnessProtoV2$SettingsEnableRecordTypeData.getClass();
        FitnessProtoV2$SettingsEnableRecordTypeData fitnessProtoV2$SettingsEnableRecordTypeData2 = this.walk_;
        if (fitnessProtoV2$SettingsEnableRecordTypeData2 == null || fitnessProtoV2$SettingsEnableRecordTypeData2 == FitnessProtoV2$SettingsEnableRecordTypeData.getDefaultInstance()) {
            this.walk_ = fitnessProtoV2$SettingsEnableRecordTypeData;
        } else {
            this.walk_ = FitnessProtoV2$SettingsEnableRecordTypeData.newBuilder(this.walk_).mergeFrom((FitnessProtoV2$SettingsEnableRecordTypeData.Builder) fitnessProtoV2$SettingsEnableRecordTypeData).buildPartial();
        }
        this.bitField0_ |= 4;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProtoV2$SportsAutoRecognizeSettingsData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProtoV2$SportsAutoRecognizeSettingsData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProtoV2$SportsAutoRecognizeSettingsData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$SportsAutoRecognizeSettingsData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProtoV2$SportsAutoRecognizeSettingsData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setElliptical(FitnessProtoV2$SettingsEnableRecordTypeData fitnessProtoV2$SettingsEnableRecordTypeData) {
        fitnessProtoV2$SettingsEnableRecordTypeData.getClass();
        this.elliptical_ = fitnessProtoV2$SettingsEnableRecordTypeData;
        this.bitField0_ |= 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRide(FitnessProtoV2$SettingsEnableRecordTypeData fitnessProtoV2$SettingsEnableRecordTypeData) {
        fitnessProtoV2$SettingsEnableRecordTypeData.getClass();
        this.ride_ = fitnessProtoV2$SettingsEnableRecordTypeData;
        this.bitField0_ |= 32;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRowing(FitnessProtoV2$SettingsEnableRecordTypeData fitnessProtoV2$SettingsEnableRecordTypeData) {
        fitnessProtoV2$SettingsEnableRecordTypeData.getClass();
        this.rowing_ = fitnessProtoV2$SettingsEnableRecordTypeData;
        this.bitField0_ |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRun(FitnessProtoV2$SettingsEnableRecordTypeData fitnessProtoV2$SettingsEnableRecordTypeData) {
        fitnessProtoV2$SettingsEnableRecordTypeData.getClass();
        this.run_ = fitnessProtoV2$SettingsEnableRecordTypeData;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSportsRecognizeSwitch(FitnessProtoV2$SettingsEnableData fitnessProtoV2$SettingsEnableData) {
        fitnessProtoV2$SettingsEnableData.getClass();
        this.sportsRecognizeSwitch_ = fitnessProtoV2$SettingsEnableData;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSwim(FitnessProtoV2$SettingsEnableRecordTypeData fitnessProtoV2$SettingsEnableRecordTypeData) {
        fitnessProtoV2$SettingsEnableRecordTypeData.getClass();
        this.swim_ = fitnessProtoV2$SettingsEnableRecordTypeData;
        this.bitField0_ |= 64;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWalk(FitnessProtoV2$SettingsEnableRecordTypeData fitnessProtoV2$SettingsEnableRecordTypeData) {
        fitnessProtoV2$SettingsEnableRecordTypeData.getClass();
        this.walk_ = fitnessProtoV2$SettingsEnableRecordTypeData;
        this.bitField0_ |= 4;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = iv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProtoV2$SportsAutoRecognizeSettingsData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007ဉ\u0006", new Object[]{"bitField0_", "sportsRecognizeSwitch_", "run_", "walk_", "rowing_", "elliptical_", "ride_", "swim_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProtoV2$SportsAutoRecognizeSettingsData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProtoV2$SportsAutoRecognizeSettingsData.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportsAutoRecognizeSettingsDataOrBuilder
    public FitnessProtoV2$SettingsEnableRecordTypeData getElliptical() {
        FitnessProtoV2$SettingsEnableRecordTypeData fitnessProtoV2$SettingsEnableRecordTypeData = this.elliptical_;
        return fitnessProtoV2$SettingsEnableRecordTypeData == null ? FitnessProtoV2$SettingsEnableRecordTypeData.getDefaultInstance() : fitnessProtoV2$SettingsEnableRecordTypeData;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportsAutoRecognizeSettingsDataOrBuilder
    public FitnessProtoV2$SettingsEnableRecordTypeData getRide() {
        FitnessProtoV2$SettingsEnableRecordTypeData fitnessProtoV2$SettingsEnableRecordTypeData = this.ride_;
        return fitnessProtoV2$SettingsEnableRecordTypeData == null ? FitnessProtoV2$SettingsEnableRecordTypeData.getDefaultInstance() : fitnessProtoV2$SettingsEnableRecordTypeData;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportsAutoRecognizeSettingsDataOrBuilder
    public FitnessProtoV2$SettingsEnableRecordTypeData getRowing() {
        FitnessProtoV2$SettingsEnableRecordTypeData fitnessProtoV2$SettingsEnableRecordTypeData = this.rowing_;
        return fitnessProtoV2$SettingsEnableRecordTypeData == null ? FitnessProtoV2$SettingsEnableRecordTypeData.getDefaultInstance() : fitnessProtoV2$SettingsEnableRecordTypeData;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportsAutoRecognizeSettingsDataOrBuilder
    public FitnessProtoV2$SettingsEnableRecordTypeData getRun() {
        FitnessProtoV2$SettingsEnableRecordTypeData fitnessProtoV2$SettingsEnableRecordTypeData = this.run_;
        return fitnessProtoV2$SettingsEnableRecordTypeData == null ? FitnessProtoV2$SettingsEnableRecordTypeData.getDefaultInstance() : fitnessProtoV2$SettingsEnableRecordTypeData;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportsAutoRecognizeSettingsDataOrBuilder
    public FitnessProtoV2$SettingsEnableData getSportsRecognizeSwitch() {
        FitnessProtoV2$SettingsEnableData fitnessProtoV2$SettingsEnableData = this.sportsRecognizeSwitch_;
        return fitnessProtoV2$SettingsEnableData == null ? FitnessProtoV2$SettingsEnableData.getDefaultInstance() : fitnessProtoV2$SettingsEnableData;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportsAutoRecognizeSettingsDataOrBuilder
    public FitnessProtoV2$SettingsEnableRecordTypeData getSwim() {
        FitnessProtoV2$SettingsEnableRecordTypeData fitnessProtoV2$SettingsEnableRecordTypeData = this.swim_;
        return fitnessProtoV2$SettingsEnableRecordTypeData == null ? FitnessProtoV2$SettingsEnableRecordTypeData.getDefaultInstance() : fitnessProtoV2$SettingsEnableRecordTypeData;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportsAutoRecognizeSettingsDataOrBuilder
    public FitnessProtoV2$SettingsEnableRecordTypeData getWalk() {
        FitnessProtoV2$SettingsEnableRecordTypeData fitnessProtoV2$SettingsEnableRecordTypeData = this.walk_;
        return fitnessProtoV2$SettingsEnableRecordTypeData == null ? FitnessProtoV2$SettingsEnableRecordTypeData.getDefaultInstance() : fitnessProtoV2$SettingsEnableRecordTypeData;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportsAutoRecognizeSettingsDataOrBuilder
    public boolean hasElliptical() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportsAutoRecognizeSettingsDataOrBuilder
    public boolean hasRide() {
        return (this.bitField0_ & 32) != 0;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportsAutoRecognizeSettingsDataOrBuilder
    public boolean hasRowing() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportsAutoRecognizeSettingsDataOrBuilder
    public boolean hasRun() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportsAutoRecognizeSettingsDataOrBuilder
    public boolean hasSportsRecognizeSwitch() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportsAutoRecognizeSettingsDataOrBuilder
    public boolean hasSwim() {
        return (this.bitField0_ & 64) != 0;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProtoV2$SportsAutoRecognizeSettingsDataOrBuilder
    public boolean hasWalk() {
        return (this.bitField0_ & 4) != 0;
    }

    public static Builder newBuilder(FitnessProtoV2$SportsAutoRecognizeSettingsData fitnessProtoV2$SportsAutoRecognizeSettingsData) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProtoV2$SportsAutoRecognizeSettingsData);
    }

    public static FitnessProtoV2$SportsAutoRecognizeSettingsData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProtoV2$SportsAutoRecognizeSettingsData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProtoV2$SportsAutoRecognizeSettingsData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$SportsAutoRecognizeSettingsData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProtoV2$SportsAutoRecognizeSettingsData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$SportsAutoRecognizeSettingsData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FitnessProtoV2$SportsAutoRecognizeSettingsData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$SportsAutoRecognizeSettingsData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProtoV2$SportsAutoRecognizeSettingsData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$SportsAutoRecognizeSettingsData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProtoV2$SportsAutoRecognizeSettingsData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProtoV2$SportsAutoRecognizeSettingsData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProtoV2$SportsAutoRecognizeSettingsData parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProtoV2$SportsAutoRecognizeSettingsData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProtoV2$SportsAutoRecognizeSettingsData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProtoV2$SportsAutoRecognizeSettingsData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProtoV2$SportsAutoRecognizeSettingsData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProtoV2$SportsAutoRecognizeSettingsData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProtoV2$SportsAutoRecognizeSettingsData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProtoV2$SportsAutoRecognizeSettingsData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
