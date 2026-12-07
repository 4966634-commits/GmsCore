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
public final class WorkoutProto$hr_online_learning_result extends GeneratedMessageLite<WorkoutProto$hr_online_learning_result, Builder> implements WorkoutProto$hr_online_learning_resultOrBuilder {
    private static final WorkoutProto$hr_online_learning_result DEFAULT_INSTANCE;
    public static final int FEATURE_LIST_FIELD_NUMBER = 1;
    private static volatile Parser<WorkoutProto$hr_online_learning_result> PARSER;
    private int featureListMemoizedSerializedSize = -1;
    private Internal.FloatList featureList_ = GeneratedMessageLite.emptyFloatList();

    public static final class Builder extends GeneratedMessageLite.Builder<WorkoutProto$hr_online_learning_result, Builder> implements WorkoutProto$hr_online_learning_resultOrBuilder {
        public Builder addAllFeatureList(Iterable<? extends Float> iterable) {
            copyOnWrite();
            ((WorkoutProto$hr_online_learning_result) this.instance).addAllFeatureList(iterable);
            return this;
        }

        public Builder addFeatureList(float f) {
            copyOnWrite();
            ((WorkoutProto$hr_online_learning_result) this.instance).addFeatureList(f);
            return this;
        }

        public Builder clearFeatureList() {
            copyOnWrite();
            ((WorkoutProto$hr_online_learning_result) this.instance).clearFeatureList();
            return this;
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$hr_online_learning_resultOrBuilder
        public float getFeatureList(int i) {
            return ((WorkoutProto$hr_online_learning_result) this.instance).getFeatureList(i);
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$hr_online_learning_resultOrBuilder
        public int getFeatureListCount() {
            return ((WorkoutProto$hr_online_learning_result) this.instance).getFeatureListCount();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$hr_online_learning_resultOrBuilder
        public List<Float> getFeatureListList() {
            return Collections.unmodifiableList(((WorkoutProto$hr_online_learning_result) this.instance).getFeatureListList());
        }

        public Builder setFeatureList(int i, float f) {
            copyOnWrite();
            ((WorkoutProto$hr_online_learning_result) this.instance).setFeatureList(i, f);
            return this;
        }

        private Builder() {
            super(WorkoutProto$hr_online_learning_result.DEFAULT_INSTANCE);
        }
    }

    static {
        WorkoutProto$hr_online_learning_result workoutProto$hr_online_learning_result = new WorkoutProto$hr_online_learning_result();
        DEFAULT_INSTANCE = workoutProto$hr_online_learning_result;
        GeneratedMessageLite.registerDefaultInstance(WorkoutProto$hr_online_learning_result.class, workoutProto$hr_online_learning_result);
    }

    private WorkoutProto$hr_online_learning_result() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllFeatureList(Iterable<? extends Float> iterable) {
        ensureFeatureListIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.featureList_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addFeatureList(float f) {
        ensureFeatureListIsMutable();
        this.featureList_.addFloat(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFeatureList() {
        this.featureList_ = GeneratedMessageLite.emptyFloatList();
    }

    private void ensureFeatureListIsMutable() {
        Internal.FloatList floatList = this.featureList_;
        if (floatList.isModifiable()) {
            return;
        }
        this.featureList_ = GeneratedMessageLite.mutableCopy(floatList);
    }

    public static WorkoutProto$hr_online_learning_result getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WorkoutProto$hr_online_learning_result parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$hr_online_learning_result) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$hr_online_learning_result parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WorkoutProto$hr_online_learning_result) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WorkoutProto$hr_online_learning_result> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFeatureList(int i, float f) {
        ensureFeatureListIsMutable();
        this.featureList_.setFloat(i, f);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = uvp.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WorkoutProto$hr_online_learning_result();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001$", new Object[]{"featureList_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WorkoutProto$hr_online_learning_result> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WorkoutProto$hr_online_learning_result.class) {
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

    @Override // com.heytap.health.protocol.workout.WorkoutProto$hr_online_learning_resultOrBuilder
    public float getFeatureList(int i) {
        return this.featureList_.getFloat(i);
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$hr_online_learning_resultOrBuilder
    public int getFeatureListCount() {
        return this.featureList_.size();
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$hr_online_learning_resultOrBuilder
    public List<Float> getFeatureListList() {
        return this.featureList_;
    }

    public static Builder newBuilder(WorkoutProto$hr_online_learning_result workoutProto$hr_online_learning_result) {
        return DEFAULT_INSTANCE.createBuilder(workoutProto$hr_online_learning_result);
    }

    public static WorkoutProto$hr_online_learning_result parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$hr_online_learning_result) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$hr_online_learning_result parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$hr_online_learning_result) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WorkoutProto$hr_online_learning_result parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WorkoutProto$hr_online_learning_result) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WorkoutProto$hr_online_learning_result parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$hr_online_learning_result) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WorkoutProto$hr_online_learning_result parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WorkoutProto$hr_online_learning_result) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WorkoutProto$hr_online_learning_result parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$hr_online_learning_result) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WorkoutProto$hr_online_learning_result parseFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$hr_online_learning_result) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$hr_online_learning_result parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$hr_online_learning_result) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$hr_online_learning_result parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WorkoutProto$hr_online_learning_result) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WorkoutProto$hr_online_learning_result parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$hr_online_learning_result) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
