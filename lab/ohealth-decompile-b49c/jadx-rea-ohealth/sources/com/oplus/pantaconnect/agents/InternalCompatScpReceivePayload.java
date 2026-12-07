package com.oplus.pantaconnect.agents;

import com.google.protobuf.AbstractMessage;
import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.Parser;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes12.dex */
public final class InternalCompatScpReceivePayload extends GeneratedMessageV3 implements InternalCompatScpReceivePayloadOrBuilder {
    public static final int DATA_FIELD_NUMBER = 4;
    public static final int ISSCPPAYLOAD_FIELD_NUMBER = 2;
    public static final int TYPE_FIELD_NUMBER = 3;
    public static final int VERSION_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private ByteString data_;
    private boolean isScpPayload_;
    private byte memoizedIsInitialized;
    private int type_;
    private int version_;
    private static final InternalCompatScpReceivePayload DEFAULT_INSTANCE = new InternalCompatScpReceivePayload();
    private static final Parser<InternalCompatScpReceivePayload> PARSER = new AbstractParser<InternalCompatScpReceivePayload>() { // from class: com.oplus.pantaconnect.agents.InternalCompatScpReceivePayload.1
        @Override // com.google.protobuf.Parser
        public InternalCompatScpReceivePayload parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = InternalCompatScpReceivePayload.newBuilder();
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
    };

