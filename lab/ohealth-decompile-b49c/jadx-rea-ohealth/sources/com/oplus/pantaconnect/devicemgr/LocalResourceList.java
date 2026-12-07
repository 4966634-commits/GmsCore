package com.oplus.pantaconnect.devicemgr;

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
import com.oplus.aiunit.vision.a76;
import com.oplus.pantaconnect.agents.carambola;
import com.oplus.pantaconnect.devicemgr.LocalResourceInfo;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes12.dex */
public final class LocalResourceList extends GeneratedMessageV3 implements LocalResourceListOrBuilder {
    private static final LocalResourceList DEFAULT_INSTANCE = new LocalResourceList();
    private static final Parser<LocalResourceList> PARSER = new a();
    public static final int RESOURCEINFOS_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private byte memoizedIsInitialized;
    private List<LocalResourceInfo> resourceInfos_;

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements LocalResourceListOrBuilder {
        private int bitField0_;
        private RepeatedFieldBuilderV3<LocalResourceInfo, LocalResourceInfo.Builder, LocalResourceInfoOrBuilder> resourceInfosBuilder_;
        private List<LocalResourceInfo> resourceInfos_;

        public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, a aVar) {
            this(builderParent);
        }

        private void buildPartial0(LocalResourceList localResourceList) {
        }

        private void buildPartialRepeatedFields(LocalResourceList localResourceList) {
            RepeatedFieldBuilderV3<LocalResourceInfo, LocalResourceInfo.Builder, LocalResourceInfoOrBuilder> repeatedFieldBuilderV3 = this.resourceInfosBuilder_;
            if (repeatedFieldBuilderV3 != null) {
                localResourceList.resourceInfos_ = repeatedFieldBuilderV3.build();
                return;
            }
            if ((this.bitField0_ & 1) != 0) {
                this.resourceInfos_ = Collections.unmodifiableList(this.resourceInfos_);
                this.bitField0_ &= -2;
            }
            localResourceList.resourceInfos_ = this.resourceInfos_;
        }

