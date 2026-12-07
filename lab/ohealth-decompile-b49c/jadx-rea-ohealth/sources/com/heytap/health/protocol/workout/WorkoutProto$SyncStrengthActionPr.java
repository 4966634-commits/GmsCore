package com.heytap.health.protocol.workout;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.workout.WorkoutProto$StrengthActionPrData;
import com.oplus.aiunit.vision.uvp;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class WorkoutProto$SyncStrengthActionPr extends GeneratedMessageLite<WorkoutProto$SyncStrengthActionPr, Builder> implements WorkoutProto$SyncStrengthActionPrOrBuilder {
    public static final int ACTION_FIELD_NUMBER = 3;
    private static final WorkoutProto$SyncStrengthActionPr DEFAULT_INSTANCE;
    private static volatile Parser<WorkoutProto$SyncStrengthActionPr> PARSER = null;
    public static final int PROTOCOL_VERSION_FIELD_NUMBER = 1;
    public static final int PR_DATA_FIELD_NUMBER = 4;
    public static final int RESULT_CODE_FIELD_NUMBER = 5;
    public static final int UPDATED_AT_FIELD_NUMBER = 2;
    private int action_;
    private int bitField0_;
    private WorkoutProto$StrengthActionPrData prData_;
    private int protocolVersion_;
    private int resultCode_;
    private int updatedAt_;

    public static final class Builder extends GeneratedMessageLite.Builder<WorkoutProto$SyncStrengthActionPr, Builder> implements WorkoutProto$SyncStrengthActionPrOrBuilder {
        public Builder clearAction() {
            copyOnWrite();
            ((WorkoutProto$SyncStrengthActionPr) this.instance).clearAction();
            return this;
        }

        public Builder clearPrData() {
            copyOnWrite();
            ((WorkoutProto$SyncStrengthActionPr) this.instance).clearPrData();
            return this;
        }

        public Builder clearProtocolVersion() {
            copyOnWrite();
            ((WorkoutProto$SyncStrengthActionPr) this.instance).clearProtocolVersion();
            return this;
        }

        public Builder clearResultCode() {
            copyOnWrite();
            ((WorkoutProto$SyncStrengthActionPr) this.instance).clearResultCode();
            return this;
        }

        public Builder clearUpdatedAt() {
            copyOnWrite();
            ((WorkoutProto$SyncStrengthActionPr) this.instance).clearUpdatedAt();
            return this;
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$SyncStrengthActionPrOrBuilder
        public WorkoutProto$StrengthPrSyncAction getAction() {
            return ((WorkoutProto$SyncStrengthActionPr) this.instance).getAction();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$SyncStrengthActionPrOrBuilder
        public int getActionValue() {
            return ((WorkoutProto$SyncStrengthActionPr) this.instance).getActionValue();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$SyncStrengthActionPrOrBuilder
        public WorkoutProto$StrengthActionPrData getPrData() {
            return ((WorkoutProto$SyncStrengthActionPr) this.instance).getPrData();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$SyncStrengthActionPrOrBuilder
        public int getProtocolVersion() {
            return ((WorkoutProto$SyncStrengthActionPr) this.instance).getProtocolVersion();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$SyncStrengthActionPrOrBuilder
        public int getResultCode() {
            return ((WorkoutProto$SyncStrengthActionPr) this.instance).getResultCode();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$SyncStrengthActionPrOrBuilder
        public int getUpdatedAt() {
            return ((WorkoutProto$SyncStrengthActionPr) this.instance).getUpdatedAt();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$SyncStrengthActionPrOrBuilder
        public boolean hasPrData() {
            return ((WorkoutProto$SyncStrengthActionPr) this.instance).hasPrData();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$SyncStrengthActionPrOrBuilder
        public boolean hasResultCode() {
            return ((WorkoutProto$SyncStrengthActionPr) this.instance).hasResultCode();
        }

        public Builder mergePrData(WorkoutProto$StrengthActionPrData workoutProto$StrengthActionPrData) {
            copyOnWrite();
            ((WorkoutProto$SyncStrengthActionPr) this.instance).mergePrData(workoutProto$StrengthActionPrData);
            return this;
        }

        public Builder setAction(WorkoutProto$StrengthPrSyncAction workoutProto$StrengthPrSyncAction) {
            copyOnWrite();
            ((WorkoutProto$SyncStrengthActionPr) this.instance).setAction(workoutProto$StrengthPrSyncAction);
            return this;
        }

        public Builder setActionValue(int i) {
            copyOnWrite();
            ((WorkoutProto$SyncStrengthActionPr) this.instance).setActionValue(i);
            return this;
        }

        public Builder setPrData(WorkoutProto$StrengthActionPrData workoutProto$StrengthActionPrData) {
            copyOnWrite();
            ((WorkoutProto$SyncStrengthActionPr) this.instance).setPrData(workoutProto$StrengthActionPrData);
            return this;
        }

        public Builder setProtocolVersion(int i) {
            copyOnWrite();
            ((WorkoutProto$SyncStrengthActionPr) this.instance).setProtocolVersion(i);
            return this;
        }

        public Builder setResultCode(int i) {
            copyOnWrite();
            ((WorkoutProto$SyncStrengthActionPr) this.instance).setResultCode(i);
            return this;
        }

        public Builder setUpdatedAt(int i) {
            copyOnWrite();
            ((WorkoutProto$SyncStrengthActionPr) this.instance).setUpdatedAt(i);
            return this;
        }

        private Builder() {
            super(WorkoutProto$SyncStrengthActionPr.DEFAULT_INSTANCE);
        }

        public Builder setPrData(WorkoutProto$StrengthActionPrData.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$SyncStrengthActionPr) this.instance).setPrData(builder.build());
            return this;
        }
    }

    static {
        WorkoutProto$SyncStrengthActionPr workoutProto$SyncStrengthActionPr = new WorkoutProto$SyncStrengthActionPr();
        DEFAULT_INSTANCE = workoutProto$SyncStrengthActionPr;
        GeneratedMessageLite.registerDefaultInstance(WorkoutProto$SyncStrengthActionPr.class, workoutProto$SyncStrengthActionPr);
    }

    private WorkoutProto$SyncStrengthActionPr() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAction() {
        this.action_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPrData() {
        this.prData_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearProtocolVersion() {
        this.protocolVersion_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResultCode() {
        this.bitField0_ &= -3;
        this.resultCode_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUpdatedAt() {
        this.updatedAt_ = 0;
    }

    public static WorkoutProto$SyncStrengthActionPr getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergePrData(WorkoutProto$StrengthActionPrData workoutProto$StrengthActionPrData) {
        workoutProto$StrengthActionPrData.getClass();
        WorkoutProto$StrengthActionPrData workoutProto$StrengthActionPrData2 = this.prData_;
        if (workoutProto$StrengthActionPrData2 == null || workoutProto$StrengthActionPrData2 == WorkoutProto$StrengthActionPrData.getDefaultInstance()) {
            this.prData_ = workoutProto$StrengthActionPrData;
        } else {
            this.prData_ = WorkoutProto$StrengthActionPrData.newBuilder(this.prData_).mergeFrom((WorkoutProto$StrengthActionPrData.Builder) workoutProto$StrengthActionPrData).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WorkoutProto$SyncStrengthActionPr parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$SyncStrengthActionPr) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$SyncStrengthActionPr parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WorkoutProto$SyncStrengthActionPr) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WorkoutProto$SyncStrengthActionPr> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAction(WorkoutProto$StrengthPrSyncAction workoutProto$StrengthPrSyncAction) {
        this.action_ = workoutProto$StrengthPrSyncAction.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setActionValue(int i) {
        this.action_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPrData(WorkoutProto$StrengthActionPrData workoutProto$StrengthActionPrData) {
        workoutProto$StrengthActionPrData.getClass();
        this.prData_ = workoutProto$StrengthActionPrData;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProtocolVersion(int i) {
        this.protocolVersion_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResultCode(int i) {
        this.bitField0_ |= 2;
        this.resultCode_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUpdatedAt(int i) {
        this.updatedAt_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = uvp.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WorkoutProto$SyncStrengthActionPr();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001\u000b\u0002\u000b\u0003\f\u0004ဉ\u0000\u0005ဋ\u0001", new Object[]{"bitField0_", "protocolVersion_", "updatedAt_", "action_", "prData_", "resultCode_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WorkoutProto$SyncStrengthActionPr> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WorkoutProto$SyncStrengthActionPr.class) {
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

    @Override // com.heytap.health.protocol.workout.WorkoutProto$SyncStrengthActionPrOrBuilder
    public WorkoutProto$StrengthPrSyncAction getAction() {
        WorkoutProto$StrengthPrSyncAction workoutProto$StrengthPrSyncActionForNumber = WorkoutProto$StrengthPrSyncAction.forNumber(this.action_);
        return workoutProto$StrengthPrSyncActionForNumber == null ? WorkoutProto$StrengthPrSyncAction.UNRECOGNIZED : workoutProto$StrengthPrSyncActionForNumber;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$SyncStrengthActionPrOrBuilder
    public int getActionValue() {
        return this.action_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$SyncStrengthActionPrOrBuilder
    public WorkoutProto$StrengthActionPrData getPrData() {
        WorkoutProto$StrengthActionPrData workoutProto$StrengthActionPrData = this.prData_;
        return workoutProto$StrengthActionPrData == null ? WorkoutProto$StrengthActionPrData.getDefaultInstance() : workoutProto$StrengthActionPrData;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$SyncStrengthActionPrOrBuilder
    public int getProtocolVersion() {
        return this.protocolVersion_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$SyncStrengthActionPrOrBuilder
    public int getResultCode() {
        return this.resultCode_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$SyncStrengthActionPrOrBuilder
    public int getUpdatedAt() {
        return this.updatedAt_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$SyncStrengthActionPrOrBuilder
    public boolean hasPrData() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$SyncStrengthActionPrOrBuilder
    public boolean hasResultCode() {
        return (this.bitField0_ & 2) != 0;
    }

    public static Builder newBuilder(WorkoutProto$SyncStrengthActionPr workoutProto$SyncStrengthActionPr) {
        return DEFAULT_INSTANCE.createBuilder(workoutProto$SyncStrengthActionPr);
    }

    public static WorkoutProto$SyncStrengthActionPr parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$SyncStrengthActionPr) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$SyncStrengthActionPr parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$SyncStrengthActionPr) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WorkoutProto$SyncStrengthActionPr parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WorkoutProto$SyncStrengthActionPr) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WorkoutProto$SyncStrengthActionPr parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$SyncStrengthActionPr) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WorkoutProto$SyncStrengthActionPr parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WorkoutProto$SyncStrengthActionPr) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WorkoutProto$SyncStrengthActionPr parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$SyncStrengthActionPr) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WorkoutProto$SyncStrengthActionPr parseFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$SyncStrengthActionPr) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$SyncStrengthActionPr parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$SyncStrengthActionPr) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$SyncStrengthActionPr parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WorkoutProto$SyncStrengthActionPr) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WorkoutProto$SyncStrengthActionPr parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$SyncStrengthActionPr) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
