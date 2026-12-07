package com.heytap.health.protocol.workout;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.workout.WorkoutProto$MedalBean;
import com.oplus.aiunit.vision.uvp;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class WorkoutProto$MedalData extends GeneratedMessageLite<WorkoutProto$MedalData, Builder> implements WorkoutProto$MedalDataOrBuilder {
    public static final int CODETYPE_FIELD_NUMBER = 1;
    private static final WorkoutProto$MedalData DEFAULT_INSTANCE;
    public static final int MEDAL_LIST_FIELD_NUMBER = 2;
    private static volatile Parser<WorkoutProto$MedalData> PARSER;
    private String codeType_ = "";
    private Internal.ProtobufList<WorkoutProto$MedalBean> medalList_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<WorkoutProto$MedalData, Builder> implements WorkoutProto$MedalDataOrBuilder {
        public Builder addAllMedalList(Iterable<? extends WorkoutProto$MedalBean> iterable) {
            copyOnWrite();
            ((WorkoutProto$MedalData) this.instance).addAllMedalList(iterable);
            return this;
        }

        public Builder addMedalList(WorkoutProto$MedalBean workoutProto$MedalBean) {
            copyOnWrite();
            ((WorkoutProto$MedalData) this.instance).addMedalList(workoutProto$MedalBean);
            return this;
        }

        public Builder clearCodeType() {
            copyOnWrite();
            ((WorkoutProto$MedalData) this.instance).clearCodeType();
            return this;
        }

        public Builder clearMedalList() {
            copyOnWrite();
            ((WorkoutProto$MedalData) this.instance).clearMedalList();
            return this;
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$MedalDataOrBuilder
        public String getCodeType() {
            return ((WorkoutProto$MedalData) this.instance).getCodeType();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$MedalDataOrBuilder
        public ByteString getCodeTypeBytes() {
            return ((WorkoutProto$MedalData) this.instance).getCodeTypeBytes();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$MedalDataOrBuilder
        public WorkoutProto$MedalBean getMedalList(int i) {
            return ((WorkoutProto$MedalData) this.instance).getMedalList(i);
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$MedalDataOrBuilder
        public int getMedalListCount() {
            return ((WorkoutProto$MedalData) this.instance).getMedalListCount();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$MedalDataOrBuilder
        public List<WorkoutProto$MedalBean> getMedalListList() {
            return Collections.unmodifiableList(((WorkoutProto$MedalData) this.instance).getMedalListList());
        }

        public Builder removeMedalList(int i) {
            copyOnWrite();
            ((WorkoutProto$MedalData) this.instance).removeMedalList(i);
            return this;
        }

        public Builder setCodeType(String str) {
            copyOnWrite();
            ((WorkoutProto$MedalData) this.instance).setCodeType(str);
            return this;
        }

        public Builder setCodeTypeBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((WorkoutProto$MedalData) this.instance).setCodeTypeBytes(byteString);
            return this;
        }

        public Builder setMedalList(int i, WorkoutProto$MedalBean workoutProto$MedalBean) {
            copyOnWrite();
            ((WorkoutProto$MedalData) this.instance).setMedalList(i, workoutProto$MedalBean);
            return this;
        }

        private Builder() {
            super(WorkoutProto$MedalData.DEFAULT_INSTANCE);
        }

        public Builder addMedalList(int i, WorkoutProto$MedalBean workoutProto$MedalBean) {
            copyOnWrite();
            ((WorkoutProto$MedalData) this.instance).addMedalList(i, workoutProto$MedalBean);
            return this;
        }

        public Builder setMedalList(int i, WorkoutProto$MedalBean.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$MedalData) this.instance).setMedalList(i, builder.build());
            return this;
        }

        public Builder addMedalList(WorkoutProto$MedalBean.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$MedalData) this.instance).addMedalList(builder.build());
            return this;
        }

        public Builder addMedalList(int i, WorkoutProto$MedalBean.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$MedalData) this.instance).addMedalList(i, builder.build());
            return this;
        }
    }

    static {
        WorkoutProto$MedalData workoutProto$MedalData = new WorkoutProto$MedalData();
        DEFAULT_INSTANCE = workoutProto$MedalData;
        GeneratedMessageLite.registerDefaultInstance(WorkoutProto$MedalData.class, workoutProto$MedalData);
    }

    private WorkoutProto$MedalData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllMedalList(Iterable<? extends WorkoutProto$MedalBean> iterable) {
        ensureMedalListIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.medalList_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addMedalList(WorkoutProto$MedalBean workoutProto$MedalBean) {
        workoutProto$MedalBean.getClass();
        ensureMedalListIsMutable();
        this.medalList_.add(workoutProto$MedalBean);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCodeType() {
        this.codeType_ = getDefaultInstance().getCodeType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMedalList() {
        this.medalList_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureMedalListIsMutable() {
        Internal.ProtobufList<WorkoutProto$MedalBean> protobufList = this.medalList_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.medalList_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static WorkoutProto$MedalData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WorkoutProto$MedalData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$MedalData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$MedalData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WorkoutProto$MedalData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WorkoutProto$MedalData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeMedalList(int i) {
        ensureMedalListIsMutable();
        this.medalList_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCodeType(String str) {
        str.getClass();
        this.codeType_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCodeTypeBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.codeType_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMedalList(int i, WorkoutProto$MedalBean workoutProto$MedalBean) {
        workoutProto$MedalBean.getClass();
        ensureMedalListIsMutable();
        this.medalList_.set(i, workoutProto$MedalBean);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = uvp.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WorkoutProto$MedalData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002\u001b", new Object[]{"codeType_", "medalList_", WorkoutProto$MedalBean.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WorkoutProto$MedalData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WorkoutProto$MedalData.class) {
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

    @Override // com.heytap.health.protocol.workout.WorkoutProto$MedalDataOrBuilder
    public String getCodeType() {
        return this.codeType_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$MedalDataOrBuilder
    public ByteString getCodeTypeBytes() {
        return ByteString.copyFromUtf8(this.codeType_);
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$MedalDataOrBuilder
    public WorkoutProto$MedalBean getMedalList(int i) {
        return this.medalList_.get(i);
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$MedalDataOrBuilder
    public int getMedalListCount() {
        return this.medalList_.size();
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$MedalDataOrBuilder
    public List<WorkoutProto$MedalBean> getMedalListList() {
        return this.medalList_;
    }

    public WorkoutProto$MedalBeanOrBuilder getMedalListOrBuilder(int i) {
        return this.medalList_.get(i);
    }

    public List<? extends WorkoutProto$MedalBeanOrBuilder> getMedalListOrBuilderList() {
        return this.medalList_;
    }

    public static Builder newBuilder(WorkoutProto$MedalData workoutProto$MedalData) {
        return DEFAULT_INSTANCE.createBuilder(workoutProto$MedalData);
    }

    public static WorkoutProto$MedalData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$MedalData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$MedalData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$MedalData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WorkoutProto$MedalData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WorkoutProto$MedalData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addMedalList(int i, WorkoutProto$MedalBean workoutProto$MedalBean) {
        workoutProto$MedalBean.getClass();
        ensureMedalListIsMutable();
        this.medalList_.add(i, workoutProto$MedalBean);
    }

    public static WorkoutProto$MedalData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$MedalData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WorkoutProto$MedalData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WorkoutProto$MedalData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WorkoutProto$MedalData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$MedalData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WorkoutProto$MedalData parseFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$MedalData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$MedalData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$MedalData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$MedalData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WorkoutProto$MedalData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WorkoutProto$MedalData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$MedalData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
