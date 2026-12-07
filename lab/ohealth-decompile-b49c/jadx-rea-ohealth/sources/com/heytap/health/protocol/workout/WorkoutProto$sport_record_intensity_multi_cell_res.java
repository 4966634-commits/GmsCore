package com.heytap.health.protocol.workout;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.workout.WorkoutProto$sport_record_intensity_multi_cell;
import com.oplus.aiunit.vision.uvp;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class WorkoutProto$sport_record_intensity_multi_cell_res extends GeneratedMessageLite<WorkoutProto$sport_record_intensity_multi_cell_res, Builder> implements WorkoutProto$sport_record_intensity_multi_cell_resOrBuilder {
    public static final int DATA_FIELD_NUMBER = 2;
    private static final WorkoutProto$sport_record_intensity_multi_cell_res DEFAULT_INSTANCE;
    private static volatile Parser<WorkoutProto$sport_record_intensity_multi_cell_res> PARSER = null;
    public static final int RES_CODE_FIELD_NUMBER = 1;
    private int bitField0_;
    private WorkoutProto$sport_record_intensity_multi_cell data_;
    private int resCode_;

    public static final class Builder extends GeneratedMessageLite.Builder<WorkoutProto$sport_record_intensity_multi_cell_res, Builder> implements WorkoutProto$sport_record_intensity_multi_cell_resOrBuilder {
        public Builder clearData() {
            copyOnWrite();
            ((WorkoutProto$sport_record_intensity_multi_cell_res) this.instance).clearData();
            return this;
        }

        public Builder clearResCode() {
            copyOnWrite();
            ((WorkoutProto$sport_record_intensity_multi_cell_res) this.instance).clearResCode();
            return this;
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$sport_record_intensity_multi_cell_resOrBuilder
        public WorkoutProto$sport_record_intensity_multi_cell getData() {
            return ((WorkoutProto$sport_record_intensity_multi_cell_res) this.instance).getData();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$sport_record_intensity_multi_cell_resOrBuilder
        public int getResCode() {
            return ((WorkoutProto$sport_record_intensity_multi_cell_res) this.instance).getResCode();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$sport_record_intensity_multi_cell_resOrBuilder
        public boolean hasData() {
            return ((WorkoutProto$sport_record_intensity_multi_cell_res) this.instance).hasData();
        }

        public Builder mergeData(WorkoutProto$sport_record_intensity_multi_cell workoutProto$sport_record_intensity_multi_cell) {
            copyOnWrite();
            ((WorkoutProto$sport_record_intensity_multi_cell_res) this.instance).mergeData(workoutProto$sport_record_intensity_multi_cell);
            return this;
        }

        public Builder setData(WorkoutProto$sport_record_intensity_multi_cell workoutProto$sport_record_intensity_multi_cell) {
            copyOnWrite();
            ((WorkoutProto$sport_record_intensity_multi_cell_res) this.instance).setData(workoutProto$sport_record_intensity_multi_cell);
            return this;
        }

        public Builder setResCode(int i) {
            copyOnWrite();
            ((WorkoutProto$sport_record_intensity_multi_cell_res) this.instance).setResCode(i);
            return this;
        }

        private Builder() {
            super(WorkoutProto$sport_record_intensity_multi_cell_res.DEFAULT_INSTANCE);
        }

        public Builder setData(WorkoutProto$sport_record_intensity_multi_cell.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$sport_record_intensity_multi_cell_res) this.instance).setData(builder.build());
            return this;
        }
    }

    static {
        WorkoutProto$sport_record_intensity_multi_cell_res workoutProto$sport_record_intensity_multi_cell_res = new WorkoutProto$sport_record_intensity_multi_cell_res();
        DEFAULT_INSTANCE = workoutProto$sport_record_intensity_multi_cell_res;
        GeneratedMessageLite.registerDefaultInstance(WorkoutProto$sport_record_intensity_multi_cell_res.class, workoutProto$sport_record_intensity_multi_cell_res);
    }

    private WorkoutProto$sport_record_intensity_multi_cell_res() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearData() {
        this.data_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResCode() {
        this.resCode_ = 0;
    }

    public static WorkoutProto$sport_record_intensity_multi_cell_res getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeData(WorkoutProto$sport_record_intensity_multi_cell workoutProto$sport_record_intensity_multi_cell) {
        workoutProto$sport_record_intensity_multi_cell.getClass();
        WorkoutProto$sport_record_intensity_multi_cell workoutProto$sport_record_intensity_multi_cell2 = this.data_;
        if (workoutProto$sport_record_intensity_multi_cell2 == null || workoutProto$sport_record_intensity_multi_cell2 == WorkoutProto$sport_record_intensity_multi_cell.getDefaultInstance()) {
            this.data_ = workoutProto$sport_record_intensity_multi_cell;
        } else {
            this.data_ = WorkoutProto$sport_record_intensity_multi_cell.newBuilder(this.data_).mergeFrom((WorkoutProto$sport_record_intensity_multi_cell.Builder) workoutProto$sport_record_intensity_multi_cell).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WorkoutProto$sport_record_intensity_multi_cell_res parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$sport_record_intensity_multi_cell_res) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$sport_record_intensity_multi_cell_res parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WorkoutProto$sport_record_intensity_multi_cell_res) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WorkoutProto$sport_record_intensity_multi_cell_res> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setData(WorkoutProto$sport_record_intensity_multi_cell workoutProto$sport_record_intensity_multi_cell) {
        workoutProto$sport_record_intensity_multi_cell.getClass();
        this.data_ = workoutProto$sport_record_intensity_multi_cell;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResCode(int i) {
        this.resCode_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = uvp.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WorkoutProto$sport_record_intensity_multi_cell_res();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000", new Object[]{"bitField0_", "resCode_", "data_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WorkoutProto$sport_record_intensity_multi_cell_res> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WorkoutProto$sport_record_intensity_multi_cell_res.class) {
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

    @Override // com.heytap.health.protocol.workout.WorkoutProto$sport_record_intensity_multi_cell_resOrBuilder
    public WorkoutProto$sport_record_intensity_multi_cell getData() {
        WorkoutProto$sport_record_intensity_multi_cell workoutProto$sport_record_intensity_multi_cell = this.data_;
        return workoutProto$sport_record_intensity_multi_cell == null ? WorkoutProto$sport_record_intensity_multi_cell.getDefaultInstance() : workoutProto$sport_record_intensity_multi_cell;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$sport_record_intensity_multi_cell_resOrBuilder
    public int getResCode() {
        return this.resCode_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$sport_record_intensity_multi_cell_resOrBuilder
    public boolean hasData() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(WorkoutProto$sport_record_intensity_multi_cell_res workoutProto$sport_record_intensity_multi_cell_res) {
        return DEFAULT_INSTANCE.createBuilder(workoutProto$sport_record_intensity_multi_cell_res);
    }

    public static WorkoutProto$sport_record_intensity_multi_cell_res parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$sport_record_intensity_multi_cell_res) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$sport_record_intensity_multi_cell_res parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$sport_record_intensity_multi_cell_res) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WorkoutProto$sport_record_intensity_multi_cell_res parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WorkoutProto$sport_record_intensity_multi_cell_res) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WorkoutProto$sport_record_intensity_multi_cell_res parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$sport_record_intensity_multi_cell_res) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WorkoutProto$sport_record_intensity_multi_cell_res parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WorkoutProto$sport_record_intensity_multi_cell_res) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WorkoutProto$sport_record_intensity_multi_cell_res parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$sport_record_intensity_multi_cell_res) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WorkoutProto$sport_record_intensity_multi_cell_res parseFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$sport_record_intensity_multi_cell_res) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$sport_record_intensity_multi_cell_res parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$sport_record_intensity_multi_cell_res) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$sport_record_intensity_multi_cell_res parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WorkoutProto$sport_record_intensity_multi_cell_res) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WorkoutProto$sport_record_intensity_multi_cell_res parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$sport_record_intensity_multi_cell_res) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
