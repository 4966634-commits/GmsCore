package com.heytap.health.protocol.workout;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.workout.WorkoutProto$CustomSports;
import com.oplus.aiunit.vision.uvp;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class WorkoutProto$CustomSportsList extends GeneratedMessageLite<WorkoutProto$CustomSportsList, Builder> implements WorkoutProto$CustomSportsListOrBuilder {
    public static final int DATA_FIELD_NUMBER = 1;
    private static final WorkoutProto$CustomSportsList DEFAULT_INSTANCE;
    private static volatile Parser<WorkoutProto$CustomSportsList> PARSER;
    private Internal.ProtobufList<WorkoutProto$CustomSports> data_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<WorkoutProto$CustomSportsList, Builder> implements WorkoutProto$CustomSportsListOrBuilder {
        public Builder addAllData(Iterable<? extends WorkoutProto$CustomSports> iterable) {
            copyOnWrite();
            ((WorkoutProto$CustomSportsList) this.instance).addAllData(iterable);
            return this;
        }

        public Builder addData(WorkoutProto$CustomSports workoutProto$CustomSports) {
            copyOnWrite();
            ((WorkoutProto$CustomSportsList) this.instance).addData(workoutProto$CustomSports);
            return this;
        }

        public Builder clearData() {
            copyOnWrite();
            ((WorkoutProto$CustomSportsList) this.instance).clearData();
            return this;
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CustomSportsListOrBuilder
        public WorkoutProto$CustomSports getData(int i) {
            return ((WorkoutProto$CustomSportsList) this.instance).getData(i);
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CustomSportsListOrBuilder
        public int getDataCount() {
            return ((WorkoutProto$CustomSportsList) this.instance).getDataCount();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CustomSportsListOrBuilder
        public List<WorkoutProto$CustomSports> getDataList() {
            return Collections.unmodifiableList(((WorkoutProto$CustomSportsList) this.instance).getDataList());
        }

        public Builder removeData(int i) {
            copyOnWrite();
            ((WorkoutProto$CustomSportsList) this.instance).removeData(i);
            return this;
        }

        public Builder setData(int i, WorkoutProto$CustomSports workoutProto$CustomSports) {
            copyOnWrite();
            ((WorkoutProto$CustomSportsList) this.instance).setData(i, workoutProto$CustomSports);
            return this;
        }

        private Builder() {
            super(WorkoutProto$CustomSportsList.DEFAULT_INSTANCE);
        }

        public Builder addData(int i, WorkoutProto$CustomSports workoutProto$CustomSports) {
            copyOnWrite();
            ((WorkoutProto$CustomSportsList) this.instance).addData(i, workoutProto$CustomSports);
            return this;
        }

        public Builder setData(int i, WorkoutProto$CustomSports.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$CustomSportsList) this.instance).setData(i, builder.build());
            return this;
        }

        public Builder addData(WorkoutProto$CustomSports.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$CustomSportsList) this.instance).addData(builder.build());
            return this;
        }

        public Builder addData(int i, WorkoutProto$CustomSports.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$CustomSportsList) this.instance).addData(i, builder.build());
            return this;
        }
    }

    static {
        WorkoutProto$CustomSportsList workoutProto$CustomSportsList = new WorkoutProto$CustomSportsList();
        DEFAULT_INSTANCE = workoutProto$CustomSportsList;
        GeneratedMessageLite.registerDefaultInstance(WorkoutProto$CustomSportsList.class, workoutProto$CustomSportsList);
    }

    private WorkoutProto$CustomSportsList() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllData(Iterable<? extends WorkoutProto$CustomSports> iterable) {
        ensureDataIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.data_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(WorkoutProto$CustomSports workoutProto$CustomSports) {
        workoutProto$CustomSports.getClass();
        ensureDataIsMutable();
        this.data_.add(workoutProto$CustomSports);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearData() {
        this.data_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureDataIsMutable() {
        Internal.ProtobufList<WorkoutProto$CustomSports> protobufList = this.data_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.data_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static WorkoutProto$CustomSportsList getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WorkoutProto$CustomSportsList parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$CustomSportsList) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$CustomSportsList parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WorkoutProto$CustomSportsList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WorkoutProto$CustomSportsList> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeData(int i) {
        ensureDataIsMutable();
        this.data_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setData(int i, WorkoutProto$CustomSports workoutProto$CustomSports) {
        workoutProto$CustomSports.getClass();
        ensureDataIsMutable();
        this.data_.set(i, workoutProto$CustomSports);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = uvp.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WorkoutProto$CustomSportsList();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"data_", WorkoutProto$CustomSports.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WorkoutProto$CustomSportsList> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WorkoutProto$CustomSportsList.class) {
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

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CustomSportsListOrBuilder
    public WorkoutProto$CustomSports getData(int i) {
        return this.data_.get(i);
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CustomSportsListOrBuilder
    public int getDataCount() {
        return this.data_.size();
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CustomSportsListOrBuilder
    public List<WorkoutProto$CustomSports> getDataList() {
        return this.data_;
    }

    public WorkoutProto$CustomSportsOrBuilder getDataOrBuilder(int i) {
        return this.data_.get(i);
    }

    public List<? extends WorkoutProto$CustomSportsOrBuilder> getDataOrBuilderList() {
        return this.data_;
    }

    public static Builder newBuilder(WorkoutProto$CustomSportsList workoutProto$CustomSportsList) {
        return DEFAULT_INSTANCE.createBuilder(workoutProto$CustomSportsList);
    }

    public static WorkoutProto$CustomSportsList parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$CustomSportsList) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$CustomSportsList parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$CustomSportsList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WorkoutProto$CustomSportsList parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WorkoutProto$CustomSportsList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(int i, WorkoutProto$CustomSports workoutProto$CustomSports) {
        workoutProto$CustomSports.getClass();
        ensureDataIsMutable();
        this.data_.add(i, workoutProto$CustomSports);
    }

    public static WorkoutProto$CustomSportsList parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$CustomSportsList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WorkoutProto$CustomSportsList parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WorkoutProto$CustomSportsList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WorkoutProto$CustomSportsList parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$CustomSportsList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WorkoutProto$CustomSportsList parseFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$CustomSportsList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$CustomSportsList parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$CustomSportsList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$CustomSportsList parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WorkoutProto$CustomSportsList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WorkoutProto$CustomSportsList parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$CustomSportsList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
