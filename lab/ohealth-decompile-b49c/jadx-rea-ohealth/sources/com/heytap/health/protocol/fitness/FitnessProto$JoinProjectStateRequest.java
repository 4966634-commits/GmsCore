package com.heytap.health.protocol.fitness;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.fitness.FitnessProto$JoinProjectItem;
import com.oplus.aiunit.vision.gv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class FitnessProto$JoinProjectStateRequest extends GeneratedMessageLite<FitnessProto$JoinProjectStateRequest, Builder> implements FitnessProto$JoinProjectStateRequestOrBuilder {
    private static final FitnessProto$JoinProjectStateRequest DEFAULT_INSTANCE;
    public static final int ITEMS_FIELD_NUMBER = 2;
    private static volatile Parser<FitnessProto$JoinProjectStateRequest> PARSER = null;
    public static final int TYPE_FIELD_NUMBER = 1;
    private Internal.ProtobufList<FitnessProto$JoinProjectItem> items_ = GeneratedMessageLite.emptyProtobufList();
    private int type_;

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProto$JoinProjectStateRequest, Builder> implements FitnessProto$JoinProjectStateRequestOrBuilder {
        public Builder addAllItems(Iterable<? extends FitnessProto$JoinProjectItem> iterable) {
            copyOnWrite();
            ((FitnessProto$JoinProjectStateRequest) this.instance).addAllItems(iterable);
            return this;
        }

        public Builder addItems(FitnessProto$JoinProjectItem fitnessProto$JoinProjectItem) {
            copyOnWrite();
            ((FitnessProto$JoinProjectStateRequest) this.instance).addItems(fitnessProto$JoinProjectItem);
            return this;
        }

        public Builder clearItems() {
            copyOnWrite();
            ((FitnessProto$JoinProjectStateRequest) this.instance).clearItems();
            return this;
        }

        public Builder clearType() {
            copyOnWrite();
            ((FitnessProto$JoinProjectStateRequest) this.instance).clearType();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$JoinProjectStateRequestOrBuilder
        public FitnessProto$JoinProjectItem getItems(int i) {
            return ((FitnessProto$JoinProjectStateRequest) this.instance).getItems(i);
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$JoinProjectStateRequestOrBuilder
        public int getItemsCount() {
            return ((FitnessProto$JoinProjectStateRequest) this.instance).getItemsCount();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$JoinProjectStateRequestOrBuilder
        public List<FitnessProto$JoinProjectItem> getItemsList() {
            return Collections.unmodifiableList(((FitnessProto$JoinProjectStateRequest) this.instance).getItemsList());
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$JoinProjectStateRequestOrBuilder
        public int getType() {
            return ((FitnessProto$JoinProjectStateRequest) this.instance).getType();
        }

        public Builder removeItems(int i) {
            copyOnWrite();
            ((FitnessProto$JoinProjectStateRequest) this.instance).removeItems(i);
            return this;
        }

        public Builder setItems(int i, FitnessProto$JoinProjectItem fitnessProto$JoinProjectItem) {
            copyOnWrite();
            ((FitnessProto$JoinProjectStateRequest) this.instance).setItems(i, fitnessProto$JoinProjectItem);
            return this;
        }

        public Builder setType(int i) {
            copyOnWrite();
            ((FitnessProto$JoinProjectStateRequest) this.instance).setType(i);
            return this;
        }

        private Builder() {
            super(FitnessProto$JoinProjectStateRequest.DEFAULT_INSTANCE);
        }

        public Builder addItems(int i, FitnessProto$JoinProjectItem fitnessProto$JoinProjectItem) {
            copyOnWrite();
            ((FitnessProto$JoinProjectStateRequest) this.instance).addItems(i, fitnessProto$JoinProjectItem);
            return this;
        }

        public Builder setItems(int i, FitnessProto$JoinProjectItem.Builder builder) {
            copyOnWrite();
            ((FitnessProto$JoinProjectStateRequest) this.instance).setItems(i, builder.build());
            return this;
        }

        public Builder addItems(FitnessProto$JoinProjectItem.Builder builder) {
            copyOnWrite();
            ((FitnessProto$JoinProjectStateRequest) this.instance).addItems(builder.build());
            return this;
        }

        public Builder addItems(int i, FitnessProto$JoinProjectItem.Builder builder) {
            copyOnWrite();
            ((FitnessProto$JoinProjectStateRequest) this.instance).addItems(i, builder.build());
            return this;
        }
    }

    static {
        FitnessProto$JoinProjectStateRequest fitnessProto$JoinProjectStateRequest = new FitnessProto$JoinProjectStateRequest();
        DEFAULT_INSTANCE = fitnessProto$JoinProjectStateRequest;
        GeneratedMessageLite.registerDefaultInstance(FitnessProto$JoinProjectStateRequest.class, fitnessProto$JoinProjectStateRequest);
    }

    private FitnessProto$JoinProjectStateRequest() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllItems(Iterable<? extends FitnessProto$JoinProjectItem> iterable) {
        ensureItemsIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.items_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addItems(FitnessProto$JoinProjectItem fitnessProto$JoinProjectItem) {
        fitnessProto$JoinProjectItem.getClass();
        ensureItemsIsMutable();
        this.items_.add(fitnessProto$JoinProjectItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearItems() {
        this.items_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearType() {
        this.type_ = 0;
    }

    private void ensureItemsIsMutable() {
        Internal.ProtobufList<FitnessProto$JoinProjectItem> protobufList = this.items_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.items_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static FitnessProto$JoinProjectStateRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProto$JoinProjectStateRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$JoinProjectStateRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$JoinProjectStateRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProto$JoinProjectStateRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProto$JoinProjectStateRequest> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeItems(int i) {
        ensureItemsIsMutable();
        this.items_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setItems(int i, FitnessProto$JoinProjectItem fitnessProto$JoinProjectItem) {
        fitnessProto$JoinProjectItem.getClass();
        ensureItemsIsMutable();
        this.items_.set(i, fitnessProto$JoinProjectItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setType(int i) {
        this.type_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = gv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProto$JoinProjectStateRequest();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"type_", "items_", FitnessProto$JoinProjectItem.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProto$JoinProjectStateRequest> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProto$JoinProjectStateRequest.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProto$JoinProjectStateRequestOrBuilder
    public FitnessProto$JoinProjectItem getItems(int i) {
        return this.items_.get(i);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$JoinProjectStateRequestOrBuilder
    public int getItemsCount() {
        return this.items_.size();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$JoinProjectStateRequestOrBuilder
    public List<FitnessProto$JoinProjectItem> getItemsList() {
        return this.items_;
    }

    public FitnessProto$JoinProjectItemOrBuilder getItemsOrBuilder(int i) {
        return this.items_.get(i);
    }

    public List<? extends FitnessProto$JoinProjectItemOrBuilder> getItemsOrBuilderList() {
        return this.items_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$JoinProjectStateRequestOrBuilder
    public int getType() {
        return this.type_;
    }

    public static Builder newBuilder(FitnessProto$JoinProjectStateRequest fitnessProto$JoinProjectStateRequest) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProto$JoinProjectStateRequest);
    }

    public static FitnessProto$JoinProjectStateRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$JoinProjectStateRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$JoinProjectStateRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$JoinProjectStateRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProto$JoinProjectStateRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProto$JoinProjectStateRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addItems(int i, FitnessProto$JoinProjectItem fitnessProto$JoinProjectItem) {
        fitnessProto$JoinProjectItem.getClass();
        ensureItemsIsMutable();
        this.items_.add(i, fitnessProto$JoinProjectItem);
    }

    public static FitnessProto$JoinProjectStateRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$JoinProjectStateRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProto$JoinProjectStateRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProto$JoinProjectStateRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProto$JoinProjectStateRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$JoinProjectStateRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProto$JoinProjectStateRequest parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$JoinProjectStateRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$JoinProjectStateRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$JoinProjectStateRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$JoinProjectStateRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProto$JoinProjectStateRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProto$JoinProjectStateRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$JoinProjectStateRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
