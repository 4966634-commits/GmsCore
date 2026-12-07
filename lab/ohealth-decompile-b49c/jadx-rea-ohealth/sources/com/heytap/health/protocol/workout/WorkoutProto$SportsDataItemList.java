package com.heytap.health.protocol.workout;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.workout.WorkoutProto$SportsDataItem;
import com.oplus.aiunit.vision.uvp;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class WorkoutProto$SportsDataItemList extends GeneratedMessageLite<WorkoutProto$SportsDataItemList, Builder> implements WorkoutProto$SportsDataItemListOrBuilder {
    private static final WorkoutProto$SportsDataItemList DEFAULT_INSTANCE;
    public static final int ITEM_FIELD_NUMBER = 1;
    private static volatile Parser<WorkoutProto$SportsDataItemList> PARSER;
    private Internal.ProtobufList<WorkoutProto$SportsDataItem> item_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<WorkoutProto$SportsDataItemList, Builder> implements WorkoutProto$SportsDataItemListOrBuilder {
        public Builder addAllItem(Iterable<? extends WorkoutProto$SportsDataItem> iterable) {
            copyOnWrite();
            ((WorkoutProto$SportsDataItemList) this.instance).addAllItem(iterable);
            return this;
        }

        public Builder addItem(WorkoutProto$SportsDataItem workoutProto$SportsDataItem) {
            copyOnWrite();
            ((WorkoutProto$SportsDataItemList) this.instance).addItem(workoutProto$SportsDataItem);
            return this;
        }

        public Builder clearItem() {
            copyOnWrite();
            ((WorkoutProto$SportsDataItemList) this.instance).clearItem();
            return this;
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$SportsDataItemListOrBuilder
        public WorkoutProto$SportsDataItem getItem(int i) {
            return ((WorkoutProto$SportsDataItemList) this.instance).getItem(i);
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$SportsDataItemListOrBuilder
        public int getItemCount() {
            return ((WorkoutProto$SportsDataItemList) this.instance).getItemCount();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$SportsDataItemListOrBuilder
        public List<WorkoutProto$SportsDataItem> getItemList() {
            return Collections.unmodifiableList(((WorkoutProto$SportsDataItemList) this.instance).getItemList());
        }

        public Builder removeItem(int i) {
            copyOnWrite();
            ((WorkoutProto$SportsDataItemList) this.instance).removeItem(i);
            return this;
        }

        public Builder setItem(int i, WorkoutProto$SportsDataItem workoutProto$SportsDataItem) {
            copyOnWrite();
            ((WorkoutProto$SportsDataItemList) this.instance).setItem(i, workoutProto$SportsDataItem);
            return this;
        }

        private Builder() {
            super(WorkoutProto$SportsDataItemList.DEFAULT_INSTANCE);
        }

        public Builder addItem(int i, WorkoutProto$SportsDataItem workoutProto$SportsDataItem) {
            copyOnWrite();
            ((WorkoutProto$SportsDataItemList) this.instance).addItem(i, workoutProto$SportsDataItem);
            return this;
        }

        public Builder setItem(int i, WorkoutProto$SportsDataItem.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$SportsDataItemList) this.instance).setItem(i, builder.build());
            return this;
        }

        public Builder addItem(WorkoutProto$SportsDataItem.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$SportsDataItemList) this.instance).addItem(builder.build());
            return this;
        }

        public Builder addItem(int i, WorkoutProto$SportsDataItem.Builder builder) {
            copyOnWrite();
            ((WorkoutProto$SportsDataItemList) this.instance).addItem(i, builder.build());
            return this;
        }
    }

    static {
        WorkoutProto$SportsDataItemList workoutProto$SportsDataItemList = new WorkoutProto$SportsDataItemList();
        DEFAULT_INSTANCE = workoutProto$SportsDataItemList;
        GeneratedMessageLite.registerDefaultInstance(WorkoutProto$SportsDataItemList.class, workoutProto$SportsDataItemList);
    }

    private WorkoutProto$SportsDataItemList() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllItem(Iterable<? extends WorkoutProto$SportsDataItem> iterable) {
        ensureItemIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.item_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addItem(WorkoutProto$SportsDataItem workoutProto$SportsDataItem) {
        workoutProto$SportsDataItem.getClass();
        ensureItemIsMutable();
        this.item_.add(workoutProto$SportsDataItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearItem() {
        this.item_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureItemIsMutable() {
        Internal.ProtobufList<WorkoutProto$SportsDataItem> protobufList = this.item_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.item_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static WorkoutProto$SportsDataItemList getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WorkoutProto$SportsDataItemList parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$SportsDataItemList) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$SportsDataItemList parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WorkoutProto$SportsDataItemList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WorkoutProto$SportsDataItemList> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeItem(int i) {
        ensureItemIsMutable();
        this.item_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setItem(int i, WorkoutProto$SportsDataItem workoutProto$SportsDataItem) {
        workoutProto$SportsDataItem.getClass();
        ensureItemIsMutable();
        this.item_.set(i, workoutProto$SportsDataItem);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = uvp.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WorkoutProto$SportsDataItemList();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"item_", WorkoutProto$SportsDataItem.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WorkoutProto$SportsDataItemList> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WorkoutProto$SportsDataItemList.class) {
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

    @Override // com.heytap.health.protocol.workout.WorkoutProto$SportsDataItemListOrBuilder
    public WorkoutProto$SportsDataItem getItem(int i) {
        return this.item_.get(i);
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$SportsDataItemListOrBuilder
    public int getItemCount() {
        return this.item_.size();
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$SportsDataItemListOrBuilder
    public List<WorkoutProto$SportsDataItem> getItemList() {
        return this.item_;
    }

    public WorkoutProto$SportsDataItemOrBuilder getItemOrBuilder(int i) {
        return this.item_.get(i);
    }

    public List<? extends WorkoutProto$SportsDataItemOrBuilder> getItemOrBuilderList() {
        return this.item_;
    }

    public static Builder newBuilder(WorkoutProto$SportsDataItemList workoutProto$SportsDataItemList) {
        return DEFAULT_INSTANCE.createBuilder(workoutProto$SportsDataItemList);
    }

    public static WorkoutProto$SportsDataItemList parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$SportsDataItemList) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$SportsDataItemList parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$SportsDataItemList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WorkoutProto$SportsDataItemList parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WorkoutProto$SportsDataItemList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addItem(int i, WorkoutProto$SportsDataItem workoutProto$SportsDataItem) {
        workoutProto$SportsDataItem.getClass();
        ensureItemIsMutable();
        this.item_.add(i, workoutProto$SportsDataItem);
    }

    public static WorkoutProto$SportsDataItemList parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$SportsDataItemList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WorkoutProto$SportsDataItemList parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WorkoutProto$SportsDataItemList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WorkoutProto$SportsDataItemList parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$SportsDataItemList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WorkoutProto$SportsDataItemList parseFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$SportsDataItemList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$SportsDataItemList parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$SportsDataItemList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$SportsDataItemList parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WorkoutProto$SportsDataItemList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WorkoutProto$SportsDataItemList parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$SportsDataItemList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
