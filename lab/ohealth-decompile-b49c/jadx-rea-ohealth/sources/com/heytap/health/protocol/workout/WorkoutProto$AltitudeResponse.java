package com.heytap.health.protocol.workout;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.uvp;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class WorkoutProto$AltitudeResponse extends GeneratedMessageLite<WorkoutProto$AltitudeResponse, Builder> implements WorkoutProto$AltitudeResponseOrBuilder {
    public static final int AIR_PRESSURE_FIELD_NUMBER = 2;
    private static final WorkoutProto$AltitudeResponse DEFAULT_INSTANCE;
    public static final int ERRORCODE_FIELD_NUMBER = 1;
    private static volatile Parser<WorkoutProto$AltitudeResponse> PARSER = null;
    public static final int PRESSURE_PREDICT_FIELD_NUMBER = 4;
    public static final int TEMPERATURE_FIELD_NUMBER = 5;
    public static final int TIMESTAMP_FIELD_NUMBER = 3;
    private float airPressure_;
    private int errorCode_;
    private int timestampMemoizedSerializedSize = -1;
    private int pressurePredictMemoizedSerializedSize = -1;
    private int temperatureMemoizedSerializedSize = -1;
    private Internal.IntList timestamp_ = GeneratedMessageLite.emptyIntList();
    private Internal.FloatList pressurePredict_ = GeneratedMessageLite.emptyFloatList();
    private Internal.FloatList temperature_ = GeneratedMessageLite.emptyFloatList();

    public static final class Builder extends GeneratedMessageLite.Builder<WorkoutProto$AltitudeResponse, Builder> implements WorkoutProto$AltitudeResponseOrBuilder {
        public Builder addAllPressurePredict(Iterable<? extends Float> iterable) {
            copyOnWrite();
            ((WorkoutProto$AltitudeResponse) this.instance).addAllPressurePredict(iterable);
            return this;
        }

        public Builder addAllTemperature(Iterable<? extends Float> iterable) {
            copyOnWrite();
            ((WorkoutProto$AltitudeResponse) this.instance).addAllTemperature(iterable);
            return this;
        }

        public Builder addAllTimestamp(Iterable<? extends Integer> iterable) {
            copyOnWrite();
            ((WorkoutProto$AltitudeResponse) this.instance).addAllTimestamp(iterable);
            return this;
        }

        public Builder addPressurePredict(float f) {
            copyOnWrite();
            ((WorkoutProto$AltitudeResponse) this.instance).addPressurePredict(f);
            return this;
        }

        public Builder addTemperature(float f) {
            copyOnWrite();
            ((WorkoutProto$AltitudeResponse) this.instance).addTemperature(f);
            return this;
        }

        public Builder addTimestamp(int i) {
            copyOnWrite();
            ((WorkoutProto$AltitudeResponse) this.instance).addTimestamp(i);
            return this;
        }

        public Builder clearAirPressure() {
            copyOnWrite();
            ((WorkoutProto$AltitudeResponse) this.instance).clearAirPressure();
            return this;
        }

        public Builder clearErrorCode() {
            copyOnWrite();
            ((WorkoutProto$AltitudeResponse) this.instance).clearErrorCode();
            return this;
        }

        public Builder clearPressurePredict() {
            copyOnWrite();
            ((WorkoutProto$AltitudeResponse) this.instance).clearPressurePredict();
            return this;
        }

        public Builder clearTemperature() {
            copyOnWrite();
            ((WorkoutProto$AltitudeResponse) this.instance).clearTemperature();
            return this;
        }

        public Builder clearTimestamp() {
            copyOnWrite();
            ((WorkoutProto$AltitudeResponse) this.instance).clearTimestamp();
            return this;
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$AltitudeResponseOrBuilder
        public float getAirPressure() {
            return ((WorkoutProto$AltitudeResponse) this.instance).getAirPressure();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$AltitudeResponseOrBuilder
        public int getErrorCode() {
            return ((WorkoutProto$AltitudeResponse) this.instance).getErrorCode();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$AltitudeResponseOrBuilder
        public float getPressurePredict(int i) {
            return ((WorkoutProto$AltitudeResponse) this.instance).getPressurePredict(i);
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$AltitudeResponseOrBuilder
        public int getPressurePredictCount() {
            return ((WorkoutProto$AltitudeResponse) this.instance).getPressurePredictCount();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$AltitudeResponseOrBuilder
        public List<Float> getPressurePredictList() {
            return Collections.unmodifiableList(((WorkoutProto$AltitudeResponse) this.instance).getPressurePredictList());
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$AltitudeResponseOrBuilder
        public float getTemperature(int i) {
            return ((WorkoutProto$AltitudeResponse) this.instance).getTemperature(i);
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$AltitudeResponseOrBuilder
        public int getTemperatureCount() {
            return ((WorkoutProto$AltitudeResponse) this.instance).getTemperatureCount();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$AltitudeResponseOrBuilder
        public List<Float> getTemperatureList() {
            return Collections.unmodifiableList(((WorkoutProto$AltitudeResponse) this.instance).getTemperatureList());
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$AltitudeResponseOrBuilder
        public int getTimestamp(int i) {
            return ((WorkoutProto$AltitudeResponse) this.instance).getTimestamp(i);
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$AltitudeResponseOrBuilder
        public int getTimestampCount() {
            return ((WorkoutProto$AltitudeResponse) this.instance).getTimestampCount();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$AltitudeResponseOrBuilder
        public List<Integer> getTimestampList() {
            return Collections.unmodifiableList(((WorkoutProto$AltitudeResponse) this.instance).getTimestampList());
        }

        public Builder setAirPressure(float f) {
            copyOnWrite();
            ((WorkoutProto$AltitudeResponse) this.instance).setAirPressure(f);
            return this;
        }

        public Builder setErrorCode(int i) {
            copyOnWrite();
            ((WorkoutProto$AltitudeResponse) this.instance).setErrorCode(i);
            return this;
        }

        public Builder setPressurePredict(int i, float f) {
            copyOnWrite();
            ((WorkoutProto$AltitudeResponse) this.instance).setPressurePredict(i, f);
            return this;
        }

        public Builder setTemperature(int i, float f) {
            copyOnWrite();
            ((WorkoutProto$AltitudeResponse) this.instance).setTemperature(i, f);
            return this;
        }

        public Builder setTimestamp(int i, int i2) {
            copyOnWrite();
            ((WorkoutProto$AltitudeResponse) this.instance).setTimestamp(i, i2);
            return this;
        }

        private Builder() {
            super(WorkoutProto$AltitudeResponse.DEFAULT_INSTANCE);
        }
    }

    static {
        WorkoutProto$AltitudeResponse workoutProto$AltitudeResponse = new WorkoutProto$AltitudeResponse();
        DEFAULT_INSTANCE = workoutProto$AltitudeResponse;
        GeneratedMessageLite.registerDefaultInstance(WorkoutProto$AltitudeResponse.class, workoutProto$AltitudeResponse);
    }

    private WorkoutProto$AltitudeResponse() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllPressurePredict(Iterable<? extends Float> iterable) {
        ensurePressurePredictIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.pressurePredict_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllTemperature(Iterable<? extends Float> iterable) {
        ensureTemperatureIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.temperature_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllTimestamp(Iterable<? extends Integer> iterable) {
        ensureTimestampIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.timestamp_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addPressurePredict(float f) {
        ensurePressurePredictIsMutable();
        this.pressurePredict_.addFloat(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addTemperature(float f) {
        ensureTemperatureIsMutable();
        this.temperature_.addFloat(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addTimestamp(int i) {
        ensureTimestampIsMutable();
        this.timestamp_.addInt(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAirPressure() {
        this.airPressure_ = 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearErrorCode() {
        this.errorCode_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPressurePredict() {
        this.pressurePredict_ = GeneratedMessageLite.emptyFloatList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTemperature() {
        this.temperature_ = GeneratedMessageLite.emptyFloatList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTimestamp() {
        this.timestamp_ = GeneratedMessageLite.emptyIntList();
    }

    private void ensurePressurePredictIsMutable() {
        Internal.FloatList floatList = this.pressurePredict_;
        if (floatList.isModifiable()) {
            return;
        }
        this.pressurePredict_ = GeneratedMessageLite.mutableCopy(floatList);
    }

    private void ensureTemperatureIsMutable() {
        Internal.FloatList floatList = this.temperature_;
        if (floatList.isModifiable()) {
            return;
        }
        this.temperature_ = GeneratedMessageLite.mutableCopy(floatList);
    }

    private void ensureTimestampIsMutable() {
        Internal.IntList intList = this.timestamp_;
        if (intList.isModifiable()) {
            return;
        }
        this.timestamp_ = GeneratedMessageLite.mutableCopy(intList);
    }

    public static WorkoutProto$AltitudeResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WorkoutProto$AltitudeResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$AltitudeResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$AltitudeResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WorkoutProto$AltitudeResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WorkoutProto$AltitudeResponse> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAirPressure(float f) {
        this.airPressure_ = f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setErrorCode(int i) {
        this.errorCode_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPressurePredict(int i, float f) {
        ensurePressurePredictIsMutable();
        this.pressurePredict_.setFloat(i, f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTemperature(int i, float f) {
        ensureTemperatureIsMutable();
        this.temperature_.setFloat(i, f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTimestamp(int i, int i2) {
        ensureTimestampIsMutable();
        this.timestamp_.setInt(i, i2);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = uvp.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WorkoutProto$AltitudeResponse();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0003\u0000\u0001\u0004\u0002\u0001\u0003+\u0004$\u0005$", new Object[]{"errorCode_", "airPressure_", "timestamp_", "pressurePredict_", "temperature_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WorkoutProto$AltitudeResponse> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WorkoutProto$AltitudeResponse.class) {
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

    @Override // com.heytap.health.protocol.workout.WorkoutProto$AltitudeResponseOrBuilder
    public float getAirPressure() {
        return this.airPressure_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$AltitudeResponseOrBuilder
    public int getErrorCode() {
        return this.errorCode_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$AltitudeResponseOrBuilder
    public float getPressurePredict(int i) {
        return this.pressurePredict_.getFloat(i);
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$AltitudeResponseOrBuilder
    public int getPressurePredictCount() {
        return this.pressurePredict_.size();
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$AltitudeResponseOrBuilder
    public List<Float> getPressurePredictList() {
        return this.pressurePredict_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$AltitudeResponseOrBuilder
    public float getTemperature(int i) {
        return this.temperature_.getFloat(i);
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$AltitudeResponseOrBuilder
    public int getTemperatureCount() {
        return this.temperature_.size();
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$AltitudeResponseOrBuilder
    public List<Float> getTemperatureList() {
        return this.temperature_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$AltitudeResponseOrBuilder
    public int getTimestamp(int i) {
        return this.timestamp_.getInt(i);
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$AltitudeResponseOrBuilder
    public int getTimestampCount() {
        return this.timestamp_.size();
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$AltitudeResponseOrBuilder
    public List<Integer> getTimestampList() {
        return this.timestamp_;
    }

    public static Builder newBuilder(WorkoutProto$AltitudeResponse workoutProto$AltitudeResponse) {
        return DEFAULT_INSTANCE.createBuilder(workoutProto$AltitudeResponse);
    }

    public static WorkoutProto$AltitudeResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$AltitudeResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$AltitudeResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$AltitudeResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WorkoutProto$AltitudeResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WorkoutProto$AltitudeResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WorkoutProto$AltitudeResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$AltitudeResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WorkoutProto$AltitudeResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WorkoutProto$AltitudeResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WorkoutProto$AltitudeResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$AltitudeResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WorkoutProto$AltitudeResponse parseFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$AltitudeResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$AltitudeResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$AltitudeResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$AltitudeResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WorkoutProto$AltitudeResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WorkoutProto$AltitudeResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$AltitudeResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
