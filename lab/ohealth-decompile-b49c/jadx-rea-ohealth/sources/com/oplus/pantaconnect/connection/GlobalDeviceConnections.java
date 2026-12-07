package com.oplus.pantaconnect.connection;

import com.google.protobuf.AbstractMessage;
import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.Parser;
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.oplus.aiunit.vision.wy3;
import com.oplus.pantaconnect.connection.GlobalDeviceConnectionItem;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes12.dex */
public final class GlobalDeviceConnections extends GeneratedMessageV3 implements GlobalDeviceConnectionsOrBuilder {
    public static final int DATA_FIELD_NUMBER = 1;
    private static final GlobalDeviceConnections DEFAULT_INSTANCE = new GlobalDeviceConnections();
    private static final Parser<GlobalDeviceConnections> PARSER = new a();
    private static final long serialVersionUID = 0;
    private List<GlobalDeviceConnectionItem> data_;
    private byte memoizedIsInitialized;

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements GlobalDeviceConnectionsOrBuilder {
        private int bitField0_;
        private RepeatedFieldBuilderV3<GlobalDeviceConnectionItem, GlobalDeviceConnectionItem.Builder, GlobalDeviceConnectionItemOrBuilder> dataBuilder_;
        private List<GlobalDeviceConnectionItem> data_;

        public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, a aVar) {
            this(builderParent);
        }

        private void buildPartial0(GlobalDeviceConnections globalDeviceConnections) {
        }

        private void buildPartialRepeatedFields(GlobalDeviceConnections globalDeviceConnections) {
            RepeatedFieldBuilderV3<GlobalDeviceConnectionItem, GlobalDeviceConnectionItem.Builder, GlobalDeviceConnectionItemOrBuilder> repeatedFieldBuilderV3 = this.dataBuilder_;
            if (repeatedFieldBuilderV3 != null) {
                globalDeviceConnections.data_ = repeatedFieldBuilderV3.build();
                return;
            }
            if ((this.bitField0_ & 1) != 0) {
                this.data_ = Collections.unmodifiableList(this.data_);
                this.bitField0_ &= -2;
            }
            globalDeviceConnections.data_ = this.data_;
        }

        private void ensureDataIsMutable() {
            if ((this.bitField0_ & 1) == 0) {
                this.data_ = new ArrayList(this.data_);
                this.bitField0_ |= 1;
            }
        }

