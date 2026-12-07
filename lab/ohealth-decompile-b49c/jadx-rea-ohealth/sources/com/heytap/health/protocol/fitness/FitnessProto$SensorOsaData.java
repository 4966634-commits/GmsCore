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
import com.oplus.aiunit.vision.gv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class FitnessProto$SensorOsaData extends GeneratedMessageLite<FitnessProto$SensorOsaData, Builder> implements FitnessProto$SensorOsaDataOrBuilder {
    private static final FitnessProto$SensorOsaData DEFAULT_INSTANCE;
    public static final int INDEX_FIELD_NUMBER = 1;
    private static volatile Parser<FitnessProto$SensorOsaData> PARSER = null;
    public static final int START_TIME_FIELD_NUMBER = 2;
    public static final int STATE_FIELD_NUMBER = 3;
    private int index_;
    private int startTime_;
    private int stateMemoizedSerializedSize = -1;
    private Internal.IntList state_ = GeneratedMessageLite.emptyIntList();

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProto$SensorOsaData, Builder> implements FitnessProto$SensorOsaDataOrBuilder {
        public Builder addAllState(Iterable<? extends Integer> iterable) {
            copyOnWrite();
            ((FitnessProto$SensorOsaData) this.instance).addAllState(iterable);
            return this;
        }

        public Builder addState(int i) {
            copyOnWrite();
            ((FitnessProto$SensorOsaData) this.instance).addState(i);
            return this;
        }

        public Builder clearIndex() {
            copyOnWrite();
            ((FitnessProto$SensorOsaData) this.instance).clearIndex();
            return this;
        }

        public Builder clearStartTime() {
            copyOnWrite();
            ((FitnessProto$SensorOsaData) this.instance).clearStartTime();
            return this;
        }

        public Builder clearState() {
            copyOnWrite();
            ((FitnessProto$SensorOsaData) this.instance).clearState();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$SensorOsaDataOrBuilder
        public int getIndex() {
            return ((FitnessProto$SensorOsaData) this.instance).getIndex();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$SensorOsaDataOrBuilder
        public int getStartTime() {
            return ((FitnessProto$SensorOsaData) this.instance).getStartTime();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$SensorOsaDataOrBuilder
        public int getState(int i) {
            return ((FitnessProto$SensorOsaData) this.instance).getState(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$SensorOsaDataOrBuilder
        public int getStateCount() {
            return ((FitnessProto$SensorOsaData) this.instance).getStateCount();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$SensorOsaDataOrBuilder
        public List<Integer> getStateList() {
            return Collections.unmodifiableList(((FitnessProto$SensorOsaData) this.instance).getStateList());
        }

        public Builder setIndex(int i) {
            copyOnWrite();
            ((FitnessProto$SensorOsaData) this.instance).setIndex(i);
            return this;
        }

        public Builder setStartTime(int i) {
            copyOnWrite();
            ((FitnessProto$SensorOsaData) this.instance).setStartTime(i);
            return this;
        }

        public Builder setState(int i, int i2) {
            copyOnWrite();
            ((FitnessProto$SensorOsaData) this.instance).setState(i, i2);
            return this;
        }

        private Builder() {
            super(FitnessProto$SensorOsaData.DEFAULT_INSTANCE);
        }
    }

    static {
        FitnessProto$SensorOsaData fitnessProto$SensorOsaData = new FitnessProto$SensorOsaData();
        DEFAULT_INSTANCE = fitnessProto$SensorOsaData;
        GeneratedMessageLite.registerDefaultInstance(FitnessProto$SensorOsaData.class, fitnessProto$SensorOsaData);
    }

    private FitnessProto$SensorOsaData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllState(Iterable<? extends Integer> iterable) {
        ensureStateIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.state_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addState(int i) {
        ensureStateIsMutable();
        this.state_.addInt(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIndex() {
        this.index_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStartTime() {
        this.startTime_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearState() {
        this.state_ = GeneratedMessageLite.emptyIntList();
    }

    private void ensureStateIsMutable() {
        Internal.IntList intList = this.state_;
        if (intList.isModifiable()) {
            return;
        }
        this.state_ = GeneratedMessageLite.mutableCopy(intList);
    }

    public static FitnessProto$SensorOsaData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProto$SensorOsaData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$SensorOsaData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$SensorOsaData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProto$SensorOsaData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProto$SensorOsaData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIndex(int i) {
        this.index_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStartTime(int i) {
        this.startTime_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setState(int i, int i2) {
        ensureStateIsMutable();
        this.state_.setInt(i, i2);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = gv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProto$SensorOsaData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u000b\u0002\u000b\u0003+", new Object[]{TableInfo.Index.DEFAULT_PREFIX, "startTime_", "state_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProto$SensorOsaData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProto$SensorOsaData.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProto$SensorOsaDataOrBuilder
    public int getIndex() {
        return this.index_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$SensorOsaDataOrBuilder
    public int getStartTime() {
        return this.startTime_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$SensorOsaDataOrBuilder
    public int getState(int i) {
        return this.state_.getInt(i);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$SensorOsaDataOrBuilder
    public int getStateCount() {
        return this.state_.size();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$SensorOsaDataOrBuilder
    public List<Integer> getStateList() {
        return this.state_;
    }

    public static Builder newBuilder(FitnessProto$SensorOsaData fitnessProto$SensorOsaData) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProto$SensorOsaData);
    }

    public static FitnessProto$SensorOsaData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$SensorOsaData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$SensorOsaData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$SensorOsaData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProto$SensorOsaData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProto$SensorOsaData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FitnessProto$SensorOsaData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$SensorOsaData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProto$SensorOsaData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProto$SensorOsaData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProto$SensorOsaData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$SensorOsaData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProto$SensorOsaData parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$SensorOsaData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$SensorOsaData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$SensorOsaData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$SensorOsaData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProto$SensorOsaData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProto$SensorOsaData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$SensorOsaData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
