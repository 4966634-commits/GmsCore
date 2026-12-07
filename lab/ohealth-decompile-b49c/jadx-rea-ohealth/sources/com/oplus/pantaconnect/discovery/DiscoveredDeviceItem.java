package com.oplus.pantaconnect.discovery;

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
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.oplus.aiunit.vision.ka6;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes12.dex */
public final class DiscoveredDeviceItem extends GeneratedMessageV3 implements DiscoveredDeviceItemOrBuilder {
    public static final int DEVICETYPE_FIELD_NUMBER = 1;
    public static final int DISPLAYNAME_FIELD_NUMBER = 3;
    public static final int MODELID_FIELD_NUMBER = 5;
    public static final int PROTOCOLDEVICEID_FIELD_NUMBER = 2;
    public static final int TEMPID_FIELD_NUMBER = 4;
    private static final long serialVersionUID = 0;
    private int deviceType_;
    private volatile Object displayName_;
    private byte memoizedIsInitialized;
    private volatile Object modelId_;
    private volatile Object protocolDeviceId_;
    private volatile Object tempId_;
    private static final DiscoveredDeviceItem DEFAULT_INSTANCE = new DiscoveredDeviceItem();
    private static final Parser<DiscoveredDeviceItem> PARSER = new a();

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DiscoveredDeviceItemOrBuilder {
        private int bitField0_;
        private int deviceType_;
        private Object displayName_;
        private Object modelId_;
        private Object protocolDeviceId_;
        private Object tempId_;

        public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, a aVar) {
            this(builderParent);
        }