    public static InternalCompatScpReceivePayload getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return CompatScp.internal_static_com_oplus_pantaconnect_agents_InternalCompatScpReceivePayload_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static InternalCompatScpReceivePayload parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (InternalCompatScpReceivePayload) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static InternalCompatScpReceivePayload parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<InternalCompatScpReceivePayload> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InternalCompatScpReceivePayload)) {
            return super.equals(obj);
        }
        InternalCompatScpReceivePayload internalCompatScpReceivePayload = (InternalCompatScpReceivePayload) obj;
        return getVersion() == internalCompatScpReceivePayload.getVersion() && getIsScpPayload() == internalCompatScpReceivePayload.getIsScpPayload() && this.type_ == internalCompatScpReceivePayload.type_ && getData().equals(internalCompatScpReceivePayload.getData()) && getUnknownFields().equals(internalCompatScpReceivePayload.getUnknownFields());
    }

    @Override // com.oplus.pantaconnect.agents.InternalCompatScpReceivePayloadOrBuilder
    public ByteString getData() {
        return this.data_;
    }

    @Override // com.oplus.pantaconnect.agents.InternalCompatScpReceivePayloadOrBuilder
    public boolean getIsScpPayload() {
        return this.isScpPayload_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<InternalCompatScpReceivePayload> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int i2 = this.version_;
        int iComputeInt32Size = i2 != 0 ? CodedOutputStream.computeInt32Size(1, i2) : 0;
        boolean z = this.isScpPayload_;
        if (z) {
            iComputeInt32Size += CodedOutputStream.computeBoolSize(2, z);
        }
        if (this.type_ != InternalPayloadType.BYTES.getNumber()) {
            iComputeInt32Size += CodedOutputStream.computeEnumSize(3, this.type_);
        }
        if (!this.data_.isEmpty()) {
            iComputeInt32Size += CodedOutputStream.computeBytesSize(4, this.data_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeInt32Size;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.oplus.pantaconnect.agents.InternalCompatScpReceivePayloadOrBuilder
    public InternalPayloadType getType() {
        InternalPayloadType internalPayloadTypeForNumber = InternalPayloadType.forNumber(this.type_);
        return internalPayloadTypeForNumber == null ? InternalPayloadType.UNRECOGNIZED : internalPayloadTypeForNumber;
    }

    @Override // com.oplus.pantaconnect.agents.InternalCompatScpReceivePayloadOrBuilder
    public int getTypeValue() {
        return this.type_;
    }

    @Override // com.oplus.pantaconnect.agents.InternalCompatScpReceivePayloadOrBuilder
    public int getVersion() {
        return this.version_;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = getUnknownFields().hashCode() + ((getData().hashCode() + cherry.carambola((((Internal.hashBoolean(getIsScpPayload()) + ((((getVersion() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53, this.type_, 37, 4, 53)) * 29);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return CompatScp.internal_static_com_oplus_pantaconnect_agents_InternalCompatScpReceivePayload_fieldAccessorTable.ensureFieldAccessorsInitialized(InternalCompatScpReceivePayload.class, Builder.class);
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
        return new InternalCompatScpReceivePayload();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        int i = this.version_;
        if (i != 0) {
            codedOutputStream.writeInt32(1, i);
        }
        boolean z = this.isScpPayload_;
        if (z) {
            codedOutputStream.writeBool(2, z);
        }
        if (this.type_ != InternalPayloadType.BYTES.getNumber()) {
            codedOutputStream.writeEnum(3, this.type_);
        }
        if (!this.data_.isEmpty()) {
            codedOutputStream.writeBytes(4, this.data_);
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements InternalCompatScpReceivePayloadOrBuilder {
        private int bitField0_;
        private ByteString data_;
        private boolean isScpPayload_;
        private int type_;
        private int version_;

        private void buildPartial0(InternalCompatScpReceivePayload internalCompatScpReceivePayload) {
            int i = this.bitField0_;
            if ((i & 1) != 0) {
                internalCompatScpReceivePayload.version_ = this.version_;
            }
            if ((i & 2) != 0) {
                internalCompatScpReceivePayload.isScpPayload_ = this.isScpPayload_;
            }
            if ((i & 4) != 0) {
                internalCompatScpReceivePayload.type_ = this.type_;
            }
            if ((i & 8) != 0) {
                internalCompatScpReceivePayload.data_ = this.data_;
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return CompatScp.internal_static_com_oplus_pantaconnect_agents_InternalCompatScpReceivePayload_descriptor;
        }

        public Builder clearData() {
            this.bitField0_ &= -9;
            this.data_ = InternalCompatScpReceivePayload.getDefaultInstance().getData();
            onChanged();
            return this;
        }

        public Builder clearIsScpPayload() {
            this.bitField0_ &= -3;
            this.isScpPayload_ = false;
            onChanged();
            return this;
        }

        public Builder clearType() {
            this.bitField0_ &= -5;
            this.type_ = 0;
            onChanged();
            return this;
        }

        public Builder clearVersion() {
            this.bitField0_ &= -2;
            this.version_ = 0;
            onChanged();
            return this;
        }

        @Override // com.oplus.pantaconnect.agents.InternalCompatScpReceivePayloadOrBuilder
        public ByteString getData() {
            return this.data_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return CompatScp.internal_static_com_oplus_pantaconnect_agents_InternalCompatScpReceivePayload_descriptor;
        }

        @Override // com.oplus.pantaconnect.agents.InternalCompatScpReceivePayloadOrBuilder
        public boolean getIsScpPayload() {
            return this.isScpPayload_;
        }

        @Override // com.oplus.pantaconnect.agents.InternalCompatScpReceivePayloadOrBuilder
        public InternalPayloadType getType() {
            InternalPayloadType internalPayloadTypeForNumber = InternalPayloadType.forNumber(this.type_);
            return internalPayloadTypeForNumber == null ? InternalPayloadType.UNRECOGNIZED : internalPayloadTypeForNumber;
        }

        @Override // com.oplus.pantaconnect.agents.InternalCompatScpReceivePayloadOrBuilder
        public int getTypeValue() {
            return this.type_;
        }

        @Override // com.oplus.pantaconnect.agents.InternalCompatScpReceivePayloadOrBuilder
        public int getVersion() {
            return this.version_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CompatScp.internal_static_com_oplus_pantaconnect_agents_InternalCompatScpReceivePayload_fieldAccessorTable.ensureFieldAccessorsInitialized(InternalCompatScpReceivePayload.class, Builder.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setData(ByteString byteString) {
            byteString.getClass();
            this.data_ = byteString;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setIsScpPayload(boolean z) {
            this.isScpPayload_ = z;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setType(InternalPayloadType internalPayloadType) {
            internalPayloadType.getClass();
            this.bitField0_ |= 4;
            this.type_ = internalPayloadType.getNumber();
            onChanged();
            return this;
        }

        public Builder setTypeValue(int i) {
            this.type_ = i;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setVersion(int i) {
            this.version_ = i;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        private Builder() {
            this.type_ = 0;
            this.data_ = ByteString.EMPTY;
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public InternalCompatScpReceivePayload build() {
            InternalCompatScpReceivePayload internalCompatScpReceivePayloadBuildPartial = buildPartial();
            if (internalCompatScpReceivePayloadBuildPartial.isInitialized()) {
                return internalCompatScpReceivePayloadBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) internalCompatScpReceivePayloadBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public InternalCompatScpReceivePayload buildPartial() {
            InternalCompatScpReceivePayload internalCompatScpReceivePayload = new InternalCompatScpReceivePayload(this);
            if (this.bitField0_ != 0) {
                buildPartial0(internalCompatScpReceivePayload);
            }
            onBuilt();
            return internalCompatScpReceivePayload;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public InternalCompatScpReceivePayload getDefaultInstanceForType() {
            return InternalCompatScpReceivePayload.getDefaultInstance();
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
            this.version_ = 0;
            this.isScpPayload_ = false;
            this.type_ = 0;
            this.data_ = ByteString.EMPTY;
            return this;
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.type_ = 0;
            this.data_ = ByteString.EMPTY;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof InternalCompatScpReceivePayload) {
                return mergeFrom((InternalCompatScpReceivePayload) message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(InternalCompatScpReceivePayload internalCompatScpReceivePayload) {
            if (internalCompatScpReceivePayload == InternalCompatScpReceivePayload.getDefaultInstance()) {
                return this;
            }
            if (internalCompatScpReceivePayload.getVersion() != 0) {
                setVersion(internalCompatScpReceivePayload.getVersion());
            }
            if (internalCompatScpReceivePayload.getIsScpPayload()) {
                setIsScpPayload(internalCompatScpReceivePayload.getIsScpPayload());
            }
            if (internalCompatScpReceivePayload.type_ != 0) {
                setTypeValue(internalCompatScpReceivePayload.getTypeValue());
            }
            if (internalCompatScpReceivePayload.getData() != ByteString.EMPTY) {
                setData(internalCompatScpReceivePayload.getData());
            }
            mergeUnknownFields(internalCompatScpReceivePayload.getUnknownFields());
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
                                this.version_ = codedInputStream.readInt32();
                                this.bitField0_ |= 1;
                            } else if (tag == 16) {
                                this.isScpPayload_ = codedInputStream.readBool();
                                this.bitField0_ |= 2;
                            } else if (tag == 24) {
                                this.type_ = codedInputStream.readEnum();
                                this.bitField0_ |= 4;
                            } else if (tag != 34) {
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            } else {
                                this.data_ = codedInputStream.readBytes();
                                this.bitField0_ |= 8;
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

    private InternalCompatScpReceivePayload(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.version_ = 0;
        this.isScpPayload_ = false;
        this.type_ = 0;
        this.data_ = ByteString.EMPTY;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(InternalCompatScpReceivePayload internalCompatScpReceivePayload) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(internalCompatScpReceivePayload);
    }

    public static InternalCompatScpReceivePayload parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static InternalCompatScpReceivePayload parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (InternalCompatScpReceivePayload) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static InternalCompatScpReceivePayload parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public InternalCompatScpReceivePayload getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    public static InternalCompatScpReceivePayload parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static InternalCompatScpReceivePayload parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent);
    }

    public static InternalCompatScpReceivePayload parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    public static InternalCompatScpReceivePayload parseFrom(InputStream inputStream) throws IOException {
        return (InternalCompatScpReceivePayload) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    private InternalCompatScpReceivePayload() {
        this.version_ = 0;
        this.isScpPayload_ = false;
        this.type_ = 0;
        ByteString byteString = ByteString.EMPTY;
        this.memoizedIsInitialized = (byte) -1;
        this.type_ = 0;
        this.data_ = byteString;
    }

    public static InternalCompatScpReceivePayload parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (InternalCompatScpReceivePayload) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static InternalCompatScpReceivePayload parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (InternalCompatScpReceivePayload) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static InternalCompatScpReceivePayload parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (InternalCompatScpReceivePayload) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