        private RepeatedFieldBuilderV3<GlobalDeviceConnectionItem, GlobalDeviceConnectionItem.Builder, GlobalDeviceConnectionItemOrBuilder> getDataFieldBuilder() {
            if (this.dataBuilder_ == null) {
                this.dataBuilder_ = new RepeatedFieldBuilderV3<>(this.data_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                this.data_ = null;
            }
            return this.dataBuilder_;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return wy3.i;
        }

        public Builder addAllData(Iterable<? extends GlobalDeviceConnectionItem> iterable) {
            RepeatedFieldBuilderV3<GlobalDeviceConnectionItem, GlobalDeviceConnectionItem.Builder, GlobalDeviceConnectionItemOrBuilder> repeatedFieldBuilderV3 = this.dataBuilder_;
            if (repeatedFieldBuilderV3 != null) {
                repeatedFieldBuilderV3.addAllMessages(iterable);
                return this;
            }
            ensureDataIsMutable();
            AbstractMessageLite.Builder.addAll((Iterable) iterable, (List) this.data_);
            onChanged();
            return this;
        }

        public Builder addData(GlobalDeviceConnectionItem globalDeviceConnectionItem) {
            RepeatedFieldBuilderV3<GlobalDeviceConnectionItem, GlobalDeviceConnectionItem.Builder, GlobalDeviceConnectionItemOrBuilder> repeatedFieldBuilderV3 = this.dataBuilder_;
            if (repeatedFieldBuilderV3 != null) {
                repeatedFieldBuilderV3.addMessage(globalDeviceConnectionItem);
                return this;
            }
            globalDeviceConnectionItem.getClass();
            ensureDataIsMutable();
            this.data_.add(globalDeviceConnectionItem);
            onChanged();
            return this;
        }

        public GlobalDeviceConnectionItem.Builder addDataBuilder() {
            return (GlobalDeviceConnectionItem.Builder) getDataFieldBuilder().addBuilder(GlobalDeviceConnectionItem.getDefaultInstance());
        }

        public Builder clearData() {
            RepeatedFieldBuilderV3<GlobalDeviceConnectionItem, GlobalDeviceConnectionItem.Builder, GlobalDeviceConnectionItemOrBuilder> repeatedFieldBuilderV3 = this.dataBuilder_;
            if (repeatedFieldBuilderV3 != null) {
                repeatedFieldBuilderV3.clear();
                return this;
            }
            this.data_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        @Override // com.oplus.pantaconnect.connection.GlobalDeviceConnectionsOrBuilder
        public GlobalDeviceConnectionItem getData(int i) {
            RepeatedFieldBuilderV3<GlobalDeviceConnectionItem, GlobalDeviceConnectionItem.Builder, GlobalDeviceConnectionItemOrBuilder> repeatedFieldBuilderV3 = this.dataBuilder_;
            return repeatedFieldBuilderV3 == null ? this.data_.get(i) : (GlobalDeviceConnectionItem) repeatedFieldBuilderV3.getMessage(i);
        }

        public GlobalDeviceConnectionItem.Builder getDataBuilder(int i) {
            return (GlobalDeviceConnectionItem.Builder) getDataFieldBuilder().getBuilder(i);
        }

        public List<GlobalDeviceConnectionItem.Builder> getDataBuilderList() {
            return getDataFieldBuilder().getBuilderList();
        }

        @Override // com.oplus.pantaconnect.connection.GlobalDeviceConnectionsOrBuilder
        public int getDataCount() {
            RepeatedFieldBuilderV3<GlobalDeviceConnectionItem, GlobalDeviceConnectionItem.Builder, GlobalDeviceConnectionItemOrBuilder> repeatedFieldBuilderV3 = this.dataBuilder_;
            return repeatedFieldBuilderV3 == null ? this.data_.size() : repeatedFieldBuilderV3.getCount();
        }

        @Override // com.oplus.pantaconnect.connection.GlobalDeviceConnectionsOrBuilder
        public List<GlobalDeviceConnectionItem> getDataList() {
            RepeatedFieldBuilderV3<GlobalDeviceConnectionItem, GlobalDeviceConnectionItem.Builder, GlobalDeviceConnectionItemOrBuilder> repeatedFieldBuilderV3 = this.dataBuilder_;
            return repeatedFieldBuilderV3 == null ? Collections.unmodifiableList(this.data_) : repeatedFieldBuilderV3.getMessageList();
        }

        @Override // com.oplus.pantaconnect.connection.GlobalDeviceConnectionsOrBuilder
        public GlobalDeviceConnectionItemOrBuilder getDataOrBuilder(int i) {
            RepeatedFieldBuilderV3<GlobalDeviceConnectionItem, GlobalDeviceConnectionItem.Builder, GlobalDeviceConnectionItemOrBuilder> repeatedFieldBuilderV3 = this.dataBuilder_;
            return repeatedFieldBuilderV3 == null ? this.data_.get(i) : (GlobalDeviceConnectionItemOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(i);
        }

        @Override // com.oplus.pantaconnect.connection.GlobalDeviceConnectionsOrBuilder
        public List<? extends GlobalDeviceConnectionItemOrBuilder> getDataOrBuilderList() {
            RepeatedFieldBuilderV3<GlobalDeviceConnectionItem, GlobalDeviceConnectionItem.Builder, GlobalDeviceConnectionItemOrBuilder> repeatedFieldBuilderV3 = this.dataBuilder_;
            return repeatedFieldBuilderV3 != null ? repeatedFieldBuilderV3.getMessageOrBuilderList() : Collections.unmodifiableList(this.data_);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return wy3.i;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return wy3.j.ensureFieldAccessorsInitialized(GlobalDeviceConnections.class, Builder.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder removeData(int i) {
            RepeatedFieldBuilderV3<GlobalDeviceConnectionItem, GlobalDeviceConnectionItem.Builder, GlobalDeviceConnectionItemOrBuilder> repeatedFieldBuilderV3 = this.dataBuilder_;
            if (repeatedFieldBuilderV3 != null) {
                repeatedFieldBuilderV3.remove(i);
                return this;
            }
            ensureDataIsMutable();
            this.data_.remove(i);
            onChanged();
            return this;
        }

        public Builder setData(int i, GlobalDeviceConnectionItem globalDeviceConnectionItem) {
            RepeatedFieldBuilderV3<GlobalDeviceConnectionItem, GlobalDeviceConnectionItem.Builder, GlobalDeviceConnectionItemOrBuilder> repeatedFieldBuilderV3 = this.dataBuilder_;
            if (repeatedFieldBuilderV3 != null) {
                repeatedFieldBuilderV3.setMessage(i, globalDeviceConnectionItem);
                return this;
            }
            globalDeviceConnectionItem.getClass();
            ensureDataIsMutable();
            this.data_.set(i, globalDeviceConnectionItem);
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(a aVar) {
            this();
        }

        private Builder() {
            this.data_ = Collections.EMPTY_LIST;
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public GlobalDeviceConnections build() {
            GlobalDeviceConnections globalDeviceConnectionsBuildPartial = buildPartial();
            if (globalDeviceConnectionsBuildPartial.isInitialized()) {
                return globalDeviceConnectionsBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) globalDeviceConnectionsBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public GlobalDeviceConnections buildPartial() {
            GlobalDeviceConnections globalDeviceConnections = new GlobalDeviceConnections(this, null);
            buildPartialRepeatedFields(globalDeviceConnections);
            if (this.bitField0_ != 0) {
                buildPartial0(globalDeviceConnections);
            }
            onBuilt();
            return globalDeviceConnections;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public GlobalDeviceConnections getDefaultInstanceForType() {
            return GlobalDeviceConnections.getDefaultInstance();
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
        public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder) super.setUnknownFields(unknownFieldSet);
        }

        public GlobalDeviceConnectionItem.Builder addDataBuilder(int i) {
            return (GlobalDeviceConnectionItem.Builder) getDataFieldBuilder().addBuilder(i, GlobalDeviceConnectionItem.getDefaultInstance());
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public final Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder) super.mergeUnknownFields(unknownFieldSet);
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.data_ = Collections.EMPTY_LIST;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public Builder clear() {
            super.clear();
            this.bitField0_ = 0;
            RepeatedFieldBuilderV3<GlobalDeviceConnectionItem, GlobalDeviceConnectionItem.Builder, GlobalDeviceConnectionItemOrBuilder> repeatedFieldBuilderV3 = this.dataBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                this.data_ = Collections.EMPTY_LIST;
            } else {
                this.data_ = null;
                repeatedFieldBuilderV3.clear();
            }
            this.bitField0_ &= -2;
            return this;
        }

        public Builder addData(int i, GlobalDeviceConnectionItem globalDeviceConnectionItem) {
            RepeatedFieldBuilderV3<GlobalDeviceConnectionItem, GlobalDeviceConnectionItem.Builder, GlobalDeviceConnectionItemOrBuilder> repeatedFieldBuilderV3 = this.dataBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                globalDeviceConnectionItem.getClass();
                ensureDataIsMutable();
                this.data_.add(i, globalDeviceConnectionItem);
                onChanged();
                return this;
            }
            repeatedFieldBuilderV3.addMessage(i, globalDeviceConnectionItem);
            return this;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof GlobalDeviceConnections) {
                return mergeFrom((GlobalDeviceConnections) message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder setData(int i, GlobalDeviceConnectionItem.Builder builder) {
            RepeatedFieldBuilderV3<GlobalDeviceConnectionItem, GlobalDeviceConnectionItem.Builder, GlobalDeviceConnectionItemOrBuilder> repeatedFieldBuilderV3 = this.dataBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                ensureDataIsMutable();
                this.data_.set(i, builder.build());
                onChanged();
                return this;
            }
            repeatedFieldBuilderV3.setMessage(i, builder.build());
            return this;
        }

        public Builder mergeFrom(GlobalDeviceConnections globalDeviceConnections) {
            if (globalDeviceConnections == GlobalDeviceConnections.getDefaultInstance()) {
                return this;
            }
            if (this.dataBuilder_ == null) {
                if (!globalDeviceConnections.data_.isEmpty()) {
                    if (this.data_.isEmpty()) {
                        this.data_ = globalDeviceConnections.data_;
                        this.bitField0_ &= -2;
                    } else {
                        ensureDataIsMutable();
                        this.data_.addAll(globalDeviceConnections.data_);
                    }
                    onChanged();
                }
            } else if (!globalDeviceConnections.data_.isEmpty()) {
                if (this.dataBuilder_.isEmpty()) {
                    this.dataBuilder_.dispose();
                    this.dataBuilder_ = null;
                    this.data_ = globalDeviceConnections.data_;
                    this.bitField0_ &= -2;
                    this.dataBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getDataFieldBuilder() : null;
                } else {
                    this.dataBuilder_.addAllMessages(globalDeviceConnections.data_);
                }
            }
            mergeUnknownFields(globalDeviceConnections.getUnknownFields());
            onChanged();
            return this;
        }

        public Builder addData(GlobalDeviceConnectionItem.Builder builder) {
            RepeatedFieldBuilderV3<GlobalDeviceConnectionItem, GlobalDeviceConnectionItem.Builder, GlobalDeviceConnectionItemOrBuilder> repeatedFieldBuilderV3 = this.dataBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                ensureDataIsMutable();
                this.data_.add(builder.build());
                onChanged();
                return this;
            }
            repeatedFieldBuilderV3.addMessage(builder.build());
            return this;
        }

        public Builder addData(int i, GlobalDeviceConnectionItem.Builder builder) {
            RepeatedFieldBuilderV3<GlobalDeviceConnectionItem, GlobalDeviceConnectionItem.Builder, GlobalDeviceConnectionItemOrBuilder> repeatedFieldBuilderV3 = this.dataBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                ensureDataIsMutable();
                this.data_.add(i, builder.build());
                onChanged();
                return this;
            }
            repeatedFieldBuilderV3.addMessage(i, builder.build());
            return this;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            extensionRegistryLite.getClass();
            boolean z = false;
            while (!z) {
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag != 10) {
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            } else {
                                GlobalDeviceConnectionItem globalDeviceConnectionItem = (GlobalDeviceConnectionItem) codedInputStream.readMessage(GlobalDeviceConnectionItem.parser(), extensionRegistryLite);
                                RepeatedFieldBuilderV3<GlobalDeviceConnectionItem, GlobalDeviceConnectionItem.Builder, GlobalDeviceConnectionItemOrBuilder> repeatedFieldBuilderV3 = this.dataBuilder_;
                                if (repeatedFieldBuilderV3 == null) {
                                    ensureDataIsMutable();
                                    this.data_.add(globalDeviceConnectionItem);
                                } else {
                                    repeatedFieldBuilderV3.addMessage(globalDeviceConnectionItem);
                                }
                            }
                        }
                        z = true;
                    } catch (InvalidProtocolBufferException e) {
                        throw e.unwrapIOException();
                    }
                } catch (Throwable th) {
                    onChanged();
                    throw th;
                }
            }
            onChanged();
            return this;
        }
    }

