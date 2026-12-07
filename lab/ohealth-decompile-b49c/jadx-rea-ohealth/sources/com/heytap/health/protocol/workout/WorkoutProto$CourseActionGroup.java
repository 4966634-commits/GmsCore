package com.heytap.health.protocol.workout;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.workout.WorkoutProto$CourseAction;
import com.oplus.aiunit.vision.uvp;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class WorkoutProto$CourseActionGroup extends GeneratedMessageLite<WorkoutProto$CourseActionGroup, Builder> implements WorkoutProto$CourseActionGroupOrBuilder {
    public static final int ACTIONS_FIELD_NUMBER = 3;
    public static final int ACTION_ID_FIELD_NUMBER = 2;
    private static final WorkoutProto$CourseActionGroup DEFAULT_INSTANCE;
    public static final int GROUP_NAME_FIELD_NUMBER = 1;
    private static volatile Parser<WorkoutProto$CourseActionGroup> PARSER;
    private int actionId_;
    private int bitField0_;
    private String groupName_ = "";
    private Internal.ProtobufList<WorkoutProto$CourseAction> actions_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<WorkoutProto$CourseActionGroup, Builder> implements WorkoutProto$CourseActionGroupOrBuilder {
        public Builder addActions(WorkoutProto$CourseAction workoutProto$CourseAction) {
            copyOnWrite();
            ((WorkoutProto$CourseActionGroup) this.instance).addActions(workoutProto$CourseAction);
            return this;
        }

        public Builder addAllActions(Iterable<? extends WorkoutProto$CourseAction> iterable) {
            copyOnWrite();
            ((WorkoutProto$CourseActionGroup) this.instance).addAllActions(iterable);
            return this;
        }

        public Builder clearActionId() {
            copyOnWrite();
            ((WorkoutProto$CourseActionGroup) this.instance).clearActionId();
            return this;
        }

        public Builder clearActions() {
            copyOnWrite();
            ((WorkoutProto$CourseActionGroup) this.instance).clearActions();
            return this;
        }

        public Builder clearGroupName() {
            copyOnWrite();
            ((WorkoutProto$CourseActionGroup) this.instance).clearGroupName();
            return this;
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseActionGroupOrBuilder
        public int getActionId() {
            return ((WorkoutProto$CourseActionGroup) this.instance).getActionId();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseActionGroupOrBuilder
        public WorkoutProto$CourseAction getActions(int i) {
            return ((WorkoutProto$CourseActionGroup) this.instance).getActions(i);
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseActionGroupOrBuilder
        public int getActionsCount() {
            return ((WorkoutProto$CourseActionGroup) this.instance).getActionsCount();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseActionGroupOrBuilder
        public List<WorkoutProto$CourseAction> getActionsList() {
            return Collections.unmodifiableList(((WorkoutProto$CourseActionGroup) this.instance).getActionsList());
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseActionGroupOrBuilder
        public String getGroupName() {
            return ((WorkoutProto$CourseActionGroup) this.instance).getGroupName();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseActionGroupOrBuilder
        public ByteString getGroupNameBytes() {
            return ((WorkoutProto$CourseActionGroup) this.instance).getGroupNameBytes();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseActionGroupOrBuilder
        public boolean hasActionId() {
            return ((WorkoutProto$CourseActionGroup) this.instance).hasActionId();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseActionGroupOrBuilder
        public boolean hasGroupName() {
            return ((WorkoutProto$CourseActionGroup) this.instance).hasGroupName();
        }

        public Builder removeActions(int i) {
            copyOnWrite();
            ((WorkoutProto$CourseActionGroup) this.instance).removeActions(i);
            return this;
        }

        public Builder setActionId(int i) {
            copyOnWrite();
            ((WorkoutProto$CourseActionGroup) this.instance).setActionId(i);
            return this;
        }

        public Builder setActions(int i, WorkoutProto$CourseAction workoutProto$CourseAction) {
            copyOnWrite();
            ((WorkoutProto$CourseActionGroup) this.instance).setActions(i, workoutProto$CourseAction);
            return this;
        }

        public Builder setGroupName(String str) {
            copyOnWrite();
            ((WorkoutProto$CourseActionGroup) this.instance).setGroupName(str);
            return this;
        }

        public Builder setGroupNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((WorkoutProto$CourseActionGroup) this.instance).setGroupNameBytes(byteString);
            return this;
        }

        private Builder() {
            super(WorkoutProto$CourseActionGroup.DEFAULT_INSTANCE);
        }

        public Builder addActions(int i, WorkoutProto$CourseAction workoutProto$CourseAction) {
            copyOnWrite();
            ((WorkoutProto$CourseActionGroup) this.instance).addActions(i, workoutProto$CourseAction);
            return this;
        }

        public Builder setActions(int i, WorkoutProto$CourseAction.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$CourseActionGroup) this.instance).setActions(i, builder.build());
            return this;
        }

        public Builder addActions(WorkoutProto$CourseAction.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$CourseActionGroup) this.instance).addActions(builder.build());
            return this;
        }

        public Builder addActions(int i, WorkoutProto$CourseAction.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$CourseActionGroup) this.instance).addActions(i, builder.build());
            return this;
        }
    }

    static {
        WorkoutProto$CourseActionGroup workoutProto$CourseActionGroup = new WorkoutProto$CourseActionGroup();
        DEFAULT_INSTANCE = workoutProto$CourseActionGroup;
        GeneratedMessageLite.registerDefaultInstance(WorkoutProto$CourseActionGroup.class, workoutProto$CourseActionGroup);
    }

    private WorkoutProto$CourseActionGroup() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addActions(WorkoutProto$CourseAction workoutProto$CourseAction) {
        workoutProto$CourseAction.getClass();
        ensureActionsIsMutable();
        this.actions_.add(workoutProto$CourseAction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllActions(Iterable<? extends WorkoutProto$CourseAction> iterable) {
        ensureActionsIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.actions_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearActionId() {
        this.bitField0_ &= -3;
        this.actionId_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearActions() {
        this.actions_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearGroupName() {
        this.bitField0_ &= -2;
        this.groupName_ = getDefaultInstance().getGroupName();
    }

    private void ensureActionsIsMutable() {
        Internal.ProtobufList<WorkoutProto$CourseAction> protobufList = this.actions_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.actions_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static WorkoutProto$CourseActionGroup getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WorkoutProto$CourseActionGroup parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$CourseActionGroup) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$CourseActionGroup parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseActionGroup) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WorkoutProto$CourseActionGroup> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeActions(int i) {
        ensureActionsIsMutable();
        this.actions_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setActionId(int i) {
        this.bitField0_ |= 2;
        this.actionId_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setActions(int i, WorkoutProto$CourseAction workoutProto$CourseAction) {
        workoutProto$CourseAction.getClass();
        ensureActionsIsMutable();
        this.actions_.set(i, workoutProto$CourseAction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGroupName(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.groupName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGroupNameBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.groupName_ = byteString.toStringUtf8();
        this.bitField0_ |= 1;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = uvp.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WorkoutProto$CourseActionGroup();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ለ\u0000\u0002ဋ\u0001\u0003\u001b", new Object[]{"bitField0_", "groupName_", "actionId_", "actions_", WorkoutProto$CourseAction.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WorkoutProto$CourseActionGroup> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WorkoutProto$CourseActionGroup.class) {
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

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseActionGroupOrBuilder
    public int getActionId() {
        return this.actionId_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseActionGroupOrBuilder
    public WorkoutProto$CourseAction getActions(int i) {
        return this.actions_.get(i);
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseActionGroupOrBuilder
    public int getActionsCount() {
        return this.actions_.size();
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseActionGroupOrBuilder
    public List<WorkoutProto$CourseAction> getActionsList() {
        return this.actions_;
    }

    public WorkoutProto$CourseActionOrBuilder getActionsOrBuilder(int i) {
        return this.actions_.get(i);
    }

    public List<? extends WorkoutProto$CourseActionOrBuilder> getActionsOrBuilderList() {
        return this.actions_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseActionGroupOrBuilder
    public String getGroupName() {
        return this.groupName_;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseActionGroupOrBuilder
    public ByteString getGroupNameBytes() {
        return ByteString.copyFromUtf8(this.groupName_);
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseActionGroupOrBuilder
    public boolean hasActionId() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$CourseActionGroupOrBuilder
    public boolean hasGroupName() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(WorkoutProto$CourseActionGroup workoutProto$CourseActionGroup) {
        return DEFAULT_INSTANCE.createBuilder(workoutProto$CourseActionGroup);
    }

    public static WorkoutProto$CourseActionGroup parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$CourseActionGroup) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$CourseActionGroup parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseActionGroup) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WorkoutProto$CourseActionGroup parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseActionGroup) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addActions(int i, WorkoutProto$CourseAction workoutProto$CourseAction) {
        workoutProto$CourseAction.getClass();
        ensureActionsIsMutable();
        this.actions_.add(i, workoutProto$CourseAction);
    }

    public static WorkoutProto$CourseActionGroup parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseActionGroup) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WorkoutProto$CourseActionGroup parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseActionGroup) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WorkoutProto$CourseActionGroup parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$CourseActionGroup) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WorkoutProto$CourseActionGroup parseFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$CourseActionGroup) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$CourseActionGroup parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$CourseActionGroup) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$CourseActionGroup parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WorkoutProto$CourseActionGroup) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WorkoutProto$CourseActionGroup parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$CourseActionGroup) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