        private void buildPartial0(DiscoveredDeviceItem discoveredDeviceItem) {
            int i = this.bitField0_;
            if ((i & 1) != 0) {
                discoveredDeviceItem.deviceType_ = this.deviceType_;
            }
            if ((i & 2) != 0) {
                discoveredDeviceItem.protocolDeviceId_ = this.protocolDeviceId_;
            }
            if ((i & 4) != 0) {
                discoveredDeviceItem.displayName_ = this.displayName_;
            }
            if ((i & 8) != 0) {
                discoveredDeviceItem.tempId_ = this.tempId_;
            }
            if ((i & 16) != 0) {
                discoveredDeviceItem.modelId_ = this.modelId_;
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return ka6.g;
        }

        public Builder clearDeviceType() {
            this.bitField0_ &= -2;
            this.deviceType_ = 0;
            onChanged();
            return this;
        }

        public Builder clearDisplayName() {
            this.displayName_ = DiscoveredDeviceItem.getDefaultInstance().getDisplayName();
            this.bitField0_ &= -5;
            onChanged();
            return this;
        }

        public Builder clearModelId() {
            this.modelId_ = DiscoveredDeviceItem.getDefaultInstance().getModelId();
            this.bitField0_ &= -17;
            onChanged();
            return this;
        }

        public Builder clearProtocolDeviceId() {
            this.protocolDeviceId_ = DiscoveredDeviceItem.getDefaultInstance().getProtocolDeviceId();
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        public Builder clearTempId() {
            this.tempId_ = DiscoveredDeviceItem.getDefaultInstance().getTempId();
            this.bitField0_ &= -9;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return ka6.g;
        }

        @Override // com.oplus.pantaconnect.discovery.DiscoveredDeviceItemOrBuilder
        public int getDeviceType() {
            return this.deviceType_;
        }

        @Override // com.oplus.pantaconnect.discovery.DiscoveredDeviceItemOrBuilder
        public String getDisplayName() {
            Object obj = this.displayName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.displayName_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.oplus.pantaconnect.discovery.DiscoveredDeviceItemOrBuilder
        public ByteString getDisplayNameBytes() {
            Object obj = this.displayName_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.displayName_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.oplus.pantaconnect.discovery.DiscoveredDeviceItemOrBuilder
        public String getModelId() {
            Object obj = this.modelId_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.modelId_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.oplus.pantaconnect.discovery.DiscoveredDeviceItemOrBuilder
        public ByteString getModelIdBytes() {
            Object obj = this.modelId_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.modelId_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.oplus.pantaconnect.discovery.DiscoveredDeviceItemOrBuilder
        public String getProtocolDeviceId() {
            Object obj = this.protocolDeviceId_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.protocolDeviceId_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.oplus.pantaconnect.discovery.DiscoveredDeviceItemOrBuilder
        public ByteString getProtocolDeviceIdBytes() {
            Object obj = this.protocolDeviceId_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.protocolDeviceId_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.oplus.pantaconnect.discovery.DiscoveredDeviceItemOrBuilder
        public String getTempId() {
            Object obj = this.tempId_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.tempId_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.oplus.pantaconnect.discovery.DiscoveredDeviceItemOrBuilder
        public ByteString getTempIdBytes() {
            Object obj = this.tempId_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.tempId_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return ka6.h.ensureFieldAccessorsInitialized(DiscoveredDeviceItem.class, Builder.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setDeviceType(int i) {
            this.deviceType_ = i;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setDisplayName(String str) {
            str.getClass();
            this.displayName_ = str;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setDisplayNameBytes(ByteString byteString) throws IllegalArgumentException {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.displayName_ = byteString;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setModelId(String str) {
            str.getClass();
            this.modelId_ = str;
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setModelIdBytes(ByteString byteString) throws IllegalArgumentException {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.modelId_ = byteString;
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setProtocolDeviceId(String str) {
            str.getClass();
            this.protocolDeviceId_ = str;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setProtocolDeviceIdBytes(ByteString byteString) throws IllegalArgumentException {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.protocolDeviceId_ = byteString;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setTempId(String str) {
            str.getClass();
            this.tempId_ = str;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setTempIdBytes(ByteString byteString) throws IllegalArgumentException {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.tempId_ = byteString;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(a aVar) {
            this();
        }

        private Builder() {
            this.protocolDeviceId_ = "";
            this.displayName_ = "";
            this.tempId_ = "";
            this.modelId_ = "";
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public DiscoveredDeviceItem build() {
            DiscoveredDeviceItem discoveredDeviceItemBuildPartial = buildPartial();
            if (discoveredDeviceItemBuildPartial.isInitialized()) {
                return discoveredDeviceItemBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) discoveredDeviceItemBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public DiscoveredDeviceItem buildPartial() {
            DiscoveredDeviceItem discoveredDeviceItem = new DiscoveredDeviceItem(this, null);
            if (this.bitField0_ != 0) {
                buildPartial0(discoveredDeviceItem);
            }
            onBuilt();
            return discoveredDeviceItem;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public DiscoveredDeviceItem getDefaultInstanceForType() {
            return DiscoveredDeviceItem.getDefaultInstance();
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
        public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder) super.setUnknownFields(unknownFieldSet);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public final Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder) super.mergeUnknownFields(unknownFieldSet);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public Builder clear() {
            super.clear();
            this.bitField0_ = 0;
            this.deviceType_ = 0;
            this.protocolDeviceId_ = "";
            this.displayName_ = "";
            this.tempId_ = "";
            this.modelId_ = "";
            return this;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof DiscoveredDeviceItem) {
                return mergeFrom((DiscoveredDeviceItem) message);
            }
            super.mergeFrom(message);
            return this;
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.protocolDeviceId_ = "";
            this.displayName_ = "";
            this.tempId_ = "";
            this.modelId_ = "";
        }

        public Builder mergeFrom(DiscoveredDeviceItem discoveredDeviceItem) {
            if (discoveredDeviceItem == DiscoveredDeviceItem.getDefaultInstance()) {
                return this;
            }
            if (discoveredDeviceItem.getDeviceType() != 0) {
                setDeviceType(discoveredDeviceItem.getDeviceType());
            }
            if (!discoveredDeviceItem.getProtocolDeviceId().isEmpty()) {
                this.protocolDeviceId_ = discoveredDeviceItem.protocolDeviceId_;
                this.bitField0_ |= 2;
                onChanged();
            }
            if (!discoveredDeviceItem.getDisplayName().isEmpty()) {
                this.displayName_ = discoveredDeviceItem.displayName_;
                this.bitField0_ |= 4;
                onChanged();
            }
            if (!discoveredDeviceItem.getTempId().isEmpty()) {
                this.tempId_ = discoveredDeviceItem.tempId_;
                this.bitField0_ |= 8;
                onChanged();
            }
            if (!discoveredDeviceItem.getModelId().isEmpty()) {
                this.modelId_ = discoveredDeviceItem.modelId_;
                this.bitField0_ |= 16;
                onChanged();
            }
            mergeUnknownFields(discoveredDeviceItem.getUnknownFields());
            onChanged();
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
                            if (tag == 8) {
                                this.deviceType_ = codedInputStream.readInt32();
                                this.bitField0_ |= 1;
                            } else if (tag == 18) {
                                this.protocolDeviceId_ = codedInputStream.readStringRequireUtf8();
                                this.bitField0_ |= 2;
                            } else if (tag == 26) {
                                this.displayName_ = codedInputStream.readStringRequireUtf8();
                                this.bitField0_ |= 4;
                            } else if (tag == 34) {
                                this.tempId_ = codedInputStream.readStringRequireUtf8();
                                this.bitField0_ |= 8;
                            } else if (tag != 42) {
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            } else {
                                this.modelId_ = codedInputStream.readStringRequireUtf8();
                                this.bitField0_ |= 16;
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

    public class a extends AbstractParser<DiscoveredDeviceItem> {
        @Override // com.google.protobuf.Parser
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DiscoveredDeviceItem parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = DiscoveredDeviceItem.newBuilder();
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

    public /* synthetic */ DiscoveredDeviceItem(GeneratedMessageV3.Builder builder, a aVar) {
        this(builder);
    }

    public static DiscoveredDeviceItem getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return ka6.g;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static DiscoveredDeviceItem parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DiscoveredDeviceItem) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static DiscoveredDeviceItem parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<DiscoveredDeviceItem> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DiscoveredDeviceItem)) {
            return super.equals(obj);
        }
        DiscoveredDeviceItem discoveredDeviceItem = (DiscoveredDeviceItem) obj;
        return getDeviceType() == discoveredDeviceItem.getDeviceType() && getProtocolDeviceId().equals(discoveredDeviceItem.getProtocolDeviceId()) && getDisplayName().equals(discoveredDeviceItem.getDisplayName()) && getTempId().equals(discoveredDeviceItem.getTempId()) && getModelId().equals(discoveredDeviceItem.getModelId()) && getUnknownFields().equals(discoveredDeviceItem.getUnknownFields());
    }

    @Override // com.oplus.pantaconnect.discovery.DiscoveredDeviceItemOrBuilder
    public int getDeviceType() {
        return this.deviceType_;
    }

    @Override // com.oplus.pantaconnect.discovery.DiscoveredDeviceItemOrBuilder
    public String getDisplayName() {
        Object obj = this.displayName_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.displayName_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.oplus.pantaconnect.discovery.DiscoveredDeviceItemOrBuilder
    public ByteString getDisplayNameBytes() {
        Object obj = this.displayName_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.displayName_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.oplus.pantaconnect.discovery.DiscoveredDeviceItemOrBuilder
    public String getModelId() {
        Object obj = this.modelId_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.modelId_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.oplus.pantaconnect.discovery.DiscoveredDeviceItemOrBuilder
    public ByteString getModelIdBytes() {
        Object obj = this.modelId_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.modelId_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<DiscoveredDeviceItem> getParserForType() {
        return PARSER;
    }

    @Override // com.oplus.pantaconnect.discovery.DiscoveredDeviceItemOrBuilder
    public String getProtocolDeviceId() {
        Object obj = this.protocolDeviceId_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.protocolDeviceId_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.oplus.pantaconnect.discovery.DiscoveredDeviceItemOrBuilder
    public ByteString getProtocolDeviceIdBytes() {
        Object obj = this.protocolDeviceId_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.protocolDeviceId_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int i2 = this.deviceType_;
        int iComputeInt32Size = i2 != 0 ? CodedOutputStream.computeInt32Size(1, i2) : 0;
        if (!GeneratedMessageV3.isStringEmpty(this.protocolDeviceId_)) {
            iComputeInt32Size += GeneratedMessageV3.computeStringSize(2, this.protocolDeviceId_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.displayName_)) {
            iComputeInt32Size += GeneratedMessageV3.computeStringSize(3, this.displayName_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.tempId_)) {
            iComputeInt32Size += GeneratedMessageV3.computeStringSize(4, this.tempId_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.modelId_)) {
            iComputeInt32Size += GeneratedMessageV3.computeStringSize(5, this.modelId_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeInt32Size;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.oplus.pantaconnect.discovery.DiscoveredDeviceItemOrBuilder
    public String getTempId() {
        Object obj = this.tempId_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.tempId_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.oplus.pantaconnect.discovery.DiscoveredDeviceItemOrBuilder
    public ByteString getTempIdBytes() {
        Object obj = this.tempId_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.tempId_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = getUnknownFields().hashCode() + ((getModelId().hashCode() + ((((getTempId().hashCode() + ((((getDisplayName().hashCode() + ((((getProtocolDeviceId().hashCode() + ((((getDeviceType() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53)) * 29);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return ka6.h.ensureFieldAccessorsInitialized(DiscoveredDeviceItem.class, Builder.class);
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
        return new DiscoveredDeviceItem();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        int i = this.deviceType_;
        if (i != 0) {
            codedOutputStream.writeInt32(1, i);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.protocolDeviceId_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 2, this.protocolDeviceId_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.displayName_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 3, this.displayName_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.tempId_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 4, this.tempId_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.modelId_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 5, this.modelId_);
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    private DiscoveredDeviceItem(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.deviceType_ = 0;
        this.protocolDeviceId_ = "";
        this.displayName_ = "";
        this.tempId_ = "";
        this.modelId_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(DiscoveredDeviceItem discoveredDeviceItem) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(discoveredDeviceItem);
    }

    public static DiscoveredDeviceItem parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static DiscoveredDeviceItem parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DiscoveredDeviceItem) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static DiscoveredDeviceItem parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public DiscoveredDeviceItem getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        a aVar = null;
        return this == DEFAULT_INSTANCE ? new Builder(aVar) : new Builder(aVar).mergeFrom(this);
    }

    public static DiscoveredDeviceItem parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static DiscoveredDeviceItem parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent, null);
    }

    public static DiscoveredDeviceItem parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    public static DiscoveredDeviceItem parseFrom(InputStream inputStream) throws IOException {
        return (DiscoveredDeviceItem) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    private DiscoveredDeviceItem() {
        this.deviceType_ = 0;
        this.protocolDeviceId_ = "";
        this.displayName_ = "";
        this.tempId_ = "";
        this.modelId_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.protocolDeviceId_ = "";
        this.displayName_ = "";
        this.tempId_ = "";
        this.modelId_ = "";
    }

    public static DiscoveredDeviceItem parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DiscoveredDeviceItem) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static DiscoveredDeviceItem parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DiscoveredDeviceItem) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static DiscoveredDeviceItem parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DiscoveredDeviceItem) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