    public class a extends AbstractParser<GlobalDeviceConnections> {
        @Override // com.google.protobuf.Parser
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public GlobalDeviceConnections parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = GlobalDeviceConnections.newBuilder();
            try {
                builderNewBuilder.mergeFrom(codedInputStream, extensionRegistryLite);
                return builderNewBuilder.buildPartial();
            } catch (InvalidProtocolBufferException e) {
                throw e.setUnfinishedMessage(builderNewBuilder.buildPartial());
            } catch (UninitializedMessageException e2) {
                throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.buildPartial());
            } catch (IOException e3) {
                throw new InvalidProtocolBufferException(e3).setUnfinishedMessage(builderNewBuilder.buildPartial());
            }
        }
    }

    public /* synthetic */ GlobalDeviceConnections(GeneratedMessageV3.Builder builder, a aVar) {
        this(builder);
    }

    public static GlobalDeviceConnections getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return wy3.i;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static GlobalDeviceConnections parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (GlobalDeviceConnections) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static GlobalDeviceConnections parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<GlobalDeviceConnections> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GlobalDeviceConnections)) {
            return super.equals(obj);
        }
        GlobalDeviceConnections globalDeviceConnections = (GlobalDeviceConnections) obj;
        return getDataList().equals(globalDeviceConnections.getDataList()) && getUnknownFields().equals(globalDeviceConnections.getUnknownFields());
    }

    @Override // com.oplus.pantaconnect.connection.GlobalDeviceConnectionsOrBuilder
    public GlobalDeviceConnectionItem getData(int i) {
        return this.data_.get(i);
    }

    @Override // com.oplus.pantaconnect.connection.GlobalDeviceConnectionsOrBuilder
    public int getDataCount() {
        return this.data_.size();
    }

    @Override // com.oplus.pantaconnect.connection.GlobalDeviceConnectionsOrBuilder
    public List<GlobalDeviceConnectionItem> getDataList() {
        return this.data_;
    }

    @Override // com.oplus.pantaconnect.connection.GlobalDeviceConnectionsOrBuilder
    public GlobalDeviceConnectionItemOrBuilder getDataOrBuilder(int i) {
        return this.data_.get(i);
    }

    @Override // com.oplus.pantaconnect.connection.GlobalDeviceConnectionsOrBuilder
    public List<? extends GlobalDeviceConnectionItemOrBuilder> getDataOrBuilderList() {
        return this.data_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<GlobalDeviceConnections> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int iComputeMessageSize = 0;
        for (int i2 = 0; i2 < this.data_.size(); i2++) {
            iComputeMessageSize += CodedOutputStream.computeMessageSize(1, this.data_.get(i2));
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeMessageSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (getDataCount() > 0) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + getDataList().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return wy3.j.ensureFieldAccessorsInitialized(GlobalDeviceConnections.class, Builder.class);
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
        byte b = this.memoizedIsInitialized;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        this.memoizedIsInitialized = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new GlobalDeviceConnections();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        for (int i = 0; i < this.data_.size(); i++) {
            codedOutputStream.writeMessage(1, this.data_.get(i));
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    private GlobalDeviceConnections(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(GlobalDeviceConnections globalDeviceConnections) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(globalDeviceConnections);
    }

    public static GlobalDeviceConnections parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static GlobalDeviceConnections parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (GlobalDeviceConnections) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static GlobalDeviceConnections parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public GlobalDeviceConnections getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        a aVar = null;
        return this == DEFAULT_INSTANCE ? new Builder(aVar) : new Builder(aVar).mergeFrom(this);
    }

    private GlobalDeviceConnections() {
        this.memoizedIsInitialized = (byte) -1;
        this.data_ = Collections.EMPTY_LIST;
    }

    public static GlobalDeviceConnections parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static GlobalDeviceConnections parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent, null);
    }

    public static GlobalDeviceConnections parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    public static GlobalDeviceConnections parseFrom(InputStream inputStream) throws IOException {
        return (GlobalDeviceConnections) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static GlobalDeviceConnections parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (GlobalDeviceConnections) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static GlobalDeviceConnections parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (GlobalDeviceConnections) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static GlobalDeviceConnections parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (GlobalDeviceConnections) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