        private void ensureResourceInfosIsMutable() {
            if ((this.bitField0_ & 1) == 0) {
                this.resourceInfos_ = new ArrayList(this.resourceInfos_);
                this.bitField0_ |= 1;
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return a76.i;
        }

        private RepeatedFieldBuilderV3<LocalResourceInfo, LocalResourceInfo.Builder, LocalResourceInfoOrBuilder> getResourceInfosFieldBuilder() {
            if (this.resourceInfosBuilder_ == null) {
                this.resourceInfosBuilder_ = new RepeatedFieldBuilderV3<>(this.resourceInfos_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                this.resourceInfos_ = null;
            }
            return this.resourceInfosBuilder_;
        }

        public Builder addAllResourceInfos(Iterable<? extends LocalResourceInfo> iterable) {
            RepeatedFieldBuilderV3<LocalResourceInfo, LocalResourceInfo.Builder, LocalResourceInfoOrBuilder> repeatedFieldBuilderV3 = this.resourceInfosBuilder_;
            if (repeatedFieldBuilderV3 != null) {
                repeatedFieldBuilderV3.addAllMessages(iterable);
                return this;
            }
            ensureResourceInfosIsMutable();
            AbstractMessageLite.Builder.addAll((Iterable) iterable, (List) this.resourceInfos_);
            onChanged();
            return this;
        }

        public Builder addResourceInfos(LocalResourceInfo localResourceInfo) {
            RepeatedFieldBuilderV3<LocalResourceInfo, LocalResourceInfo.Builder, LocalResourceInfoOrBuilder> repeatedFieldBuilderV3 = this.resourceInfosBuilder_;
            if (repeatedFieldBuilderV3 != null) {
                repeatedFieldBuilderV3.addMessage(localResourceInfo);
                return this;
            }
            localResourceInfo.getClass();
            ensureResourceInfosIsMutable();
            this.resourceInfos_.add(localResourceInfo);
            onChanged();
            return this;
        }

        public LocalResourceInfo.Builder addResourceInfosBuilder() {
            return (LocalResourceInfo.Builder) getResourceInfosFieldBuilder().addBuilder(LocalResourceInfo.getDefaultInstance());
        }

        public Builder clearResourceInfos() {
            RepeatedFieldBuilderV3<LocalResourceInfo, LocalResourceInfo.Builder, LocalResourceInfoOrBuilder> repeatedFieldBuilderV3 = this.resourceInfosBuilder_;
            if (repeatedFieldBuilderV3 != null) {
                repeatedFieldBuilderV3.clear();
                return this;
            }
            this.resourceInfos_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return a76.i;
        }

        @Override // com.oplus.pantaconnect.devicemgr.LocalResourceListOrBuilder
        public LocalResourceInfo getResourceInfos(int i) {
            RepeatedFieldBuilderV3<LocalResourceInfo, LocalResourceInfo.Builder, LocalResourceInfoOrBuilder> repeatedFieldBuilderV3 = this.resourceInfosBuilder_;
            return repeatedFieldBuilderV3 == null ? this.resourceInfos_.get(i) : (LocalResourceInfo) repeatedFieldBuilderV3.getMessage(i);
        }

        public LocalResourceInfo.Builder getResourceInfosBuilder(int i) {
            return (LocalResourceInfo.Builder) getResourceInfosFieldBuilder().getBuilder(i);
        }

        public List<LocalResourceInfo.Builder> getResourceInfosBuilderList() {
            return getResourceInfosFieldBuilder().getBuilderList();
        }

        @Override // com.oplus.pantaconnect.devicemgr.LocalResourceListOrBuilder
        public int getResourceInfosCount() {
            RepeatedFieldBuilderV3<LocalResourceInfo, LocalResourceInfo.Builder, LocalResourceInfoOrBuilder> repeatedFieldBuilderV3 = this.resourceInfosBuilder_;
            return repeatedFieldBuilderV3 == null ? this.resourceInfos_.size() : repeatedFieldBuilderV3.getCount();
        }

        @Override // com.oplus.pantaconnect.devicemgr.LocalResourceListOrBuilder
        public List<LocalResourceInfo> getResourceInfosList() {
            RepeatedFieldBuilderV3<LocalResourceInfo, LocalResourceInfo.Builder, LocalResourceInfoOrBuilder> repeatedFieldBuilderV3 = this.resourceInfosBuilder_;
            return repeatedFieldBuilderV3 == null ? Collections.unmodifiableList(this.resourceInfos_) : repeatedFieldBuilderV3.getMessageList();
        }

        @Override // com.oplus.pantaconnect.devicemgr.LocalResourceListOrBuilder
        public LocalResourceInfoOrBuilder getResourceInfosOrBuilder(int i) {
            RepeatedFieldBuilderV3<LocalResourceInfo, LocalResourceInfo.Builder, LocalResourceInfoOrBuilder> repeatedFieldBuilderV3 = this.resourceInfosBuilder_;
            return repeatedFieldBuilderV3 == null ? this.resourceInfos_.get(i) : (LocalResourceInfoOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(i);
        }

        @Override // com.oplus.pantaconnect.devicemgr.LocalResourceListOrBuilder
        public List<? extends LocalResourceInfoOrBuilder> getResourceInfosOrBuilderList() {
            RepeatedFieldBuilderV3<LocalResourceInfo, LocalResourceInfo.Builder, LocalResourceInfoOrBuilder> repeatedFieldBuilderV3 = this.resourceInfosBuilder_;
            return repeatedFieldBuilderV3 != null ? repeatedFieldBuilderV3.getMessageOrBuilderList() : Collections.unmodifiableList(this.resourceInfos_);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return a76.j.ensureFieldAccessorsInitialized(LocalResourceList.class, Builder.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder removeResourceInfos(int i) {
            RepeatedFieldBuilderV3<LocalResourceInfo, LocalResourceInfo.Builder, LocalResourceInfoOrBuilder> repeatedFieldBuilderV3 = this.resourceInfosBuilder_;
            if (repeatedFieldBuilderV3 != null) {
                repeatedFieldBuilderV3.remove(i);
                return this;
            }
            ensureResourceInfosIsMutable();
            this.resourceInfos_.remove(i);
            onChanged();
            return this;
        }

        public Builder setResourceInfos(int i, LocalResourceInfo localResourceInfo) {
            RepeatedFieldBuilderV3<LocalResourceInfo, LocalResourceInfo.Builder, LocalResourceInfoOrBuilder> repeatedFieldBuilderV3 = this.resourceInfosBuilder_;
            if (repeatedFieldBuilderV3 != null) {
                repeatedFieldBuilderV3.setMessage(i, localResourceInfo);
                return this;
            }
            localResourceInfo.getClass();
            ensureResourceInfosIsMutable();
            this.resourceInfos_.set(i, localResourceInfo);
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(a aVar) {
            this();
        }

        private Builder() {
            this.resourceInfos_ = Collections.EMPTY_LIST;
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public LocalResourceList build() {
            LocalResourceList localResourceListBuildPartial = buildPartial();
            if (localResourceListBuildPartial.isInitialized()) {
                return localResourceListBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) localResourceListBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public LocalResourceList buildPartial() {
            LocalResourceList localResourceList = new LocalResourceList(this, null);
            buildPartialRepeatedFields(localResourceList);
            if (this.bitField0_ != 0) {
                buildPartial0(localResourceList);
            }
            onBuilt();
            return localResourceList;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public LocalResourceList getDefaultInstanceForType() {
            return LocalResourceList.getDefaultInstance();
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
        public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder) super.setUnknownFields(unknownFieldSet);
        }

        public LocalResourceInfo.Builder addResourceInfosBuilder(int i) {
            return (LocalResourceInfo.Builder) getResourceInfosFieldBuilder().addBuilder(i, LocalResourceInfo.getDefaultInstance());
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public final Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder) super.mergeUnknownFields(unknownFieldSet);
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.resourceInfos_ = Collections.EMPTY_LIST;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public Builder clear() {
            super.clear();
            this.bitField0_ = 0;
            RepeatedFieldBuilderV3<LocalResourceInfo, LocalResourceInfo.Builder, LocalResourceInfoOrBuilder> repeatedFieldBuilderV3 = this.resourceInfosBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                this.resourceInfos_ = Collections.EMPTY_LIST;
            } else {
                this.resourceInfos_ = null;
                repeatedFieldBuilderV3.clear();
            }
            this.bitField0_ &= -2;
            return this;
        }

        public Builder addResourceInfos(int i, LocalResourceInfo localResourceInfo) {
            RepeatedFieldBuilderV3<LocalResourceInfo, LocalResourceInfo.Builder, LocalResourceInfoOrBuilder> repeatedFieldBuilderV3 = this.resourceInfosBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                localResourceInfo.getClass();
                ensureResourceInfosIsMutable();
                this.resourceInfos_.add(i, localResourceInfo);
                onChanged();
                return this;
            }
            repeatedFieldBuilderV3.addMessage(i, localResourceInfo);
            return this;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof LocalResourceList) {
                return mergeFrom((LocalResourceList) message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder setResourceInfos(int i, LocalResourceInfo.Builder builder) {
            RepeatedFieldBuilderV3<LocalResourceInfo, LocalResourceInfo.Builder, LocalResourceInfoOrBuilder> repeatedFieldBuilderV3 = this.resourceInfosBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                ensureResourceInfosIsMutable();
                this.resourceInfos_.set(i, builder.build());
                onChanged();
                return this;
            }
            repeatedFieldBuilderV3.setMessage(i, builder.build());
            return this;
        }

        public Builder mergeFrom(LocalResourceList localResourceList) {
            if (localResourceList == LocalResourceList.getDefaultInstance()) {
                return this;
            }
            if (this.resourceInfosBuilder_ == null) {
                if (!localResourceList.resourceInfos_.isEmpty()) {
                    if (this.resourceInfos_.isEmpty()) {
                        this.resourceInfos_ = localResourceList.resourceInfos_;
                        this.bitField0_ &= -2;
                    } else {
                        ensureResourceInfosIsMutable();
                        this.resourceInfos_.addAll(localResourceList.resourceInfos_);
                    }
                    onChanged();
                }
            } else if (!localResourceList.resourceInfos_.isEmpty()) {
                if (this.resourceInfosBuilder_.isEmpty()) {
                    this.resourceInfosBuilder_.dispose();
                    this.resourceInfosBuilder_ = null;
                    this.resourceInfos_ = localResourceList.resourceInfos_;
                    this.bitField0_ &= -2;
                    this.resourceInfosBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getResourceInfosFieldBuilder() : null;
                } else {
                    this.resourceInfosBuilder_.addAllMessages(localResourceList.resourceInfos_);
                }
            }
            mergeUnknownFields(localResourceList.getUnknownFields());
            onChanged();
            return this;
        }

        public Builder addResourceInfos(LocalResourceInfo.Builder builder) {
            RepeatedFieldBuilderV3<LocalResourceInfo, LocalResourceInfo.Builder, LocalResourceInfoOrBuilder> repeatedFieldBuilderV3 = this.resourceInfosBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                ensureResourceInfosIsMutable();
                this.resourceInfos_.add(builder.build());
                onChanged();
                return this;
            }
            repeatedFieldBuilderV3.addMessage(builder.build());
            return this;
        }

        public Builder addResourceInfos(int i, LocalResourceInfo.Builder builder) {
            RepeatedFieldBuilderV3<LocalResourceInfo, LocalResourceInfo.Builder, LocalResourceInfoOrBuilder> repeatedFieldBuilderV3 = this.resourceInfosBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                ensureResourceInfosIsMutable();
                this.resourceInfos_.add(i, builder.build());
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
                                LocalResourceInfo localResourceInfo = (LocalResourceInfo) codedInputStream.readMessage(LocalResourceInfo.parser(), extensionRegistryLite);
                                RepeatedFieldBuilderV3<LocalResourceInfo, LocalResourceInfo.Builder, LocalResourceInfoOrBuilder> repeatedFieldBuilderV3 = this.resourceInfosBuilder_;
                                if (repeatedFieldBuilderV3 == null) {
                                    ensureResourceInfosIsMutable();
                                    this.resourceInfos_.add(localResourceInfo);
                                } else {
                                    repeatedFieldBuilderV3.addMessage(localResourceInfo);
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

    public class a extends AbstractParser<LocalResourceList> {
        @Override // com.google.protobuf.Parser
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LocalResourceList parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = LocalResourceList.newBuilder();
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

    public /* synthetic */ LocalResourceList(GeneratedMessageV3.Builder builder, a aVar) {
        this(builder);
    }

    public static LocalResourceList getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return a76.i;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static LocalResourceList parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (LocalResourceList) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static LocalResourceList parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<LocalResourceList> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LocalResourceList)) {
            return super.equals(obj);
        }
        LocalResourceList localResourceList = (LocalResourceList) obj;
        return getResourceInfosList().equals(localResourceList.getResourceInfosList()) && getUnknownFields().equals(localResourceList.getUnknownFields());
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<LocalResourceList> getParserForType() {
        return PARSER;
    }

    @Override // com.oplus.pantaconnect.devicemgr.LocalResourceListOrBuilder
    public LocalResourceInfo getResourceInfos(int i) {
        return this.resourceInfos_.get(i);
    }

    @Override // com.oplus.pantaconnect.devicemgr.LocalResourceListOrBuilder
    public int getResourceInfosCount() {
        return this.resourceInfos_.size();
    }

    @Override // com.oplus.pantaconnect.devicemgr.LocalResourceListOrBuilder
    public List<LocalResourceInfo> getResourceInfosList() {
        return this.resourceInfos_;
    }

    @Override // com.oplus.pantaconnect.devicemgr.LocalResourceListOrBuilder
    public LocalResourceInfoOrBuilder getResourceInfosOrBuilder(int i) {
        return this.resourceInfos_.get(i);
    }

    @Override // com.oplus.pantaconnect.devicemgr.LocalResourceListOrBuilder
    public List<? extends LocalResourceInfoOrBuilder> getResourceInfosOrBuilderList() {
        return this.resourceInfos_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int iComputeMessageSize = 0;
        for (int i2 = 0; i2 < this.resourceInfos_.size(); i2++) {
            iComputeMessageSize += CodedOutputStream.computeMessageSize(1, this.resourceInfos_.get(i2));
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
        if (getResourceInfosCount() > 0) {
            iHashCode = carambola.carambola(iHashCode, 37, 1, 53) + getResourceInfosList().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return a76.j.ensureFieldAccessorsInitialized(LocalResourceList.class, Builder.class);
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
        return new LocalResourceList();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        for (int i = 0; i < this.resourceInfos_.size(); i++) {
            codedOutputStream.writeMessage(1, this.resourceInfos_.get(i));
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    private LocalResourceList(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(LocalResourceList localResourceList) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(localResourceList);
    }

    public static LocalResourceList parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static LocalResourceList parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LocalResourceList) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static LocalResourceList parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public LocalResourceList getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        a aVar = null;
        return this == DEFAULT_INSTANCE ? new Builder(aVar) : new Builder(aVar).mergeFrom(this);
    }

    private LocalResourceList() {
        this.memoizedIsInitialized = (byte) -1;
        this.resourceInfos_ = Collections.EMPTY_LIST;
    }

    public static LocalResourceList parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static LocalResourceList parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent, null);
    }

    public static LocalResourceList parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    public static LocalResourceList parseFrom(InputStream inputStream) throws IOException {
        return (LocalResourceList) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static LocalResourceList parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LocalResourceList) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static LocalResourceList parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (LocalResourceList) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static LocalResourceList parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LocalResourceList) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
